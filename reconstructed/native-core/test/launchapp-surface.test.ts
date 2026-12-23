// Round 4 pinning tests: the launchApp surface sweep.
//
// 1. The recovered call-shape table (LAUNCHAPP_CALL_SHAPES) must cover every
//    guarded stub and every implemented command, with bundle evidence, and
//    every registry name must have a disposition.
// 2. Each implemented command is pinned: argument validation failures AND
//    the recovered success/decision paths, asserted through the real wire
//    (CapturingClient) with the evidence offsets in comments/messages.
// 3. Each guard is pinned: correct-shaped calls keep the honest
//    `not reconstructed: <name>` rejection; wrong-arity / wrong-type calls
//    reject with the recovered-shape validation wording.

import assert from 'node:assert/strict';
import { mkdtempSync, mkdirSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import * as path from 'node:path';
import { test } from 'node:test';
import {
  ALL_FUNCTION_NAMES,
  BACKGROUND_FUNCTION_NAMES,
  LAUNCHAPP_CALL_SHAPES,
  LaunchAppCallShape,
  RECONSTRUCTED_BACKGROUND_FUNCTION_NAMES,
  RECONSTRUCTED_RENDERER_FUNCTION_NAMES,
  RECONSTRUCTED_SURFACE_FUNCTION_NAMES,
  RENDERER_FUNCTION_NAMES,
  SET_JAVA_DIR_INVALID_JAVA,
  SET_JAVA_DIR_NO_PATH,
  SET_JAVA_DIR_PATH_MISSING,
  SET_JAVA_DIR_SUCCESS,
  createRegistry,
  launchAppCallShape,
  probeJavaDirectory,
} from '../src';
import { CapturingClient } from './capturing-client';

const EVIDENCE_PATTERN =
  /(background\.js|child-process\.js|preload\.js|main\.a563641a\.js|main\.ce9e20dd\.js):\d/;

const SHAPE_BY_NAME = new Map(LAUNCHAPP_CALL_SHAPES.map((shape) => [shape.name, shape]));

const IMPLEMENTED_NAMES = [...RECONSTRUCTED_SURFACE_FUNCTION_NAMES];
const JAR_UPDATE_NAMES = ['checkForJarUpdates', 'checkForBackgroundJarUpdates'];
const STREAMS_OAUTH_NAMES = [...RECONSTRUCTED_BACKGROUND_FUNCTION_NAMES];

// Synthesizes one correct-shaped argument list (mirrors integration.test.ts).
function recoveredCallArgs(shape: LaunchAppCallShape): unknown[] {
  const args: unknown[] = new Array(shape.arity).fill(null);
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
        args[index] = 4;
        break;
    }
  }
  for (const index of shape.callbackIndexes) {
    args[index] = () => {};
  }
  return args;
}

test('the recovered call-shape table covers exactly the guarded stubs and the round-4 commands', () => {
  const guarded = ALL_FUNCTION_NAMES.filter((name) => {
    if ((RECONSTRUCTED_BACKGROUND_FUNCTION_NAMES as readonly string[]).includes(
      name as (typeof RECONSTRUCTED_BACKGROUND_FUNCTION_NAMES)[number],
    )) return false;
    if ((RECONSTRUCTED_RENDERER_FUNCTION_NAMES as readonly string[]).includes(
      name as (typeof RECONSTRUCTED_RENDERER_FUNCTION_NAMES)[number],
    )) return false;
    if (JAR_UPDATE_NAMES.includes(name)) return false;
    return true;
  });
  assert.deepEqual(
    [...guarded].sort(),
    LAUNCHAPP_CALL_SHAPES.map((shape) => shape.name).sort(),
    'the shape table must enumerate exactly the guarded stubs + the round-4 commands',
  );
  // Every stream/OAuth/jar-update name keeps its dedicated validator.
  for (const name of [...STREAMS_OAUTH_NAMES, ...JAR_UPDATE_NAMES]) {
    assert.equal(SHAPE_BY_NAME.has(name), false, `${name} validates in its own module`);
  }
});

