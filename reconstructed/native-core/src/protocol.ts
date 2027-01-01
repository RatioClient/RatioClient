// Wire protocol between the launcher main process and the native-core child.
//
// Recovered from the original 4.5.12 app/child-process.js (child side) and
// app/background.js (main side). The field names below follow the
// reconstruction skeleton (reconstructed/launcher/src/native-client.ts and
// src/child-process.ts), which is the transport this host must be
// message-for-message compatible with.
//
// Request shape: identical in the original and the skeleton:
//   { functionName, args, callbackId, functionsToSend }
// functionsToSend lists the argument indexes the main process replaced with
// `null` placeholders (JSON IPC cannot carry functions); the child rebuilds a
// callback shim at every listed index.
//
// Reply mapping, skeleton field names against the original child-process.js
// send sites (verified against reference/asar/app/background.js lines
// 2372-2405 and reference/asar/app/child-process.js):
//
//   skeleton { type: 'native_result',  callbackId, result }
//     <- original { type: 'node_child_process_return_value', callback_id, value }
//   skeleton { type: 'native_error',   callbackId, error }
//     <- original { type: 'node_child_process_error', callback_id, error }
//   skeleton { type: 'native_callback', callbackId, index, args }
//     <- original { type: 'node_child_process_callback', callback_id, callback_index, callback_args }
//   { type: 'node_child_process_load', status, error? } is identical in both.
//
// The original main-process handler rejects with the literal string
// 'native function not found' on node_child_process_error and ignores the
// error payload; the skeleton rejects with new Error(String(msg.error)) and
// forwards the payload. This host targets the skeleton behavior.

export interface NativeRpcRequest {
  functionName: string;
  args: unknown[];
  callbackId: number;
  functionsToSend: number[];
}

export type LoadStatus = 'loaded' | 'error';

export interface NodeChildProcessLoadMessage {
  type: 'node_child_process_load';
  status: LoadStatus;
  error?: unknown;
}

export interface NativeResultMessage {
  type: 'native_result';
  callbackId: number;
  result: unknown;
}

export interface NativeErrorMessage {
  type: 'native_error';
  callbackId: number;
  error: unknown;
}

export interface NativeCallbackMessage {
  type: 'native_callback';
  callbackId: number;
  index: number;
  args: unknown[];
}

export type NativeReply =
  | NodeChildProcessLoadMessage
  | NativeResultMessage
  | NativeErrorMessage
  | NativeCallbackMessage;

// Delivery sink for replies. The forked child binds this to process.send;
// tests bind it to a capture array.
export type ReplySender = (message: NativeReply) => void;

// ---------------------------------------------------------------------------
// Recovered callback payload schemas (round 3).
//
// Transport recap, verified verbatim against the extracted 4.5.12 bundle:
// - child side: app/child-process.js:34-42 replaces every functionsToSend
//   argument with a shim that sends
//   { type: 'node_child_process_callback', callback_id, callback_index,
//     callback_args } (child-process.js:36).
// - main side: the handler at app/background.js:2395-2401 rehydrates the
//   dispatch positionally: callbacks.get(msg.callback_id).functions.get(
//   msg.callback_index)(...msg.callback_args). The functions map was built by
//   callNativeFunction (background.js:704-722) from the function-valued
//   arguments of the original launchApp.<name> call.
// - renderer relay: for invokeLaunchAppMethod calls the rehydrated callback
//   relays event.sender.send('launch-app-invoke-callback-response',
//   invocationHash, { index, callbackArgs }) (background.js:1273-1293) - the
//   same callback_args array reaches the renderer untouched.
//
// The schemas below pin what each recovered consumer reads from callback_args.
// They are documentation and test pins only: nothing here changes the wire
// messages above (the launcher skeleton and the e2e suite pin those field
// names, so every extension in this section is additive by construction).

// checkForJarUpdates / checkForBackgroundJarUpdates progress events
// (main.a563641a.js module 65094: progress head at offset 21097 primary /
// 14151 background; per-state field sets = STATE_PAYLOAD_SHAPES in
// jar-update.ts; machine cross-checked against module 34205, offset 1933080).
export interface JarUpdateProgressPayload {
  type: string;
  extra_data?: { fileName?: string };
  percent?: number;
  bytesPerSec?: number;
  name?: string;
}

