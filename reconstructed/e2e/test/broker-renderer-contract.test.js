/**
 * Cross-package contract: wing-native-core broker emission -> recovered
 * renderer handlers.
 *
 * The two sides were reconstructed against the same evidence by separate
 * lanes: native-core serializes broker events in the recovered JSON shape
 * (BROKER_EVENT_CATALOG; the main process forwards the whole string
 * verbatim, background.js:148-167), and the renderer modules parse exactly
 * those strings. This suite wires both built surfaces together offline and
 * asserts the seam holds:
 *
 * - every renderer-direction catalog event is whitelisted in the renderer
 *   receive catalog, and every main-direction event is not;
 * - emitted sanity-error / launcher-error payloads parse into the recovered
 *   handler results, including the -4 server fallback;
 * - check-auth emission drives the renderer getAuthStatus re-poll with an
 *   unconsumed payload and the recovered 0/-11 healthy-code set;
 * - the messageBroker registration contract is the recovered two-callback
 *   signature, with pre-registration events buffered (documented
 *   reconstruction decision in native-core/src/broker.ts).
 *
 * Runs against the built CJS dists (createRequire) and the renderer ESM
 * sources (plain import; the renderer ships no build for its ES modules).
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { createRequire } from 'node:module';
import { fileURLToPath } from 'node:url';
import { dirname, join } from 'node:path';

const here = dirname(fileURLToPath(import.meta.url));
const require = createRequire(import.meta.url);

const nativeCore = require(join(here, '../../native-core/dist/src/index.js'));
const { BROKER_EVENT_CATALOG, createBrokerEmitter } = nativeCore;

const { handleSanityErrorPayload } = await import('../../renderer/src/sanity-errors.js');
const { handleLauncherErrorPayload } = await import('../../renderer/src/launch-errors.js');
const { createAuthStatusWatcher } = await import('../../renderer/src/auth-status.js');
const { RECEIVE_CHANNELS } = await import('../../renderer/src/bridge.js');

/** Emitter with the two-callback registration already attached. */
const brokerPipe = () => {
  const emitter = createBrokerEmitter();
  const received = [];
  emitter.messageBroker((data) => received.push(data), () => {});
  return { emitter, received };
};

/** Renderer-side fake bridge, mirroring test/auth-status.test.js. */
const fakeAuthBridge = () => {
  const handlers = {};
  const authCallbacks = [];
  return {
    available: () => true,
    receive: (channel, callback) => {
      handlers[channel] = callback;
      return () => delete handlers[channel];
    },
    fire: (channel, data) => {
      const handler = handlers[channel];
      if (handler) handler(data);
    },
    invoke: async () => null,
    invokeLaunchAppMethod: async (method, ...args) => {
      if (method === 'getAuthStatus' && typeof args[0] === 'function') {
        authCallbacks.push(args[0]);
      }
      return null;
    },
    authCallbacks,
    authReply: (code) => {
      const callback = authCallbacks.shift();
      if (callback) callback(code);
    },
    restart: () => {},
  };
};

test('renderer-direction broker events are whitelisted, main-direction events are not', () => {
  assert.ok(BROKER_EVENT_CATALOG.length >= 6, 'full recovered catalog expected');
  for (const descriptor of BROKER_EVENT_CATALOG) {
    const whitelisted = RECEIVE_CHANNELS.includes(descriptor.event);
    assert.equal(
      whitelisted,
      descriptor.direction === 'renderer',
      `${descriptor.event}: direction=${descriptor.direction} renderer whitelist=${whitelisted}`,
    );
  }
});

test('emitted sanity-error JSON parses into the recovered renderer handler', () => {
  const pipe = brokerPipe();
  assert.equal(pipe.emitter.emitBrokerEvent('sanity-error', { err: -4, server: 'hub.example' }), true);
  const wire = pipe.received[0];
  assert.equal(wire, JSON.stringify({ event: 'sanity-error', err: -4, server: 'hub.example' }));
  const parsed = handleSanityErrorPayload(wire);
  assert.equal(parsed.handled, true);
  assert.equal(parsed.code, '-4');
  assert.ok(parsed.message.includes('hub.example'), 'server name reaches the recovered template');
  assert.equal(parsed.showModal, true);
});

test('sanity-error -4 without a server falls back to "Unknown" across the seam', () => {
  const pipe = brokerPipe();
  pipe.emitter.emitBrokerEvent('sanity-error', { err: -4 });
  const parsed = handleSanityErrorPayload(pipe.received[0]);
  assert.ok(parsed.message.includes('Unknown'), 'default server reaches the template');
  assert.equal(parsed.server, 'Unknown');
});

test('emitted launcher-error: err 0 stays silent, nonzero reaches the modal path', () => {
  const pipe = brokerPipe();
  pipe.emitter.emitBrokerEvent('launcher-error', { err: 0 });
  assert.deepEqual(handleLauncherErrorPayload(pipe.received[0]), { handled: false });
  pipe.emitter.emitBrokerEvent('launcher-error', { err: -2 });
  const parsed = handleLauncherErrorPayload(pipe.received[1]);
  assert.deepEqual(parsed, { handled: true, code: '-2', showModal: true });
});

test('check-auth emission drives the renderer getAuthStatus re-poll (payload unconsumed)', () => {
  const bridge = fakeAuthBridge();
  const problems = [];
  const watcher = createAuthStatusWatcher(bridge, { onProblem: (code) => problems.push(code) });
  watcher.subscribe();
  assert.equal(bridge.authCallbacks.length, 1, 'initial poll on subscribe (13716 mount effect)');

  const pipe = brokerPipe();
  pipe.emitter.emitBrokerEvent('check-auth', { unused: 'payload' });
  bridge.fire('check-auth', pipe.received[0]);
  assert.equal(bridge.authCallbacks.length, 2, 'every message re-polls, payload ignored');

  bridge.authReply(-1);
  assert.deepEqual(problems, [-1], 'non-healthy code reaches the modal path');

  bridge.fire('check-auth', '{"event":"check-auth"}');
  bridge.authReply(0);
  assert.deepEqual(problems, [-1], 'healthy code stays silent');

  bridge.fire('check-auth', '{"event":"check-auth"}');
  bridge.authReply(-11);
  assert.deepEqual(problems, [-1], '-11 stays silent');
});

test('messageBroker registers exactly two callbacks (background.js:148-167 contract)', async () => {
  const emitter = createBrokerEmitter();
  await assert.rejects(() => emitter.messageBroker(() => {}), /two callback arguments/);
  await assert.rejects(() => emitter.messageBroker('nope', () => {}), /two callback arguments/);
});

test('events emitted before registration buffer until the main process registers', () => {
  const emitter = createBrokerEmitter();
  assert.equal(emitter.registered, false);
  assert.equal(emitter.emitBrokerEvent('check-auth', {}), false, 'buffered, not delivered');
  const received = [];
  emitter.messageBroker((data) => received.push(data), () => {});
  assert.equal(emitter.registered, true);
  assert.deepEqual(
    received.map((data) => JSON.parse(data).event),
    ['check-auth'],
    'buffered event flushed in emission order',
  );
});