test('every call-shape entry carries bundle evidence and a consistent argument partition', () => {
  for (const shape of LAUNCHAPP_CALL_SHAPES) {
    assert.ok(shape.evidence.length >= 1, `${shape.name} missing evidence`);
    for (const line of shape.evidence) {
      assert.match(line, EVIDENCE_PATTERN, `${shape.name} evidence without file+offset`);
    }
    // Every argument position is either a value argument or a callback.
    const covered = new Set<number>([...Object.keys(shape.valueArgs).map(Number), ...shape.callbackIndexes]);
    assert.equal(covered.size, shape.arity, `${shape.name}: argument positions must partition arity ${shape.arity}`);
    for (const index of shape.callbackIndexes) {
      assert.equal(shape.valueArgs[index], undefined, `${shape.name}: position ${index} is both value and callback`);
    }
  }
});

// ---------------------------------------------------------------------------
// Implemented commands.

test('setAdditionalArgs: validates the recovered 12-argument wire shape and acks', async () => {
  const client = new CapturingClient(createRegistry());
  // One call per recovered site: module 80434 startup (main.a563641a.js:6100)
  // and its three re-senders (1692680 / 1936818 / 1972714).
  const call = (overrides: Partial<Record<number, unknown>> = {}) =>
    client.call(
      'setAdditionalArgs',
      overrides[0] ?? '-Xmx4096M',
      overrides[1] ?? 1920,
      overrides[2] ?? 1080,
      overrides[3] ?? true,
      overrides[4] ?? false,
      overrides[5] ?? true,
      overrides[6] ?? 'forever',
      overrides[7] ?? 'forever',
      overrides[8] ?? false,
      overrides[9] ?? true,
      overrides[10] ?? true,
      overrides[11] ?? 102400,
    );
  assert.equal(await call(), undefined);
  // Empty -Xmx is a recovered value (`h ? ... : ""`).
  assert.equal(await call({ 0: '' }), undefined);
  // Wrong arity / types reject with the validation wording.
  await assert.rejects(call({ 0: 42 }), { message: 'setAdditionalArgs: argument 0 must be a string' });
  await assert.rejects(call({ 11: 'fast' }), { message: 'setAdditionalArgs: argument 11 must be a number' });
  await assert.rejects(client.call('setAdditionalArgs', 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11), {
    message: 'setAdditionalArgs: expected 12 arguments per the recovered call shape, received 11',
  });
});

test('setMinecraftDir: single string argument ("" allowed), ack, no callback', async () => {
  const client = new CapturingClient(createRegistry());
  assert.equal(await client.call('setMinecraftDir', 'C:\\Users\\x\\AppData\\Roaming\\.minecraft'), undefined);
  // "" is recovered: jsonStorage.get("client_mc_path")||"" at the 80434
  // startup call (main.a563641a.js:7072).
  assert.equal(await client.call('setMinecraftDir', ''), undefined);
  await assert.rejects(client.call('setMinecraftDir'), {
    message: 'setMinecraftDir: expected 1 arguments per the recovered call shape, received 0',
  });
  await assert.rejects(client.call('setMinecraftDir', 42), {
    message: 'setMinecraftDir: argument 0 must be a string',
  });
});