// Background variant: every event additionally carries a TOP-LEVEL mcVersion
// (main.a563641a.js offset 14151: the renderer destructures {mcVersion}=t).
export interface BackgroundJarUpdateProgressPayload extends JarUpdateProgressPayload {
  mcVersion: string;
}

// launchClient progress events (module 63016 progress switch, offset 1649893;
// the result callback carries a status code from the module 51401 XU enum,
// offset 1639953).
export interface LaunchClientProgressPayload {
  type: string;
  percent?: number;
  name?: string;
  bytesPerSec?: number;
}

// installOptifine progress events (module 63016, event-type groups at offsets
// 1652822 / 1653411 / 1654000).
export interface OptifineProgressPayload {
  type: string;
  percent?: number;
  bytesPerSec?: number;
}

// checkForJavaVersion data events (main.ce9e20dd.js updatedMessage consumer,
// offset 1958632; extra_data.java carries "backup" | "alpha" | "alpha21").
export interface JavaVersionProgressPayload {
  type: string;
  percent?: number;
  extra_data?: { java?: string };
}

// customJarVersion result (module 7968, offset 1824492).
export interface CustomJarVersionResultPayload {
  err: number;
}

// getAvailableVersions result (module 34380, offsets 1994595 + 1995741;
// buildType values TEST/TEST3/INSIDER/INSIDER3/PRODUCTION/PRODUCTION3/
// PRODUCTION4).
export interface AvailableVersionEntry {
  version: string;
  buildType: string;
  latest?: boolean;
  displayName?: string;
}
export interface AvailableVersionsPayload {
  versions: AvailableVersionEntry[];
}

// messageBroker onData: only `event` is consumed main-side
// (background.js:148-167); every other field travels verbatim to
// webContents.send(obj.event, data) + nativeEventHandler.emit(obj.event, data).
export interface MessageBrokerEventData {
  event: string;
}

// Round 4 additions (additive typed extensions; existing shapes untouched).

// One alt/account profile. Field set provenance: the saveActiveAlt consumer
// rebuilds activeProfile as {uuid, userID, displayName, email, accessToken}
// (main.a563641a.js:1757039, module 41612); email/accessToken are omitted by
// the renderer's non-electron dummy profile (module 63293), so they are
// optional here.
export interface AltProfileEntry {
  uuid: string;
  userID: string;
  displayName: string;
  email?: string;
  accessToken?: string;
}

// getAlts result (callback index 0, both sites JSON.parse the payload):
// success shape { profiles, activeProfile } destructured at
// main.a563641a.js:1812919 (module 69672); the failure variant carries only
// { error: -3 } (no accounts -> mc-auth-modal), so `error` is optional.
export interface GetAltsPayload {
  profiles: AltProfileEntry[];
  activeProfile: AltProfileEntry;
  error?: number;
}

// saveActiveAlt (callback index 2) / removeAlt (callback index 1) result:
// JSON { success, error? } consumed via `t.success && !t.error`
// (main.a563641a.js:1757039 / :1759577, module 41612; :1816397 / :1818058,
// module 69672).
export interface AltResultPayload {
  success: boolean;
  error?: string;
}

// setStreamsCallback data: a JSON string whose parsed object carries
// streamsMessageId (background.js:236-253 routes by it); the resolved
// response object beyond that field is opaque and forwarded unparsed.
export interface StreamsCallbackPayload {
  streamsMessageId: string;
}

// Per-argument sketch of one recovered callback. Supported sketches:
//   'json:<InterfaceName>'            - a JSON string the consumer decodes;
//                                       `fields` lists the decoded top-level
//                                       field names and `nestedFields` maps a
//                                       container field to its exact field
//                                       names ('[]' suffix = each element of
//                                       an array field).
//   'integer'                         - a plain number (status/completion
//                                       codes).
//   'string' / 'string?'              - a raw string argument consumed
//                                       opaquely (registerAccount's optional
//                                       error enum string).
//   'object:Record<string,number>'    - a plain object with dynamic string
//                                       keys (the background jar-update done
//                                       callback's mcVersion -> code map).
export interface CallbackPayloadSchema {
  readonly method: string;
  readonly callbackIndex: number;
  readonly args: readonly string[];
  readonly fields?: readonly string[];
  readonly nestedFields?: Readonly<Record<string, readonly string[]>>;
  // Call-shape evidence: bundle file + byte offset (renderer bundles) or
  // line range (background.js / child-process.js).
  readonly evidence: readonly string[];
}

