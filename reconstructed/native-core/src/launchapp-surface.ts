// Round 4 — launchApp surface sweep: recovered per-name wire contracts and
// the js-determined command implementations.
//
// Every launchApp name the shipped 4.5.12 bundle can invoke is pinned by a
// call-shape record below: total argument count, per-position value-argument
// kinds, callback positions, and the bundle evidence. The table drives
// 1. the wire-shape validation every native-boundary stub performs BEFORE
//    throwing its honest `not reconstructed: <name>` error (the wire contract
//    is recovered even where the behavior is not), and
// 2. the js-determined commands implemented at the bottom of this file
//    (behavior fully provable from renderer-side evidence).
//
// Evidence sources, all verified in this workspace:
// - reference/asar/app/background.js (main-process direct launchApp calls,
//   lines) — the background names' shapes.
// - reference/asar/app/static/js/main.a563641a.js (renderer bundle, byte
//   offsets) — the renderer names' shapes via the invokeLaunchAppMethod
//   relay. A call site `invokeLaunchAppMethod("<name>", a, b, fn)` means:
//   arity 3, callback placeholder at index 2 (functions become the literal
//   '__invokeLaunchAppMethod__callback__' at preload.js:183 and are rebuilt
//   as relays at background.js:1283-1285).
// - reference/asar/app/preload.js (lines) — the preload's own relay users
//   (suicide at 228, setJWT at 317).

import { existsSync, readFileSync, statSync } from 'node:fs';
import { dirname, join } from 'node:path';
import { LaunchAppFunction } from './registry';
import { BackgroundWalkController } from './jar-update-background';

// Recovered value-argument kinds. 'json-string' is a string the receiver
// JSON.parses (only typeof is validated: the parsed field shapes belong to
// the callback-payload catalog, not the argument wire).
export type LaunchAppArgKind = 'string' | 'boolean' | 'number' | 'json-string';

export interface LaunchAppCallShape {
  readonly name: string;
  readonly arity: number;
  /** Recovered value-argument positions -> kinds. Callback positions excluded. */
  readonly valueArgs: Readonly<Record<number, LaunchAppArgKind>>;
  /** Recovered callback positions (rebuilt as shims by the child host). */
  readonly callbackIndexes: readonly number[];
  readonly evidence: readonly string[];
}