test('setJavaDir: recovered decision table 0/-1/-2/-3 (main.a563641a.js:1691802)', async () => {
  const client = new CapturingClient(createRegistry());
  const results: number[] = [];
  const call = (dir: string) => {
    results.length = 0;
    return client.call('setJavaDir', dir, (code: number) => results.push(code));
  };

  // -1: "No path specified (-1)."
  await call('');
  assert.deepEqual(results, [SET_JAVA_DIR_NO_PATH]);
  // -2: "Path does not exist (-2)."
  await call(path.join(tmpdir(), 'wing-definitely-missing-java-dir'));
  assert.deepEqual(results, [SET_JAVA_DIR_PATH_MISSING]);

  const base = mkdtempSync(path.join(tmpdir(), 'wing-java-probe-'));
  try {
    // -3: directory without a java executable ("point to the bin directory
    // containing java executable").
    const emptyDir = path.join(base, 'not-java');
    mkdirSync(emptyDir);
    await call(emptyDir);
    assert.deepEqual(results, [SET_JAVA_DIR_INVALID_JAVA]);

    // 0: java home layout - bin/java + release with JAVA_VERSION >= 8.
    const home = path.join(base, 'jdk8');
    mkdirSync(path.join(home, 'bin'), { recursive: true });
    writeFileSync(path.join(home, 'bin', process.platform === 'win32' ? 'java.exe' : 'java'), '#!/bin/echo fake java');
    writeFileSync(path.join(home, 'release'), 'JAVA_VERSION="1.8.0_362"\n');
    await call(home);
    assert.deepEqual(results, [SET_JAVA_DIR_SUCCESS]);

    // -3: release file states Java 7 (< 8).
    const java7 = path.join(base, 'jdk7');
    mkdirSync(path.join(java7, 'bin'), { recursive: true });
    writeFileSync(path.join(java7, 'bin', process.platform === 'win32' ? 'java.exe' : 'java'), 'fake');
    writeFileSync(path.join(java7, 'release'), 'JAVA_VERSION="1.7.0_80"\n');
    await call(java7);
    assert.deepEqual(results, [SET_JAVA_DIR_INVALID_JAVA]);

    // 0: the directory may BE the bin directory (release read from parent).
    const binOnly = path.join(base, 'jdk11', 'bin');
    mkdirSync(binOnly, { recursive: true });
    writeFileSync(path.join(binOnly, process.platform === 'win32' ? 'java.exe' : 'java'), 'fake');
    writeFileSync(path.join(base, 'jdk11', 'release'), 'JAVA_VERSION="11.0.2"\n');
    await call(binOnly);
    assert.deepEqual(results, [SET_JAVA_DIR_SUCCESS]);

    // probeJavaDirectory is exported and mirrors the decision table.
    assert.equal(probeJavaDirectory(home), 'ok');
    assert.equal(probeJavaDirectory(java7), 'invalid');
    assert.equal(probeJavaDirectory(emptyDir), 'invalid');
    assert.equal(probeJavaDirectory(path.join(base, 'missing')), 'missing');
  } finally {
    rmSync(base, { recursive: true, force: true });
  }

  // Resolved value is never consumed by the renderer (fire-and-forget await).
  assert.equal(await call(''), undefined);
  // Wire-shape validation still applies.
  await assert.rejects(client.call('setJavaDir', '/some/dir', 'not-a-function'), {
    message: 'setJavaDir: argument 1 must be the callback',
  });
  await assert.rejects(client.call('setJavaDir', 42, () => {}), {
    message: 'setJavaDir: argument 0 must be a string',
  });
});

test('logout: zero-argument fire-and-forget command (main.a563641a.js:4672315)', async () => {
  const client = new CapturingClient(createRegistry());
  assert.equal(await client.call('logout'), undefined);
  await assert.rejects(client.call('logout', () => {}), {
    message: 'logout: expected 0 arguments per the recovered call shape, received 1',
  });
});

test('cancelBackgroundPatching: stops the in-flight background walk between versions', async () => {
  const client = new CapturingClient(createRegistry());
  const payloads: string[] = [];
  let doneCalls = 0;
  const walk = new Promise<void>((resolve, reject) => {
    client
      .call(
        'checkForBackgroundJarUpdates',
        'account-uuid',
        [
          { mcVersion: '1.8.9', insiderBuild: false, testBuild: false, optifine: false },
          { mcVersion: '1.12.2', insiderBuild: false, testBuild: false, optifine: false },
          { mcVersion: '1.21.4', insiderBuild: false, testBuild: false, optifine: false },
        ],
        4,
        (payload: string) => payloads.push(payload),
        () => {
          doneCalls += 1;
        },
      )
      .then(() => resolve(), reject);
  });
  // The invoke resolves after version 0 starts synchronously; cancel before
  // the version chain advances (checked between versions).
  assert.equal(await client.call('cancelBackgroundPatching'), undefined);
  await walk;
  await new Promise((resolve) => setTimeout(resolve, 30));

  assert.equal(doneCalls, 0, 'a cancelled walk never reports its done codes (recovered gap)');
  const versions = new Set(
    payloads.map((payload) => (JSON.parse(payload) as { mcVersion?: string }).mcVersion),
  );
  assert.deepEqual([...versions], ['1.8.9'], 'only the in-flight version completes');
  // Without a cancel the walk would emit 3 * (54 + 1) events; a single
  // version emits updateFound + 54 states.
  assert.equal(payloads.length, 55);
});

