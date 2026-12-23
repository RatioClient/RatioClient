"use strict";
// Integration tests: drive the native-core host against the recovered
// Electron<->native message protocol.
//
// Two layers:
// - In-process message pairs: a minimal replica of the skeleton client
//   (reconstructed/launcher/src/native-client.ts) sends requests in the exact
//   wire shape and routes replies exactly as NativeClient.onMessage does.
// - Forked entry: the real dist/src/child.js is forked with an IPC channel to
//   verify the load report and a round trip over actual Node IPC.
var __createBinding = (this && this.__createBinding) || (Object.create ? (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    var desc = Object.getOwnPropertyDescriptor(m, k);
    if (!desc || ("get" in desc ? !m.__esModule : desc.writable || desc.configurable)) {
      desc = { enumerable: true, get: function() { return m[k]; } };
    }
    Object.defineProperty(o, k2, desc);
}) : (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    o[k2] = m[k];
}));
var __setModuleDefault = (this && this.__setModuleDefault) || (Object.create ? (function(o, v) {
    Object.defineProperty(o, "default", { enumerable: true, value: v });
}) : function(o, v) {
    o["default"] = v;
});
var __importStar = (this && this.__importStar) || function (mod) {
    if (mod && mod.__esModule) return mod;
    var result = {};
    if (mod != null) for (var k in mod) if (k !== "default" && Object.prototype.hasOwnProperty.call(mod, k)) __createBinding(result, mod, k);
    __setModuleDefault(result, mod);
    return result;
};
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
const strict_1 = __importDefault(require("node:assert/strict"));
const node_child_process_1 = require("node:child_process");
const node_events_1 = require("node:events");
const path = __importStar(require("node:path"));
const node_test_1 = require("node:test");
const src_1 = require("../src");
const capturing_client_1 = require("./capturing-client");
// Round 4 helpers: every stub call in the walks carries the recovered wire
// shape, because the registry guards now validate it before rejecting.
const SHAPE_BY_NAME = new Map(src_1.LAUNCHAPP_CALL_SHAPES.map((shape) => [shape.name, shape]));
// Synthesizes one correct-shaped argument list from a recovered call shape:
// callbacks at the recovered indexes, sample values elsewhere.
function recoveredCallArgs(shape) {
    const args = new Array(shape.arity).fill(null);
    for (const [indexText, kind] of Object.entries(shape.valueArgs)) {
        const index = Number(indexText);
        switch (kind) {
            case 'string':
                args[index] = 'sample-string';
                break;
            case 'json-string':
                args[index] = JSON.stringify({ isVisible: true });
                break;
            case 'boolean':
                args[index] = true;
                break;
            case 'number':
                args[index] = 4; // BLC4 from the recovered BLC enum, main.a563641a.js:1827392
                break;
        }
    }
    for (const index of shape.callbackIndexes) {
        args[index] = () => { };
    }
    return args;
}
function isStubbedRendererName(name) {
    return (!src_1.RECONSTRUCTED_RENDERER_FUNCTION_NAMES.includes(name) &&
        !src_1.RECONSTRUCTED_SURFACE_FUNCTION_NAMES.includes(name));
}
(0, node_test_1.test)('every unreconstructed background.js launchApp method rejects honestly', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    let expectedCallbackId = 0;
    const stubbedNames = src_1.BACKGROUND_FUNCTION_NAMES.filter((name) => !src_1.RECONSTRUCTED_BACKGROUND_FUNCTION_NAMES.includes(name));
    for (const name of stubbedNames) {
        expectedCallbackId += 1;
        // Round 4: the call carries the recovered wire shape (the guards validate
        // it before rejecting); e.g. suicide(callback), sendScreenshot(true, cb).
        await strict_1.default.rejects(client.call(name, ...recoveredCallArgs(SHAPE_BY_NAME.get(name))), {
            message: `not reconstructed: ${name}`,
        });
        strict_1.default.deepEqual(client.messages[client.messages.length - 1], {
            type: 'native_error',
            callbackId: expectedCallbackId,
            error: `not reconstructed: ${name}`,
        });
    }
    // The reconstructed background names (streams bridge + OAuth driver) are
    // covered by streams-auth.test.ts.
    strict_1.default.equal(client.messages.length, stubbedNames.length);
});
(0, node_test_1.test)('the full recovered surface (background + renderer + preload + jar update) is registered without gaps or duplicates', () => {
    const registry = (0, src_1.createRegistry)();
    strict_1.default.equal(new Set(src_1.ALL_FUNCTION_NAMES).size, src_1.ALL_FUNCTION_NAMES.length);
    strict_1.default.equal(registry.size, src_1.ALL_FUNCTION_NAMES.length);
    // 10 background.js direct calls + 34 renderer invokeLaunchAppMethod names
    // + the preload-only setJWT (round 4, preload.js:316-321) + the
    // reconstructed checkForJarUpdates.
    strict_1.default.equal(src_1.ALL_FUNCTION_NAMES.length, 46);
    strict_1.default.equal(src_1.PRELOAD_FUNCTION_NAMES.length, 1);
    for (const name of src_1.ALL_FUNCTION_NAMES) {
        strict_1.default.equal(typeof registry.get(name), 'function', `missing registry entry: ${name}`);
    }
});
(0, node_test_1.test)('every guarded renderer invokeLaunchAppMethod name validates the recovered shape, then rejects honestly', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    let expectedCallbackId = 0;
    for (const name of src_1.RENDERER_FUNCTION_NAMES) {
        if (!isStubbedRendererName(name)) {
            continue; // reconstructed variants and round-4 commands are covered by their own tests
        }
        expectedCallbackId += 1;
        const shape = SHAPE_BY_NAME.get(name);
        strict_1.default.ok(shape, `no recovered call shape registered for ${name}`);
        await strict_1.default.rejects(client.call(name, ...recoveredCallArgs(shape)), {
            message: `not reconstructed: ${name}`,
        });
        strict_1.default.deepEqual(client.messages[client.messages.length - 1], {
            type: 'native_error',
            callbackId: expectedCallbackId,
            error: `not reconstructed: ${name}`,
        });
    }
    const stubbedNames = src_1.RENDERER_FUNCTION_NAMES.filter(isStubbedRendererName);
    strict_1.default.equal(client.messages.length, stubbedNames.length);
});
(0, node_test_1.test)('unknown functions take the skeleton not-available path', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    await strict_1.default.rejects(client.call('definitelyNotARecoveredFunction'), {
        message: 'native function not available: definitelyNotARecoveredFunction',
    });
    strict_1.default.deepEqual(client.messages[0], {
        type: 'native_error',
        callbackId: 1,
        error: 'native function not available: definitelyNotARecoveredFunction',
    });
});
(0, node_test_1.test)('value arguments round trip untouched', async () => {
    const registry = (0, src_1.createRegistry)();
    registry.set('test.echo', (...args) => args);
    const client = new capturing_client_1.CapturingClient(registry);
    const result = await client.call('test.echo', 'uuid', 3, null, true);
    strict_1.default.deepEqual(result, ['uuid', 3, null, true]);
    strict_1.default.deepEqual(client.messages[0], {
        type: 'native_result',
        callbackId: 1,
        result: ['uuid', 3, null, true],
    });
});
(0, node_test_1.test)('function-arg callback round trip: callback message precedes the result', async () => {
    const registry = (0, src_1.createRegistry)();
    registry.set('test.emit', (...args) => {
        args[0]('hello', 42);
        return 'done';
    });
    const client = new capturing_client_1.CapturingClient(registry);
    const received = [];
    const result = await client.call('test.emit', (...args) => {
        received.push(args);
    });
    strict_1.default.equal(result, 'done');
    strict_1.default.deepEqual(received, [['hello', 42]]);
    strict_1.default.deepEqual(client.messages, [
        { type: 'native_callback', callbackId: 1, index: 0, args: ['hello', 42] },
        { type: 'native_result', callbackId: 1, result: 'done' },
    ]);
});
(0, node_test_1.test)('thrown errors become native_error replies', async () => {
    const registry = (0, src_1.createRegistry)();
    registry.set('test.boom', () => {
        throw new Error('boom');
    });
    const client = new capturing_client_1.CapturingClient(registry);
    await strict_1.default.rejects(client.call('test.boom'), { message: 'boom' });
    strict_1.default.deepEqual(client.messages[0], { type: 'native_error', callbackId: 1, error: 'boom' });
});
(0, node_test_1.test)('checkForJarUpdates walks updateFound + the 54 recovered states and completes with code 0', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    const payloads = [];
    const doneCode = new Promise((resolve, reject) => {
        client
            .call('checkForJarUpdates', 'account-uuid', 3, 'value', null, true, { nested: 'value' }, (payload) => {
            payloads.push(payload);
        }, (code) => resolve(code))
            .catch(reject);
    });
    const code = await doneCode;
    strict_1.default.equal(code, 0);
    const events = payloads.map((payload) => JSON.parse(payload));
    const walkedTypes = events.slice(1).map((event) => event.type);
    strict_1.default.deepEqual(walkedTypes, src_1.JAR_UPDATE_STATES.map((state) => state.name));
    strict_1.default.equal(events.length, src_1.JAR_UPDATE_STATES.length + 1);
    strict_1.default.equal(walkedTypes[walkedTypes.length - 1], 'updateDone');
    // Field placement follows the renderer switch evidence: progress fields are
    // TOP-LEVEL on the event; extra_data carries only fileName.
    strict_1.default.deepEqual(events[0], { type: 'updateFound', extra_data: { fileName: 'BLClient.jar' } });
    strict_1.default.deepEqual(events.find((event) => event.type === 'verifyJar'), {
        type: 'verifyJar',
        extra_data: { fileName: 'BLClient.jar' },
    });
    const patchData = events.find((event) => event.type === 'patchDataProgress');
    strict_1.default.ok(patchData);
    strict_1.default.ok(typeof patchData.percent === 'number');
    strict_1.default.deepEqual(patchData.extra_data, { fileName: 'BLClient.jar' });
    const dependency = events.find((event) => event.type === 'dependencyDownloadReceiveRate');
    strict_1.default.ok(dependency);
    strict_1.default.ok('name' in dependency && 'percent' in dependency && 'bytesPerSec' in dependency);
    strict_1.default.equal(dependency.extra_data, undefined);
    const downloadJson = events.find((event) => event.type === 'downloadBadlionAssetsJsonDownloadPercentComplete');
    strict_1.default.ok(downloadJson);
    strict_1.default.ok('percent' in downloadJson && 'bytesPerSec' in downloadJson && !('name' in downloadJson));
    const patchFile = events.find((event) => event.type === 'patchBadlionAssetFile');
    strict_1.default.ok(patchFile && typeof patchFile.name === 'string' && !('percent' in patchFile));
    strict_1.default.deepEqual(events.find((event) => event.type === 'baseCheck'), { type: 'baseCheck' });
    // Placeholder percent values progress monotonically across the run.
    let lastPercent = 0;
    for (const event of events) {
        const percent = event.percent;
        if (typeof percent === 'number') {
            strict_1.default.ok(percent >= lastPercent, `percent regressed at ${event.type}`);
            lastPercent = percent;
        }
    }
    // Wire shape: updateFound is delivered synchronously during the native call
    // (before native_result), the state walk and completion follow on the event
    // loop, done (index 7) with code 0 is the last message.
    const updateFoundPayload = JSON.stringify({ type: 'updateFound', extra_data: { fileName: 'BLClient.jar' } });
    strict_1.default.deepEqual(client.messages[0], {
        type: 'native_callback',
        callbackId: 1,
        index: src_1.CHECK_FOR_JAR_UPDATES_DATA_CALLBACK_INDEX,
        args: [updateFoundPayload],
    });
    strict_1.default.equal(client.messages[1].type, 'native_result');
    strict_1.default.equal(client.messages[1].result, undefined);
    strict_1.default.equal(client.messages.length, 1 + 1 + src_1.JAR_UPDATE_STATES.length + 1);
    strict_1.default.deepEqual(client.messages[client.messages.length - 1], {
        type: 'native_callback',
        callbackId: 1,
        index: src_1.CHECK_FOR_JAR_UPDATES_DONE_CALLBACK_INDEX,
        args: [0],
    });
});
(0, node_test_1.test)('checkForJarUpdates validates its six value arguments defensively', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    const onData = () => { };
    await strict_1.default.rejects(client.call('checkForJarUpdates', 'uuid', 2, 3, 4, 5, 6, onData), { message: 'checkForJarUpdates: expected 8 arguments (6 value arguments + data callback + done callback), received 7' });
    await strict_1.default.rejects(client.call('checkForJarUpdates', 42, 2, 3, 4, 5, 6, onData, () => { }), { message: 'checkForJarUpdates: argument 0 (uuid) must be a string' });
    await strict_1.default.rejects(client.call('checkForJarUpdates', 'uuid', 2, undefined, 4, 5, 6, onData, () => { }), { message: 'checkForJarUpdates: argument 2 must be a value argument (semantics not reconstructed; shape validated only)' });
    await strict_1.default.rejects(client.call('checkForJarUpdates', 'uuid', 2, 3, 4, 5, 6, 'not-a-function', () => { }), { message: 'checkForJarUpdates: argument 6 must be the progress data callback' });
    await strict_1.default.rejects(client.call('checkForJarUpdates', 'uuid', 2, 3, 4, 5, 6, onData, null), { message: 'checkForJarUpdates: argument 7 must be the completion code callback' });
    // Failed validation must not start a state walk: only native_error replies
    // exist for these callback ids.
    strict_1.default.equal(client.messages.filter((message) => message.type === 'native_error').length, 5);
    strict_1.default.equal(client.messages.filter((message) => message.type === 'native_callback').length, 0);
});
(0, node_test_1.test)('checkForBackgroundJarUpdates walks every requested version and reports the recovered per-version codes object', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    const payloads = [];
    const doneCodes = new Promise((resolve, reject) => {
        client
            .call('checkForBackgroundJarUpdates', 'account-uuid', [
            { mcVersion: '1.8.9', insiderBuild: false, testBuild: false, optifine: true },
            { mcVersion: '1.21.4', insiderBuild: true },
        ], 4, (payload) => payloads.push(payload), (codes) => resolve(codes))
            .catch(reject);
    });
    const codes = await doneCodes;
    strict_1.default.deepEqual(codes, { '1.8.9': 0, '1.21.4': 0 });
    const events = payloads.map((payload) => JSON.parse(payload));
    // updateFound + the 54 recovered states, per version, sequentially.
    strict_1.default.equal(events.length, 2 * (src_1.JAR_UPDATE_STATES.length + 1));
    strict_1.default.equal(events[0].type, 'updateFound');
    strict_1.default.equal(events[0].mcVersion, '1.8.9');
    const perVersionTypes = new Map();
    for (const event of events) {
        strict_1.default.equal(typeof event.mcVersion, 'string', `event ${event.type} lacks mcVersion`);
        const list = perVersionTypes.get(event.mcVersion) ?? [];
        list.push(event.type);
        perVersionTypes.set(event.mcVersion, list);
    }
    const expectedWalk = ['updateFound', ...src_1.JAR_UPDATE_STATES.map((state) => state.name)];
    strict_1.default.deepEqual(perVersionTypes.get('1.8.9'), expectedWalk);
    strict_1.default.deepEqual(perVersionTypes.get('1.21.4'), expectedWalk);
    // Wire shape: data callbacks for both versions, one native_result, then the
    // done callback (index 4) carrying the recovered codes object last.
    strict_1.default.equal(client.messages[0].type, 'native_callback');
    strict_1.default.equal(client.messages[1].type, 'native_result');
    strict_1.default.deepEqual(client.messages[client.messages.length - 1], {
        type: 'native_callback',
        callbackId: 1,
        index: src_1.CHECK_FOR_BACKGROUND_JAR_UPDATES_DONE_CALLBACK_INDEX,
        args: [{ '1.8.9': 0, '1.21.4': 0 }],
    });
    strict_1.default.equal(client.messages.filter((message) => message.type === 'native_callback').length, 2 * (src_1.JAR_UPDATE_STATES.length + 1) + 1);
});
(0, node_test_1.test)('checkForBackgroundJarUpdates validates uuid, versions, sentinel, and callbacks defensively', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    const onData = () => { };
    const versions = [{ mcVersion: '1.8.9' }];
    await strict_1.default.rejects(client.call('checkForBackgroundJarUpdates', 'uuid', versions, 4, onData), { message: 'checkForBackgroundJarUpdates: expected 5 arguments (uuid + versions + sentinel + data callback + done callback), received 4' });
    await strict_1.default.rejects(client.call('checkForBackgroundJarUpdates', 42, versions, 4, onData, () => { }), { message: 'checkForBackgroundJarUpdates: argument 0 (uuid) must be a string' });
    await strict_1.default.rejects(client.call('checkForBackgroundJarUpdates', 'uuid', 'nope', 4, onData, () => { }), { message: 'checkForBackgroundJarUpdates: argument 1 (versions) must be a non-empty array of version requests' });
    await strict_1.default.rejects(client.call('checkForBackgroundJarUpdates', 'uuid', [], 4, onData, () => { }), { message: 'checkForBackgroundJarUpdates: argument 1 (versions) must be a non-empty array of version requests' });
    await strict_1.default.rejects(client.call('checkForBackgroundJarUpdates', 'uuid', ['1.8.9'], 4, onData, () => { }), { message: 'checkForBackgroundJarUpdates: versions[0] must be a {mcVersion, insiderBuild, testBuild, optifine} request object' });
    await strict_1.default.rejects(client.call('checkForBackgroundJarUpdates', 'uuid', [{ insiderBuild: false }], 4, onData, () => { }), { message: 'checkForBackgroundJarUpdates: versions[0].mcVersion must be a string' });
    await strict_1.default.rejects(client.call('checkForBackgroundJarUpdates', 'uuid', versions, undefined, onData, () => { }), { message: 'checkForBackgroundJarUpdates: argument 2 (sentinel, literal 4 at the recovered call site) must be a value argument' });
    await strict_1.default.rejects(client.call('checkForBackgroundJarUpdates', 'uuid', versions, 4, 'not-a-function', () => { }), { message: 'checkForBackgroundJarUpdates: argument 3 must be the progress data callback' });
    await strict_1.default.rejects(client.call('checkForBackgroundJarUpdates', 'uuid', versions, 4, onData, null), { message: 'checkForBackgroundJarUpdates: argument 4 must be the per-version completion codes callback' });
    // Failed validation must not start any state walk.
    strict_1.default.equal(client.messages.filter((message) => message.type === 'native_error').length, 9);
    strict_1.default.equal(client.messages.filter((message) => message.type === 'native_callback').length, 0);
});
(0, node_test_1.test)('loadNativeModule honors WING_NATIVE_MODULE_PATH and native functions override JS stubs', async () => {
    strict_1.default.deepEqual((0, src_1.loadNativeModule)(undefined), {});
    const missing = (0, src_1.loadNativeModule)('/nonexistent/launcher.node');
    strict_1.default.ok(missing.error instanceof Error);
    const fixturePath = path.join(__dirname, 'fixtures', 'fake-launcher-node.js');
    const loaded = (0, src_1.loadNativeModule)(fixturePath);
    strict_1.default.ok(loaded.module);
    const registry = (0, src_1.createRegistry)();
    (0, src_1.augmentRegistryWithNativeModule)(registry, loaded.module);
    const client = new capturing_client_1.CapturingClient(registry);
    strict_1.default.equal(await client.call('suicide'), 'native-suicide');
    strict_1.default.deepEqual(client.messages[0], { type: 'native_result', callbackId: 1, result: 'native-suicide' });
});
(0, node_test_1.test)('forked entry reports the JS-host load message and answers RPC over real IPC', async (t) => {
    const entry = path.join(__dirname, '..', 'src', 'child.js');
    const child = (0, node_child_process_1.fork)(entry, [], { stdio: ['inherit', 'inherit', 'inherit', 'ipc'] });
    t.after(() => child.kill());
    const [loadMessage] = (await (0, node_events_1.once)(child, 'message'));
    strict_1.default.deepEqual(loadMessage, { type: 'node_child_process_load', status: 'loaded' });
    const rpcReply = await new Promise((resolve) => {
        child.once('message', (message) => resolve(message));
        // Round 4: suicide's recovered wire shape is (callback) - background.js:1199
        // - so the wire call carries the placeholder at index 0.
        child.send({ functionName: 'suicide', args: [null], callbackId: 1, functionsToSend: [0] });
    });
    strict_1.default.deepEqual(rpcReply, { type: 'native_error', callbackId: 1, error: 'not reconstructed: suicide' });
});
(0, node_test_1.test)('forked entry still loads when WING_NATIVE_MODULE_PATH is missing', async (t) => {
    const entry = path.join(__dirname, '..', 'src', 'child.js');
    const child = (0, node_child_process_1.fork)(entry, [], {
        env: { ...process.env, WING_NATIVE_MODULE_PATH: '/nonexistent/launcher.node' },
        stdio: ['inherit', 'inherit', 'inherit', 'ipc'],
    });
    t.after(() => child.kill());
    const [loadMessage] = (await (0, node_events_1.once)(child, 'message'));
    strict_1.default.deepEqual(loadMessage, { type: 'node_child_process_load', status: 'loaded' });
});
//# sourceMappingURL=integration.test.js.map