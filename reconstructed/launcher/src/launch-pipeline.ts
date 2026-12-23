// Minecraft launch pipeline: wire shapes, status tables and call order,
// recovered from the 4.5.12 renderer bundle
// (app/static/js/main.a563641a.js unless noted) and the updater window
// bundle (app/static/js/main.ce9e20dd.js).
//
// The renderer drives the whole pipeline through invokeLaunchAppMethod;
// launcher.node executes it (LaunchMinecraftWorker, CheckJavaWorker,
// SetJavaWorker, CloseMinecraftWorker, see src/native-bridge.ts). The plans
// below produce exactly the argument lists the original renderer forwards,
// with callback positions marked for the NativeClient.call marshalling
// convention (functions are sent as placeholders and listed by index).
// Everything below launcher.node (manifest fetch/cache, JVM command-line
// assembly, patch/dependency downloads) is native-only and still requires
// Windows runtime observation.
//
// Evidence (module + offset in main.a563641a.js unless noted):
// - launchClient args (module 73952, offset 1644720): (version ?? "",
//   optifine ?? false, betaJar ?? false, testJar ?? false,
//   blcVersionNumber ?? BLC4, progress ?? noop, callback ?? noop,
//   quickLaunchServer ?? ""); wrapper module 24076 (offset 1644187) adds the
//   stopLaunch store guard and the decision dispatch with sideEffects=true.
// - launch status codes + decision mapping (module 51401, offset 1639873;
//   module 4236; action consumer module 51488).
// - pre-launch jar update (module 65094 P, offset 21061): checkForJarUpdates
//   (uuid || "", version, betaJar, testJar, blcVersionNumber, optifine,
//   progress); on completion the launch payload from module 63016 b
//   (offset 1649300) reuses the same version/optifine/betaJar/testJar/
//   blcVersionNumber combination for launchClient.
// - background patching (module 65094 S, offset 12571):
//   checkForBackgroundJarUpdates(uuid || "", targets, 4, progress) with
//   target shape {mcVersion, insiderBuild, testBuild, optifine} built in
//   src/version-manifest.ts selectBackgroundPatchTargets; per-version result
//   codes: 0 = done, -36 = ignored, anything else = "Error updating jar."
//   prefix (module 50188 si).
// - quick launch server strings (module ~1972737):
//   `singleplayer:${world}` / `multiplayer:${ip}`.
// - optifine pre-check + installer (module ~1652755): hasOptifineInstalled
//   (version, betaJar, testJar, blcVersionNumber, result) with 0 = installed;
//   installOptifine (version, betaJar, testJar, blcVersionNumber, progress).
// - closeClient result codes (module 7643, offset ~11238): 0/-1/-2 quiet,
//   -3 "Minecraft failed to force quit.", default unknown-error message.
// - customJarVersion (module ~1824527): (hash, result) with a JSON result
//   {err: number}; 0 renders "Jar Version Set!".
// - start-on-system-boot / --setlogin (app/background.js lines 1372-1387,
//   1693-1707): launchBLCOnBoot(value, result) for string values on Windows;
//   macOS uses app.setLoginItemSettings({openAtLogin}) instead. The renderer
//   reads the three-state value back through isBLCLaunchedOnBoot().
// - checkForJavaVersion (main.ce9e20dd.js, offset 1947382): (data callback,
//   result callback); result 0 = up to date, -1 = error (promise rejects),
//   any other value = update needed. The Java download failures table in the
//   same bundle (offset ~1946900) lists the CheckJavaWorker-adjacent error
//   codes reproduced in JAVA_DOWNLOAD_ERRORS.

import { buildSetAdditionalArgsArgs, type AdditionalArgsSettings, type SetAdditionalArgsArgs } from './jvm-args';
import { DEFAULT_BLC_VERSION_NUMBER, type BlcVersionNumber } from './version-manifest';

// A planned native call: the method name, the exact argument list and the
// indexes of the function-valued arguments (NativeClient.call marshals
// function arguments by index; the preload rebuilds them in the child).
export interface LaunchMethodCall {
  methodName: string;
  args: unknown[];
  callbackIndexes: number[];
}

