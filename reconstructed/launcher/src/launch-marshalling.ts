// Argument validation for the recovered launchApp wire shapes, applied in the
// main process after the preload's null+index callback rehydration and before
// a call crosses the child RPC boundary (NativeClient.call -> forked native
// host, see src/native-client.ts; PROGRESS.md "Next" item 2).
//
// Rules enforced here:
// - A method with a recovered shape must receive exactly the recovered
//   argument count, order and types; violations are rejected with an explicit
//   error naming the argument and the recovered evidence. No value is coerced
//   or guessed: the renderer producers already apply their own fallbacks
//   before the wire (verified per call site below).
// - A method without a recovered shape is forwarded unchanged. The launchApp
//   Proxy surface has more members than the shapes recovered so far
//   (src/native-bridge.ts, reconstructed/native-core/src/registry.ts), and
//   the recovered main-process contract is a verbatim pass-through.
//
// Evidence (module + offset in app/static/js/main.a563641a.js unless noted):
// - launchClient (module 73952, offset 1644720): 8 arguments — version ?? "",
//   optifine (nullish -> false), betaJar, testJar, blcVersionNumber ?? BLC4
//   (module 10194 enum {BLC2:2, BLC3:3, BLC4:4}), progress ?? noop,
//   callback ?? noop (functions, never null on the wire), quickLaunchServer ?? "".
// - setAdditionalArgs, four call sites: module 80434 (offset 6155, startup
//   push), module 89219 oe (offset 1692703, settings screen) and two
//   launch-time pushes (~1936841, ~1972737). 12 arguments in every site:
//   heap `-Xmx${memory}M` when client_memory is truthy else "" (digits-only:
//   the settings screen rejects non-integer memory, module 89219 ie);
//   resolution width/height numbers at three sites but forwarded raw from
//   jsonStorage (number | null | undefined) at ~1936841 — that site applies
//   no ?? fallback; show_servers/offline_mode/show_blc_in_discord/
//   enable_garbage_collector nullish -> true, debug_mode/backup_java
//   nullish -> false (always boolean on the wire); blc/mc log retention
//   ?? "forever" (string); download limit 1024 * (client_background_download_
//   speed ?? 100) (number).
// - setJavaDir (module 80434; settings screen module 89219 re): (path,
//   result) — string + function; result codes 0/-1/-2/-3/-4.
// - getJavaDir (module 44743 settings bootstrap, offset 2058107): zero
//   arguments, awaited string result.
// - setMinecraftDir (module 80434; settings screen): (path) — single string.
// - getMinecraftDir (module 44743 bootstrap plus the server-list and
//   single-player call sites): zero arguments, awaited string result.
// - checkForJavaVersion (main.ce9e20dd.js, offset 1947382): (data, result) —
//   two function callbacks; result 0 = up to date, -1 = error, other =
//   update needed.
// - closeClient (module 7643, offset ~11238): (result) — one function
//   callback; 0/-1/-2 quiet, -3 force-quit failure, default unknown error.
// - getMaxMemory / getDefaultMemory (module 44743) and getDefaultJavaDir
//   (settings bootstrap): zero arguments, awaited values.
// - getAvailableVersions (module 34380, offset 1994630): (callback) — one
//   function receiving the JSON version list.

import { CLOSE_CLIENT_RESULTS } from './launch-pipeline';
import { SET_JAVA_DIR_RESULTS } from './jvm-args';
import { BLC_VERSION_NUMBER } from './version-manifest';

// Produced by buildSetAdditionalArgsArgs and the four bundle call sites:
// `-Xmx${memory}M` for a truthy client_memory, else "".
const HEAP_ARG_PATTERN = /^-Xmx[0-9]+M$/;

export type MarshallingArgType =
  | 'string'
  | 'number'
  | 'numberOrNull' // jsonStorage value forwarded raw (nullish reaches the wire)
  | 'boolean'
  | 'function';

export interface MarshallingArgSpec {
  name: string;
  type: MarshallingArgType;
  // Extra constraint recovered on top of the type check.
  constraint?: 'heapPattern' | 'blcVersionNumber';
}

export interface LaunchMethodShape {
  args: MarshallingArgSpec[];
  // Bundle location(s) the arity and types were extracted from.
  evidence: string;
}

