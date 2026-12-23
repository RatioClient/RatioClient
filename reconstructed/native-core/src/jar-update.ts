// checkForJarUpdates + checkForBackgroundJarUpdates reconstruction.
//
// Recovered sources (reference/asar/app/static/js/main.a563641a.js):
// - webpack module 34205: the raw patcher state -> UI phase map. Object key
//   order is the recovered machine order; `a = Object.keys(o)` sliced into
//   9 phases (2+3+6+24+4+5+2+7+1 = 54, matches reconnaissance/RENDERER.md).
// - The primary call site: invokeLaunchAppMethod('checkForJarUpdates',
//   uuid, v1..v5, onData, onDone) - six value arguments, then the data
//   callback, then the done callback. The data-callback switch reads every
//   progress field from the TOP LEVEL of the parsed JSON:
//   {percent:()=>t.percent}, {bytesPerSecond:()=>(0,p.z)(t.bytesPerSec)},
//   {name:()=>t.name}. extra_data contributes only extra_data.fileName
//   (let a='BLClient.jar'; r&&(a=r.fileName)), consumed by the fileName
//   template slots. Evidence-checked payload shape:
//     { type, extra_data?: { fileName? }, percent?, bytesPerSec?, name? }
//   Per-state field sets were catalogued from the primary switch's case
//   groups (see STATE_PAYLOAD_SHAPES below).
// - The background call site (see jar-update-background.ts): versions array
//   plus a top-level mcVersion on every event and a done callback that
//   receives an OBJECT keyed by mcVersion.
// - 'checkBLJarHashProgress' appears as a primary-switch case label grouped
//   with the hash states ('Hashing jar {percent}...', main.a563641a.js offset
//   25309 primary / 18316 background) but is NOT a 34205 machine key: an
//   observed emission alias, documented here, not part of the ordered walk.
// - Two further switch-only case labels sit outside the 34205 machine:
//   'unzipBadlionAssetsReceiveRate' (offsets 22891 primary / 15898 background,
//   percent group) and 'fetchingUpdateInformation' (offset 20003, background
//   switch only, no fields). Neither is a machine key and neither is emitted.
//
// NOT-RECONSTRUCTED (deliberately absent; do not add without evidence):
// - patching-server contact, download pipelines, jar/asset file layout and
//   hash logic (the contactingPatchingServer / hashing / zip / patch states
//   are emitted as progress events only),
// - the semantics of the six value arguments beyond arg 0 being a uuid string
//   passed through by the renderer (the call site sends `e || ""` there),
// - the native return value of checkForJarUpdates and the real callback
//   timing. This host returns undefined immediately and streams the state
//   walk on the event loop; completion is reported through the recovered
//   done-callback protocol only.

import { LaunchAppFunction } from './registry';

// Raw patcher state in recovered order (module 34205 key order) with its UI
// phase identifier. `updateDone` maps to the `completed` phase. The
// `patchFiles` phase carries repeated:3 in module 34205 (unencoded detail).
export interface JarUpdateState {
  readonly name: string;
  readonly phase: string;
}