// The complete recovered call-shape table for the 33 native-boundary stubs
// and the 5 implemented commands. checkForJarUpdates /
// checkForBackgroundJarUpdates keep their dedicated validators
// (jar-update.ts / jar-update-background.ts); the streams/OAuth surfaces
// validate inside their modules.
export const LAUNCHAPP_CALL_SHAPES: readonly LaunchAppCallShape[] = [
  // --- implemented commands (js-determined) ---
  {
    name: 'setAdditionalArgs',
    arity: 12,
    valueArgs: {
      0: 'string',    // `-Xmx${memory}M` or ""
      1: 'number',    // client_resolution_width  ?? {854,480}.width
      2: 'number',    // client_resolution_height ?? {854,480}.height
      3: 'boolean',   // client_show_servers          (null||x idiom)
      4: 'boolean',   // client_debug_mode            (x&&false idiom)
      5: 'boolean',   // client_offline_mode          (null||x idiom)
      6: 'string',    // client_blc_log_retention ?? "forever"
      7: 'string',    // client_mc_log_retention ?? "forever"
      8: 'boolean',   // client_backup_java           (x&&false idiom)
      9: 'boolean',   // client_show_blc_in_discord   (null||x idiom)
      10: 'boolean',  // client_enable_garbage_collector (null||x idiom)
      11: 'number',   // 1024 * (client_background_download_speed ?? 100)
    },
    callbackIndexes: [],
    evidence: [
      'main.a563641a.js:6100 (module 80434 startup call, 12 arguments)',
      'main.a563641a.js:1692680 (module 89219 debounced re-send)',
      'main.a563641a.js:1936818 (module 55928 play panel)',
      'main.a563641a.js:1972714 (module 40703 quick launch)',
    ],
  },
  {
    name: 'setMinecraftDir',
    arity: 1,
    valueArgs: { 0: 'string' }, // "" allowed (jsonStorage.get("client_mc_path")||"")
    callbackIndexes: [],
    evidence: [
      'main.a563641a.js:7072 (module 80434 startup echo of the stored value)',
      'main.a563641a.js:1691300 (module 89219: renderer persists client_mc_path first, then transmits)',
    ],
  },
  {
    name: 'setJavaDir',
    arity: 2,
    valueArgs: { 0: 'string' },
    callbackIndexes: [1],
    evidence: [
      'main.a563641a.js:7165 (module 80434 startup call with ack callback)',
      'main.a563641a.js:1691802 (module 89219 code table: 0 ok, -1 no path, -2 missing, -3 invalid Java, -4 undocumented)',
    ],
  },
  {
    name: 'logout',
    arity: 0,
    valueArgs: {},
    callbackIndexes: [],
    evidence: ['main.a563641a.js:4672315 (module 71455: fire-and-forget after the grpc logout)'],
  },
  {
    name: 'cancelBackgroundPatching',
    arity: 0,
    valueArgs: {},
    callbackIndexes: [],
    evidence: ['main.a563641a.js:11741 (module 75097: await + patcher UI reset dispatch)'],
  },
  // --- native-boundary stubs (wire shape recovered, behavior not) ---
  {
    name: 'getMinecraftDir',
    arity: 0,
    valueArgs: {},
    callbackIndexes: [],
    evidence: [
      'main.a563641a.js:1964005 (module 53813)', 'main.a563641a.js:1978841 (module 40703)',
      'main.a563641a.js:1981092 (module 40703)', 'main.a563641a.js:1989207 (module 94523)',
      'main.a563641a.js:2058239 (module 44743 settings loader)',
    ],
  },
  { name: 'getJavaDir', arity: 0, valueArgs: {}, callbackIndexes: [], evidence: ['main.a563641a.js:2058347 (module 44743)'] },
  { name: 'getDefaultJavaDir', arity: 0, valueArgs: {}, callbackIndexes: [], evidence: ['main.a563641a.js:2058549 (module 44743)'] },
  { name: 'getDefaultMinecraftDir', arity: 0, valueArgs: {}, callbackIndexes: [], evidence: ['main.a563641a.js:2058464 (module 44743)'] },
  { name: 'getMaxMemory', arity: 0, valueArgs: {}, callbackIndexes: [], evidence: ['main.a563641a.js:2058084 (module 44743; fallback 9999)'] },
  { name: 'getDefaultMemory', arity: 0, valueArgs: {}, callbackIndexes: [], evidence: ['main.a563641a.js:2058160 (module 44743; fallback 1024)'] },
  { name: 'getDesktopDimensions', arity: 0, valueArgs: {}, callbackIndexes: [], evidence: ['main.a563641a.js:2058628 (module 44743; fallback {1200,1000})'] },
  {
    name: 'getOperatingSystemInfo',
    arity: 0,
    valueArgs: {},
    callbackIndexes: [],
    evidence: [
      'main.a563641a.js:1657720 (module 52234 chat window)',
      'main.a563641a.js:1669751 (module 41362 app root; shape {operating_system, "64bit"} via module 80344)',
    ],
  },
  {
    name: 'isClientOpen',
    arity: 0,
    valueArgs: {},
    callbackIndexes: [],
    evidence: [
      'main.a563641a.js:1652043 (module 63016 pre-launch guard)',
      'main.a563641a.js:1736605 (module 29179 shutdown confirm)',
      'main.a563641a.js:2037072 (module 82318 chat notifications)',
      'main.a563641a.js:2170938 (module 75222 updater restart poll)',
    ],
  },
  { name: 'isBLCLaunchedOnBoot', arity: 0, valueArgs: {}, callbackIndexes: [], evidence: ['main.a563641a.js:2059777 (module 53833; strict boolean comparison at 1697697)'] },
  {
    name: 'openPathSelector',
    arity: 0,
    valueArgs: {},
    callbackIndexes: [],
    evidence: [
      'main.a563641a.js:1690083 (module 89219 MC path; result {errorcode, path?, javaPath?}; 2 cancel / 1 sanitized)',
      'main.a563641a.js:1690652 (module 89219 Java path)',
    ],
  },
  { name: 'suicide', arity: 1, valueArgs: {}, callbackIndexes: [0], evidence: ['background.js:1199-1204', 'background.js:1803-1807', 'preload.js:228-230 (renderer-reachable via the relay)'] },
  { name: 'sendScreenshot', arity: 2, valueArgs: { 0: 'boolean' }, callbackIndexes: [1], evidence: ['background.js:1896-1898 (true)', 'background.js:1904-1906 (false)'] },
  { name: 'sendAnalyticStats', arity: 2, valueArgs: { 0: 'json-string' }, callbackIndexes: [1], evidence: ['background.js:1067-1072 (JSON.stringify({isVisible}) + noop callback)'] },
  { name: 'launchBLCOnBoot', arity: 2, valueArgs: { 0: 'string' }, callbackIndexes: [1], evidence: ['background.js:1367-1375 (string gate)', 'background.js:1692-1704 (--setlogin argv token)'] },
  { name: 'checkForJavaVersion', arity: 2, valueArgs: {}, callbackIndexes: [0, 1], evidence: ['main.ce9e20dd.js:1947359 (updater bundle promise helper)'] },
  { name: 'closeClient', arity: 1, valueArgs: {}, callbackIndexes: [0], evidence: ['main.a563641a.js:11215 (module 7643; resolved value also 0-tested)'] },
  { name: 'customJarVersion', arity: 2, valueArgs: { 0: 'string' }, callbackIndexes: [1], evidence: ['main.a563641a.js:1824504 (module 7968)'] },
  { name: 'getAlts', arity: 1, valueArgs: {}, callbackIndexes: [0], evidence: ['main.a563641a.js:1812919 (module 69672)', 'main.a563641a.js:2094093 (module 63293)'] },
  { name: 'getAuthStatus', arity: 1, valueArgs: {}, callbackIndexes: [0], evidence: ['main.a563641a.js:1945619 (module 13716; 0/-11 healthy)'] },
  { name: 'getAvailableVersions', arity: 1, valueArgs: {}, callbackIndexes: [0], evidence: ['main.a563641a.js:1994607 (module 34380)'] },
  { name: 'isAnticheatInstalled', arity: 1, valueArgs: {}, callbackIndexes: [0], evidence: ['main.a563641a.js:1732837 (module 7742; 0 = installed)'] },
  { name: 'uninstallAnticheat', arity: 1, valueArgs: {}, callbackIndexes: [0], evidence: ['main.a563641a.js:1734107 (module 7742; codes 2/-2/1/0/default)'] },
  { name: 'restartMachine', arity: 1, valueArgs: {}, callbackIndexes: [0], evidence: ['main.a563641a.js:1999098 (module 98285; empty ack callback)'] },
  { name: 'submitLogs', arity: 1, valueArgs: {}, callbackIndexes: [0], evidence: ['main.a563641a.js:1655660 (module 70402; (code, link))'] },
  { name: 'validateSession', arity: 2, valueArgs: { 0: 'string' }, callbackIndexes: [1], evidence: ['main.a563641a.js:2095074 (module 63293)'] },
  { name: 'registerAccount', arity: 3, valueArgs: { 0: 'string', 1: 'string' }, callbackIndexes: [2], evidence: ['main.a563641a.js:2095164 (module 63293; (code, err) callback)'] },
  { name: 'saveActiveAlt', arity: 3, valueArgs: { 0: 'string', 1: 'string' }, callbackIndexes: [2], evidence: ['main.a563641a.js:1757039 (module 41612: uuid, userID, callback)', 'main.a563641a.js:1816397 (module 69672)'] },
  { name: 'removeAlt', arity: 2, valueArgs: { 0: 'string' }, callbackIndexes: [1], evidence: ['main.a563641a.js:1759577 (module 41612: uuid, callback)', 'main.a563641a.js:1818058 (module 69672)'] },
  {
    name: 'launchClient',
    arity: 8,
    valueArgs: { 0: 'string', 1: 'boolean', 2: 'boolean', 3: 'boolean', 4: 'number', 7: 'string' },
    callbackIndexes: [5, 6],
    evidence: [
      'main.a563641a.js:1644697 (module 73952 wrapper: version, optifine, betaJar, testJar, blcVersionNumber, progress, callback, quickLaunchServer)',
      'main.a563641a.js:1827392 (BLC enum: BLC2=2, BLC3=3, BLC4=4)',
    ],
  },
  { name: 'installOptifine', arity: 6, valueArgs: { 0: 'string', 1: 'boolean', 2: 'boolean', 3: 'number' }, callbackIndexes: [4, 5], evidence: ['main.a563641a.js:1652732 (module 63016: mcVersion, betaJar, testJar, blcVersionNumber, progress, done)'] },
  { name: 'hasOptifineInstalled', arity: 5, valueArgs: { 0: 'string', 1: 'boolean', 2: 'boolean', 3: 'number' }, callbackIndexes: [4], evidence: ['main.a563641a.js:1652230 (module 63016: mcVersion, betaJar, testJar, blcVersionNumber, callback)'] },
  { name: 'setJWT', arity: 2, valueArgs: { 0: 'string' }, callbackIndexes: [1], evidence: ['preload.js:316-321 (jwt + success callback; success forwarded to backend-auth-state-complete)'] },
];