test('cancelBackgroundPatching with no walk in flight resolves and stays harmless', async () => {
  const client = new CapturingClient(createRegistry());
  assert.equal(await client.call('cancelBackgroundPatching'), undefined);
});

// ---------------------------------------------------------------------------
// Guards: the wire contract is recovered even where the behavior is not.

test('every guarded stub accepts its recovered wire shape and keeps the honest rejection', async () => {
  const registry = createRegistry();
  const implemented = new Set<string>([
    ...IMPLEMENTED_NAMES,
    ...STREAMS_OAUTH_NAMES,
    ...JAR_UPDATE_NAMES,
    ...RECONSTRUCTED_RENDERER_FUNCTION_NAMES,
  ]);
  for (const name of ALL_FUNCTION_NAMES) {
    if (implemented.has(name)) continue;
    const shape = launchAppCallShape(name);
    assert.ok(shape, `${name} must be covered by the recovered call-shape table`);
    const client = new CapturingClient(registry);
    await assert.rejects(client.call(name, ...recoveredCallArgs(shape)), {
      message: `not reconstructed: ${name}`,
    });
  }
});

test('guards reject wrong-arity calls with the recovered-shape wording', async () => {
  const client = new CapturingClient(createRegistry());
  await assert.rejects(client.call('getMinecraftDir', 'extra'), {
    message: 'getMinecraftDir: expected 0 arguments per the recovered call shape, received 1',
  });
  await assert.rejects(client.call('getAuthStatus', 'not-a-function'), {
    message: 'getAuthStatus: argument 0 must be the callback',
  });
  await assert.rejects(client.call('suicide'), {
    message: 'suicide: expected 1 arguments per the recovered call shape, received 0',
  });
  await assert.rejects(client.call('setJWT', 'jwt'), {
    message: 'setJWT: expected 2 arguments per the recovered call shape, received 1',
  });
  await assert.rejects(client.call('launchClient', '1.12.2', false, false, false, 4, () => {}, () => {}), {
    message: 'launchClient: expected 8 arguments per the recovered call shape, received 7',
  });
});

test('guards reject wrong-typed value arguments with the recovered-shape wording', async () => {
  const client = new CapturingClient(createRegistry());
  // launchClient value-argument kinds recovered at main.a563641a.js:1644697:
  // (version string, optifine bool, betaJar bool, testJar bool, blcVersion
  // number, progress cb, done cb, quickLaunchServer string).
  await assert.rejects(
    client.call('launchClient', 12, false, false, false, 4, () => {}, () => {}, ''),
    { message: 'launchClient: argument 0 must be a string' },
  );
  await assert.rejects(
    client.call('launchClient', '1.12.2', false, false, false, '4', () => {}, () => {}, ''),
    { message: 'launchClient: argument 4 must be a number' },
  );
  await assert.rejects(client.call('sendScreenshot', 'yes', () => {}), {
    message: 'sendScreenshot: argument 0 must be a boolean',
  });
  await assert.rejects(client.call('sendAnalyticStats', 42, () => {}), {
    message: 'sendAnalyticStats: argument 0 must be a string',
  });
  await assert.rejects(client.call('saveActiveAlt', 'uuid', 7, () => {}), {
    message: 'saveActiveAlt: argument 1 must be a string',
  });
  await assert.rejects(client.call('validateSession', 5, () => {}), {
    message: 'validateSession: argument 0 must be a string',
  });
});
