"use strict";
// Pinning tests for the typed protocol constants ported from the
// native-callbacks callback-schema lane (branch tip 240469a0). The lane's
// schema catalog used a per-entry model that the integration side superseded;
// these tests pin the machine-readable literals that only the lane carried:
// the launchClient status-code enum (module 51401, incl. the -27
// JAVA_NOT_VERIFIED code), the exact progress-switch case labels, the
// registerAccount error enum, and the consumed return-value shapes.
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
const strict_1 = __importDefault(require("node:assert/strict"));
const node_test_1 = require("node:test");
const src_1 = require("../src");
(0, node_test_1.test)('registerAccount error enum pins the exact 7 recovered string values', () => {
    // main.a563641a.js @2095164 (registerAccount switch on r; default branch
    // message "An unknown error occurred...").
    strict_1.default.deepEqual(src_1.REGISTER_ACCOUNT_ERROR_STRINGS, [
        'INVALID_DATA',
        'INVALID_EMAIL',
        'BLOCKED_EMAIL',
        'EMAIL_ALREADY_IN_USE',
        'ALREADY_ACTIVATED',
        'EMAIL_SENDING_FAILED',
        'ALREADY_REGISTERED',
    ]);
    // Decoded example: code -108 (session expired) short-circuits before the
    // errString switch; code 42 (default branch) carries an errString member.
    const defaultBranch = [42, 'EMAIL_ALREADY_IN_USE'];
    strict_1.default.ok(src_1.REGISTER_ACCOUNT_ERROR_STRINGS.includes(defaultBranch[1]));
});
(0, node_test_1.test)('launchClient done callback pins the full 31-member statusCode enum of module 51401', () => {
    // main.a563641a.js @1639918 (module 51401); renderer dispatch in module 4236
    // @1645100 (e.g. OPTIFINE_NOT_INSTALLED -> OPTIFINE_SCAN,
    // JAVA_NOT_VERIFIED -> SHOW_RESTART_MODAL, NO_GRAPHICS_DRIVER -> DO_NOTHING).
    strict_1.default.deepEqual(src_1.LAUNCH_CLIENT_STATUS_CODES, {
        SUCCESS: 0,
        CANT_CREATE_NATIVE_FOLDER: -1,
        CANT_PARSE_AND_DOWNLOAD_JSON: -2,
        CANT_MOVE_FILES: -3,
        CANT_BUILD_ARGUMENTS: -4,
        MC_ALREADY_RUNNING: -5,
        CANT_CREATE_BLCLIENT_FOLDER: -6,
        UNKNOWN_ERROR: -7,
        PARA_CHECK_FAIL: -8,
        LAUNCH_FAIL: -9,
        CANT_CONTACT_OPTIFINE: -10,
        BAC_RUNNING: -11,
        OPTIFINE_NOT_INSTALLED: -12,
        USER_NEEDS_TO_RUN_MINECRAFT_ONCE: -13,
        INVALID_MC_VERSION: -14,
        PROFILE_PARSING_ERROR: -15,
        NO_CLOSED_BETA_ACCESS: -16,
        BANNED: -17,
        BADLION_SERVERS_DOWN: -18,
        INTERNAL_1: -19,
        PATCHING_ERROR: -20,
        MISSING_TOKEN: -21,
        NOT_ENOUGH_MEMORY: -22,
        FAILED_TO_START_GRPC_SERVER: -23,
        DOWNLOAD_DEPENDENCY_ISSUE: -24,
        DELETE_DEPENDENCY_ISSUE: -25,
        NO_MAC_OS_X_BETA_ACCESS: -26,
        JAVA_NOT_VERIFIED: -27,
        PROCESS_UNSUPPORTED_OS: -30,
        NO_GRAPHICS_DRIVER: -31,
        JS_COULDNT_CALL_C: -100,
    });
    strict_1.default.equal(Object.keys(src_1.LAUNCH_CLIENT_STATUS_CODES).length, 31);
    // Decoded example: the wire callback_args for a launch rejection.
    const example = [src_1.LAUNCH_CLIENT_STATUS_CODES.OPTIFINE_NOT_INSTALLED];
    strict_1.default.equal(example[0], -12);
});
(0, node_test_1.test)('launchClient progress callback pins the exact 17-state switch of module 63016', () => {
    // main.a563641a.js @1651300 region (module 63016 progress switch labels).
    strict_1.default.deepEqual(src_1.LAUNCH_CLIENT_PROGRESS_STATES, [
        'assetsUpdateFound',
        'readingBadlionAssetsJson',
        'downloadBadlionAssetsJson',
        'downloadBadlionAssetsJsonDownloadReceiveRate',
        'downloadBadlionAssetsJsonDownloadPercentComplete',
        'readingCache',
        'loadingCache',
        'cleanupOldFiles',
        'checkingCache',
        'downloadBadlionAssets',
        'downloadBadlionAssetsDownloadReceiveRate',
        'downloadBadlionAssetsDownloadPercentComplete',
        'downloadBadlionAssetPatch',
        'downloadBadlionAssetPatchDownloadReceiveRate',
        'downloadBadlionAssetPatchDownloadPercentComplete',
        'patchBadlionAssetFile',
        'buildingCache',
    ]);
    const example = JSON.parse('{"type":"downloadBadlionAssets","name":"assets.zip","percent":12,"bytesPerSec":4096}');
    strict_1.default.deepEqual(Object.keys(example), ['type', 'name', 'percent', 'bytesPerSec']);
    strict_1.default.ok(src_1.LAUNCH_CLIENT_PROGRESS_STATES.includes(String(example.type)));
});
(0, node_test_1.test)('installOptifine progress callback pins the exact 10-state switch with percent/bytesPerSec fields', () => {
    // main.a563641a.js @1652732 region (event-type groups
    // optifine/mojangJar/mojangJSON at @1652822/1653411/1654000).
    strict_1.default.deepEqual(src_1.INSTALL_OPTIFINE_PROGRESS_STATES, [
        'optifineDownloadPercentComplete',
        'mojangJarDownloadPercentComplete',
        'mojangJSONDownloadPercentComplete',
        'optifineDownloadReceiveRate',
        'mojangJarDownloadReceiveRate',
        'mojangJSONDownloadReceiveRate',
        'checkingOptifineUrl',
        'parsingOptifineWebsite',
        'checkingVanillaVersion',
        'installingOptifine',
    ]);
    const example = JSON.parse('{"type":"optifineDownloadReceiveRate","percent":0,"bytesPerSec":2048}');
    strict_1.default.deepEqual(Object.keys(example), ['type', 'percent', 'bytesPerSec']);
    strict_1.default.ok(src_1.INSTALL_OPTIFINE_PROGRESS_STATES.includes(String(example.type)));
});
(0, node_test_1.test)('checkForJavaVersion progress callback pins the 5 states and the 3 java names', () => {
    // main.ce9e20dd.js @1959104 region (updatedMessage handler reads type,
    // percent and extra_data.java).
    strict_1.default.deepEqual(src_1.CHECK_FOR_JAVA_VERSION_PROGRESS_STATES, [
        'checkingJavaFiles',
        'creatingPath',
        'installingJava',
        'verifyingJava',
        'buildCache',
    ]);
    for (const java of ['backup', 'alpha', 'alpha21']) {
        const example = JSON.parse(`{"type":"verifyingJava","percent":50,"extra_data":{"java":"${java}"}}`);
        strict_1.default.equal(example.extra_data?.java, java);
    }
});
(0, node_test_1.test)('return-value shapes pin the consumed promise values and the launchClient rejection', () => {
    // Every non-opaque entry quotes bundle evidence; launchClient is an
    // explicit rejection (promise value never consumed in the shipped renderer).
    const byName = new Map(src_1.RETURN_VALUE_SHAPES.map((entry) => [entry.functionName, entry]));
    const osInfo = byName.get('getOperatingSystemInfo');
    strict_1.default.ok(osInfo, 'getOperatingSystemInfo shape present');
    strict_1.default.equal(osInfo.kind, 'object');
    strict_1.default.deepEqual(osInfo.fields, ['64bit', 'operating_system']);
    strict_1.default.match(osInfo.evidence, /2166060/);
    const pathSelector = byName.get('openPathSelector');
    strict_1.default.ok(pathSelector, 'openPathSelector shape present');
    strict_1.default.deepEqual(pathSelector.fields, ['errorcode', 'path', 'javaPath']);
    const launch = byName.get('launchClient');
    strict_1.default.ok(launch, 'launchClient shape present');
    strict_1.default.equal(launch.kind, 'opaque');
    strict_1.default.match(launch.evidence, /REJECTION/);
    strict_1.default.match(launch.evidence, /done callback/);
    for (const entry of src_1.RETURN_VALUE_SHAPES) {
        strict_1.default.ok(entry.evidence.length > 0, `${entry.functionName} carries evidence`);
        if (entry.kind === 'object') {
            strict_1.default.ok(entry.fields.length > 0, `${entry.functionName} object shape lists fields`);
        }
    }
});
//# sourceMappingURL=callback-schema-lane.test.js.map