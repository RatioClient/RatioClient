// Unit tests for src/launch-marshalling.ts. Valid fixtures replicate the
// exact argument lists the recovered bundle call sites produce; invalid
// cases are shapes those producers cannot emit. Provenance inline.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const {
  validateLaunchMethodCall,
  classifySetJavaDirResult,
  classifyCloseClientResult,
  LAUNCH_METHOD_SHAPES,
} = require('../dist/launch-marshalling.js');

// Module 73952 (main.a563641a.js offset 1644720) defaults: version ?? "",
// optifine/betaJar/testJar nullish -> false, blcVersionNumber ?? BLC4(4),
// progress/callback functions, quickLaunchServer ?? "".
const LAUNCH_CLIENT_DEFAULTS = ['', false, false, false, 4, () => {}, () => {}, ''];

test('launchClient accepts the recovered 8-argument defaults', () => {
  assert.deepEqual(validateLaunchMethodCall('launchClient', LAUNCH_CLIENT_DEFAULTS), { ok: true });
});

test('launchClient accepts a fully customized payload', () => {
  const args = ['1.8.9', true, false, true, 3, () => {}, () => {}, 'multiplayer:mc.example.net'];
  assert.deepEqual(validateLaunchMethodCall('launchClient', args), { ok: true });
});

test('launchClient rejects a wrong argument count', () => {
  const result = validateLaunchMethodCall('launchClient', LAUNCH_CLIENT_DEFAULTS.slice(0, 7));
  assert.equal(result.ok, false);
  assert.match(result.error, /expects exactly 8 argument\(s\)/);
  assert.match(result.error, /module 73952/);
});

test('launchClient rejects a non-string version', () => {
  const result = validateLaunchMethodCall('launchClient', [8.9, ...LAUNCH_CLIENT_DEFAULTS.slice(1)]);
  assert.equal(result.ok, false);
  assert.match(result.error, /argument 0 \(version\)/);
  assert.match(result.error, /expected string/);
});

test('launchClient rejects blcVersionNumber outside the module 10194 enum', () => {
  const result = validateLaunchMethodCall('launchClient', ['', false, false, false, 5, () => {}, () => {}, '']);
  assert.equal(result.ok, false);
  assert.match(result.error, /argument 4 \(blcVersionNumber\)/);
  assert.match(result.error, /2, 3, 4/);
});

test('launchClient rejects a non-number blcVersionNumber', () => {
  const result = validateLaunchMethodCall('launchClient', ['', false, false, false, 'BLC4', () => {}, () => {}, '']);
  assert.equal(result.ok, false);
  assert.match(result.error, /argument 4 \(blcVersionNumber\)/);
});

test('launchClient rejects a missing rebuilt progress callback', () => {
  // The preload rebuilds function arguments from the marshalled null + index
  // list; an envelope that drops index 5 leaves null in the rebuilt list.
  const result = validateLaunchMethodCall('launchClient', ['', false, false, false, 4, null, () => {}, '']);
  assert.equal(result.ok, false);
  assert.match(result.error, /argument 5 \(progress\)/);
  assert.match(result.error, /expected a callback function/);
});

// Module 80434 startup push shape (offset 6155): heap, resolution with
// fallbacks applied, booleans, retentions "forever", 1024 * 100 KB/s limit.
const SET_ADDITIONAL_ARGS_STARTUP = ['-Xmx4096M', 1920, 1080, true, false, true, 'forever', 'forever', false, true, true, 102400];

test('setAdditionalArgs accepts the startup-push shape with fallbacks applied', () => {
  assert.deepEqual(validateLaunchMethodCall('setAdditionalArgs', SET_ADDITIONAL_ARGS_STARTUP), { ok: true });
});

test('setAdditionalArgs accepts the empty-heap default and custom limit', () => {
  const args = ['', 854, 480, false, false, false, '7days', 'forever', true, false, false, 204800];
  assert.deepEqual(validateLaunchMethodCall('setAdditionalArgs', args), { ok: true });
});

test('setAdditionalArgs accepts the raw launch-push resolution (~1936841)', () => {
  // The first launch-time push forwards jsonStorage resolution values raw.
  const args = ['-Xmx1024M', null, undefined, true, false, true, 'forever', 'forever', false, true, true, 102400];
  assert.deepEqual(validateLaunchMethodCall('setAdditionalArgs', args), { ok: true });
});