// launchClient input payload (wrapper module 24076). version "" and
// quickLaunchServer "" are the literal call-site fallbacks; blcVersionNumber
// falls back to BLC4 (= 4) in module 73952.
export interface LaunchClientInput {
  version?: string;
  optifine?: boolean;
  betaJar?: boolean;
  testJar?: boolean;
  blcVersionNumber?: BlcVersionNumber;
  quickLaunchServer?: string;
}

export interface LaunchClientCallbacks {
  // Receives JSON progress strings; see parseLaunchProgressEvent.
  progress: (json: string) => void;
  // Receives the final LAUNCH_STATUS_CODES value.
  result: (statusCode: number) => void;
}

export function planLaunchClientCall(input: LaunchClientInput, callbacks: LaunchClientCallbacks): LaunchMethodCall {
  return {
    methodName: 'launchClient',
    args: [
      input.version ?? '',
      input.optifine ?? false,
      input.betaJar ?? false,
      input.testJar ?? false,
      input.blcVersionNumber ?? DEFAULT_BLC_VERSION_NUMBER,
      callbacks.progress,
      callbacks.result,
      input.quickLaunchServer ?? '',
    ],
    callbackIndexes: [5, 6],
  };
}

export interface JarUpdateInput {
  uuid?: string;
  version: string;
  betaJar: boolean;
  testJar: boolean;
  blcVersionNumber?: BlcVersionNumber;
  optifine: boolean;
}

// module 65094 P. The 7th argument is the progress callback.
export function planCheckForJarUpdatesCall(input: JarUpdateInput, progress: (json: string) => void): LaunchMethodCall {
  return {
    methodName: 'checkForJarUpdates',
    args: [
      input.uuid ?? '',
      input.version,
      input.betaJar,
      input.testJar,
      input.blcVersionNumber ?? DEFAULT_BLC_VERSION_NUMBER,
      input.optifine,
      progress,
    ],
    callbackIndexes: [6],
  };
}

// module 65094 S: the third argument is the literal 4 from the bundle
// (semantics not statically recovered — observed as a concurrency/flag input).
export function planCheckForBackgroundJarUpdatesCall(
  uuid: string,
  targets: { mcVersion: string; insiderBuild: boolean; testBuild: boolean; optifine: boolean }[],
  progress: (json: string) => void,
): LaunchMethodCall {
  return {
    methodName: 'checkForBackgroundJarUpdates',
    args: [uuid ?? '', targets, 4, progress],
    callbackIndexes: [3],
  };
}

export interface OptifineInput {
  version: string;
  betaJar: boolean;
  testJar: boolean;
  blcVersionNumber?: BlcVersionNumber;
}

// module ~1652755: 0 means already installed (skip to launch), anything
// else starts the installOptifine flow.
export function planHasOptifineInstalledCall(input: OptifineInput, result: (code: number) => void): LaunchMethodCall {
  return {
    methodName: 'hasOptifineInstalled',
    args: [input.version, input.betaJar, input.testJar, input.blcVersionNumber ?? DEFAULT_BLC_VERSION_NUMBER, result],
    callbackIndexes: [4],
  };
}

export function planInstallOptifineCall(input: OptifineInput, progress: (json: string) => void): LaunchMethodCall {
  return {
    methodName: 'installOptifine',
    args: [input.version, input.betaJar, input.testJar, input.blcVersionNumber ?? DEFAULT_BLC_VERSION_NUMBER, progress],
    callbackIndexes: [4],
  };
}

// Optifine installer progress event types (module ~1652755); payloads carry
// percent and bytesPerSec.
export const OPTIFINE_PROGRESS_EVENT_TYPES = [
  'optifineDownloadPercentComplete',
  'optifineDownloadReceiveRate',
  'mojangJarDownloadPercentComplete',
  'mojangJarDownloadReceiveRate',
  'mojangJSONDownloadPercentComplete',
  'mojangJSONDownloadReceiveRate',
] as const;

// main.ce9e20dd.js: checkForJavaVersion(dataCallback, resultCallback).
// dataCallback receives the java version information payload; resultCallback
// receives 0 (up to date), -1 (check failed; the original promise rejects) or
// any other value (java update needed).
export function planCheckForJavaVersionCall(
  callbacks: { data: (info: unknown) => void; result: (code: number) => void },
): LaunchMethodCall {
  return {
    methodName: 'checkForJavaVersion',
    args: [callbacks.data, callbacks.result],
    callbackIndexes: [0, 1],
  };
}