// Every callback payload schema recovered from the 4.5.12 bundle, per method
// and callback position. Renderer-side consumers were mined from the renderer
// bundles (byte offsets), main-side consumers from background.js (lines).
export const CALLBACK_PAYLOAD_SCHEMAS: readonly CallbackPayloadSchema[] = [
  {
    method: 'messageBroker',
    callbackIndex: 0,
    args: ['json:MessageBrokerEventData'],
    fields: ['event'],
    evidence: ['background.js:148-167 (onData JSON.parse; forwards obj.event + the raw string)'],
  },
  {
    method: 'setStreamsCallback',
    callbackIndex: 0,
    args: ['json:StreamsCallbackPayload'],
    fields: ['streamsMessageId'],
    evidence: [
      'background.js:198-209 (forwarded unparsed as receive-streams-message)',
      'background.js:236-253 (responseListener routes by streamsMessageId)',
    ],
  },
  {
    method: 'launchClient',
    callbackIndex: 5,
    args: ['json:LaunchClientProgressPayload'],
    fields: ['type', 'percent', 'name', 'bytesPerSec'],
    evidence: [
      'main.a563641a.js:1649893 (module 63016 progress switch)',
      'main.a563641a.js:1644672 (module 73952 invoke: progress is argument 5 of 8)',
    ],
  },
  {
    method: 'launchClient',
    callbackIndex: 6,
    args: ['integer'],
    evidence: [
      'main.a563641a.js:1639953 (module 51401 XU status-code enum)',
      'main.a563641a.js:1643860 (module 24076 wrapper consumes the status code)',
    ],
  },
  {
    method: 'installOptifine',
    callbackIndex: 4,
    args: ['json:OptifineProgressPayload'],
    fields: ['type', 'percent', 'bytesPerSec'],
    evidence: [
      'main.a563641a.js:1652732 (invoke: progress is argument 4 of 6)',
      'main.a563641a.js:1652822/1653411/1654000 (event-type groups optifine/mojangJar/mojangJSON)',
    ],
  },
  {
    method: 'installOptifine',
    callbackIndex: 5,
    args: ['integer'],
    evidence: ['main.a563641a.js:1654461 (done callback; only 0===o is consumed)'],
  },
  {
    method: 'hasOptifineInstalled',
    callbackIndex: 4,
    args: ['integer'],
    evidence: ['main.a563641a.js:1652230 (0===o -> optifine already installed)'],
  },
  {
    method: 'checkForJarUpdates',
    callbackIndex: 6,
    args: ['json:JarUpdateProgressPayload'],
    fields: ['type', 'extra_data', 'percent', 'bytesPerSec', 'name'],
    nestedFields: { extra_data: ['fileName'] },
    evidence: [
      'main.a563641a.js:21097 (module 65094 P progress head)',
      'main.a563641a.js:1933080 (module 34205 state map, machine order)',
    ],
  },
  {
    method: 'checkForJarUpdates',
    callbackIndex: 7,
    args: ['integer'],
    evidence: [
      'main.a563641a.js:27095-27930 (done switch: 0 -> done; -9/-13/-23/-25/-26/-27/-29/-31/-32/-33/-34/-36/default; string table module 50188)',
    ],
  },
  {
    method: 'checkForBackgroundJarUpdates',
    callbackIndex: 3,
    args: ['json:BackgroundJarUpdateProgressPayload'],
    fields: ['type', 'mcVersion', 'extra_data', 'percent', 'bytesPerSec', 'name'],
    nestedFields: { extra_data: ['fileName'] },
    evidence: [
      'main.a563641a.js:14151 (top-level mcVersion destructure)',
      'main.a563641a.js:14059 (invoke: progress is argument 3 of 5)',
    ],
  },
  {
    method: 'checkForBackgroundJarUpdates',
    callbackIndex: 4,
    args: ['object:Record<string,number>'],
    evidence: [
      'main.a563641a.js:20225 (done callback receives an object keyed by mcVersion; the renderer reads Object.keys/Object.values)',
    ],
  },
  {
    method: 'checkForJavaVersion',
    callbackIndex: 0,
    args: ['json:JavaVersionProgressPayload'],
    fields: ['type', 'percent', 'extra_data'],
    nestedFields: { extra_data: ['java'] },
    evidence: [
      'main.ce9e20dd.js:1958632 (updatedMessage consumer)',
      'main.ce9e20dd.js:1947225 (promise helper wires the data callback)',
    ],
  },
  {
    method: 'checkForJavaVersion',
    callbackIndex: 1,
    args: ['integer'],
    evidence: [
      'main.ce9e20dd.js:1947225-1947382 (0 -> resolve(false), -1 -> reject, other -> resolve(true))',
    ],
  },
  {
    method: 'closeClient',
    callbackIndex: 0,
    args: ['integer'],
    evidence: [
      'main.a563641a.js:11161 (module 7643: 0/-1/-2 quiet, -3 "Minecraft failed to force quit.", default unknown)',
    ],
  },
  {
    method: 'customJarVersion',
    callbackIndex: 1,
    args: ['json:CustomJarVersionResultPayload'],
    fields: ['err'],
    evidence: ['main.a563641a.js:1824492 (module 7968)'],
  },
  {
    method: 'getAvailableVersions',
    callbackIndex: 0,
    args: ['json:AvailableVersionsPayload'],
    fields: ['versions'],
    nestedFields: { 'versions[]': ['version', 'buildType', 'latest', 'displayName'] },
    evidence: [
      'main.a563641a.js:1994595 (module 34380 invoke)',
      'main.a563641a.js:1995741 (per-entry field access version/buildType/latest/displayName)',
    ],
  },
  {
    method: 'getAuthStatus',
    callbackIndex: 0,
    args: ['integer'],
    evidence: [
      'main.a563641a.js:1945607 (module 13716: 0/-11 handled, default -> mc-auth-modal)',
    ],
  },
  {
    method: 'validateSession',
    callbackIndex: 1,
    args: ['integer'],
    evidence: [
      'main.a563641a.js:2095062 (module 63293: 0 -> registerAccount, -1/-2, -11/-107, -108, -200, default)',
    ],
  },
  {
    method: 'registerAccount',
    callbackIndex: 2,
    args: ['integer', 'string?'],
    evidence: [
      'main.a563641a.js:2095187 (callback (code, err): 0/-5/-108; default switches on err: INVALID_DATA/INVALID_EMAIL/BLOCKED_EMAIL/EMAIL_ALREADY_IN_USE/ALREADY_ACTIVATED/EMAIL_SENDING_FAILED/ALREADY_REGISTERED)',
    ],
  },
  {
    method: 'submitLogs',
    callbackIndex: 0,
    args: ['integer', 'string'],
    evidence: [
      'main.a563641a.js:1655683 ((code, link): 0 -> /bug-report?link=<link>, else -> /bug-report)',
    ],
  },
  {
    method: 'setJavaDir',
    callbackIndex: 1,
    args: ['integer'],
    evidence: [
      'main.a563641a.js:1691802 (settings screen: 0/-1/-2/-3/-4)',
      'main.a563641a.js:7060 (module 80434 entrypoint pushes with a callback)',
    ],
  },
  // Round 4 additions.
  {
    method: 'getAlts',
    callbackIndex: 0,
    args: ['json:GetAltsPayload'],
    fields: ['profiles', 'activeProfile'],
    nestedFields: { 'profiles[]': ['uuid', 'userID', 'displayName', 'email', 'accessToken'] },
    evidence: [
      'main.a563641a.js:1812919 (module 69672: JSON.parse; {profiles, activeProfile} destructure; -3===t.error -> mc-auth-modal failure variant)',
      'main.a563641a.js:2094093 (module 63293 register screen consumes r.profiles)',
      'main.a563641a.js:1757039 (profile field set uuid/userID/displayName/email/accessToken)',
    ],
  },
  {
    method: 'saveActiveAlt',
    callbackIndex: 2,
    args: ['json:AltResultPayload'],
    fields: ['success', 'error'],
    evidence: [
      'main.a563641a.js:1757039 (module 41612: t.success && !t.error gate)',
      'main.a563641a.js:1816397 (module 69672: identical consumer)',
    ],
  },
  {
    method: 'removeAlt',
    callbackIndex: 1,
    args: ['json:AltResultPayload'],
    fields: ['success', 'error'],
    evidence: [
      'main.a563641a.js:1759577 (module 41612: t.success && !t.error gate)',
      'main.a563641a.js:1818058 (module 69672: identical consumer)',
    ],
  },
  {
    method: 'isAnticheatInstalled',
    callbackIndex: 0,
    args: ['integer'],
    evidence: [
      'main.a563641a.js:1732837 (module 7742: 0 === e -> bac-uninstallation-modal unless bac-uninstall-initiated)',
    ],
  },
  {
    method: 'uninstallAnticheat',
    callbackIndex: 0,
    args: ['integer'],
    evidence: [
      'main.a563641a.js:1734107 (module 7742: 2 in use, -2/1 pending machine restart, 0 done, default could-not-uninstall)',
    ],
  },
];