const SHAPE_BY_NAME = new Map<string, LaunchAppCallShape>(
  LAUNCHAPP_CALL_SHAPES.map((shape) => [shape.name, shape]),
);

export function launchAppCallShape(name: string): LaunchAppCallShape | undefined {
  return SHAPE_BY_NAME.get(name);
}

// Validates one call against its recovered wire shape. Error wording follows
// the established validators (jar-update.ts): '<name>: expected N arguments
// ...' / '<name>: argument i must be ...'.
export function validateLaunchAppCallShape(shape: LaunchAppCallShape, args: unknown[]): void {
  if (args.length !== shape.arity) {
    throw new Error(
      `${shape.name}: expected ${shape.arity} arguments per the recovered call shape, received ${args.length}`,
    );
  }
  for (const callbackIndex of shape.callbackIndexes) {
    if (typeof args[callbackIndex] !== 'function') {
      throw new Error(`${shape.name}: argument ${callbackIndex} must be the callback`);
    }
  }
  for (const [indexText, kind] of Object.entries(shape.valueArgs)) {
    const index = Number(indexText);
    const value = args[index];
    if (kind === 'string' || kind === 'json-string') {
      if (typeof value !== 'string') {
        throw new Error(`${shape.name}: argument ${index} must be a string`);
      }
    } else if (kind === 'boolean') {
      if (typeof value !== 'boolean') {
        throw new Error(`${shape.name}: argument ${index} must be a boolean`);
      }
    } else if (kind === 'number') {
      if (typeof value !== 'number' || Number.isNaN(value)) {
        throw new Error(`${shape.name}: argument ${index} must be a number`);
      }
    }
  }
}