export type JavaVersionCheckOutcome = { kind: 'up-to-date' } | { kind: 'update-needed' } | { kind: 'error' };

export function classifyJavaVersionCheck(resultCode: number): JavaVersionCheckOutcome {
  if (resultCode === 0) return { kind: 'up-to-date' };
  if (resultCode === -1) return { kind: 'error' };
  return { kind: 'update-needed' };
}

// Java download/extract failures (main.ce9e20dd.js, offset ~1946900);
// messages are the literal bundle strings.
export const JAVA_DOWNLOAD_ERRORS: Record<number, string> = {
  [-2]: 'Failed to download Java (-2).',
  [-3]: 'Failed to load 7z library (-3).',
  [-4]: 'Failed to create new directory for extracted archive (-4).',
  [-5]: 'Failed to get metadata from archive (-5).',
  [-6]: 'Failed to extract archive (-6).',
  [-7]: 'Failed to find the new javaw.exe after extracting (-7).',
  [-9]: 'Failed to update registry (could be caused from not running admin) (-9).',
  [-10]: 'Failed to delete archive (-10).',
  [-11]: 'Could not delete the files inside the JRE directory (-11).',
  [-12]: 'Could not delete the JRE directory (-12).',
};

// closeClient result handling (module 7643): 0/-1/-2 are quiet, -3 maps to
// "Minecraft failed to force quit.", anything else to the generic cancel
// error. The outer call additionally dispatches stopLaunch when the promise
// result is 0.
export const CLOSE_CLIENT_RESULTS = {
  OK: 0,
  OK_VARIANT_1: -1,
  OK_VARIANT_2: -2,
  FORCE_QUIT_FAILED: -3,
} as const;

export function planCloseClientCall(result: (code: number) => void): LaunchMethodCall {
  return {
    methodName: 'closeClient',
    args: [result],
    callbackIndexes: [0],
  };
}

// module ~1824527: custom jar hash input; the result callback receives a
// JSON string {err: number} (0 = applied).
export function planCustomJarVersionCall(hash: string, result: (json: string) => void): LaunchMethodCall {
  return {
    methodName: 'customJarVersion',
    args: [hash, result],
    callbackIndexes: [1],
  };
}

// app/background.js lines 1372-1387 (start-on-system-boot) and 1693-1707
// (--setlogin <value>): string values only, Windows only; the macOS path
// uses app.setLoginItemSettings({openAtLogin}) and never reaches the native
// module. Values observed from the renderer: "no" / "yes" / "minimized".
export function planLaunchBLCOnBootCall(value: string, result: (outcome: unknown) => void): LaunchMethodCall {
  return {
    methodName: 'launchBLCOnBoot',
    args: [value, result],
    callbackIndexes: [1],
  };
}

// Settings-surface calls that feed the pipeline (module 80434 startup push).
export function planSetMinecraftDirCall(path: string): LaunchMethodCall {
  return { methodName: 'setMinecraftDir', args: [path], callbackIndexes: [] };
}

export function planSetJavaDirCall(path: string, result: (code: number) => void): LaunchMethodCall {
  return { methodName: 'setJavaDir', args: [path, result], callbackIndexes: [1] };
}

export function planGetAvailableVersionsCall(callback: (json: string) => void): LaunchMethodCall {
  return { methodName: 'getAvailableVersions', args: [callback], callbackIndexes: [0] };
}

export function planSetAdditionalArgsCall(settings: AdditionalArgsSettings): LaunchMethodCall {
  return { methodName: 'setAdditionalArgs', args: buildSetAdditionalArgsArgs(settings), callbackIndexes: [] };
}

// Recovered launch order. Renderer startup (module 80434) pushes
// setAdditionalArgs, setMinecraftDir and setJavaDir once; the launch click
// (modules ~1936841 and ~1972737) re-pushes setAdditionalArgs, then runs
// checkForJarUpdates (unless the quick-launch flow skips it) and finally
// launchClient on jar-update completion (module 63016 b). The whole flow is
// skipped when the minecraft.stopLaunch store flag is set (module 24076 d).
export const LAUNCH_SEQUENCE = ['setAdditionalArgs', 'checkForJarUpdates', 'launchClient'] as const;