// Explicit rejections: callback positions whose payloads are genuinely opaque
// in the shipped bundle. Each records WHY no schema is claimed - never
// inventing one.
export interface RejectedCallbackPayload {
  readonly method: string;
  // -1 marks "no callback position exists at any recovered call site".
  readonly callbackIndex: number;
  readonly reason:
    | 'no-consumption'
    | 'forwarded-verbatim'
    | 'logging-only'
    | 'no-recovered-call-site';
  readonly evidence: readonly string[];
}

export const REJECTED_CALLBACK_PAYLOADS: readonly RejectedCallbackPayload[] = [
  {
    method: 'sendAnalyticStats',
    callbackIndex: 1,
    reason: 'no-consumption',
    evidence: ['background.js:1070-1072 (callback body is the comment "not doing anything atm")'],
  },
  {
    method: 'suicide',
    callbackIndex: 0,
    reason: 'no-consumption',
    evidence: ['background.js:1199-1204', 'background.js:1803-1807 (zero-argument post-quit sequences)'],
  },
  {
    method: 'sendScreenshot',
    callbackIndex: 1,
    reason: 'no-consumption',
    evidence: ['background.js:1896-1898', 'background.js:1904-1906 (ack bodies log or no-op; arity not statically recoverable)'],
  },
  {
    method: 'cancelMicrosoftOAuth',
    callbackIndex: 0,
    reason: 'no-consumption',
    evidence: ['background.js:2105-2107', 'background.js:2214-2216 (callback consumes nothing)'],
  },
  {
    method: 'launchBLCOnBoot',
    callbackIndex: 1,
    reason: 'logging-only',
    evidence: ['background.js:1372-1374', 'background.js:1700-1703 (logger only; argument type not statically determined)'],
  },
  {
    method: 'microsoftOAuth',
    callbackIndex: 1,
    reason: 'forwarded-verbatim',
    evidence: ['background.js:1966-1971 (data forwarded unparsed to microsoft-oauth-flow-end; no decode anywhere in the bundle)'],
  },
  {
    method: 'newMicrosoftOAuth',
    callbackIndex: 1,
    reason: 'forwarded-verbatim',
    evidence: ['background.js:1994-2000 (data forwarded unparsed to microsoft-new-oauth-flow-end-with-info)'],
  },
  {
    method: 'messageBroker',
    callbackIndex: 1,
    reason: 'no-consumption',
    evidence: ['background.js:167 (onEnd is a positional noop; trigger semantics not recovered)'],
  },
  {
    method: 'setMinecraftDir',
    callbackIndex: -1,
    reason: 'no-recovered-call-site',
    evidence: [
      'main.a563641a.js:7060 (module 80434 entrypoint)',
      'main.a563641a.js:1691487 (settings call site passes no callback)',
    ],
  },
  // Round 4 additions.
  {
    method: 'restartMachine',
    callbackIndex: 0,
    reason: 'no-consumption',
    evidence: [
      'main.a563641a.js:1999098 (module 98285: invokeLaunchAppMethod("restartMachine", ()=>{}) - empty ack callback, resolved value ignored)',
    ],
  },
  {
    method: 'setJWT',
    callbackIndex: 1,
    reason: 'forwarded-verbatim',
    evidence: [
      'preload.js:316-321 (success forwarded unparsed to backend-auth-state-complete and the invoke promise; no decode anywhere)',
    ],
  },
];