// Native-boundary stub: the recovered argument wire shape is validated first
// (wrong-shaped calls reject with the validation wording; correct-shaped
// calls keep the honest reconstruction rejection).
export function guardedNotReconstructed(shape: LaunchAppCallShape): LaunchAppFunction {
  return (...args: unknown[]) => {
    validateLaunchAppCallShape(shape, args);
    throw new Error(`not reconstructed: ${shape.name}`);
  };
}

// ---------------------------------------------------------------------------
// js-determined command implementations.
//
// These five names are implemented because the renderer-side evidence fully
// determines the reconstructable behavior: the arguments are
// renderer-persisted jsonStorage values (or plain commands), the call is
// fire-and-forget, and the recovered callback/decision tables are quoted
// below. Nothing is fabricated beyond the recovered decision tables.

// setAdditionalArgs: all four recovered call sites are fire-and-forget (the
// resolved value is never consumed) with no callbacks. The renderer persists
// every argument itself via jsonStorage (module 64294) and merely transmits
// the bundle; the native-side store is not observable. Reconstructable
// behavior: exact-shape validation, then ack.
function reconstructSetAdditionalArgs(shape: LaunchAppCallShape): LaunchAppFunction {
  return (...args: unknown[]) => {
    validateLaunchAppCallShape(shape, args);
    return undefined;
  };
}