test('setAdditionalArgs rejects a wrong argument count', () => {
  const result = validateLaunchMethodCall('setAdditionalArgs', SET_ADDITIONAL_ARGS_STARTUP.slice(0, 11));
  assert.equal(result.ok, false);
  assert.match(result.error, /expects exactly 12 argument\(s\)/);
});

test('setAdditionalArgs rejects a malformed heap argument', () => {
  for (const heap of ['-Xmx4096', 'Xmx4096M', '-Xmx4096.5M', '-XmxNaNM']) {
    const args = [heap, ...SET_ADDITIONAL_ARGS_STARTUP.slice(1)];
    const result = validateLaunchMethodCall('setAdditionalArgs', args);
    assert.equal(result.ok, false, heap);
    assert.match(result.error, /argument 0 \(heapArg\)/);
    assert.match(result.error, /"-Xmx<integer>M"/);
  }
});

test('setAdditionalArgs rejects non-boolean and non-number values', () => {
  const withDebug = ['-Xmx4096M', 1920, 1080, true, 'yes', ...SET_ADDITIONAL_ARGS_STARTUP.slice(5)];
  const result = validateLaunchMethodCall('setAdditionalArgs', withDebug);
  assert.equal(result.ok, false);
  assert.match(result.error, /argument 4 \(debugMode\)/);
  assert.match(result.error, /expected boolean/);

  const badLimit = [...SET_ADDITIONAL_ARGS_STARTUP.slice(0, 11), 'fast'];
  const limitResult = validateLaunchMethodCall('setAdditionalArgs', badLimit);
  assert.equal(limitResult.ok, false);
  assert.match(limitResult.error, /argument 11 \(downloadLimitBytes\)/);
});

// Module 80434: setJavaDir(client_java_path || "", () => {}); settings screen
// (module 89219 re) passes a real result callback.
test('setJavaDir accepts (string, function) and rejects other shapes', () => {
  assert.deepEqual(validateLaunchMethodCall('setJavaDir', ['C:\\Java\\bin', () => {}]), { ok: true });
  const arity = validateLaunchMethodCall('setJavaDir', ['C:\\Java\\bin']);
  assert.equal(arity.ok, false);
  assert.match(arity.error, /expects exactly 2 argument\(s\)/);
  const type = validateLaunchMethodCall('setJavaDir', [123, () => {}]);
  assert.equal(type.ok, false);
  assert.match(type.error, /argument 0 \(path\)/);
  const callback = validateLaunchMethodCall('setJavaDir', ['C:\\Java\\bin', null]);
  assert.equal(callback.ok, false);
  assert.match(callback.error, /argument 1 \(result\)/);
});

test('setJavaDir result codes classify per module 89219 re', () => {
  assert.equal(classifySetJavaDirResult(0), 'ok');
  assert.equal(classifySetJavaDirResult(-1), 'no-path');
  assert.equal(classifySetJavaDirResult(-2), 'path-not-found');
  assert.equal(classifySetJavaDirResult(-3), 'invalid-java-dir');
  assert.equal(classifySetJavaDirResult(-4), 'undocumented');
  assert.equal(classifySetJavaDirResult(7), 'unknown');
});

// Module 44743 bootstrap (offset 2058107): await invokeLaunchAppMethod("getJavaDir").
test('getJavaDir accepts zero arguments only', () => {
  assert.deepEqual(validateLaunchMethodCall('getJavaDir', []), { ok: true });
  const result = validateLaunchMethodCall('getJavaDir', [() => {}]);
  assert.equal(result.ok, false);
  assert.match(result.error, /expects exactly 0 argument\(s\)/);
});

// Module 80434: setMinecraftDir(client_mc_path || ""); settings screen: setMinecraftDir(e).
test('setMinecraftDir accepts a single string and rejects other shapes', () => {
  assert.deepEqual(validateLaunchMethodCall('setMinecraftDir', ['C:\\Minecraft']), { ok: true });
  const arity = validateLaunchMethodCall('setMinecraftDir', []);
  assert.equal(arity.ok, false);
  assert.match(arity.error, /expects exactly 1 argument\(s\)/);
  const type = validateLaunchMethodCall('setMinecraftDir', [() => {}]);
  assert.equal(type.ok, false);
  assert.match(type.error, /argument 0 \(path\)/);
});

