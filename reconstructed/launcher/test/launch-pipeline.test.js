// Unit tests for src/launch-pipeline.ts. Argument orders and status values
// are copied from the bundles: launchClient from module 73952
// (main.a563641a.js), checkForJavaVersion from main.ce9e20dd.js, the status
// code and decision tables from modules 51401/4236.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const {
  planLaunchClientCall,
  planCheckForJarUpdatesCall,
  planCheckForBackgroundJarUpdatesCall,
  planHasOptifineInstalledCall,
  planInstallOptifineCall,
  planCheckForJavaVersionCall,
  planCloseClientCall,
  planCustomJarVersionCall,
  planLaunchBLCOnBootCall,
  planSetMinecraftDirCall,
  planSetJavaDirCall,
  planGetAvailableVersionsCall,
  planSetAdditionalArgsCall,
  decideLaunchAction,
  classifyJavaVersionCheck,
  parseLaunchProgressEvent,
  buildQuickLaunchServer,
  LAUNCH_STATUS_CODES,
  LAUNCH_DECISION_ACTIONS,
  LAUNCH_SEQUENCE,
  JAVA_DOWNLOAD_ERRORS,
  OPTIFINE_PROGRESS_EVENT_TYPES,
} = require('../dist/launch-pipeline.js');

test('launchClient plan reproduces module 73952 defaults', () => {
  const progress = () => {};
  const result = () => {};
  const call = planLaunchClientCall({}, { progress, result });
  // invokeLaunchAppMethod("launchClient", version ?? "", optifine ?? false,
  // betaJar ?? false, testJar ?? false, blcVersionNumber ?? BLC4(4),
  // progress, callback, quickLaunchServer ?? "")
  assert.equal(call.methodName, 'launchClient');
  assert.deepEqual(call.args, ['', false, false, false, 4, progress, result, '']);
  assert.deepEqual(call.callbackIndexes, [5, 6]);
});

test('launchClient plan forwards a customized payload and quick launch server', () => {
  const call = planLaunchClientCall(
    { version: '1.8.9', optifine: true, betaJar: false, testJar: true, blcVersionNumber: 3, quickLaunchServer: 'multiplayer:mc.example.net' },
    { progress: () => {}, result: () => {} },
  );
  assert.deepEqual(call.args.slice(0, 5), ['1.8.9', true, false, true, 3]);
  assert.equal(call.args[7], 'multiplayer:mc.example.net');
});

test('checkForJarUpdates plan reproduces module 65094 P argument order', () => {
  const progress = () => {};
  const call = planCheckForJarUpdatesCall(
    { uuid: 'user-uuid', version: '1.8.9', betaJar: false, testJar: false, blcVersionNumber: 4, optifine: true },
    progress,
  );
  assert.equal(call.methodName, 'checkForJarUpdates');
  assert.deepEqual(call.args, ['user-uuid', '1.8.9', false, false, 4, true, progress]);
  assert.deepEqual(call.callbackIndexes, [6]);
  // module 65094 P: uuid || "".
  assert.equal(planCheckForJarUpdatesCall({ uuid: '', version: '1.8.9', betaJar: false, testJar: false, optifine: false }, progress).args[0], '');
});

test('checkForBackgroundJarUpdates keeps the literal 4 third argument', () => {
  const progress = () => {};
  const targets = [{ mcVersion: '1.8.9', insiderBuild: false, testBuild: false, optifine: true }];
  const call = planCheckForBackgroundJarUpdatesCall('uuid', targets, progress);
  assert.equal(call.methodName, 'checkForBackgroundJarUpdates');
  assert.deepEqual(call.args, ['uuid', targets, 4, progress]);
  assert.deepEqual(call.callbackIndexes, [3]);
});