// setMinecraftDir: single string argument ("" allowed), no callbacks, the
// resolved value is ignored, and the renderer persists client_mc_path BEFORE
// the call (main.a563641a.js:1691300). Reconstructable behavior: shape
// validation + ack.
function reconstructSetMinecraftDir(shape: LaunchAppCallShape): LaunchAppFunction {
  return (...args: unknown[]) => {
    validateLaunchAppCallShape(shape, args);
    return undefined;
  };
}

// setJavaDir decision table, recovered verbatim from the renderer's callback
// switch (main.a563641a.js:1691802, module 89219):
//   0  -> success (the renderer then persists client_java_path),
//   -1 -> "No path specified (-1).",
//   -2 -> "Path does not exist (-2).",
//   -3 -> "Not a valid Java version. Must be at least Java 8 and point to
//         the \"bin\" directory containing java executable (-3).",
//   -4 -> a native condition the renderer deliberately does NOT surface as a
//         path error; its trigger is not statically recoverable and this
//         host never emits it.
// The -1/-2/-3 conditions are recovered from those strings. The probe
// mechanics below are a labeled reconstruction decision: the java executable
// is probed at <path>/java(.exe) and <path>/bin/java(.exe) (the message
// admits both "point to the bin directory" and a home-directory reading),
// and the >= Java 8 requirement is enforced only when a standard JDK/JRE
// `release` file (checked at the directory and its parent) states a
// JAVA_VERSION; without one the executable-presence part of -3 is still
// enforced. No java process is executed.
type JavaDirProbe = 'ok' | 'missing' | 'invalid';

function javaExecutableCandidates(dir: string): string[] {
  const executable = process.platform === 'win32' ? 'java.exe' : 'java';
  return [join(dir, executable), join(dir, 'bin', executable)];
}

function readJavaMajorVersion(dir: string): number | null {
  // The directory may be the java home (release file inside) or the bin
  // directory itself (release file in the parent).
  for (const candidate of [dir, dirname(dir)]) {
    try {
      const release = readFileSync(join(candidate, 'release'), 'utf8');
      const match = /JAVA_VERSION="([^"]+)"/.exec(release);
      if (match) {
        const parts = match[1].split(/[._]/);
        const legacy = parts[0] === '1' ? Number(parts[1]) : Number(parts[0]);
        return Number.isFinite(legacy) ? legacy : null;
      }
    } catch {
      // no release file at this candidate; try the next
    }
  }
  return null;
}

export function probeJavaDirectory(dir: string): JavaDirProbe {
  if (!existsSync(dir)) {
    return 'missing';
  }
  if (!statSync(dir).isDirectory()) {
    return 'invalid';
  }
  if (!javaExecutableCandidates(dir).some((exe) => existsSync(exe))) {
    return 'invalid';
  }
  const major = readJavaMajorVersion(dir);
  if (major !== null && major < 8) {
    return 'invalid';
  }
  return 'ok';
}