// ---------------------------------------------------------------------------
// Typed protocol constants from the native-callbacks callback-schema lane
// (branch tip 240469a0, "reconcile both implementations, fix renderer callback
// indexes, port -27 and switch-only label findings").
//
// The lane carried a second schema model (CallbackSchemaEntry /
// CALL_PAYLOAD_SCHEMAS) alongside these machine-readable enumerations; that
// model stays on the lane, and the canonical catalog above remains the
// pinning surface here. The literals below are preserved additively because
// they capture values the catalog only quotes in prose: the launchClient
// status-code enum (including the -27 JAVA_NOT_VERIFIED code the round
// ported), the exact progress-switch case labels, the registerAccount error
// enum, and the consumed return-value shapes. Interfaces that collide with
// this module's shapes (GetAltsPayload, AltResultPayload,
// CustomJarVersionResultPayload, AvailableVersionsPayload,
// JavaVersionProgressPayload) were not ported - the existing definitions
// stay authoritative.

// --- Enumerations recovered with the bundle's own identifier names ----------

// registerAccount's second callback argument: dispatched only when the first
// argument (integer code) hits the renderer's default branch. 7 string values
// + default ("An unknown error occurred..."):
// main.a563641a.js @2095164 (registerAccount switch on r).
export const REGISTER_ACCOUNT_ERROR_STRINGS = [
  'INVALID_DATA',
  'INVALID_EMAIL',
  'BLOCKED_EMAIL',
  'EMAIL_ALREADY_IN_USE',
  'ALREADY_ACTIVATED',
  'EMAIL_SENDING_FAILED',
  'ALREADY_REGISTERED',
] as const;
export type RegisterAccountErrorString = (typeof REGISTER_ACCOUNT_ERROR_STRINGS)[number];

