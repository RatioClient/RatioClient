"use strict";
// End-to-end test over the recovered skeleton code path.
//
// Compiles the reconstruction skeleton's own main-side client
// (reconstructed/launcher/src/native-client.ts) and child-side host
// (reconstructed/launcher/src/child-process.ts) with this package's
// TypeScript into dist/test/e2e-skeleton-build/ (gitignored), then drives
// the real NativeClient -> real recovered child host -> this package's
// launchApp module (dist/src/launchapp.js via WING_NATIVE_MODULE_PATH)
// over real Node IPC. This is the exact loading topology of the original
// 4.5.12 (background.js forks app/child-process.js, which requires
// native-modules/launcher.node); no replica client is involved.
//
// Skips when the sibling reconstructed/launcher sources are not present.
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
const node_fs_1 = require("node:fs");
const node_events_1 = require("node:events");
const path = __importStar(require("node:path"));
const node_test_1 = require("node:test");
const src_1 = require("../src");
const LAUNCHER_SRC = path.join(__dirname, '..', '..', '..', 'launcher', 'src');
const SKELETON_AVAILABLE = (0, node_fs_1.existsSync)(path.join(LAUNCHER_SRC, 'child-process.ts')) &&
    (0, node_fs_1.existsSync)(path.join(LAUNCHER_SRC, 'native-client.ts'));
const BUILD_DIR = path.join(__dirname, 'e2e-skeleton-build');
const NATIVE_CLIENT_JS = path.join(BUILD_DIR, 'native-client.js');
const LAUNCHAPP_JS = path.join(__dirname, '..', 'src', 'launchapp.js');
function compileSkeleton() {
    const tsc = require.resolve('typescript/bin/tsc');
    (0, node_child_process_1.execFileSync)(process.execPath, [
        tsc,
        path.join(LAUNCHER_SRC, 'child-process.ts'),
        path.join(LAUNCHER_SRC, 'native-client.ts'),
        '--outDir',
        BUILD_DIR,
        '--module',
        'commonjs',
        '--moduleResolution',
        'node',
        '--target',
        'ES2021',
        '--esModuleInterop',
        '--skipLibCheck',
        '--strict',
    ], { stdio: 'pipe' });
}
// NativeClient forks path.join(__dirname, 'child-process.js') from its own
// compiled directory, so both skeleton files must sit side by side in
// BUILD_DIR. The env var is read by start() and by the forked child; it is
// cleaned up with the client.
function startSkeletonClient(after) {
    const { NativeClient } = require(NATIVE_CLIENT_JS);
    process.env.WING_NATIVE_MODULE_PATH = LAUNCHAPP_JS;
    const client = new NativeClient();
    client.start();
    after(() => {
        client.stop();
        delete process.env.WING_NATIVE_MODULE_PATH;
    });
    return client;
}
(0, node_test_1.test)('recovered skeleton end-to-end: real NativeClient forks the recovered child host against the launchApp module', { skip: SKELETON_AVAILABLE ? false : 'reconstructed/launcher sources not present' }, async (t) => {
    compileSkeleton();
    const client = startSkeletonClient((teardown) => t.after(teardown));
    const [load] = (await (0, node_events_1.once)(client, 'load'));
    // The skeleton client always sets the error field (undefined on success).
    strict_1.default.equal(load.status, 'loaded');
    strict_1.default.equal(load.error, undefined);
    // Full checkForJarUpdates walk through the recovered wire: function args
    // become null placeholders + functionsToSend in the skeleton client, the
    // recovered child host rebuilds the callback shims, the launchApp module
    // streams the 54 states, and the done callback returns over real IPC.
    const payloads = [];
    let resolveDone = () => { };
    const doneCode = new Promise((resolve) => {
        resolveDone = resolve;
    });
    await client.call('checkForJarUpdates', 'account-uuid', 3, 'value', null, true, { nested: 'value' }, (payload) => payloads.push(payload), (code) => resolveDone(code));
    strict_1.default.equal(await doneCode, 0);
    const events = payloads.map((payload) => JSON.parse(payload));
    strict_1.default.equal(events[0].type, 'updateFound');
    const walked = events.slice(1).map((event) => event.type);
    strict_1.default.deepEqual(walked, src_1.JAR_UPDATE_STATES.map((state) => state.name));
    // Renderer-invoked stubs reject with the honest reconstruction message.
    await strict_1.default.rejects(client.call('getMinecraftDir'), { message: 'not reconstructed: getMinecraftDir' });
    // Unknown names still take the recovered skeleton's not-available path.
    await strict_1.default.rejects(client.call('definitelyNotARecoveredFunction'), {
        message: 'native function not available: definitelyNotARecoveredFunction',
    });
});
//# sourceMappingURL=e2e-skeleton.test.js.map