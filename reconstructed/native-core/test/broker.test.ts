// Broker event surface tests.
//
// Fixtures are copied from bundle literals; provenance in the comments. No
// network and no native module: the emitter is driven directly and through
// the registry wire (CapturingClient).

import assert from 'node:assert/strict';
import { test } from 'node:test';
import {
  BROKER_EVENT_CATALOG,
  BrokerEventName,
  createBrokerEmitter,
  createRegistry,
  serializeBrokerEvent,
  STREAMS_SUCCESS_CODE,
} from '../src';
import { CapturingClient } from './capturing-client';

test('the catalog contains exactly the nine recovered events, each with provenance', () => {
  assert.deepEqual(
    BROKER_EVENT_CATALOG.map((entry) => entry.event),
    [
      'copy-image',
      'open-microsoft-prompt',
      'close-microsoft-prompt',
      'check-auth',
      'sanity-error',
      'launcher-error',
      'minecraft_start',
      'minecraft_stop',
      'restart_machine',
    ] satisfies BrokerEventName[],
  );
  for (const entry of BROKER_EVENT_CATALOG) {
    assert.match(entry.provenance, /background\.js|main\.a563641a\.js/);
    assert.match(entry.payload, /\S/);
    assert.match(entry.consumer, /\S/);
  }
});

test('serialization matches the recovered shape: event field + payload fields', () => {
  // copy-image payload: background.js:1884-1908 JSON.parses and destructures { path }.
  assert.deepEqual(JSON.parse(serializeBrokerEvent('copy-image', { path: '/shots/x.png' })), {
    event: 'copy-image',
    path: '/shots/x.png',
  });
  // sanity-error payload: main.a563641a.js destructures { err }, and for
  // err === -4 reads { server } (defaulting to "Unknown" in the message text).
  assert.deepEqual(
    JSON.parse(serializeBrokerEvent('sanity-error', { err: -4, server: 'hypixel.net' })),
    { event: 'sanity-error', err: -4, server: 'hypixel.net' },
  );
  // launcher-error payload: main.a563641a.js destructures { err } (nonzero opens
  // the launch-error-modal).
  assert.deepEqual(JSON.parse(serializeBrokerEvent('launcher-error', { err: 1 })), {
    event: 'launcher-error',
    err: 1,
  });
  // open/close-microsoft-prompt: the main-process handlers consume no fields.
  assert.deepEqual(JSON.parse(serializeBrokerEvent('open-microsoft-prompt')), {
    event: 'open-microsoft-prompt',
  });
  assert.deepEqual(JSON.parse(serializeBrokerEvent('close-microsoft-prompt')), {
    event: 'close-microsoft-prompt',
  });
  // check-auth: the recovered handler ignores the payload entirely.
  assert.deepEqual(JSON.parse(serializeBrokerEvent('check-auth')), { event: 'check-auth' });
  // minecraft_start / minecraft_stop / restart_machine: the renderer handlers
  // are no-arg receive callbacks (main.a563641a.js), so no payload fields are
  // consumed on any of the three.
  assert.deepEqual(JSON.parse(serializeBrokerEvent('minecraft_start')), {
    event: 'minecraft_start',
  });
  assert.deepEqual(JSON.parse(serializeBrokerEvent('minecraft_stop')), {
    event: 'minecraft_stop',
  });
  assert.deepEqual(JSON.parse(serializeBrokerEvent('restart_machine')), {
    event: 'restart_machine',
  });
});

test('events emitted before registration are buffered and flushed in emission order', async () => {
  const broker = createBrokerEmitter();
  const received: Record<string, unknown>[] = [];
  // Buffering before registration is a labeled RECONSTRUCTION DECISION, not
  // recovered behavior (background.js registers the broker at startup and
  // only consumes afterwards); emitBrokerEvent reports false while buffered.
  assert.equal(broker.emitBrokerEvent('check-auth'), false);
  assert.equal(broker.emitBrokerEvent('launcher-error', { err: 1 }), false);
  assert.equal(broker.emitBrokerEvent('sanity-error', { err: -4, server: 'hypixel.net' }), false);
  assert.equal(broker.registered, false);

  const registration = broker.messageBroker(
    (data: string) => received.push(JSON.parse(data) as Record<string, unknown>),
    () => {},
  );  // The flush happens inside registration, before the resolved 0.
  assert.deepEqual(received, [
    { event: 'check-auth' },
    { event: 'launcher-error', err: 1 },
    { event: 'sanity-error', err: -4, server: 'hypixel.net' },
  ]);
  assert.equal(await registration, STREAMS_SUCCESS_CODE);
  assert.equal(broker.registered, true);
});

test('post-registration events deliver immediately and exactly once', async () => {
  const broker = createBrokerEmitter();
  const received: Record<string, unknown>[] = [];
  await broker.messageBroker(
    (data: string) => received.push(JSON.parse(data) as Record<string, unknown>),
    () => {},
  );
  assert.equal(broker.emitBrokerEvent('copy-image', { path: '/shots/x.png' }), true);
  // A second registration must not replay post-registration events.
  await broker.messageBroker(() => {}, () => {});
  assert.deepEqual(received, [{ event: 'copy-image', path: '/shots/x.png' }]);
});

test('the end callback is stored but never invoked (no recovered trigger semantics)', async () => {
  const broker = createBrokerEmitter();
  let endCalls = 0;
  const received: string[] = [];
  await broker.messageBroker((data: string) => received.push(data), () => {
    endCalls += 1;
  });
  broker.emitBrokerEvent('check-auth');
  broker.emitBrokerEvent('launcher-error', { err: 2 });
  assert.deepEqual(received.length, 2);
  assert.equal(endCalls, 0);
});

test('unknown event names are rejected, never fabricated', () => {
  const broker = createBrokerEmitter();
  assert.throws(
    () => broker.emitBrokerEvent('made-up-event' as BrokerEventName),
    /unknown broker event: made-up-event/,
  );
});

test('registry-level wire: messageBroker registration, flush ordering, and delivery', async () => {
  const broker = createBrokerEmitter();
  const client = new CapturingClient(createRegistry({ streams: { broker } }));
  // Buffer an event before the main process registers (its startup ordering).
  broker.emitBrokerEvent('open-microsoft-prompt');
  const delivered: Record<string, unknown>[] = [];
  const registration = client.call(
    'messageBroker',
    (data: string) => delivered.push(JSON.parse(data) as Record<string, unknown>),
    () => {},
  );
  // Callback shims fire before the registration result on the wire (the flush
  // happens synchronously inside messageBroker, before its promise resolves).
  assert.deepEqual(delivered, [{ event: 'open-microsoft-prompt' }]);
  assert.equal(await registration, STREAMS_SUCCESS_CODE);
  // Post-registration emission through the emitter reaches the wire callback.
  assert.equal(broker.emitBrokerEvent('close-microsoft-prompt'), true);
  assert.deepEqual(delivered, [
    { event: 'open-microsoft-prompt' },
    { event: 'close-microsoft-prompt' },
  ]);
});
