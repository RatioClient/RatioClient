"use strict";
// checkForBackgroundJarUpdates reconstruction.
//
// Recovered from the renderer call site (reference/asar/app/static/js/
// main.a563641a.js). The full recovered call:
//
//   const versions = Object.keys(recently_used_versions)
//     .filter((v) => Date.now() - v.lastTimeLaunched <= 2592e6 && v !== 'snapshots')
//     .map((v) => ({ mcVersion: v, insiderBuild: betaJar, testBuild: testJar, optifine }));
//   // plus lettered installed versions (only pushed when a 'snapshots' key
//   // exists in recently_used_versions; the 'snapshots' key itself is always
//   // filtered out), same shape
//   await invokeLaunchAppMethod(
//     'checkForBackgroundJarUpdates', uuid || '', versions, 4, onData, onDone);
//
// Argument layout (evidence-keyed):
//   0: uuid string (`e || ""` at the call site),
//   1: array of { mcVersion: string, insiderBuild, testBuild, optifine }
//      version requests (booleans come from jsonStorage and may be
//      undefined; only mcVersion is string-typed at the call site),
//   2: literal 4 at the only recovered call site - semantics not
//      reconstructable, passed through untouched,
//   3: data callback: receives JSON strings parsed by the renderer as
//      { type, extra_data?, mcVersion?, percent?, bytesPerSec?, name? } -
//      the same per-state field sets as checkForJarUpdates; the background
//      switch handles the same case labels plus 'fetchingUpdateInformation'
//      (offset 20003) and without 'cancellingBackgroundPatching'
//      (primary-only, offset 26996), plus a TOP-LEVEL mcVersion on every
//      event (the renderer destructures {mcVersion}=t and dispatches it).
//      updateFound is the first event per version.
//   4: done callback: receives an OBJECT keyed by mcVersion with per-version
//      completion codes. Renderer switch: 0 -> 'Badlion Assets are done
//      updating for version <v>'; -36 -> silent skip; default -> error line
//      '<prefix> <code> - MC Version: <v>'. Codes other than 0 are observed
//      only; this reconstruction always reports 0 per version.
//
// NOT-RECONSTRUCTED: which subset of versions the native patcher actually
// re-patches, per-version event interleaving, real timing, and the native
// return value. The walk replays the recovered 54-state machine per version
// sequentially as a placeholder and is documented as such.
Object.defineProperty(exports, "__esModule", { value: true });
exports.reconstructCheckForBackgroundJarUpdates = exports.BACKGROUND_JAR_UPDATE_SILENT_CODE = exports.BACKGROUND_JAR_UPDATE_SUCCESS_CODE = exports.CHECK_FOR_BACKGROUND_JAR_UPDATES_DONE_CALLBACK_INDEX = exports.CHECK_FOR_BACKGROUND_JAR_UPDATES_DATA_CALLBACK_INDEX = exports.CHECK_FOR_BACKGROUND_JAR_UPDATES_VALUE_ARGS = exports.createBackgroundWalkController = void 0;
const jar_update_1 = require("./jar-update");
function createBackgroundWalkController() {
    const state = { active: 0, cancelled: false };
    return {
        beginWalk() {
            state.active += 1;
        },
        endWalk() {
            state.active = Math.max(0, state.active - 1);
            state.cancelled = false;
        },
        isCancelled() {
            return state.cancelled;
        },
        cancelActiveWalk() {
            if (state.active === 0) {
                return false;
            }
            state.cancelled = true;
            return true;
        },
    };
}
exports.createBackgroundWalkController = createBackgroundWalkController;
exports.CHECK_FOR_BACKGROUND_JAR_UPDATES_VALUE_ARGS = 3;
exports.CHECK_FOR_BACKGROUND_JAR_UPDATES_DATA_CALLBACK_INDEX = 3;
exports.CHECK_FOR_BACKGROUND_JAR_UPDATES_DONE_CALLBACK_INDEX = 4;
// Observed per-version done codes (renderer switch): 0 = done updating,
// -36 = silent skip. This reconstruction only emits the success code.
exports.BACKGROUND_JAR_UPDATE_SUCCESS_CODE = 0;
exports.BACKGROUND_JAR_UPDATE_SILENT_CODE = -36;
function validateCheckForBackgroundJarUpdatesArgs(args) {
    const expected = exports.CHECK_FOR_BACKGROUND_JAR_UPDATES_DONE_CALLBACK_INDEX + 1;
    if (args.length !== expected) {
        throw new Error(`checkForBackgroundJarUpdates: expected ${expected} arguments (uuid + versions + sentinel + data callback + done callback), received ${args.length}`);
    }
    if (typeof args[0] !== 'string') {
        throw new Error('checkForBackgroundJarUpdates: argument 0 (uuid) must be a string');
    }
    const rawVersions = args[1];
    if (!Array.isArray(rawVersions) || rawVersions.length < 1) {
        throw new Error('checkForBackgroundJarUpdates: argument 1 (versions) must be a non-empty array of version requests');
    }
    for (const [index, entry] of rawVersions.entries()) {
        if (typeof entry !== 'object' || entry === null || Array.isArray(entry)) {
            throw new Error(`checkForBackgroundJarUpdates: versions[${index}] must be a {mcVersion, insiderBuild, testBuild, optifine} request object`);
        }
        if (typeof entry.mcVersion !== 'string') {
            throw new Error(`checkForBackgroundJarUpdates: versions[${index}].mcVersion must be a string`);
        }
    }
    if (args[2] === undefined || typeof args[2] === 'function') {
        throw new Error('checkForBackgroundJarUpdates: argument 2 (sentinel, literal 4 at the recovered call site) must be a value argument');
    }
    if (typeof args[exports.CHECK_FOR_BACKGROUND_JAR_UPDATES_DATA_CALLBACK_INDEX] !== 'function') {
        throw new Error('checkForBackgroundJarUpdates: argument 3 must be the progress data callback');
    }
    if (typeof args[exports.CHECK_FOR_BACKGROUND_JAR_UPDATES_DONE_CALLBACK_INDEX] !== 'function') {
        throw new Error('checkForBackgroundJarUpdates: argument 4 must be the per-version completion codes callback');
    }
    return {
        versions: rawVersions.map((entry) => entry),
        onData: args[exports.CHECK_FOR_BACKGROUND_JAR_UPDATES_DATA_CALLBACK_INDEX],
        onDone: args[exports.CHECK_FOR_BACKGROUND_JAR_UPDATES_DONE_CALLBACK_INDEX],
    };
}
function reconstructCheckForBackgroundJarUpdates(controller) {
    return (...args) => {
        const { versions, onData, onDone } = validateCheckForBackgroundJarUpdatesArgs(args);
        const codes = {};
        controller?.beginWalk();
        // Sequential per-version walks; each version's done code lands in the
        // shared object, and the recovered done callback receives the whole
        // {mcVersion: code} object once, after the last version completes.
        // Version 0 starts synchronously so its updateFound event precedes the
        // native_result reply, matching the primary checkForJarUpdates walk;
        // later versions start on the event loop after the previous walk ends.
        const runVersion = (index) => {
            if (controller?.isCancelled()) {
                // Cancelled between versions (cancelBackgroundPatching): stop
                // silently, without the done callback (recovered behavior gap).
                controller?.endWalk();
                return;
            }
            if (index >= versions.length) {
                controller?.endWalk();
                onDone(codes);
                return;
            }
            const version = versions[index];
            (0, jar_update_1.runJarUpdateWalk)(onData, (code) => {
                codes[version.mcVersion] = code;
                setImmediate(() => runVersion(index + 1));
            }, version.mcVersion);
        };
        runVersion(0);
        // Native return value not statically recoverable; the renderer awaits
        // the invoke response but consumes the done callback for results.
        return undefined;
    };
}
exports.reconstructCheckForBackgroundJarUpdates = reconstructCheckForBackgroundJarUpdates;
//# sourceMappingURL=jar-update-background.js.map