export const LAUNCH_METHOD_SHAPES: Record<string, LaunchMethodShape> = {
  launchClient: {
    evidence:
      'module 73952 (main.a563641a.js offset 1644720): invokeLaunchAppMethod("launchClient", version ?? "", optifine, betaJar, testJar, blcVersionNumber ?? BLC4, progress ?? noop, callback ?? noop, quickLaunchServer ?? "")',
    args: [
      { name: 'version', type: 'string' },
      { name: 'optifine', type: 'boolean' },
      { name: 'betaJar', type: 'boolean' },
      { name: 'testJar', type: 'boolean' },
      { name: 'blcVersionNumber', type: 'number', constraint: 'blcVersionNumber' },
      { name: 'progress', type: 'function' },
      { name: 'callback', type: 'function' },
      { name: 'quickLaunchServer', type: 'string' },
    ],
  },
  setAdditionalArgs: {
    evidence:
      'modules 80434 (offset 6155), 89219 oe (offset 1692703) and launch pushes ~1936841/~1972737: 12 arguments (see file header)',
    args: [
      { name: 'heapArg', type: 'string', constraint: 'heapPattern' },
      { name: 'resolutionWidth', type: 'numberOrNull' },
      { name: 'resolutionHeight', type: 'numberOrNull' },
      { name: 'showServers', type: 'boolean' },
      { name: 'debugMode', type: 'boolean' },
      { name: 'offlineMode', type: 'boolean' },
      { name: 'blcLogRetention', type: 'string' },
      { name: 'mcLogRetention', type: 'string' },
      { name: 'backupJava', type: 'boolean' },
      { name: 'showBlcInDiscord', type: 'boolean' },
      { name: 'enableGarbageCollector', type: 'boolean' },
      { name: 'downloadLimitBytes', type: 'number' },
    ],
  },
  setJavaDir: {
    evidence: 'module 80434 startup push + settings screen (module 89219 re): setJavaDir(path, result)',
    args: [
      { name: 'path', type: 'string' },
      { name: 'result', type: 'function' },
    ],
  },
  getJavaDir: {
    evidence: 'module 44743 settings bootstrap (offset 2058107): await invokeLaunchAppMethod("getJavaDir") — zero arguments',
    args: [],
  },
  setMinecraftDir: {
    evidence: 'module 80434 startup push + settings screen: setMinecraftDir(path)',
    args: [{ name: 'path', type: 'string' }],
  },
  getMinecraftDir: {
    evidence:
      'module 44743 bootstrap + server-list/single-player call sites: await invokeLaunchAppMethod("getMinecraftDir") — zero arguments',
    args: [],
  },
  checkForJavaVersion: {
    evidence: 'main.ce9e20dd.js (offset 1947382): checkForJavaVersion(data, result) — two function callbacks',
    args: [
      { name: 'data', type: 'function' },
      { name: 'result', type: 'function' },
    ],
  },
  closeClient: {
    evidence: 'module 7643 (offset ~11238): closeClient(result) — one function callback',
    args: [{ name: 'result', type: 'function' }],
  },
  getMaxMemory: {
    evidence: 'module 44743: await invokeLaunchAppMethod("getMaxMemory") || 9999 — zero arguments',
    args: [],
  },
  getDefaultMemory: {
    evidence: 'module 44743: await invokeLaunchAppMethod("getDefaultMemory") || 1024 — zero arguments',
    args: [],
  },
  getDefaultJavaDir: {
    evidence: 'module 44743 settings bootstrap: await invokeLaunchAppMethod("getDefaultJavaDir") || "" — zero arguments',
    args: [],
  },
  getAvailableVersions: {
    evidence: 'module 34380 (offset 1994630): getAvailableVersions(callback) — one function receiving the JSON list',
    args: [{ name: 'callback', type: 'function' }],
  },
};

export type MarshallingResult = { ok: true } | { ok: false; error: string };

function describeValue(value: unknown): string {
  if (value === null) return 'null';
  if (value === undefined) return 'undefined';
  return typeof value;
}

function reject(method: string, index: number, spec: MarshallingArgSpec, value: unknown, detail: string): MarshallingResult {
  return {
    ok: false,
    error: `${method} argument ${index} (${spec.name}) does not match the recovered wire shape (${detail}); received ${describeValue(value)}`,
  };
}

