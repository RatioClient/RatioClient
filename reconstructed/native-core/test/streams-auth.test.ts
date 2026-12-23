// Streams bridge + Microsoft OAuth driver tests.
//
// Network-free: the streams tests route the REAL StreamsByteMessage codecs
// (loadProtoRegistry over recovered/proto) through an InMemoryChannel, and the
// OAuth tests use injected fakes. No endpoint is contacted.

import assert from 'node:assert/strict';
import { test } from 'node:test';
import {
  InMemoryChannel,
  loadProtoRegistry,
  streams as streamsService,
} from 'wing-grpc';
import {
  MICROSOFT_OAUTH_AUTHORIZE_URL,
  STREAMS_CLIENT_STREAM_METHOD,
  STREAMS_ERROR_CODES,
  STREAMS_SUCCESS_CODE,
  createRegistry,
  LaunchAppFunction,
} from '../src';
import { CapturingClient } from './capturing-client';

const PAYLOAD = JSON.stringify({
  service: 'chat',
  streamsMessageId: 'msg-1',
  data: { text: 'hello' },
});

// Registry wired to an in-memory echo handler over the REAL recovered codecs:
// the incoming frame is decoded with streams.StreamsByteMessage, and the same
// opaque message bytes are echoed back as the response frame.
function registryWithStreamsEcho(): Map<string, LaunchAppFunction> {
  const protoRegistry = loadProtoRegistry();
  const codecs = streamsService.makeStreamsCodecs(protoRegistry);
  const channel = new InMemoryChannel({
    [STREAMS_CLIENT_STREAM_METHOD]: (request) => {
      const decoded = codecs.StreamsByteMessage.decode(
        request.payload,
      ) as streamsService.StreamsByteMessage;
      return { payload: codecs.StreamsByteMessage.encode({ message: decoded.message }) };
    },
  });
  return createRegistry({ streams: { channel, protoRegistry } });
}

test('the recovered authorize URL matches the bundle literal (background.js:2116-2119)', () => {
  assert.equal(
    MICROSOFT_OAUTH_AUTHORIZE_URL,
    'https://login.live.com/oauth20_authorize.srf' +
      '?client_id=00000000402b5328&response_type=code' +
      '&scope=service%3A%3Auser.auth.xboxlive.com%3A%3AMBI_SSL' +
      '&redirect_uri=https%3A%2F%2Flogin.live.com%2Foauth20_desktop.srf',
  );
});

test('sendStreamsMessage round-trips through the real StreamsByteMessage codecs over an in-memory Channel', async () => {
  const client = new CapturingClient(registryWithStreamsEcho());
  const received: string[] = [];
  const setCode = await client.call('setStreamsCallback', (data: string) => received.push(data));
  assert.equal(setCode, STREAMS_SUCCESS_CODE);
  const code = await client.call('sendStreamsMessage', PAYLOAD);
  assert.equal(code, STREAMS_SUCCESS_CODE);
  // The response is delivered through the registered streams callback with the
  // same streamsMessageId (background.js:236-253 routing contract).
  assert.equal(received.length, 1);
  const response = JSON.parse(received[0]) as { streamsMessageId?: string; data?: unknown };
  assert.equal(response.streamsMessageId, 'msg-1');
  assert.deepEqual(response.data, { text: 'hello' });
});

test('sendStreamsMessage resolves the documented error codes instead of rejecting', async () => {
  const client = new CapturingClient(registryWithStreamsEcho());
  assert.equal(await client.call('sendStreamsMessage'), STREAMS_ERROR_CODES.INVALID_ARGUMENTS);
  assert.equal(await client.call('sendStreamsMessage', 42), STREAMS_ERROR_CODES.INVALID_ARGUMENTS);
  assert.equal(
    await client.call('sendStreamsMessage', 'not json'),
    STREAMS_ERROR_CODES.INVALID_REQUEST_JSON,
  );
  assert.equal(
    await client.call('sendStreamsMessage', JSON.stringify({ streamsMessageId: 'x' })),
    STREAMS_ERROR_CODES.INVALID_ARGUMENTS,
  );
  assert.equal(
    await client.call('sendStreamsMessage', JSON.stringify({ service: 'chat' })),
    STREAMS_ERROR_CODES.INVALID_ARGUMENTS,
  );

  // Transport failure inside the Channel -> INTERNAL_ERROR (resolved code,
  // matching the main-process switch at background.js:264-289).
  const failing = new InMemoryChannel({
    [STREAMS_CLIENT_STREAM_METHOD]: () => {
      throw new Error('socket down');
    },
  });
  const failingClient = new CapturingClient(createRegistry({ streams: { channel: failing } }));
  assert.equal(
    await failingClient.call('sendStreamsMessage', PAYLOAD),
    STREAMS_ERROR_CODES.INTERNAL_ERROR,
  );
});

test('sendStreamsMessage without a Channel rejects with the explicit configuration error', async () => {
  const client = new CapturingClient(createRegistry());
  await assert.rejects(client.call('sendStreamsMessage', PAYLOAD), {
    message: /no Channel configured/,
  });
});

test('setStreamsCallback replaces the registered callback', async () => {
  const client = new CapturingClient(registryWithStreamsEcho());
  const first: string[] = [];
  const second: string[] = [];
  await client.call('setStreamsCallback', (data: string) => first.push(data));
  await client.call('sendStreamsMessage', PAYLOAD);
  await client.call('setStreamsCallback', (data: string) => second.push(data));
  await client.call('sendStreamsMessage', PAYLOAD);
  assert.equal(first.length, 1);
  assert.equal(second.length, 1);
});

