"use strict";
// Broker event surface tests.
//
// Fixtures are copied from bundle literals; provenance in the comments. No
// network and no native module: the emitter is driven directly and through
// the registry wire (CapturingClient).
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
const strict_1 = __importDefault(require("node:assert/strict"));
const node_test_1 = require("node:test");
const src_1 = require("../src");
const capturing_client_1 = require("./capturing-client");
(0, node_test_1.test)('the catalog contains exactly the nine recovered events, each with provenance', () => {
    strict_1.default.deepEqual(src_1.BROKER_EVENT_CATALOG.map((entry) => entry.event), [
        'copy-image',
        'open-microsoft-prompt',
        'close-microsoft-prompt',
        'check-auth',
        'sanity-error',
        'launcher-error',
        'minecraft_start',
        'minecraft_stop',
        'restart_machine',
    ]);
    for (const entry of src_1.BROKER_EVENT_CATALOG) {
        strict_1.default.match(entry.provenance, /background\.js|main\.a563641a\.js/);
        strict_1.default.match(entry.payload, /\S/);
        strict_1.default.match(entry.consumer, /\S/);
    }
});
(0, node_test_1.test)('serialization matches the recovered shape: event field + payload fields', () => {
    // copy-image payload: background.js:1884-1908 JSON.parses and destructures { path }.
    strict_1.default.deepEqual(JSON.parse((0, src_1.serializeBrokerEvent)('copy-image', { path: '/shots/x.png' })), {
        event: 'copy-image',
        path: '/shots/x.png',
    });
    // sanity-error payload: main.a563641a.js destructures { err }, and for
    // err === -4 reads { server } (defaulting to "Unknown" in the message text).
    strict_1.default.deepEqual(JSON.parse((0, src_1.serializeBrokerEvent)('sanity-error', { err: -4, server: 'hypixel.net' })), { event: 'sanity-error', err: -4, server: 'hypixel.net' });
    // launcher-error payload: main.a563641a.js destructures { err } (nonzero opens
    // the launch-error-modal).
    strict_1.default.deepEqual(JSON.parse((0, src_1.serializeBrokerEvent)('launcher-error', { err: 1 })), {
        event: 'launcher-error',
        err: 1,
    });
    // open/close-microsoft-prompt: the main-process handlers consume no fields.
    strict_1.default.deepEqual(JSON.parse((0, src_1.serializeBrokerEvent)('open-microsoft-prompt')), {
        event: 'open-microsoft-prompt',
    });
    strict_1.default.deepEqual(JSON.parse((0, src_1.serializeBrokerEvent)('close-microsoft-prompt')), {
        event: 'close-microsoft-prompt',
    });
    // check-auth: the recovered handler ignores the payload entirely.
    strict_1.default.deepEqual(JSON.parse((0, src_1.serializeBrokerEvent)('check-auth')), { event: 'check-auth' });
    // minecraft_start / minecraft_stop / restart_machine: the renderer handlers
    // are no-arg receive callbacks (main.a563641a.js), so no payload fields are
    // consumed on any of the three.
    strict_1.default.deepEqual(JSON.parse((0, src_1.serializeBrokerEvent)('minecraft_start')), {
        event: 'minecraft_start',
    });
    strict_1.default.deepEqual(JSON.parse((0, src_1.serializeBrokerEvent)('minecraft_stop')), {
        event: 'minecraft_stop',
    });
    strict_1.default.deepEqual(JSON.parse((0, src_1.serializeBrokerEvent)('restart_machine')), {
        event: 'restart_machine',
    });
});
(0, node_test_1.test)('events emitted before registration are buffered and flushed in emission order', async () => {
    const broker = (0, src_1.createBrokerEmitter)();
    const received = [];
    // Buffering before registration is a labeled RECONSTRUCTION DECISION, not
    // recovered behavior (background.js registers the broker at startup and
    // only consumes afterwards); emitBrokerEvent reports false while buffered.
    strict_1.default.equal(broker.emitBrokerEvent('check-auth'), false);
    strict_1.default.equal(broker.emitBrokerEvent('launcher-error', { err: 1 }), false);
    strict_1.default.equal(broker.emitBrokerEvent('sanity-error', { err: -4, server: 'hypixel.net' }), false);
    strict_1.default.equal(broker.registered, false);
    const registration = broker.messageBroker((data) => received.push(JSON.parse(data)), () => { }); // The flush happens inside registration, before the resolved 0.
    strict_1.default.deepEqual(received, [
        { event: 'check-auth' },
        { event: 'launcher-error', err: 1 },
        { event: 'sanity-error', err: -4, server: 'hypixel.net' },
    ]);
    strict_1.default.equal(await registration, src_1.STREAMS_SUCCESS_CODE);
    strict_1.default.equal(broker.registered, true);
});
(0, node_test_1.test)('post-registration events deliver immediately and exactly once', async () => {
    const broker = (0, src_1.createBrokerEmitter)();
    const received = [];
    await broker.messageBroker((data) => received.push(JSON.parse(data)), () => { });
    strict_1.default.equal(broker.emitBrokerEvent('copy-image', { path: '/shots/x.png' }), true);
    // A second registration must not replay post-registration events.
    await broker.messageBroker(() => { }, () => { });
    strict_1.default.deepEqual(received, [{ event: 'copy-image', path: '/shots/x.png' }]);
});
(0, node_test_1.test)('the end callback is stored but never invoked (no recovered trigger semantics)', async () => {
    const broker = (0, src_1.createBrokerEmitter)();
    let endCalls = 0;
    const received = [];
    await broker.messageBroker((data) => received.push(data), () => {
        endCalls += 1;
    });
    broker.emitBrokerEvent('check-auth');
    broker.emitBrokerEvent('launcher-error', { err: 2 });
    strict_1.default.deepEqual(received.length, 2);
    strict_1.default.equal(endCalls, 0);
});
(0, node_test_1.test)('unknown event names are rejected, never fabricated', () => {
    const broker = (0, src_1.createBrokerEmitter)();
    strict_1.default.throws(() => broker.emitBrokerEvent('made-up-event'), /unknown broker event: made-up-event/);
});
(0, node_test_1.test)('registry-level wire: messageBroker registration, flush ordering, and delivery', async () => {
    const broker = (0, src_1.createBrokerEmitter)();
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)({ streams: { broker } }));
    // Buffer an event before the main process registers (its startup ordering).
    broker.emitBrokerEvent('open-microsoft-prompt');
    const delivered = [];
    const registration = client.call('messageBroker', (data) => delivered.push(JSON.parse(data)), () => { });
    // Callback shims fire before the registration result on the wire (the flush
    // happens synchronously inside messageBroker, before its promise resolves).
    strict_1.default.deepEqual(delivered, [{ event: 'open-microsoft-prompt' }]);
    strict_1.default.equal(await registration, src_1.STREAMS_SUCCESS_CODE);
    // Post-registration emission through the emitter reaches the wire callback.
    strict_1.default.equal(broker.emitBrokerEvent('close-microsoft-prompt'), true);
    strict_1.default.deepEqual(delivered, [
        { event: 'open-microsoft-prompt' },
        { event: 'close-microsoft-prompt' },
    ]);
});
//# sourceMappingURL=broker.test.js.map