test('optifine plans carry the module 1652755 argument order', () => {
  const input = { version: '1.8.9', betaJar: false, testJar: false, blcVersionNumber: 4 };
  const result = () => {};
  const check = planHasOptifineInstalledCall(input, result);
  assert.equal(check.methodName, 'hasOptifineInstalled');
  assert.deepEqual(check.args, ['1.8.9', false, false, 4, result]);
  assert.deepEqual(check.callbackIndexes, [4]);
  const progress = () => {};
  const install = planInstallOptifineCall(input, progress);
  assert.equal(install.methodName, 'installOptifine');
  assert.deepEqual(install.args, ['1.8.9', false, false, 4, progress]);
  // Event types from the installer progress switch.
  assert.ok(OPTIFINE_PROGRESS_EVENT_TYPES.includes('optifineDownloadPercentComplete'));
  assert.ok(OPTIFINE_PROGRESS_EVENT_TYPES.includes('mojangJSONDownloadReceiveRate'));
});

test('checkForJavaVersion plan and classification match the updater bundle', () => {
  const data = () => {};
  const result = () => {};
  const call = planCheckForJavaVersionCall({ data, result });
  assert.equal(call.methodName, 'checkForJavaVersion');
  assert.deepEqual(call.args, [data, result]);
  assert.deepEqual(call.callbackIndexes, [0, 1]);
  // main.ce9e20dd.js: 0 -> resolve(false); -1 -> reject; else -> resolve(true).
  assert.deepEqual(classifyJavaVersionCheck(0), { kind: 'up-to-date' });
  assert.deepEqual(classifyJavaVersionCheck(-1), { kind: 'error' });
  assert.deepEqual(classifyJavaVersionCheck(1), { kind: 'update-needed' });
});

test('closeClient, customJarVersion and launchBLCOnBoot plans match the bundle', () => {
  const result = () => {};
  const close = planCloseClientCall(result);
  assert.deepEqual(close, { methodName: 'closeClient', args: [result], callbackIndexes: [0] });
  const customJar = planCustomJarVersionCall('abc123', result);
  assert.deepEqual(customJar, { methodName: 'customJarVersion', args: ['abc123', result], callbackIndexes: [1] });
  const boot = planLaunchBLCOnBootCall('minimized', result);
  assert.deepEqual(boot, { methodName: 'launchBLCOnBoot', args: ['minimized', result], callbackIndexes: [1] });
});

test('settings-surface plans match the module 80434 startup push', () => {
  assert.deepEqual(planSetMinecraftDirCall('D:\\games\\.minecraft'), {
    methodName: 'setMinecraftDir',
    args: ['D:\\games\\.minecraft'],
    callbackIndexes: [],
  });
  const setJava = planSetJavaDirCall('C:\\Program Files\\Java\\bin', () => {});
  assert.equal(setJava.methodName, 'setJavaDir');
  assert.deepEqual(setJava.callbackIndexes, [1]);
  const getVersions = planGetAvailableVersionsCall(() => {});
  assert.equal(getVersions.methodName, 'getAvailableVersions');
  assert.deepEqual(getVersions.callbackIndexes, [0]);
  const setArgs = planSetAdditionalArgsCall({ memory: 2048 });
  assert.equal(setArgs.methodName, 'setAdditionalArgs');
  assert.equal(setArgs.args[0], '-Xmx2048M');
  assert.deepEqual(setArgs.callbackIndexes, []);
  assert.deepEqual(LAUNCH_SEQUENCE, ['setAdditionalArgs', 'checkForJarUpdates', 'launchClient']);
});

test('status code table matches module 51401', () => {
  assert.equal(LAUNCH_STATUS_CODES.SUCCESS, 0);
  assert.equal(LAUNCH_STATUS_CODES.LAUNCH_FAIL, -9);
  assert.equal(LAUNCH_STATUS_CODES.OPTIFINE_NOT_INSTALLED, -12);
  assert.equal(LAUNCH_STATUS_CODES.JAVA_NOT_VERIFIED, -27);
  assert.equal(LAUNCH_STATUS_CODES.NO_GRAPHICS_DRIVER, -31);
  assert.equal(LAUNCH_STATUS_CODES.JS_COULDNT_CALL_C, -100);
});