// setJavaDir callback codes (recovered switch, main.a563641a.js:1691802).
export const SET_JAVA_DIR_SUCCESS = 0;
export const SET_JAVA_DIR_NO_PATH = -1;
export const SET_JAVA_DIR_PATH_MISSING = -2;
export const SET_JAVA_DIR_INVALID_JAVA = -3;

function reconstructSetJavaDir(shape: LaunchAppCallShape): LaunchAppFunction {
  return (...args: unknown[]) => {
    validateLaunchAppCallShape(shape, args);
    const path = args[0] as string;
    const onResult = args[1] as (code: number) => void;
    if (path === '') {
      onResult(SET_JAVA_DIR_NO_PATH);
      return undefined;
    }
    const probe = probeJavaDirectory(path);
    onResult(probe === 'ok' ? SET_JAVA_DIR_SUCCESS : probe === 'missing' ? SET_JAVA_DIR_PATH_MISSING : SET_JAVA_DIR_INVALID_JAVA);
    return undefined;
  };
}

// logout: zero-argument, fire-and-forget command; the renderer proceeds to
// /login through its own logoutCallback after the invoke (the main process
// forwards nothing). The native-side token clearing is not observable and is
// not reconstructed.
function reconstructLogout(shape: LaunchAppCallShape): LaunchAppFunction {
  return (...args: unknown[]) => {
    validateLaunchAppCallShape(shape, args);
    return undefined;
  };
}

// cancelBackgroundPatching: zero-argument command; the renderer awaits it and
// then resets the patcher UI itself (module 75097). The reconstructable
// native-side effect is stopping an in-flight background patch walk, which
// this host implements through the shared walk controller. Whether the
// native core reports a cancellation event on either progress channel and
// whether the interrupted walk's done callback still fires are NOT statically
// recoverable: this host stops the walk silently and never calls its done
// callback (documented gap).
function reconstructCancelBackgroundPatching(
  shape: LaunchAppCallShape,
  backgroundWalks: BackgroundWalkController,
): LaunchAppFunction {
  return (...args: unknown[]) => {
    validateLaunchAppCallShape(shape, args);
    backgroundWalks.cancelActiveWalk();
    return undefined;
  };
}

export interface LaunchAppCommandDeps {
  /** Shared with checkForBackgroundJarUpdates (cancelBackgroundPatching). */
  backgroundWalks?: BackgroundWalkController;
}

export function createLaunchAppCommands(
  deps: LaunchAppCommandDeps = {},
): Record<string, LaunchAppFunction> {
  const backgroundWalks = deps.backgroundWalks ?? createDefaultBackgroundWalks();
  return {
    setAdditionalArgs: reconstructSetAdditionalArgs(launchAppCallShape('setAdditionalArgs')!),
    setMinecraftDir: reconstructSetMinecraftDir(launchAppCallShape('setMinecraftDir')!),
    setJavaDir: reconstructSetJavaDir(launchAppCallShape('setJavaDir')!),
    logout: reconstructLogout(launchAppCallShape('logout')!),
    cancelBackgroundPatching: reconstructCancelBackgroundPatching(
      launchAppCallShape('cancelBackgroundPatching')!,
      backgroundWalks,
    ),
  };
}

// Local import-cycle-safe default so createLaunchAppCommands stays usable
// without a controller (tests, direct use). The registry always injects the
// real one so cancellation reaches the background walks.
function createDefaultBackgroundWalks(): BackgroundWalkController {
  // eslint-disable-next-line @typescript-eslint/no-var-requires
  const { createBackgroundWalkController } = require('./jar-update-background') as {
    createBackgroundWalkController: () => BackgroundWalkController;
  };
  return createBackgroundWalkController();
}