// Progress event payload shared by checkForJarUpdates / launchClient /
// installOptifine / checkForBackgroundJarUpdates: a JSON string with a `type`
// discriminator plus per-type fields (modules 65094 P/S, 63016, ~1652755).
export interface LaunchProgressEvent {
  type: string;
  percent?: number;
  name?: string;
  bytesPerSec?: number;
  mcVersion?: string;
  // extra_data.fileName identifies the jar being patched; handlers default
  // the display name to "BLClient.jar" when extra_data is missing.
  fileName?: string;
  extraData?: Record<string, unknown>;
}

export function parseLaunchProgressEvent(json: string): LaunchProgressEvent {
  const raw = JSON.parse(json) as Record<string, unknown>;
  const extraData = (raw.extra_data ?? undefined) as Record<string, unknown> | undefined;
  const fileName = extraData && typeof extraData.fileName === 'string' ? extraData.fileName : undefined;
  return {
    type: String(raw.type ?? ''),
    percent: typeof raw.percent === 'number' ? raw.percent : undefined,
    name: typeof raw.name === 'string' ? raw.name : undefined,
    bytesPerSec: typeof raw.bytesPerSec === 'number' ? raw.bytesPerSec : undefined,
    mcVersion: typeof raw.mcVersion === 'string' ? raw.mcVersion : undefined,
    fileName,
    extraData,
  };
}

// launchClient status codes (module 51401 XU).
export const LAUNCH_STATUS_CODES = {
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
} as const;

// Decision actions (module 51401 o1).
export const LAUNCH_DECISION_ACTIONS = {
  DO_NOTHING_SUCCESS: 'DO_NOTHING_SUCCESS',
  DO_NOTHING: 'DO_NOTHING',
  SHOW_ERROR_BOX: 'SHOW_ERROR_BOX',
  OPTIFINE_SCAN: 'OPTIFINE_SCAN',
  SHOW_OK_BOX: 'SHOW_OK_BOX',
  SHOW_LOGIN_MODAL: 'SHOW_LOGIN_MODAL',
  SHOW_BETA_ACCESS_BOX: 'SHOW_BETA_ACCESS_BOX',
  SHOW_RESTART_MODAL: 'SHOW_RESTART_MODAL',
} as const;

export type LaunchDecisionAction = (typeof LAUNCH_DECISION_ACTIONS)[keyof typeof LAUNCH_DECISION_ACTIONS];

// Decision table (module 4236). message is the i18n key into the module 51401
// DZ table (carried by name, not by translated string); NO_MAC_OS_X_BETA_ACCESS
// carries the literal "" message in the bundle, and unknown codes fall back to
// ERROR_UNKNOWN.
export interface LaunchDecision {
  statusCode: number;
  action: LaunchDecisionAction;
  message: string;
}

const ERROR_BOX_DECISIONS: Record<number, string> = {
  [LAUNCH_STATUS_CODES.CANT_CREATE_NATIVE_FOLDER]: 'CANT_CREATE_NATIVE_FOLDER',
  [LAUNCH_STATUS_CODES.CANT_PARSE_AND_DOWNLOAD_JSON]: 'CANT_PARSE_AND_DOWNLOAD_JSON',
  [LAUNCH_STATUS_CODES.CANT_MOVE_FILES]: 'CANT_MOVE_FILES',
  [LAUNCH_STATUS_CODES.CANT_BUILD_ARGUMENTS]: 'CANT_BUILD_ARGUMENTS',
  [LAUNCH_STATUS_CODES.MC_ALREADY_RUNNING]: 'MC_ALREADY_RUNNING',
  [LAUNCH_STATUS_CODES.CANT_CREATE_BLCLIENT_FOLDER]: 'CANT_CREATE_BLCLIENT_FOLDER',
  [LAUNCH_STATUS_CODES.UNKNOWN_ERROR]: 'UNKNOWN_ERROR',
  [LAUNCH_STATUS_CODES.PARA_CHECK_FAIL]: 'PARA_CHECK_FAIL',
  [LAUNCH_STATUS_CODES.LAUNCH_FAIL]: 'LAUNCH_FAIL',
  [LAUNCH_STATUS_CODES.JS_COULDNT_CALL_C]: 'JS_COULDNT_CALL_C',
  [LAUNCH_STATUS_CODES.USER_NEEDS_TO_RUN_MINECRAFT_ONCE]: 'USER_NEEDS_TO_RUN_MINECRAFT_ONCE',
  [LAUNCH_STATUS_CODES.CANT_CONTACT_OPTIFINE]: 'CANT_CONTACT_OPTIFINE',
  [LAUNCH_STATUS_CODES.BAC_RUNNING]: 'BAC_RUNNING',
  [LAUNCH_STATUS_CODES.NO_CLOSED_BETA_ACCESS]: 'NO_CLOSED_BETA_ACCESS',
  [LAUNCH_STATUS_CODES.INVALID_MC_VERSION]: 'INVALID_MC_VERSION',
  [LAUNCH_STATUS_CODES.BADLION_SERVERS_DOWN]: 'BADLION_SERVERS_DOWN',
};