test('decision mapping reproduces module 4236', () => {
  assert.deepEqual(decideLaunchAction(0), { statusCode: 0, action: LAUNCH_DECISION_ACTIONS.DO_NOTHING_SUCCESS, message: '' });
  assert.deepEqual(decideLaunchAction(-9), { statusCode: -9, action: LAUNCH_DECISION_ACTIONS.SHOW_ERROR_BOX, message: 'LAUNCH_FAIL' });
  assert.deepEqual(decideLaunchAction(-12), { statusCode: -12, action: LAUNCH_DECISION_ACTIONS.OPTIFINE_SCAN, message: '' });
  assert.deepEqual(decideLaunchAction(-15), { statusCode: -15, action: LAUNCH_DECISION_ACTIONS.SHOW_LOGIN_MODAL, message: 'PROFILE_PARSING_ERROR' });
  assert.deepEqual(decideLaunchAction(-17), { statusCode: -17, action: LAUNCH_DECISION_ACTIONS.SHOW_OK_BOX, message: 'BANNED' });
  assert.deepEqual(decideLaunchAction(-21), { statusCode: -21, action: LAUNCH_DECISION_ACTIONS.SHOW_LOGIN_MODAL, message: 'MISSING_TOKEN' });
  assert.deepEqual(decideLaunchAction(-26), { statusCode: -26, action: LAUNCH_DECISION_ACTIONS.SHOW_BETA_ACCESS_BOX, message: '' });
  assert.deepEqual(decideLaunchAction(-27), { statusCode: -27, action: LAUNCH_DECISION_ACTIONS.SHOW_RESTART_MODAL, message: 'JAVA_NOT_VERIFIED' });
  assert.deepEqual(decideLaunchAction(-31), { statusCode: -31, action: LAUNCH_DECISION_ACTIONS.DO_NOTHING, message: '' });
  // Unknown codes fall back to SHOW_ERROR_BOX/ERROR_UNKNOWN (module 4236 default).
  assert.deepEqual(decideLaunchAction(12345), { statusCode: 12345, action: LAUNCH_DECISION_ACTIONS.SHOW_ERROR_BOX, message: 'ERROR_UNKNOWN' });
});

test('progress events parse the bundle payload fields', () => {
  // Shape from module 65094 P: {type, percent, name, bytesPerSec, extra_data:{fileName}}.
  const event = parseLaunchProgressEvent(
    JSON.stringify({ type: 'patchDataProgress', percent: 42, extra_data: { fileName: 'BLClient.jar' } }),
  );
  assert.equal(event.type, 'patchDataProgress');
  assert.equal(event.percent, 42);
  assert.equal(event.fileName, 'BLClient.jar');
  // Background events carry mcVersion top-level (module 65094 S).
  const background = parseLaunchProgressEvent(JSON.stringify({ type: 'updateFound', mcVersion: '1.8.9' }));
  assert.equal(background.mcVersion, '1.8.9');
  assert.equal(background.fileName, undefined);
  // Rate events carry bytesPerSec.
  const rate = parseLaunchProgressEvent(JSON.stringify({ type: 'optifineDownloadReceiveRate', bytesPerSec: 20480 }));
  assert.equal(rate.bytesPerSec, 20480);
});

test('quick launch server strings match the quick-launch call site', () => {
  // module ~1972737: j ? `singleplayer:${world}` : `multiplayer:${ip}`.
  assert.equal(buildQuickLaunchServer('singleplayer', 'world'), 'singleplayer:world');
  assert.equal(buildQuickLaunchServer('multiplayer', 'mc.example.net'), 'multiplayer:mc.example.net');
});

test('java download error table carries the updater bundle messages', () => {
  assert.equal(JAVA_DOWNLOAD_ERRORS[-2], 'Failed to download Java (-2).');
  assert.equal(JAVA_DOWNLOAD_ERRORS[-6], 'Failed to extract archive (-6).');
  assert.equal(JAVA_DOWNLOAD_ERRORS[-9], 'Failed to update registry (could be caused from not running admin) (-9).');
});