test('setStreamsCallback validates its callback argument', async () => {
  const client = new CapturingClient(createRegistry());
  await assert.rejects(client.call('setStreamsCallback'), {
    message: 'setStreamsCallback: expected one callback argument',
  });
});

test('messageBroker takes two callbacks (onData, onEnd) per background.js:148-167', async () => {
  const client = new CapturingClient(createRegistry());
  for (const call of [() => client.call('messageBroker'), () => client.call('messageBroker', () => {})]) {
    await assert.rejects(call, {
      message:
        'messageBroker: expected two callback arguments (onData, onEnd) - background.js:148-167',
    });
  }
});

test('messageBroker registers both callbacks and resolves 0 (no fabricated events)', async () => {
  const client = new CapturingClient(createRegistry());
  const code = await client.call('messageBroker', () => {}, () => {});
  assert.equal(code, STREAMS_SUCCESS_CODE);
});

test('microsoftOAuth forwards the exchanger result to onData and resolves', async () => {
  const client = new CapturingClient(
    createRegistry({ oauth: { microsoftTokenExchanger: async (code) => `tokens-for:${code}` } }),
  );
  const forwarded: string[] = [];
  const result = await client.call('microsoftOAuth', 'auth-code', (data: string) =>
    forwarded.push(data),
  );
  assert.equal(result, undefined);
  assert.deepEqual(forwarded, ['tokens-for:auth-code']);
});

test('microsoftOAuth without a token exchanger rejects with the documented not-reconstructed error', async () => {
  const client = new CapturingClient(createRegistry());
  await assert.rejects(client.call('microsoftOAuth', 'auth-code', () => {}), {
    message:
      'microsoftOAuth: code exchange not reconstructed (native-side token endpoint not statically recoverable); provide microsoftTokenExchanger',
  });
});

test('microsoftOAuth validates its arguments', async () => {
  const client = new CapturingClient(
    createRegistry({ oauth: { microsoftTokenExchanger: async (code) => code } }),
  );
  for (const call of [
    () => client.call('microsoftOAuth'),
    () => client.call('microsoftOAuth', '', () => {}),
    () => client.call('microsoftOAuth', 'code'),
    () => client.call('microsoftOAuth', 'code', 'not-a-function'),
  ]) {
    await assert.rejects(call, {
      message: 'microsoftOAuth: expected (code: string, onData: function)',
    });
  }
});

test('cancelMicrosoftOAuth wins over a late exchange result', async () => {
  let release: (value: string) => void = () => {};
  const gate = new Promise<string>((resolve) => {
    release = resolve;
  });
  const client = new CapturingClient(
    createRegistry({ oauth: { microsoftTokenExchanger: () => gate } }),
  );
  const received: string[] = [];
  const flowPromise = client.call('microsoftOAuth', 'auth-code', (data: string) =>
    received.push(data),
  );
  // Cancel while the exchange is still in flight, then let it finish late.
  await client.call('cancelMicrosoftOAuth', () => {});
  release('late-tokens');
  assert.equal(await flowPromise, undefined);
  assert.deepEqual(received, []);
});

test('newMicrosoftOAuth rejects with the documented not-reconstructed error by default', async () => {
  const client = new CapturingClient(createRegistry());
  await assert.rejects(client.call('newMicrosoftOAuth', '{"account":"x"}', () => {}), {
    message:
      'newMicrosoftOAuth: native account-link completion not statically recoverable; provide newMicrosoftAccountCompleter',
  });
});

test('newMicrosoftOAuth forwards the completer result when provided', async () => {
  const client = new CapturingClient(
    createRegistry({
      oauth: { newMicrosoftAccountCompleter: async (info) => `linked:${info}` },
    }),
  );
  const forwarded: string[] = [];
  await client.call('newMicrosoftOAuth', '{"account":"x"}', (data: string) =>
    forwarded.push(data),
  );
  assert.deepEqual(forwarded, ['linked:{"account":"x"}']);
});

test('cancelMicrosoftOAuth validates its callback argument', async () => {
  const client = new CapturingClient(createRegistry());
  await assert.rejects(client.call('cancelMicrosoftOAuth'), {
    message: 'cancelMicrosoftOAuth: expected one callback argument',
  });
});

test('getAuthStatus / validateSession remain honest stubs; logout is a round-4 command', async () => {
  const client = new CapturingClient(createRegistry());
  await assert.rejects(client.call('getAuthStatus', () => {}), {
    message: 'not reconstructed: getAuthStatus',
  });
  await assert.rejects(client.call('validateSession', 'user', () => {}), {
    message: 'not reconstructed: validateSession',
  });
  // logout moved from honest stub to implemented command in round 4
  // (main.a563641a.js:4672315: zero-argument, fire-and-forget).
  assert.equal(await client.call('logout'), undefined);
});

test('async registered functions report native_result only after resolution', async () => {
  const registry = createRegistry();
  registry.set(
    'test.async',
    () => new Promise((resolve) => setTimeout(() => resolve('late'), 10)),
  );
  const client = new CapturingClient(registry);
  assert.equal(await client.call('test.async'), 'late');
  assert.deepEqual(client.messages[0], { type: 'native_result', callbackId: 1, result: 'late' });
});