export const JAR_UPDATE_STATES: readonly JarUpdateState[] = [
  { name: 'baseCheck', phase: 'baseCheck' },
  { name: 'cancellingBackgroundPatching', phase: 'baseCheck' },
  { name: 'hashMojangJarHashProgress', phase: 'checkingVersion' },
  { name: 'jarHashProgress', phase: 'checkingVersion' },
  { name: 'checkTargetJarHashProgress', phase: 'checkingVersion' },
  { name: 'contactingPatchingServer', phase: 'prepareForUpdate' },
  { name: 'readingPatchData', phase: 'prepareForUpdate' },
  { name: 'checkingJSON', phase: 'prepareForUpdate' },
  { name: 'creatingDirectory', phase: 'prepareForUpdate' },
  { name: 'creatingPatchingDirectory', phase: 'prepareForUpdate' },
  { name: 'writingJsonFile', phase: 'prepareForUpdate' },
  { name: 'scanningBadlionAssets', phase: 'badlionAssets' },
  { name: 'readingBadlionAssetsJson', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsJson', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsJsonDownloadReceiveRate', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsJsonDownloadPercentComplete', phase: 'badlionAssets' },
  { name: 'readingCache', phase: 'badlionAssets' },
  { name: 'loadingCache', phase: 'badlionAssets' },
  { name: 'cleanupOldFiles', phase: 'badlionAssets' },
  { name: 'checkingCache', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssets', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsDownloadReceiveRate', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsDownloadPercentComplete', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsZipDownloadReceiveRate', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetsZipDownloadPercentComplete', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetPatch', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetPatchDownloadReceiveRate', phase: 'badlionAssets' },
  { name: 'downloadBadlionAssetPatchDownloadPercentComplete', phase: 'badlionAssets' },
  { name: 'patchBadlionAssetFile', phase: 'badlionAssets' },
  { name: 'unzipBadlionAssetsPercentComplete', phase: 'badlionAssets' },
  { name: 'deletingBadlionAssetsZipFile', phase: 'badlionAssets' },
  { name: 'downloadIndividualBadlionAssets', phase: 'badlionAssets' },
  { name: 'buildingCache', phase: 'badlionAssets' },
  { name: 'buildCache', phase: 'badlionAssets' },
  { name: 'writingCache', phase: 'badlionAssets' },
  { name: 'parsingDependencies', phase: 'downloadMcDependencies' },
  { name: 'dependencyDownloadReceiveRate', phase: 'downloadMcDependencies' },
  { name: 'dependencyDownloadPercentComplete', phase: 'downloadMcDependencies' },
  { name: 'checkNativeDependency', phase: 'downloadMcDependencies' },
  { name: 'assetsDownloadReceiveRate', phase: 'downloadGameAssets' },
  { name: 'assetsDownloadPercentComplete', phase: 'downloadGameAssets' },
  { name: 'parsingAssets', phase: 'downloadGameAssets' },
  { name: 'checkAssets', phase: 'downloadGameAssets' },
  { name: 'downloadAssets', phase: 'downloadGameAssets' },
  { name: 'patchDownloadDownloadReceiveRate', phase: 'downloadPatch' },
  { name: 'patchDownloadDownloadPercentComplete', phase: 'downloadPatch' },
  { name: 'patchDataProgress', phase: 'patchFiles' },
  { name: 'loadOriginalJarProgress', phase: 'patchFiles' },
  { name: 'patchFilesProgress', phase: 'patchFiles' },
  { name: 'copyJarProgress', phase: 'patchFiles' },
  { name: 'addFilesProgress', phase: 'patchFiles' },
  { name: 'verifyJar', phase: 'patchFiles' },
  { name: 'writeJarPercentComplete', phase: 'patchFiles' },
  { name: 'updateDone', phase: 'completed' },
];

// Progress event the renderer handles before the patcher states: opens the
// jar-patcher panel and drives the patch-preparation UI
// (reconnaissance/RENDERER.md, jar-update callback protocol).
export const JAR_UPDATE_FOUND_EVENT = 'updateFound';
// Handled by both call-site switches (`case 'assetsUpdateFound'` dispatches
// the assets-mode flag); its trigger conditions are not statically
// recoverable, so it is not emitted.
export const JAR_UPDATE_ASSETS_FOUND_EVENT = 'assetsUpdateFound';

// Completion code protocol: 0 is success. Nonzero codes route to distinct
// renderer behaviors; statically verified against the done-callback switch
// (main.a563641a.js module 65094 P, offsets 27095-27930; string table module
// 50188 at offset 27932):
//   -9, -13, -26 -> "Error checking for jar updates. Check your internet
//                    connection and any firewall software you have installed."
//   -23           -> Minecraft version not available anymore (code appended)
//   -25           -> version still in development
//   -27           -> dispatches the Minecraft-update countdown starter
//                    (module 69448 Qg, offset 2161955: mcInProgress + auto-
//                    restart modal) - NOT an assets error
//   -29           -> assets update failure (.minecraft/assets/blclient), code
//                    appended
//   -31           -> beta-access modal
//   -32           -> offline-mode modal with retry callback
//   -33           -> "This version of Windows is unsupported..." (Windows
//                    10/11 required) - NOT "client already open"; the
//                    already-open text (module 50188 `og`) belongs to the
//                    isClientOpen pre-launch guard (offset 1652067)
//   -34           -> "Your computer is too old to run Minecraft 1.17+..."
//   -36           -> silent return
//   default       -> generic "Error updating jar." with the code appended
// The done callback always renders the "Update done."/updateDone phase before
// switching on the code (offset 27095). This reconstruction always completes
// successfully.
export const JAR_UPDATE_SUCCESS_CODE = 0;

// Per-state payload field sets, catalogued from the primary data-callback
// switch's case groups. Every progress field is TOP-LEVEL on the parsed JSON
// event; `fileName: true` means the state's UI template slot is fed from
// extra_data.fileName (renderer falls back to its own 'BLClient.jar'
// constant when absent). States missing from this map emit type only.
export interface JarUpdatePayloadShape {
  readonly percent?: boolean;
  readonly bytesPerSec?: boolean;
  readonly name?: boolean;
  readonly fileName?: boolean;
}

export const STATE_PAYLOAD_SHAPES: Record<string, JarUpdatePayloadShape> = {
  // 'Hashing jar {percent}...' group (checkBLJarHashProgress shares this
  // case but is not a 34205 machine key - see header)
  hashMojangJarHashProgress: { percent: true },
  jarHashProgress: { percent: true },
  checkTargetJarHashProgress: { percent: true },
  // percent-only states
  checkingCache: { percent: true },
  downloadIndividualBadlionAssets: { percent: true },
  checkAssets: { percent: true },
  downloadAssets: { percent: true },
  buildCache: { percent: true },
  unzipBadlionAssetsPercentComplete: { percent: true },
  // percent + fileName (extra_data) states
  patchDataProgress: { percent: true, fileName: true },
  loadOriginalJarProgress: { percent: true, fileName: true },
  copyJarProgress: { percent: true, fileName: true },
  patchFilesProgress: { percent: true, fileName: true },
  addFilesProgress: { percent: true, fileName: true },
  writeJarPercentComplete: { percent: true, fileName: true },
  // name-only states
  checkNativeDependency: { name: true },
  patchBadlionAssetFile: { name: true },
  // percent + bytesPerSec states
  downloadBadlionAssetsJson: { percent: true, bytesPerSec: true },
  downloadBadlionAssetsJsonDownloadReceiveRate: { percent: true, bytesPerSec: true },
  downloadBadlionAssetsJsonDownloadPercentComplete: { percent: true, bytesPerSec: true },
  downloadBadlionAssetsZipDownloadReceiveRate: { percent: true, bytesPerSec: true },
  downloadBadlionAssetsZipDownloadPercentComplete: { percent: true, bytesPerSec: true },
  patchDownloadDownloadReceiveRate: { percent: true, bytesPerSec: true },
  patchDownloadDownloadPercentComplete: { percent: true, bytesPerSec: true },
  // name + percent + bytesPerSec states
  dependencyDownloadReceiveRate: { name: true, percent: true, bytesPerSec: true },
  dependencyDownloadPercentComplete: { name: true, percent: true, bytesPerSec: true },
  assetsDownloadReceiveRate: { name: true, percent: true, bytesPerSec: true },
  assetsDownloadPercentComplete: { name: true, percent: true, bytesPerSec: true },
  downloadBadlionAssets: { name: true, percent: true, bytesPerSec: true },
  downloadBadlionAssetsDownloadReceiveRate: { name: true, percent: true, bytesPerSec: true },
  downloadBadlionAssetsDownloadPercentComplete: { name: true, percent: true, bytesPerSec: true },
  downloadBadlionAssetPatch: { name: true, percent: true, bytesPerSec: true },
  downloadBadlionAssetPatchDownloadReceiveRate: { name: true, percent: true, bytesPerSec: true },
  downloadBadlionAssetPatchDownloadPercentComplete: { name: true, percent: true, bytesPerSec: true },
  // fileName (extra_data) only
  verifyJar: { fileName: true },
  // The updateFound case reads no fields; the fileName payload is a
  // placeholder consistent with the renderer's own fallback constant.
  updateFound: { fileName: true },
  // Switch-only labels (not 34205 machine keys, never emitted by this host):
  // the renderer's data-callback switch handles them, so the payloads they
  // would carry are documented from the case groups.
  unzipBadlionAssetsReceiveRate: { percent: true },
  fetchingUpdateInformation: {},
};

// extra_data.fileName placeholder: the renderer's own fallback constant for a
// missing extra_data.fileName.
const PLACEHOLDER_FILE_NAME = 'BLClient.jar';
const PLACEHOLDER_ASSET_NAME = '';
const PLACEHOLDER_BYTES_PER_SEC = 0;

// Placeholder percent: a monotonic whole-run progression. The real per-state
// percentages come from the native patcher (not statically recoverable).
function placeholderPercent(stateIndex: number): number {
  return Math.round(((stateIndex + 1) / JAR_UPDATE_STATES.length) * 100);
}

// Builds one wire event: { type, extra_data?, percent?, bytesPerSec?, name? }
// with mcVersion added for the background variant (every background event
// carries it top-level; the primary events do not).
function buildEventPayload(type: string, stateIndex: number, mcVersion?: string): string {
  const payload: Record<string, unknown> = { type };
  const shape = STATE_PAYLOAD_SHAPES[type];
  if (shape?.fileName) {
    payload.extra_data = { fileName: PLACEHOLDER_FILE_NAME };
  }
  if (shape?.percent) {
    payload.percent = placeholderPercent(stateIndex);
  }
  if (shape?.bytesPerSec) {
    payload.bytesPerSec = PLACEHOLDER_BYTES_PER_SEC;
  }
  if (shape?.name) {
    payload.name = PLACEHOLDER_ASSET_NAME;
  }
  if (mcVersion !== undefined) {
    payload.mcVersion = mcVersion;
  }
  return JSON.stringify(payload);
}

// Runs the recovered state machine for one version: emits updateFound
// (synchronously, as the native call would invoke its callback during
// execution), then walks the 54 raw states in recovered order on the event
// loop, then reports the completion code through the done callback.
// Event-loop scheduling is a host artifact; the real pacing comes from the
// native patcher and is not reconstructed. mcVersion attaches the
// background variant's top-level field to every event.
export function runJarUpdateWalk(
  onData: JarUpdateDataCallback,
  onDone: JarUpdateDoneCallback,
  mcVersion?: string,
): void {
  onData(buildEventPayload(JAR_UPDATE_FOUND_EVENT, -1, mcVersion));

  const walkState = (stateIndex: number): void => {
    if (stateIndex >= JAR_UPDATE_STATES.length) {
      onDone(JAR_UPDATE_SUCCESS_CODE);
      return;
    }
    const state = JAR_UPDATE_STATES[stateIndex];
    onData(buildEventPayload(state.name, stateIndex, mcVersion));
    setImmediate(() => walkState(stateIndex + 1));
  };
  setImmediate(() => walkState(0));
}

// Call layout: six value arguments, then the data callback, then the done
// callback. The value-argument semantics are not reconstructed; they are
// validated defensively (present, not a function; uuid is a string because
// the renderer sends `e || ""` there) and otherwise passed through untouched.
export const CHECK_FOR_JAR_UPDATES_VALUE_ARGS = 6;
export const CHECK_FOR_JAR_UPDATES_DATA_CALLBACK_INDEX = 6;
export const CHECK_FOR_JAR_UPDATES_DONE_CALLBACK_INDEX = 7;

export type JarUpdateDataCallback = (payload: string) => void;
export type JarUpdateDoneCallback = (code: number) => void;

interface ValidatedJarUpdateArgs {
  valueArgs: unknown[];
  onData: JarUpdateDataCallback;
  onDone: JarUpdateDoneCallback;
}

function validateCheckForJarUpdatesArgs(args: unknown[]): ValidatedJarUpdateArgs {
  const expected = CHECK_FOR_JAR_UPDATES_DONE_CALLBACK_INDEX + 1;
  if (args.length !== expected) {
    throw new Error(
      `checkForJarUpdates: expected ${expected} arguments (6 value arguments + data callback + done callback), received ${args.length}`,
    );
  }
  if (typeof args[0] !== 'string') {
    throw new Error('checkForJarUpdates: argument 0 (uuid) must be a string');
  }
  for (let index = 1; index < CHECK_FOR_JAR_UPDATES_VALUE_ARGS; index += 1) {
    const value = args[index];
    if (value === undefined || typeof value === 'function') {
      throw new Error(
        `checkForJarUpdates: argument ${index} must be a value argument (semantics not reconstructed; shape validated only)`,
      );
    }
  }
  if (typeof args[CHECK_FOR_JAR_UPDATES_DATA_CALLBACK_INDEX] !== 'function') {
    throw new Error('checkForJarUpdates: argument 6 must be the progress data callback');
  }
  if (typeof args[CHECK_FOR_JAR_UPDATES_DONE_CALLBACK_INDEX] !== 'function') {
    throw new Error('checkForJarUpdates: argument 7 must be the completion code callback');
  }
  return {
    valueArgs: args.slice(0, CHECK_FOR_JAR_UPDATES_VALUE_ARGS),
    onData: args[CHECK_FOR_JAR_UPDATES_DATA_CALLBACK_INDEX] as JarUpdateDataCallback,
    onDone: args[CHECK_FOR_JAR_UPDATES_DONE_CALLBACK_INDEX] as JarUpdateDoneCallback,
  };
}

export function reconstructCheckForJarUpdates(): LaunchAppFunction {
  return (...args: unknown[]) => {
    const { onData, onDone } = validateCheckForJarUpdatesArgs(args);
    runJarUpdateWalk(onData, onDone);
    // Native return value not statically recoverable; the renderer consumes
    // the done callback, not the invoke response.
    return undefined;
  };
}