const OK_BOX_DECISIONS: Record<number, string> = {
  [LAUNCH_STATUS_CODES.BANNED]: 'BANNED',
  [LAUNCH_STATUS_CODES.NOT_ENOUGH_MEMORY]: 'NOT_ENOUGH_MEMORY',
  [LAUNCH_STATUS_CODES.FAILED_TO_START_GRPC_SERVER]: 'FAILED_TO_START_GRPC_SERVER',
  [LAUNCH_STATUS_CODES.DOWNLOAD_DEPENDENCY_ISSUE]: 'DOWNLOAD_DEPENDENCY_ISSUE',
  [LAUNCH_STATUS_CODES.DELETE_DEPENDENCY_ISSUE]: 'DELETE_DEPENDENCY_ISSUE',
  [LAUNCH_STATUS_CODES.PROCESS_UNSUPPORTED_OS]: 'PROCESS_UNSUPPORTED_OS',
};

export function decideLaunchAction(statusCode: number): LaunchDecision {
  if (statusCode === LAUNCH_STATUS_CODES.SUCCESS) {
    return { statusCode, action: LAUNCH_DECISION_ACTIONS.DO_NOTHING_SUCCESS, message: '' };
  }
  if (statusCode === LAUNCH_STATUS_CODES.OPTIFINE_NOT_INSTALLED) {
    return { statusCode, action: LAUNCH_DECISION_ACTIONS.OPTIFINE_SCAN, message: '' };
  }
  if (statusCode === LAUNCH_STATUS_CODES.PROFILE_PARSING_ERROR) {
    return { statusCode, action: LAUNCH_DECISION_ACTIONS.SHOW_LOGIN_MODAL, message: 'PROFILE_PARSING_ERROR' };
  }
  if (statusCode === LAUNCH_STATUS_CODES.MISSING_TOKEN) {
    return { statusCode, action: LAUNCH_DECISION_ACTIONS.SHOW_LOGIN_MODAL, message: 'MISSING_TOKEN' };
  }
  if (statusCode === LAUNCH_STATUS_CODES.NO_MAC_OS_X_BETA_ACCESS) {
    return { statusCode, action: LAUNCH_DECISION_ACTIONS.SHOW_BETA_ACCESS_BOX, message: '' };
  }
  if (statusCode === LAUNCH_STATUS_CODES.JAVA_NOT_VERIFIED) {
    return { statusCode, action: LAUNCH_DECISION_ACTIONS.SHOW_RESTART_MODAL, message: 'JAVA_NOT_VERIFIED' };
  }
  if (statusCode === LAUNCH_STATUS_CODES.NO_GRAPHICS_DRIVER) {
    return { statusCode, action: LAUNCH_DECISION_ACTIONS.DO_NOTHING, message: '' };
  }
  if (statusCode in ERROR_BOX_DECISIONS) {
    return { statusCode, action: LAUNCH_DECISION_ACTIONS.SHOW_ERROR_BOX, message: ERROR_BOX_DECISIONS[statusCode] };
  }
  if (statusCode in OK_BOX_DECISIONS) {
    return { statusCode, action: LAUNCH_DECISION_ACTIONS.SHOW_OK_BOX, message: OK_BOX_DECISIONS[statusCode] };
  }
  return { statusCode, action: LAUNCH_DECISION_ACTIONS.SHOW_ERROR_BOX, message: 'ERROR_UNKNOWN' };
}

// quickLaunchServer values (module ~1972737).
export function buildQuickLaunchServer(kind: 'singleplayer' | 'multiplayer', value: string): string {
  return kind === 'singleplayer' ? `singleplayer:${value}` : `multiplayer:${value}`;
}