test('getMinecraftDir accepts zero arguments only', () => {
  assert.deepEqual(validateLaunchMethodCall('getMinecraftDir', []), { ok: true });
  const result = validateLaunchMethodCall('getMinecraftDir', ['C:\\Minecraft']);
  assert.equal(result.ok, false);
  assert.match(result.error, /expects exactly 0 argument\(s\)/);
});

// main.ce9e20dd.js (offset 1947382): checkForJavaVersion(data, result).
test('checkForJavaVersion accepts two callbacks and rejects other shapes', () => {
  assert.deepEqual(validateLaunchMethodCall('checkForJavaVersion', [(info) => info, () => {}]), { ok: true });
  const arity = validateLaunchMethodCall('checkForJavaVersion', [() => {}]);
  assert.equal(arity.ok, false);
  assert.match(arity.error, /expects exactly 2 argument\(s\)/);
  const type = validateLaunchMethodCall('checkForJavaVersion', [(info) => info, 0]);
  assert.equal(type.ok, false);
  assert.match(type.error, /argument 1 \(result\)/);
});

// Module 7643 (offset ~11238): closeClient(result).
test('closeClient accepts one callback and rejects other shapes', () => {
  assert.deepEqual(validateLaunchMethodCall('closeClient', [() => {}]), { ok: true });
  const arity = validateLaunchMethodCall('closeClient', []);
  assert.equal(arity.ok, false);
  assert.match(arity.error, /expects exactly 1 argument\(s\)/);
  const type = validateLaunchMethodCall('closeClient', ['stop']);
  assert.equal(type.ok, false);
  assert.match(type.error, /argument 0 \(result\)/);
});

test('closeClient result codes classify per module 7643', () => {
  assert.equal(classifyCloseClientResult(0), 'ok');
  assert.equal(classifyCloseClientResult(-1), 'ok');
  assert.equal(classifyCloseClientResult(-2), 'ok');
  assert.equal(classifyCloseClientResult(-3), 'force-quit-failed');
  assert.equal(classifyCloseClientResult(-9), 'unknown');
});

// Zero-argument getters and getAvailableVersions, verified in the bundles.
test('zero-argument getters accept zero arguments only', () => {
  for (const method of ['getMaxMemory', 'getDefaultMemory', 'getDefaultJavaDir']) {
    assert.deepEqual(validateLaunchMethodCall(method, []), { ok: true }, method);
    const result = validateLaunchMethodCall(method, [0]);
    assert.equal(result.ok, false, method);
    assert.match(result.error, /expects exactly 0 argument\(s\)/);
  }
});

test('getAvailableVersions accepts a single callback', () => {
  assert.deepEqual(validateLaunchMethodCall('getAvailableVersions', [(json) => json]), { ok: true });
  const result = validateLaunchMethodCall('getAvailableVersions', ['[]']);
  assert.equal(result.ok, false);
  assert.match(result.error, /argument 0 \(callback\)/);
});

// Pass-through contract (file header): the launchApp Proxy surface has more
// members than the shapes recovered so far.
test('methods without a recovered shape pass through unchanged', () => {
  assert.deepEqual(validateLaunchMethodCall('suicide', []), { ok: true });
  assert.deepEqual(validateLaunchMethodCall('sendStreamsMessage', [{ service: 's', method: 'm', payload: null }]), { ok: true });
});

test('every recovered shape documents its bundle evidence and arity', () => {
  assert.equal(Object.keys(LAUNCH_METHOD_SHAPES).length >= 12, true);
  for (const [method, shape] of Object.entries(LAUNCH_METHOD_SHAPES)) {
    assert.match(shape.evidence, /module|offset|main\.ce9e20dd\.js/, method);
    assert.equal(Array.isArray(shape.args), true, method);
  }
  assert.equal(LAUNCH_METHOD_SHAPES.launchClient.args.length, 8);
  assert.equal(LAUNCH_METHOD_SHAPES.setAdditionalArgs.args.length, 12);
});