// launchClient's done-callback status code (callback index 6): the bundle's
// own numeric enum, module 51401 (main.a563641a.js @1639918). The renderer
// maps codes to UI actions in module 4236 (@1645100) - e.g.
// OPTIFINE_NOT_INSTALLED -> OPTIFINE_SCAN, PROFILE_PARSING_ERROR/MISSING_TOKEN
// -> SHOW_LOGIN_MODAL, NO_MAC_OS_X_BETA_ACCESS -> SHOW_BETA_ACCESS_BOX,
// JAVA_NOT_VERIFIED -> SHOW_RESTART_MODAL, NO_GRAPHICS_DRIVER -> DO_NOTHING.
export const LAUNCH_CLIENT_STATUS_CODES = {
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
export type LaunchClientStatusCode = (typeof LAUNCH_CLIENT_STATUS_CODES)[keyof typeof LAUNCH_CLIENT_STATUS_CODES];

// launchClient progress callback (index 5): every `case"<state>"` label of
// module 63016's progress switch (main.a563641a.js @1651300 region), verbatim.
export const LAUNCH_CLIENT_PROGRESS_STATES = [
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
] as const;
export type LaunchClientProgressState = (typeof LAUNCH_CLIENT_PROGRESS_STATES)[number];

// installOptifine progress callback (index 4): the case labels of the switch
// consuming its JSON progress payload (main.a563641a.js @1652732 region).
export const INSTALL_OPTIFINE_PROGRESS_STATES = [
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
] as const;
export type InstallOptifineProgressState = (typeof INSTALL_OPTIFINE_PROGRESS_STATES)[number];

// checkForJavaVersion progress callback (index 1): the state names of the
// renderer's updatedMessage handler (main.ce9e20dd.js @1959104 region; the
// handler reads type, percent and extra_data.java with values
// "backup" | "alpha" | "alpha21").
export const CHECK_FOR_JAVA_VERSION_PROGRESS_STATES = [
  'checkingJavaFiles',
  'creatingPath',
  'installingJava',
  'verifyingJava',
  'buildCache',
] as const;
export type CheckForJavaVersionProgressState = (typeof CHECK_FOR_JAVA_VERSION_PROGRESS_STATES)[number];

// --- Consumed return-value shapes -------------------------------------------
//
// The original child reports the synchronous return value as
// node_child_process_return_value (child-process.js:44-45). Only some
// consumers read it; the rest are floating promises with no recoverable
// schema (not catalogued).

export interface ReturnValueSchemaEntry {
  readonly functionName: string;
  readonly kind: 'integer' | 'boolean' | 'string' | 'number' | 'object' | 'opaque';
  /** Object shapes only; dotted paths for nested fields. */
  readonly fields: readonly string[];
  readonly evidence: string;
}

export const RETURN_VALUE_SHAPES: readonly ReturnValueSchemaEntry[] = [
  {
    functionName: 'setStreamsCallback',
    kind: 'integer',
    fields: [],
    evidence: 'background.js:198-218 (=== SUCCESS_CODE 0 registers; else error log) + :227-229 (requests blocked until registered)',
  },
  {
    functionName: 'sendStreamsMessage',
    kind: 'integer',
    fields: [],
    evidence: 'background.js:264-289 (0 / SEND_MESSAGE_ERROR_CODES -1..-6, UNKNOWN_ERROR fallback)',
  },
  {
    functionName: 'closeClient',
    kind: 'integer',
    fields: [],
    evidence: 'main.a563641a.js @11215 (promise value compared === 0 to dispatch client-open state)',
  },
  {
    functionName: 'getOperatingSystemInfo',
    kind: 'object',
    fields: ['64bit', 'operating_system'],
    evidence: 'main.a563641a.js module 80344 @2166060 ({"64bit":!1,operating_system:""} reducer shape; substring-matched)',
  },
  {
    functionName: 'openPathSelector',
    kind: 'object',
    fields: ['errorcode', 'path', 'javaPath'],
    evidence: 'main.a563641a.js @1690083 + @1690652 (e.errorcode 0/1/2; e.javaPath override; e.path)',
  },
  {
    functionName: 'getDesktopDimensions',
    kind: 'object',
    fields: ['width', 'height'],
    evidence: 'main.a563641a.js @2058651 (fallback {width:1200,height:1e3})',
  },
  {
    functionName: 'getMaxMemory',
    kind: 'number',
    fields: [],
    evidence: 'main.a563641a.js @2058107 (fallback ||9999)',
  },
  {
    functionName: 'getDefaultMemory',
    kind: 'number',
    fields: [],
    evidence: 'main.a563641a.js @2058107 region (fallback ||1024)',
  },
  {
    functionName: 'getMinecraftDir',
    kind: 'string',
    fields: [],
    evidence: 'main.a563641a.js @2058107 region (fallback || jsonStorage client_mc_path || "")',
  },
  {
    functionName: 'getJavaDir',
    kind: 'string',
    fields: [],
    evidence: 'main.a563641a.js @2058107 region (fallback || jsonStorage client_java_path || "")',
  },
  {
    functionName: 'getDefaultMinecraftDir',
    kind: 'string',
    fields: [],
    evidence: 'main.a563641a.js @2058107 region (fallback || "")',
  },
  {
    functionName: 'getDefaultJavaDir',
    kind: 'string',
    fields: [],
    evidence: 'main.a563641a.js @2058107 region (fallback || "")',
  },
  {
    functionName: 'isClientOpen',
    kind: 'boolean',
    fields: [],
    evidence: 'main.a563641a.js @1652043 region (awaited in if)',
  },
  {
    functionName: 'isBLCLaunchedOnBoot',
    kind: 'boolean',
    fields: [],
    evidence: 'main.a563641a.js @2059739 (fallback ||!1)',
  },
  {
    functionName: 'launchClient',
    kind: 'opaque',
    fields: [],
    evidence:
      'REJECTION: the promise resolution value is never consumed in the shipped renderer; the launch status code travels on the done callback (index 6). Do not type the promise value as the statusCode.',
  },
];

// Typed callback_args tuples and the lane-unique payload surfaces, ported
// from the same lane round; name-colliding payload interfaces stay on the
// integration side (defined above).

export type GetAuthStatusCallbackArgs = [statusCode: number];
export type ValidateSessionCallbackArgs = [code: number];
export type RegisterAccountCallbackArgs = [code: number, errString: RegisterAccountErrorString];
export type SubmitLogsCallbackArgs = [code: number, link: string];
export type SetJavaDirCallbackArgs = [code: number];
export type CloseClientCallbackArgs = [code: number];
export type DoneCodeCallbackArgs = [code: number];

// json-string payload interfaces. Field presence mirrors the consumer: fields
// the renderer reads are declared; everything else stays passthrough.

// saveActiveAlt (@1757039) and removeAlt (@1759577): `t.success && !t.error`
// gates the success path; both fields are read only for truthiness.



// getOperatingSystemInfo promise resolution; consumed by the
// SET_OPERATING_SYSTEM reducer (module 80344, @2166060): operating_system is
// substring-matched against "Windows" / "Mac OS"; the key "64bit" is literal
// (quoted key in the bundle's own default object {"64bit":!1,operating_system:""}).
export interface OperatingSystemInfoPayload {
  '64bit'?: boolean;
  operating_system?: string;
}

export interface PathSelectorPayload {
  /** 0 ok, 1 invalid characters (javaPath overrides), 2 cancelled; falsy object = cancel. */
  errorcode?: number;
  path?: string;
  javaPath?: string;
}

export interface DesktopDimensionsPayload {
  width?: number;
  height?: number;
}


// installOptifine progress payload (percent/bytesPerSec read per state).

// launchClient progress payload (same shape family as the jar-update events).
