"use strict";
// Pinning tests for the recovered callback payload schemas
// (src/protocol.ts CALLBACK_PAYLOAD_SCHEMAS + REJECTED_CALLBACK_PAYLOADS).
//
// Each schema is pinned two ways:
// 1. A decoded example: the JSON round trip must yield EXACTLY the declared
//    field names (nested containers included) - no invented fields.
// 2. Evidence offsets: every entry carries bundle evidence (file + byte
//    offset / line range); assertion messages quote it so a failure names the
//    source location.
//
// The catalog documents consumers only; the wire messages are unchanged
// (launcher skeleton + e2e suite pin them), asserted by the round-trip test.
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
const strict_1 = __importDefault(require("node:assert/strict"));
const node_test_1 = require("node:test");
const src_1 = require("../src");
const capturing_client_1 = require("./capturing-client");
const EVIDENCE_PATTERN = /(background\.js|child-process\.js|preload\.js|main\.a563641a\.js|main\.ce9e20dd\.js):\d/;
// Decoded examples carrying exactly the declared fields (placeholder values
// from the recovered payloads).
const DECODED_EXAMPLES = {
    MessageBrokerEventData: { event: 'copy-image' },
    StreamsCallbackPayload: { streamsMessageId: '0b8d0e8e-1c64-4b52-9d73-2d9d1c9a4b7f' },
    JarUpdateProgressPayload: {
        type: 'patchDataProgress',
        extra_data: { fileName: 'BLClient.jar' },
        percent: 41,
        bytesPerSec: 1024,
        name: 'n/a',
    },
    BackgroundJarUpdateProgressPayload: {
        type: 'patchDataProgress',
        mcVersion: '1.12.2',
        extra_data: { fileName: 'BLClient.jar' },
        percent: 41,
        bytesPerSec: 1024,
        name: 'n/a',
    },
    LaunchClientProgressPayload: {
        type: 'downloadBadlionAssets',
        percent: 10,
        name: 'assets',
        bytesPerSec: 2048,
    },
    OptifineProgressPayload: { type: 'optifineDownloadPercentComplete', percent: 55, bytesPerSec: 512 },
    JavaVersionProgressPayload: { type: 'creatingPath', percent: 100, extra_data: { java: 'alpha' } },
    CustomJarVersionResultPayload: { err: 0 },
    AvailableVersionsPayload: {
        versions: [{ version: '1.12.2', buildType: 'PRODUCTION', latest: true, displayName: '1.12.2' }],
    },
    // Round 4: success-shape example for getAlts (the -3 failure variant
    // carries only {error} - see the schema evidence). The profile field set is
    // the one the saveActiveAlt consumer rebuilds (main.a563641a.js:1757039).
    GetAltsPayload: {
        profiles: [
            {
                uuid: 'eef55197-0000-0000-0000-000000000000',
                userID: '1',
                displayName: 'Badlion',
                email: 'player@example.com',
                accessToken: 'ExampleToken',
            },
        ],
        activeProfile: {
            uuid: 'eef55197-0000-0000-0000-000000000000',
            userID: '1',
            displayName: 'Badlion',
        },
    },
    AltResultPayload: { success: false, error: 'not-found' },
};
// Recovered call shapes: total argument count + callback positions, with the
// evidence for each. Covers every catalog method and every rejected method.
const CALL_SHAPES = [
    { method: 'launchClient', args: 8, callbackIndexes: [5, 6], evidence: 'main.a563641a.js:1644672 (module 73952)' },
    { method: 'checkForJarUpdates', args: 8, callbackIndexes: [6, 7], evidence: 'main.a563641a.js:21061 (module 65094 P invoke)' },
    { method: 'checkForBackgroundJarUpdates', args: 5, callbackIndexes: [3, 4], evidence: 'main.a563641a.js:14059 (module 65094 S invoke)' },
    { method: 'installOptifine', args: 6, callbackIndexes: [4, 5], evidence: 'main.a563641a.js:1652732 (module 63016)' },
    { method: 'hasOptifineInstalled', args: 5, callbackIndexes: [4], evidence: 'main.a563641a.js:1652230' },
    { method: 'checkForJavaVersion', args: 2, callbackIndexes: [0, 1], evidence: 'main.ce9e20dd.js:1947359' },
    { method: 'closeClient', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:11215 (module 7643)' },
    { method: 'customJarVersion', args: 2, callbackIndexes: [1], evidence: 'main.a563641a.js:1824492 (module 7968)' },
    { method: 'getAvailableVersions', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1994595 (module 34380)' },
    { method: 'getAuthStatus', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1945607 (module 13716)' },
    { method: 'validateSession', args: 2, callbackIndexes: [1], evidence: 'main.a563641a.js:2095062 (module 63293)' },
    { method: 'registerAccount', args: 3, callbackIndexes: [2], evidence: 'main.a563641a.js:2095187' },
    { method: 'submitLogs', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1655683' },
    { method: 'setJavaDir', args: 2, callbackIndexes: [1], evidence: 'main.a563641a.js:7060 (module 80434)' },
    // Round 4 additions.
    { method: 'getAlts', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1812919 (module 69672)' },
    { method: 'saveActiveAlt', args: 3, callbackIndexes: [2], evidence: 'main.a563641a.js:1757039 (module 41612: uuid, userID, callback)' },
    { method: 'removeAlt', args: 2, callbackIndexes: [1], evidence: 'main.a563641a.js:1759577 (module 41612: uuid, callback)' },
    { method: 'isAnticheatInstalled', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1732837 (module 7742)' },
    { method: 'uninstallAnticheat', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1734107 (module 7742)' },
    { method: 'restartMachine', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1999098 (module 98285)' },
    { method: 'setJWT', args: 2, callbackIndexes: [1], evidence: 'preload.js:317' },
    { method: 'messageBroker', args: 2, callbackIndexes: [0, 1], evidence: 'background.js:148-167' },
    { method: 'setStreamsCallback', args: 1, callbackIndexes: [0], evidence: 'background.js:198-199' },
    { method: 'sendScreenshot', args: 2, callbackIndexes: [1], evidence: 'background.js:1896-1898/1904-1906' },
    { method: 'suicide', args: 1, callbackIndexes: [0], evidence: 'background.js:1199-1204/1803-1807' },
    { method: 'cancelMicrosoftOAuth', args: 1, callbackIndexes: [0], evidence: 'background.js:2105-2107/2214-2216' },
    { method: 'launchBLCOnBoot', args: 2, callbackIndexes: [1], evidence: 'background.js:1372-1374/1700-1703' },
    { method: 'sendAnalyticStats', args: 2, callbackIndexes: [1], evidence: 'background.js:1070-1072' },
    { method: 'microsoftOAuth', args: 2, callbackIndexes: [1], evidence: 'background.js:1966-1971' },
    { method: 'newMicrosoftOAuth', args: 2, callbackIndexes: [1], evidence: 'background.js:1994-2000' },
    { method: 'sendStreamsMessage', args: 1, callbackIndexes: [], evidence: 'background.js:264 (promise resolution, no callback arguments)' },
];
const ARG_SKETCH = /^(json:[A-Za-z]+|integer|string\?|string|object:Record<string,number>)$/;
(0, node_test_1.test)('every callback schema entry carries bundle evidence with file + offset', () => {
    for (const entry of src_1.CALLBACK_PAYLOAD_SCHEMAS) {
        strict_1.default.ok(entry.evidence.length >= 1, `${entry.method}[${entry.callbackIndex}] missing evidence`);
        for (const line of entry.evidence) {
            strict_1.default.match(line, EVIDENCE_PATTERN, `${entry.method}[${entry.callbackIndex}] evidence without file+offset`);
        }
    }
});
(0, node_test_1.test)('callback arg sketches use the recovered vocabulary', () => {
    for (const entry of src_1.CALLBACK_PAYLOAD_SCHEMAS) {
        strict_1.default.ok(entry.args.length >= 1, `${entry.method}[${entry.callbackIndex}] missing arg sketch`);
        for (const arg of entry.args) {
            strict_1.default.match(arg, ARG_SKETCH, `${entry.method}[${entry.callbackIndex}] unknown arg sketch "${arg}"`);
        }
    }
});
(0, node_test_1.test)('each recovered JSON payload schema decodes to exactly its declared field names', () => {
    for (const entry of src_1.CALLBACK_PAYLOAD_SCHEMAS) {
        const sketch = entry.args[0] ?? '';
        if (!sketch.startsWith('json:'))
            continue;
        const name = sketch.slice('json:'.length);
        const example = DECODED_EXAMPLES[name];
        strict_1.default.ok(example, `no decoded example prepared for ${name}`);
        const round = JSON.parse(JSON.stringify(example));
        strict_1.default.deepEqual(Object.keys(round).sort(), [...(entry.fields ?? [])].sort(), `${entry.method}[${entry.callbackIndex}] decoded field names (evidence: ${entry.evidence.join('; ')})`);
        for (const [container, nested] of Object.entries(entry.nestedFields ?? {})) {
            if (container.endsWith('[]')) {
                const list = round[container.slice(0, -2)];
                strict_1.default.ok(Array.isArray(list) && list.length >= 1, `${name}: ${container} must decode to a non-empty array`);
                strict_1.default.deepEqual(Object.keys(list[0]).sort(), [...nested].sort(), `${entry.method}[${entry.callbackIndex}] ${container} entry fields (evidence: ${entry.evidence.join('; ')})`);
            }
            else {
                const inner = round[container];
                strict_1.default.ok(inner && typeof inner === 'object', `${name}: container ${container} missing from the decoded example`);
                strict_1.default.deepEqual(Object.keys(inner).sort(), [...nested].sort(), `${entry.method}[${entry.callbackIndex}] ${container} fields (evidence: ${entry.evidence.join('; ')})`);
            }
        }
    }
});
(0, node_test_1.test)('recovered call shapes: argument counts and callback indexes', () => {
    for (const shape of CALL_SHAPES) {
        const schemas = src_1.CALLBACK_PAYLOAD_SCHEMAS.filter((entry) => entry.method === shape.method);
        const rejected = src_1.REJECTED_CALLBACK_PAYLOADS
            .filter((entry) => entry.method === shape.method)
            .map((entry) => entry.callbackIndex);
        for (const entry of schemas) {
            strict_1.default.ok(entry.callbackIndex < shape.args, `${shape.method}[${entry.callbackIndex}] outside recovered arity ${shape.args} (${shape.evidence})`);
            strict_1.default.ok(shape.callbackIndexes.includes(entry.callbackIndex), `${shape.method}[${entry.callbackIndex}] is not a recovered callback position (${shape.evidence})`);
        }
        for (const index of shape.callbackIndexes) {
            strict_1.default.ok(schemas.some((entry) => entry.callbackIndex === index) || rejected.includes(index), `${shape.method}[${index}] has neither a recovered schema nor a recorded rejection (${shape.evidence})`);
        }
    }
});
(0, node_test_1.test)('the jar-update walk emits payloads inside the recovered checkForJarUpdates schema', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    const payloads = [];
    await new Promise((resolve, reject) => {
        client
            .call('checkForJarUpdates', 'uuid', 1, 2, 3, 4, 5, (payload) => payloads.push(payload), () => resolve())
            .catch(reject);
    });
    const schema = src_1.CALLBACK_PAYLOAD_SCHEMAS.find((entry) => entry.method === 'checkForJarUpdates' && entry.callbackIndex === 6);
    strict_1.default.ok(schema, 'checkForJarUpdates progress schema missing from the catalog');
    const union = new Set(schema.fields ?? []);
    const emittedTypes = new Set();
    for (const raw of payloads) {
        const decoded = JSON.parse(raw);
        emittedTypes.add(String(decoded.type));
        for (const key of Object.keys(decoded)) {
            strict_1.default.ok(union.has(key), `event ${decoded.type} carries field "${key}" outside the recovered schema (${schema.evidence.join('; ')})`);
        }
    }
    strict_1.default.equal(emittedTypes.size, src_1.JAR_UPDATE_STATES.length + 1, 'updateFound + the 54 machine states must all be emitted');
    // Per-state: emitted keys match the machine's payload shapes exactly.
    for (const raw of payloads) {
        const decoded = JSON.parse(raw);
        const shape = src_1.STATE_PAYLOAD_SHAPES[String(decoded.type)] ?? {};
        const expected = new Set(['type']);
        if (shape.percent)
            expected.add('percent');
        if (shape.bytesPerSec)
            expected.add('bytesPerSec');
        if (shape.name)
            expected.add('name');
        if (shape.fileName)
            expected.add('extra_data');
        strict_1.default.deepEqual(Object.keys(decoded).sort(), [...expected].sort(), `state ${decoded.type} emitted ${JSON.stringify(Object.keys(decoded).sort())}, machine shape says ${JSON.stringify([...expected].sort())}`);
    }
});
(0, node_test_1.test)('the background jar-update walk carries top-level mcVersion inside the recovered schema', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    const payloads = [];
    await new Promise((resolve, reject) => {
        client
            .call('checkForBackgroundJarUpdates', 'uuid', [{ mcVersion: '1.12.2', insiderBuild: false, testBuild: false, optifine: false }], 4, (payload) => payloads.push(payload), () => resolve())
            .catch(reject);
    });
    const schema = src_1.CALLBACK_PAYLOAD_SCHEMAS.find((entry) => entry.method === 'checkForBackgroundJarUpdates' && entry.callbackIndex === 3);
    strict_1.default.ok(schema, 'checkForBackgroundJarUpdates progress schema missing from the catalog');
    const union = new Set(schema.fields ?? []);
    strict_1.default.ok(payloads.length >= src_1.JAR_UPDATE_STATES.length + 1, 'the walk must emit updateFound + the machine states');
    for (const raw of payloads) {
        const decoded = JSON.parse(raw);
        strict_1.default.equal(decoded.mcVersion, '1.12.2', 'every background event carries top-level mcVersion (evidence: main.a563641a.js:14151)');
        for (const key of Object.keys(decoded)) {
            strict_1.default.ok(union.has(key), `background event ${decoded.type} carries field "${key}" outside the recovered schema (${schema.evidence.join('; ')})`);
        }
    }
});
(0, node_test_1.test)('opaque callback payloads are recorded with explicit rejection reasons', () => {
    const expected = [
        'sendAnalyticStats',
        'suicide',
        'sendScreenshot',
        'cancelMicrosoftOAuth',
        'launchBLCOnBoot',
        'microsoftOAuth',
        'newMicrosoftOAuth',
        'messageBroker',
        'setMinecraftDir',
        'restartMachine',
        'setJWT',
    ].sort();
    strict_1.default.deepEqual(src_1.REJECTED_CALLBACK_PAYLOADS.map((entry) => entry.method).sort(), expected, 'the rejection list must record exactly the opaque callback surfaces');
    for (const entry of src_1.REJECTED_CALLBACK_PAYLOADS) {
        strict_1.default.ok(['no-consumption', 'forwarded-verbatim', 'logging-only', 'no-recovered-call-site'].includes(entry.reason), `${entry.method} rejection reason "${entry.reason}" is outside the recovered vocabulary`);
        for (const line of entry.evidence) {
            strict_1.default.match(line, EVIDENCE_PATTERN, `${entry.method} rejection evidence without file+offset`);
        }
    }
});
(0, node_test_1.test)('schemas are additive: the native_callback wire message is unchanged', async () => {
    const registry = (0, src_1.createRegistry)();
    const payload = JSON.stringify({ type: 'patchDataProgress', percent: 1 });
    registry.set('test.schema', (...args) => {
        args[0](payload);
        return 'ok';
    });
    const client = new capturing_client_1.CapturingClient(registry);
    await client.call('test.schema', () => { });
    strict_1.default.deepEqual(client.messages[0], {
        type: 'native_callback',
        callbackId: 1,
        index: 0,
        args: [payload],
    });
});
//# sourceMappingURL=callback-schemas.test.js.map