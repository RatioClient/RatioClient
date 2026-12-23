/**
 * Launch flow test against a fake bridge, following the recovered 63016
 * signatures: isClientOpen guard, hasOptifineInstalled result 0 = installed,
 * installOptifine JSON progress events, jar update handover and the
 * launchClient payload shape.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { runLaunchFlow, CLIENT_ALREADY_OPEN_ERROR, BLC_VERSION_NUMBER, OPTIFINE_PROGRESS_STRINGS } from '../src/play-section.js';
import { createJarUpdateController } from '../src/jar-update-controller.js';

const fakeBridge = (options = {}) => {
  const calls = [];
  const jarDataHandlers = {};
  return {
    calls,
    available: () => true,
    invokeLaunchAppMethod: async (method, ...args) => {
      calls.push([method, ...args]);
      if (method === 'isClientOpen') return options.clientOpen ?? false;
      if (method === 'hasOptifineInstalled') return options.optifineInstalled ?? 0;
      if (method === 'installOptifine') {
        // Emulate the native progress events (JSON strings) then the result.
        const progress = args[4];
        for (const event of options.installEvents ?? [{ type: 'checkingOptifineUrl' }]) {
          progress(JSON.stringify(event));
        }
        return options.results && 'installOptifine' in options.results ? options.results.installOptifine : 0;
      }
      if (method === 'checkForJarUpdates') {
        jarDataHandlers.data = args[6];
        jarDataHandlers.done = args[7];
        if (!options.jarEvents) {
          // Deliver a minimal successful run: updateFound, one patch state, done.
          jarDataHandlers.data(JSON.stringify({ type: 'updateFound' }));
          jarDataHandlers.done(0);
        } else {
          for (const event of options.jarEvents) jarDataHandlers.data(JSON.stringify(event));
          jarDataHandlers.done(options.jarResult ?? 0);
        }
        return null;
      }
      return options.results && method in options.results ? options.results[method] : null;
    },
    invoke: async () => null,
    receive: () => () => {},
    restart: () => {},
    setJWT: () => {},
  };
};

test('refuses to launch when the client is already open (63016 guard)', async () => {
  const bridge = fakeBridge({ clientOpen: true });
  await assert.rejects(
    runLaunchFlow({
      bridge,
      jarUpdateController: createJarUpdateController(bridge),
      jsonFlags: {},
      uuid: 'u1',
      mcVersion: '1.8.9',
    }),
    (error) => error.message === CLIENT_ALREADY_OPEN_ERROR,
  );
  assert.deepEqual(bridge.calls.map(([method]) => method), ['isClientOpen']);
});

test('optifine installed (0): jar update then launchClient handover', async () => {
  const bridge = fakeBridge({ optifineInstalled: 0 });
  const handover = await runLaunchFlow({
    bridge,
    jarUpdateController: createJarUpdateController(bridge),
    jsonFlags: { betaJar: true, testJar: false, optifine: true },
    uuid: 'u1',
    mcVersion: '1.8.9',
    quickLaunchServer: 'mc.hypixel.net',
  });
  assert.equal(handover.version, '1.8.9');
  assert.equal(handover.betaJar, true);
  assert.equal(handover.testJar, false);
  assert.equal(handover.blcVersionNumber, BLC_VERSION_NUMBER);
  assert.equal(handover.optifine, true);
  assert.equal(handover.quickLaunchServer, 'mc.hypixel.net');
  assert.deepEqual(
    bridge.calls.map(([method]) => method),
    ['isClientOpen', 'hasOptifineInstalled', 'checkForJarUpdates', 'launchClient'],
  );
  const hasCall = bridge.calls.find(([method]) => method === 'hasOptifineInstalled');
  assert.deepEqual(hasCall.slice(1, 5), ['1.8.9', true, false, BLC_VERSION_NUMBER]);
  const jarCall = bridge.calls.find(([method]) => method === 'checkForJarUpdates');
  assert.deepEqual(jarCall.slice(1, 7), ['u1', '1.8.9', true, false, BLC_VERSION_NUMBER, true]);
  const launchCall = bridge.calls.find(([method]) => method === 'launchClient');
  assert.deepEqual(Object.keys(launchCall[1]), [
    'version',
    'optifine',
    'betaJar',
    'testJar',
    'blcVersionNumber',
    'progress',
    'callback',
    'quickLaunchServer',
  ]);
});

test('optifine missing: installOptifine runs with JSON progress events', async () => {
  const bridge = fakeBridge({ optifineInstalled: -1, results: { installOptifine: 0 } });
  const messages = [];
  await runLaunchFlow({
    bridge,
    jarUpdateController: createJarUpdateController(bridge),
    jsonFlags: {},
    uuid: 'u1',
    mcVersion: '1.8.9',
    onProgress: (message) => messages.push(message),
  });
  const installCall = bridge.calls.find(([method]) => method === 'installOptifine');
  assert.deepEqual(installCall.slice(1, 5), ['1.8.9', false, false, BLC_VERSION_NUMBER]);
  assert.equal(typeof installCall[5], 'function');
  assert.equal(typeof installCall[6], 'function');
  assert.ok(messages.includes('Downloading and installing optifine... this may take a few minutes. Please be patient.'));
  assert.ok(messages.includes(OPTIFINE_PROGRESS_STRINGS.checkingOptifineUrl));
  const handover = bridge.calls.find(([method]) => method === 'launchClient')[1];
  assert.equal(handover.optifine, true);
});

test('installOptifine result 0 marks optifine installed in the handover', async () => {
  const bridge = fakeBridge({ optifineInstalled: -1, results: { installOptifine: 0 } });
  const handover = await runLaunchFlow({
    bridge,
    jarUpdateController: createJarUpdateController(bridge),
    jsonFlags: {},
    uuid: 'u1',
    mcVersion: '1.8.9',
  });
  assert.equal(handover.optifine, true);
});

test('jar update data events route through the message table', async () => {
  const bridge = fakeBridge({
    jarEvents: [{ type: 'patchFilesProgress', percent: 42, extra_data: { fileName: 'BLClient-2.jar' } }],
  });
  const seen = [];
  const controller = createJarUpdateController(bridge);
  controller.subscribeProgress((message, state, fileName) => seen.push([message, state, fileName]));
  await runLaunchFlow({
    bridge,
    jarUpdateController: controller,
    jsonFlags: {},
    uuid: 'u1',
    mcVersion: '1.8.9',
  });
  assert.deepEqual(seen, [
    ['Patching BLClient-2.jar files 42%...', 'patchFilesProgress', 'BLClient-2.jar'],
    // The recovered done callback emits the updateDone message before
    // routing the result code (65094).
    ['Update done.', 'updateDone', 'BLClient.jar'],
  ]);
});

test('non-zero jar result reaches the error subscriber with the code', async () => {
  const bridge = fakeBridge({ jarEvents: [{ type: 'updateFound' }], jarResult: -32 });
  const errors = [];
  const controller = createJarUpdateController(bridge);
  controller.subscribeError((code) => errors.push(code));
  await assert.rejects(
    runLaunchFlow({ bridge, jarUpdateController: controller, jsonFlags: {}, uuid: 'u1', mcVersion: '1.8.9' }),
  );
  assert.deepEqual(errors, [-32]);
});
