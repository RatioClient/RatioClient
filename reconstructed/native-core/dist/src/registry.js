"use strict";
// Function registry for the native-core host.
//
// launchApp.<name> call sites recovered from reference/asar/app/background.js
// (occurrence counts are literal matches of `launchApp.<name>` in the shipped
// bundle):
//
//   suicide()                x2  - native teardown used before updater install
//   sendScreenshot()         x2
//   launchBLCOnBoot()        x2  - "start on system boot" integration
//   cancelMicrosoftOAuth()   x2
//   sendStreamsMessage()     x1  - streams.StreamService/ClientStream bridge
//   sendAnalyticStats()      x1
//   newMicrosoftOAuth()      x1  - Microsoft OAuth (login.live.com) flow driver
//   microsoftOAuth()         x1  - Microsoft OAuth (login.live.com) code handoff
//   messageBroker()          x1  - native -> main event broker registration
//   setStreamsCallback()     x1  - incoming stream message callback registration
//     (recovered at background.js:198-199; the call site spans a newline -
//     `launchApp\n    .setStreamsCallback(...)` - so single-line literal
//     counting missed it initially)
//
// Renderer-reached names: every `invokeLaunchAppMethod("<name>"` literal in
// the shipped renderer bundles (static/js/main.a563641a.js and
// static/js/main.ce9e20dd.js). These flow through preload.js
// ('launch-app-invoke-method' IPC -> background.js ipcMain.handle at line
// 1273), which replaces the literal '__invokeLaunchAppMethod__callback__'
// argument placeholders with callback shims and calls
// launchApp[method].apply(null, argsParsed) - the same Proxy-backed launchApp
// object the background.js direct calls use, so they all arrive on the same
// child RPC wire. Occurrence counts are literal matches in the bundles:
//
//   getMinecraftDir()        x5
//   isClientOpen()           x5
//   setAdditionalArgs()      x4
//   getAlts()                x2
//   getOperatingSystemInfo() x2
//   openPathSelector()       x2
//   removeAlt()              x2
//   saveActiveAlt()          x2
//   setJavaDir()             x2
//   setMinecraftDir()        x2
//   cancelBackgroundPatching()        x1
//   checkForBackgroundJarUpdates()    x1
//   checkForJavaVersion()             x1 (main.ce9e20dd.js)
//   closeClient()                     x1
//   customJarVersion()                x1
//   getAuthStatus()                   x1
//   getAvailableVersions()            x1
//   getDefaultJavaDir()               x1
//   getDefaultMemory()                x1
//   getDefaultMinecraftDir()          x1
//   getDesktopDimensions()            x1
//   getJavaDir()                      x1
//   getMaxMemory()                    x1
//   hasOptifineInstalled()            x1
//   installOptifine()                 x1
//   isAnticheatInstalled()            x1
//   isBLCLaunchedOnBoot()             x1
//   launchClient()                    x1
//   logout()                          x1
//   registerAccount()                 x1
//   restartMachine()                  x1
//   submitLogs()                      x1
//   uninstallAnticheat()              x1
//   validateSession()                 x1
//
// Renderer call shapes (documented from the bundles; native behavior beyond
// the wire shape is not statically recoverable, so these remain honest stubs):
//   getAuthStatus(cb)             - callback receives an integer status code
//                                   (renderer handles 0 and -11)
//   validateSession(username, cb) - on code 0 the renderer continues into
//                                   registerAccount
//   logout()                      - no arguments
//
// checkForJarUpdates is in the renderer set but not called from background.js:
// it is reconstructed from the recovered state machine (jar-update.ts), as is
// the background variant checkForBackgroundJarUpdates (jar-update-background.ts,
// recovered call layout: uuid + versions array + sentinel 4 + data callback +
// per-version codes object done callback). The remaining renderer names'
// behaviors are not statically recovered - they are
// registered as honest stubs so every recovered call site dispatches through
// the real wire path and fails with 'not reconstructed: <name>' instead of the
// dispatch layer's 'native function not available: <name>'.
//
// Every unreconstructed name registers an honest stub that throws
// 'not reconstructed: <name>'; the dispatch layer turns the throw into a
// native_error reply, which rejects the main-process promise. Names missing
// from the registry entirely take the dispatch layer's
// 'native function not available: <name>' path (skeleton behavior).
Object.defineProperty(exports, "__esModule", { value: true });
exports.augmentRegistryWithNativeModule = exports.createRegistry = exports.ALL_FUNCTION_NAMES = exports.RECONSTRUCTED_BACKGROUND_FUNCTION_NAMES = exports.PRELOAD_FUNCTION_NAMES = exports.RECONSTRUCTED_SURFACE_FUNCTION_NAMES = exports.RECONSTRUCTED_RENDERER_FUNCTION_NAMES = exports.RENDERER_FUNCTION_NAMES = exports.BACKGROUND_FUNCTION_NAMES = void 0;
const jar_update_1 = require("./jar-update");
const jar_update_background_1 = require("./jar-update-background");
const broker_1 = require("./broker");
const oauth_1 = require("./oauth");
const streams_bridge_1 = require("./streams-bridge");
const launchapp_surface_1 = require("./launchapp-surface");
exports.BACKGROUND_FUNCTION_NAMES = [
    'cancelMicrosoftOAuth',
    'launchBLCOnBoot',
    'messageBroker',
    'microsoftOAuth',
    'newMicrosoftOAuth',
    'sendAnalyticStats',
    'sendScreenshot',
    'sendStreamsMessage',
    'setStreamsCallback',
    'suicide',
];
exports.RENDERER_FUNCTION_NAMES = [
    'cancelBackgroundPatching',
    'checkForBackgroundJarUpdates',
    'checkForJavaVersion',
    'closeClient',
    'customJarVersion',
    'getAlts',
    'getAuthStatus',
    'getAvailableVersions',
    'getDefaultJavaDir',
    'getDefaultMemory',
    'getDefaultMinecraftDir',
    'getDesktopDimensions',
    'getJavaDir',
    'getMaxMemory',
    'getMinecraftDir',
    'getOperatingSystemInfo',
    'hasOptifineInstalled',
    'installOptifine',
    'isAnticheatInstalled',
    'isBLCLaunchedOnBoot',
    'isClientOpen',
    'launchClient',
    'logout',
    'openPathSelector',
    'registerAccount',
    'removeAlt',
    'restartMachine',
    'saveActiveAlt',
    'setAdditionalArgs',
    'setJavaDir',
    'setMinecraftDir',
    'submitLogs',
    'uninstallAnticheat',
    'validateSession',
];
// Renderer-set names whose behavior IS reconstructed (registered with real
// implementations, not stubs).
exports.RECONSTRUCTED_RENDERER_FUNCTION_NAMES = [
    'checkForJarUpdates',
    'checkForBackgroundJarUpdates',
];
// Renderer-set commands implemented in round 4 from renderer-persisted
// evidence (launchapp-surface.ts): the js-determined subset of the former
// honest stubs.
exports.RECONSTRUCTED_SURFACE_FUNCTION_NAMES = [
    'cancelBackgroundPatching',
    'logout',
    'setAdditionalArgs',
    'setJavaDir',
    'setMinecraftDir',
];
// Name reached ONLY through preload's own invokeLaunchAppMethod users
// (preload.js:316-321) - it has no invokeLaunchAppMethod literal in the
// renderer bundles, which is why the original literal scan missed it.
// Discovered and registered in round 4; wire shape (jwt string, success
// callback at index 1), behavior native-boundary.
exports.PRELOAD_FUNCTION_NAMES = ['setJWT'];
// Background-set names whose behavior IS reconstructed: the streams bridge
// (sendStreamsMessage / setStreamsCallback / messageBroker), the broker event
// surface behind messageBroker (broker.ts), and the Microsoft OAuth driver
// (microsoftOAuth / newMicrosoftOAuth / cancelMicrosoftOAuth).
// See streams-bridge.ts, broker.ts, and oauth.ts for the bundle evidence
// behind each.
exports.RECONSTRUCTED_BACKGROUND_FUNCTION_NAMES = [
    'cancelMicrosoftOAuth',
    'messageBroker',
    'microsoftOAuth',
    'newMicrosoftOAuth',
    'sendStreamsMessage',
    'setStreamsCallback',
];
// Complete statically recovered launchApp surface: every name the shipped
// 4.5.12 bundle can invoke on the native core through the child RPC wire.
// 10 background.js direct calls + 34 renderer invokeLaunchAppMethod names +
// the preload-only setJWT (preload.js:316-321, round 4) + the reconstructed
// checkForJarUpdates.
exports.ALL_FUNCTION_NAMES = [
    ...exports.BACKGROUND_FUNCTION_NAMES,
    ...exports.RENDERER_FUNCTION_NAMES,
    ...exports.PRELOAD_FUNCTION_NAMES,
    'checkForJarUpdates',
];
function notReconstructed(name) {
    return () => {
        throw new Error(`not reconstructed: ${name}`);
    };
}
function createRegistry(deps = {}) {
    const registry = new Map();
    // The broker emitter owns the messageBroker contract (broker.ts). A
    // caller-supplied emitter lets tests and future runtime-verified flows hold
    // the emitBrokerEvent handle; the registry wires it into the streams
    // surface so messageBroker dispatches through it.
    const broker = deps.streams?.broker ?? (0, broker_1.createBrokerEmitter)();
    const streams = (0, streams_bridge_1.createStreamsSurface)({ ...deps.streams, broker });
    const oauth = (0, oauth_1.createOAuthSurface)(deps.oauth ?? {});
    const reconstructedBackground = {
        cancelMicrosoftOAuth: oauth.cancelMicrosoftOAuth,
        messageBroker: streams.messageBroker,
        microsoftOAuth: oauth.microsoftOAuth,
        newMicrosoftOAuth: oauth.newMicrosoftOAuth,
        sendStreamsMessage: streams.sendStreamsMessage,
        setStreamsCallback: streams.setStreamsCallback,
    };
    // Round 4: the js-determined commands share a walk controller with the
    // background jar-update walk so cancelBackgroundPatching stops it.
    const backgroundWalks = (0, jar_update_background_1.createBackgroundWalkController)();
    const commands = (0, launchapp_surface_1.createLaunchAppCommands)({ backgroundWalks });
    for (const name of exports.BACKGROUND_FUNCTION_NAMES) {
        const reconstructed = reconstructedBackground[name];
        if (reconstructed) {
            registry.set(name, reconstructed);
        }
        else {
            const shape = (0, launchapp_surface_1.launchAppCallShape)(name);
            registry.set(name, shape ? (0, launchapp_surface_1.guardedNotReconstructed)(shape) : notReconstructed(name));
        }
    }
    for (const name of exports.RENDERER_FUNCTION_NAMES) {
        if (exports.RECONSTRUCTED_RENDERER_FUNCTION_NAMES.includes(name)) {
            continue; // registered below from their dedicated modules
        }
        if (exports.RECONSTRUCTED_SURFACE_FUNCTION_NAMES.includes(name)) {
            registry.set(name, commands[name]);
            continue;
        }
        const shape = (0, launchapp_surface_1.launchAppCallShape)(name);
        registry.set(name, shape ? (0, launchapp_surface_1.guardedNotReconstructed)(shape) : notReconstructed(name));
    }
    for (const name of exports.PRELOAD_FUNCTION_NAMES) {
        const shape = (0, launchapp_surface_1.launchAppCallShape)(name);
        registry.set(name, shape ? (0, launchapp_surface_1.guardedNotReconstructed)(shape) : notReconstructed(name));
    }
    registry.set('checkForJarUpdates', (0, jar_update_1.reconstructCheckForJarUpdates)());
    registry.set('checkForBackgroundJarUpdates', (0, jar_update_background_1.reconstructCheckForBackgroundJarUpdates)(backgroundWalks));
    return registry;
}
exports.createRegistry = createRegistry;
// Augments the JS registry with functions from a loadable launcher.node.
// Native functions win over the JS reconstruction for the same name, so a
// real native core overrides these stubs per function without code changes.
function augmentRegistryWithNativeModule(registry, nativeModule) {
    for (const [name, value] of Object.entries(nativeModule)) {
        if (typeof value === 'function') {
            registry.set(name, value);
        }
    }
}
exports.augmentRegistryWithNativeModule = augmentRegistryWithNativeModule;
//# sourceMappingURL=registry.js.map