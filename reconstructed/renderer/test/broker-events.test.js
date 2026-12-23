/**
 * Broker-events tests (minecraft_start / minecraft_stop / restart_machine):
 * valid and invalid payload cases against fake bridges, plus verbatim
 * string-table assertions against reference/asar/app/static/js/
 * main.a563641a.js with the reference-workspace skip guard.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';
import {
  BAC_UNINSTALL_INITIATED_KEY,
  MINECRAFT_ACTION_TYPES,
  MINECRAFT_EVENT_LOG_MESSAGES,
  RESTART_MACHINE_STRINGS,
  connectBrokerEvents,
  createMinecraftStateController,
  createPlayAnimationHook,
  createRestartMachineController,
  mountRestartMachineModals,
} from '../src/broker-events.js';

const here = dirname(fileURLToPath(import.meta.url));
const bundlePath = join(here, '..', '..', '..', 'reference', 'asar', 'app', 'static', 'js', 'main.a563641a.js');
const bundleExists = existsSync(bundlePath);
const bundleText = bundleExists ? readFileSync(bundlePath, 'utf8') : '';

const fakeBridge = () => {
  const invokes = [];
  const launchCalls = [];
  const receives = {};
  return {
    invokes,
    launchCalls,
    receives,
    available: () => true,
    invoke: async (channel, ...args) => {
      invokes.push([channel, ...args]);
      return null;
    },
    invokeLaunchAppMethod: async (method, ...args) => {
      launchCalls.push([method, ...args]);
      return null;
    },
    receive: (channel, callback) => {
      (receives[channel] = receives[channel] || []).push(callback);
      return () => delete receives[channel];
    },
  };
};

const fakeStorage = (values = {}) => {
  const store = { ...values };
  const written = [];
  return {
    written,
    get: (key) => store[key],
    set: (key, value) => {
      written.push([key, value]);
      store[key] = value;
    },
  };
};

const fakeLogger = () => {
  const lines = [];
  return { lines, silly: (...args) => lines.push(args.join(' ')), error: () => {} };
};

test('minecraft_start marks running and hides the window when the minimize flag is set (41362)', async () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({ client_minimize_mc_running: true });
  const logger = fakeLogger();
  const controller = createMinecraftStateController({ bridge, storage, logger });
  controller.handleStart();
  assert.equal(controller.isRunning(), true);
  assert.deepEqual(logger.lines, [
    MINECRAFT_EVENT_LOG_MESSAGES.start,
    MINECRAFT_EVENT_LOG_MESSAGES.hide,
  ]);
  assert.deepEqual(bridge.invokes, [['main-window-hide']]);
});

test('minecraft_start without the minimize flag leaves the window alone', () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({});
  const controller = createMinecraftStateController({ bridge, storage });
  controller.handleStart();
  assert.equal(controller.isRunning(), true);
  assert.deepEqual(bridge.invokes, []);
});

test('minecraft_stop shows the window per the minimize flag and quits per the close flag', async () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({ client_minimize_mc_running: true, client_close_mc_quit: true });
  const logger = fakeLogger();
  const controller = createMinecraftStateController({ bridge, storage, logger });
  controller.handleStart();
  controller.handleStop();
  assert.equal(controller.isRunning(), false);
  assert.deepEqual(logger.lines.slice(2), [
    MINECRAFT_EVENT_LOG_MESSAGES.stop,
    MINECRAFT_EVENT_LOG_MESSAGES.show,
    MINECRAFT_EVENT_LOG_MESSAGES.quit,
  ]);
  assert.deepEqual(bridge.invokes, [['main-window-hide'], ['main-window-show'], ['kill-application']]);
});

test('minecraft_stop without flags only swaps the running state', () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({});
  const controller = createMinecraftStateController({ bridge, storage });
  controller.handleStart();
  controller.handleStop();
  assert.deepEqual(bridge.invokes, []);
});

test('site-2 pair: pause on start, play on stop only when launcher_play_animation is set (10194)', () => {
  const calls = [];
  const animation = { play: () => calls.push('play'), pause: () => calls.push('pause') };
  const hook = createPlayAnimationHook({ bridge: fakeBridge(), storage: fakeStorage({ launcher_play_animation: true }), animation });
  hook.handleStart();
  hook.handleStop();
  assert.deepEqual(calls, ['pause', 'play']);
  const disabled = createPlayAnimationHook({ bridge: fakeBridge(), storage: fakeStorage({ launcher_play_animation: false }), animation });
  calls.length = 0;
  disabled.handleStart();
  disabled.handleStop();
  assert.deepEqual(calls, ['pause']);
});

test('restart_machine shows the recovered update modal; confirm invokes restartMachine with an empty callback', async () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({});
  const controller = createRestartMachineController({ bridge, storage });
  controller.show(RESTART_MACHINE_STRINGS.updateModalName);
  assert.equal(controller.isShown(), 'restart-machine-modal-update');
  await controller.confirm();
  assert.equal(controller.isShown(), null);
  const call = bridge.launchCalls[0];
  assert.equal(call[0], 'restartMachine');
  assert.equal(typeof call[1], 'function');
});

test('restart-machine uninstall variant: Later persists bac-uninstall-initiated', () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({});
  const controller = createRestartMachineController({ bridge, storage });
  controller.show(RESTART_MACHINE_STRINGS.uninstallModalName);
  controller.later();
  assert.deepEqual(storage.written, [[BAC_UNINSTALL_INITIATED_KEY, true]]);
  assert.equal(controller.isShown(), null);
});

test('restart-machine update variant: Later does not persist the uninstall flag', () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({});
  const controller = createRestartMachineController({ bridge, storage });
  controller.show(RESTART_MACHINE_STRINGS.updateModalName);
  controller.later();
  assert.deepEqual(storage.written, []);
});

test('restart-machine modal names outside module 98285 are rejected', () => {
  const controller = createRestartMachineController({ bridge: fakeBridge(), storage: fakeStorage({}) });
  assert.throws(() => controller.show('restart-machine-modal'), /not in recovered module 98285/);
});

test('connectBrokerEvents registers both minecraft_start handlers, both minecraft_stop handlers and restart_machine', () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({});
  const unsub = connectBrokerEvents(bridge, { storage });
  assert.deepEqual(Object.keys(bridge.receives).sort(), ['minecraft_start', 'minecraft_stop', 'restart_machine']);
  assert.equal(bridge.receives.minecraft_start.length, 2);
  assert.equal(bridge.receives.minecraft_stop.length, 2);
  assert.equal(bridge.receives.restart_machine.length, 1);
  // The second start registration pauses the animation hook target (no-op
  // default) and both stop handlers run without a launcher crash.
  bridge.receives.minecraft_start.forEach((handler) => handler());
  bridge.receives.minecraft_stop.forEach((handler) => handler());
  unsub();
  assert.deepEqual(Object.keys(bridge.receives), []);
});

test('connectBrokerEvents without a bridge is an inert no-op', () => {
  const unavailable = { available: () => false, receive: () => {} };
  assert.equal(connectBrokerEvents(unavailable, { storage: fakeStorage({}) }).toString(), '() => {}');
});

test('connectBrokerEvents without storage fails explicitly', () => {
  assert.throws(() => connectBrokerEvents(fakeBridge(), {}), /requires the jsonStorage client/);
});

test('mountRestartMachineModals renders both variants and reacts to state', { skip: typeof document === 'undefined' ? 'no DOM in node --test' : false }, () => {
  const root = document.createElement('div');
  const bridge = fakeBridge();
  const controller = createRestartMachineController({ bridge, storage: fakeStorage({}) });
  const render = mountRestartMachineModals(root, controller);
  const update = root.querySelector('#restartMachineModal-update');
  const uninstall = root.querySelector('#restartMachineModal-uninstall');
  assert.ok(update && uninstall);
  assert.ok(update.className.includes('hidden'));
  controller.show(RESTART_MACHINE_STRINGS.updateModalName);
  render({ shownModal: controller.isShown() });
  assert.ok(!update.className.includes('hidden'));
  assert.ok(uninstall.className.includes('hidden'));
  assert.equal(update.querySelector('h2').textContent, RESTART_MACHINE_STRINGS.title);
  assert.equal(update.querySelector('.modal-alert').textContent, RESTART_MACHINE_STRINGS.updateAlert);
  assert.equal(uninstall.querySelector('.modal-alert').textContent, RESTART_MACHINE_STRINGS.uninstallAlert);
});

test('recovered handler strings and registrations appear verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  for (const message of Object.values(MINECRAFT_EVENT_LOG_MESSAGES)) {
    assert.ok(bundleText.includes(`"${message}"`), `missing log message: ${message}`);
  }
  assert.equal(bundleText.split('receive("minecraft_start",').length - 1, 2, 'exactly two minecraft_start registrations');
  assert.equal(bundleText.split('receive("minecraft_stop",').length - 1, 2, 'exactly two minecraft_stop registrations');
  assert.ok(bundleText.includes('receive("restart_machine",'));
  assert.ok(bundleText.includes('showModal("restart-machine-modal-update")'));
  for (const value of [RESTART_MACHINE_STRINGS.title, RESTART_MACHINE_STRINGS.question, RESTART_MACHINE_STRINGS.updateAlert, RESTART_MACHINE_STRINGS.uninstallAlert, RESTART_MACHINE_STRINGS.later, RESTART_MACHINE_STRINGS.restartNow]) {
    assert.ok(bundleText.includes(`"${value}"`), `missing modal string: ${value}`);
  }
  assert.ok(bundleText.includes('invoke("kill-application")'));
  assert.ok(bundleText.includes('bac-uninstall-initiated'));
});

// --- Round 2: recovered 81839 presence actions behind the 41362 dispatches ---

test('minecraft_start dispatches LAUNCH_CANCELLED then MINECRAFT_START in recovered order', () => {
  const dispatched = [];
  const controller = createMinecraftStateController({
    bridge: fakeBridge(),
    storage: fakeStorage({}),
    dispatch: (action) => dispatched.push(action),
  });
  controller.handleStart();
  assert.deepEqual(dispatched, [
    { type: 'LAUNCH_CANCELLED', payload: { stopLaunch: false } },
    { type: 'MINECRAFT_START', payload: { processStatus: 'RUNNING' } },
  ]);
});

test('minecraft_stop dispatches LAUNCH_CANCELLED then MINECRAFT_STOP', () => {
  const dispatched = [];
  const controller = createMinecraftStateController({
    bridge: fakeBridge(),
    storage: fakeStorage({}),
    dispatch: (action) => dispatched.push(action),
  });
  controller.handleStart();
  controller.handleStop();
  assert.deepEqual(dispatched[2], { type: 'LAUNCH_CANCELLED', payload: { stopLaunch: false } });
  assert.deepEqual(dispatched[3], { type: 'MINECRAFT_STOP', payload: { processStatus: 'IDLE' } });
});

test('the 81839 enum and action types are verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  assert.ok(bundleText.includes('IDLE:"IDLE",PATCHING:"PATCHING",LAUNCHING:"LAUNCHING",RUNNING:"RUNNING"'));
  for (const value of Object.values(MINECRAFT_ACTION_TYPES)) {
    assert.ok(bundleText.includes(`"${value}"`), `missing action type: ${value}`);
  }
});