function validateArg(method: string, index: number, spec: MarshallingArgSpec, value: unknown): MarshallingResult | null {
  switch (spec.type) {
    case 'string':
      if (typeof value !== 'string') return reject(method, index, spec, value, 'expected string');
      break;
    case 'number':
      if (typeof value !== 'number' || !Number.isFinite(value)) {
        return reject(method, index, spec, value, 'expected a finite number');
      }
      break;
    case 'numberOrNull':
      if (value !== null && value !== undefined && (typeof value !== 'number' || !Number.isFinite(value))) {
        return reject(method, index, spec, value, 'expected a finite number, null or undefined');
      }
      break;
    case 'boolean':
      if (typeof value !== 'boolean') return reject(method, index, spec, value, 'expected boolean');
      break;
    case 'function':
      if (typeof value !== 'function') return reject(method, index, spec, value, 'expected a callback function');
      break;
  }
  if (spec.constraint === 'heapPattern') {
    const heapArg = value as string;
    if (heapArg !== '' && !HEAP_ARG_PATTERN.test(heapArg)) {
      return reject(method, index, spec, value, 'expected "" or "-Xmx<integer>M" (module 80434/89219 producers)');
    }
  }
  if (spec.constraint === 'blcVersionNumber') {
    const recovered = Object.values(BLC_VERSION_NUMBER) as number[];
    if (!recovered.includes(value as number)) {
      return reject(method, index, spec, value, `expected a recovered BLC version number (${recovered.join(', ')}, module 10194)`);
    }
  }
  return null;
}

// Validates a rebuilt call (functions already rehydrated from the preload's
// null + index marshalling). Unknown method names pass through unchanged.
export function validateLaunchMethodCall(methodName: string, args: unknown[]): MarshallingResult {
  const shape = LAUNCH_METHOD_SHAPES[methodName];
  if (!shape) {
    // No recovered shape for this method: forward unchanged (see file header).
    return { ok: true };
  }
  if (args.length !== shape.args.length) {
    return {
      ok: false,
      error: `${methodName} expects exactly ${shape.args.length} argument(s) [${shape.args.map((arg) => arg.name).join(', ')}] (${shape.evidence}); received ${args.length}`,
    };
  }
  for (let index = 0; index < shape.args.length; index++) {
    const failure = validateArg(methodName, index, shape.args[index], args[index]);
    if (failure) return failure;
  }
  return { ok: true };
}

// setJavaDir result codes (module 89219 re; mirrors src/jvm-args.ts
// SET_JAVA_DIR_RESULTS). Unknown codes stay explicit: their meaning was not
// recovered (-4 is the only code the bundle does not describe).
export type SetJavaDirResultClass = 'ok' | 'no-path' | 'path-not-found' | 'invalid-java-dir' | 'undocumented' | 'unknown';

export function classifySetJavaDirResult(code: number): SetJavaDirResultClass {
  switch (code) {
    case SET_JAVA_DIR_RESULTS.OK:
      return 'ok';
    case SET_JAVA_DIR_RESULTS.NO_PATH:
      return 'no-path';
    case SET_JAVA_DIR_RESULTS.PATH_NOT_FOUND:
      return 'path-not-found';
    case SET_JAVA_DIR_RESULTS.INVALID_JAVA_DIR:
      return 'invalid-java-dir';
    case SET_JAVA_DIR_RESULTS.UNDOCUMENTED:
      return 'undocumented';
    default:
      return 'unknown';
  }
}

// closeClient result codes (module 7643; mirrors src/launch-pipeline.ts
// CLOSE_CLIENT_RESULTS): 0/-1/-2 quiet, -3 force-quit failure, default
// maps to the renderer's generic unknown-error message.
export type CloseClientResultClass = 'ok' | 'force-quit-failed' | 'unknown';

export function classifyCloseClientResult(code: number): CloseClientResultClass {
  if (code === CLOSE_CLIENT_RESULTS.OK || code === CLOSE_CLIENT_RESULTS.OK_VARIANT_1 || code === CLOSE_CLIENT_RESULTS.OK_VARIANT_2) {
    return 'ok';
  }
  if (code === CLOSE_CLIENT_RESULTS.FORCE_QUIT_FAILED) {
    return 'force-quit-failed';
  }
  return 'unknown';
}
