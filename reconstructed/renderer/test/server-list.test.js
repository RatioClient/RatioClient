/**
 * Server-list tests (module 53813): quick-launch slot flow, servers.dat
 * import via get-server-list-file / server-list-received / server-list-error,
 * the "User not logged in" retry and the default-seeding fallback. Valid and
 * invalid payload cases against fake gRPC clients, plus verbatim
 * string-table assertions against reference/asar/app/static/js/
 * main.a563641a.js with the reference-workspace skip guard.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';
import {
  BLC_VERSION_BLC4,
  DEFAULT_MC_VERSION,
  DEFAULT_RESOLUTION,
  ICON_ERROR_TABLE,
  ITEMS_RETRY_MS,
  MIXPANEL_LAUNCH_GAME,
  MIXPANEL_QUICK_LAUNCH_ADD,
  MIXPANEL_QUICK_LAUNCH_REMOVE,
  QUICK_LAUNCH_ERROR_TABLE,
  QUICK_LAUNCH_ITEM_STRINGS,
  SET_SINGLE_PLAYER_WORLDS_CHANNEL,
  SERVER_SLOT_COUNT,
  SERVER_LIST_STRINGS,
  createInitialServerSlots,
  createInitialWorldSlots,
  createRefreshServerSlots,
  createServerListController,
  compareVersions,
  formatQuickLaunchError,
  formatWorldDowngradeWarning,
} from '../src/server-list.js';

const here = dirname(fileURLToPath(import.meta.url));
const bundlePath = join(here, '..', '..', '..', 'reference', 'asar', 'app', 'static', 'js', 'main.a563641a.js');
const bundleExists = existsSync(bundlePath);
const bundleText = bundleExists ? readFileSync(bundlePath, 'utf8') : '';

const fakeBridge = ({ available = true } = {}) => {
  const invokes = [];
  const launchCalls = [];
  const receives = {};
  return {
    invokes,
    launchCalls,
    receives,
    available: () => available,
    invoke: async (channel, ...args) => {
      invokes.push([channel, ...args]);
      return null;
    },
    invokeLaunchAppMethod: async (method, ...args) => {
      launchCalls.push([method, ...args]);
      return 'C:\\mc';
    },
    receive: (channel, callback) => {
      (receives[channel] = receives[channel] || []).push(callback);
      return () => delete receives[channel];
    },
    streamsRequest: async () => null,
  };
};

const fakeStorage = (values = {}) => {
  const store = { ...values };
  return {
    get: (key) => store[key],
    set: (key, value) => {
      store[key] = value;
    },
  };
};

const fakeLogger = () => {
  const errors = [];
  return { errors, error: (...args) => errors.push(args.join(' ')), silly: () => {} };
};

/** Recording gRPC client; respond via queue entries per method. */
const fakeQuicklaunch = (queue) => {
  const calls = [];
  const next = (method) => {
    const entry = (queue[method] || []).shift();
    if (!entry) throw new Error(`no queued response for ${method}`);
    return entry;
  };
  const record = (method) => (payload) => {
    calls.push([method, payload]);
    return Promise.resolve(next(method));
  };
  return {
    calls,
    getItems: record('getItems'),
    getDefaultItems: record('getDefaultItems'),
    addItem: record('addItem'),
    removeItem: record('removeItem'),
    updateItem: record('updateItem'),
    updateItemBulk: record('updateItemBulk'),
  };
};

const okItems = (items) => ({ payload: { success: true, items } });

test('initial slot shape mirrors the recovered Array(w) init', () => {
  const slots = createInitialServerSlots();
  assert.equal(slots.length, SERVER_SLOT_COUNT);
  assert.equal(SERVER_SLOT_COUNT, 10);
  assert.deepEqual(slots[0], { server_ip: '', server_name: '', mc_version: '', position: 0, icon_texture: '' });
  assert.deepEqual(slots[9].position, 9);
});

test('getItems with stored items updates each slot by position', async () => {
  const quicklaunch = fakeQuicklaunch({
    getItems: [
      okItems([
        { position: 0, server_ip: 'a', server_name: 'A', mc_version: '1.8.9', default_server: true },
        { position: 3, server_ip: 'b', server_name: 'B', mc_version: '1.16.5', icon_texture: 'tex' },
      ]),
    ],
  });
  const controller = createServerListController({ bridge: fakeBridge(), quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  const state = controller.getState();
  assert.equal(state.loading, false);
  assert.equal(state.slots[0].server_name, 'A');
  assert.equal(state.slots[0].default_server, true);
  assert.equal(state.slots[0].imported_server, false);
  assert.equal(state.slots[3].server_name, 'B');
  assert.equal(state.slots[3].icon_texture, 'tex');
  assert.equal(state.slots[1].server_name, '');
});

test('zero items triggers the servers.dat import with the recovered mc path fallback chain', async () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({ client_mc_path: 'D:\\mc-dir' });
  const quicklaunch = fakeQuicklaunch({ getItems: [okItems([])] });
  const controller = createServerListController({ bridge, quicklaunch, storage, jwt: 'j1' });
  await controller.load();
  assert.deepEqual(bridge.invokes, [['get-server-list-file', 'D:\\mc-dir']]);
  assert.ok(Array.isArray(bridge.receives['server-list-received']));
  assert.ok(Array.isArray(bridge.receives['server-list-error']));
});

test('the import path falls back to the awaited getMinecraftDir when client_mc_path is unset', async () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({});
  const quicklaunch = fakeQuicklaunch({ getItems: [okItems([])] });
  const controller = createServerListController({ bridge, quicklaunch, storage, jwt: 'j1' });
  await controller.load();
  assert.deepEqual(bridge.invokes, [['get-server-list-file', 'C:\\mc']]);
  assert.deepEqual(bridge.launchCalls.map(([method]) => method), ['getMinecraftDir']);
});

test('server-list-received adds the first ten servers by position with the recovered payload nesting', async () => {
  const bridge = fakeBridge();
  const storage = fakeStorage({ mcVersion: '1.20.1' });
  const servers = Array.from({ length: 12 }, (_, i) => ({ ip: { value: `ip${i}` }, name: { value: `srv${i}` } }));
  const addItemResults = Array.from({ length: 12 }, (_, i) => ({
    payload: { success: true, icon_texture: `tex${i}` },
  }));
  const quicklaunch = fakeQuicklaunch({ getItems: [okItems([])], addItem: addItemResults });
  const mixpanel = [];
  const controller = createServerListController({
    bridge,
    quicklaunch,
    storage,
    jwt: 'j1',
    microsoftJwt: 'mj1',
    onMixpanel: (event, payload) => mixpanel.push([event, payload]),
  });
  await controller.load();
  bridge.receives['server-list-received'][0]({
    value: { servers: { value: { value: servers } } },
  });
  await new Promise((resolve) => setTimeout(resolve, 0));
  const addCalls = quicklaunch.calls.filter(([method]) => method === 'addItem');
  assert.equal(addCalls.length, 10);
  addCalls.forEach(([method, payload], position) => {
    assert.equal(method, 'addItem');
    assert.deepEqual(payload.jwt, { jwt: 'j1', microsoft_jwt: 'mj1' });
    assert.equal(payload.item.server_ip, `ip${position}`);
    assert.equal(payload.item.server_name, `srv${position}`);
    assert.equal(payload.item.mc_version, '1.20.1');
    assert.equal(payload.item.position, position);
  });
  assert.equal(controller.getState().slots[0].server_name, 'srv0');
  assert.equal(controller.getState().slots[0].imported_server, true);
  assert.equal(controller.getState().slots[9].server_name, 'srv9');
  const [event, json] = mixpanel[0];
  assert.equal(event, MIXPANEL_QUICK_LAUNCH_ADD);
  const parsed = JSON.parse(json);
  assert.equal(parsed.domain, 'Launcher');
  assert.equal(parsed.launch_type, 'server');
  assert.equal(parsed.$mcVersion, '1.20.1');
  assert.equal(parsed.$serverIP, 'ip0');
});

test('mc_version falls back to the selector value and then to the 56492 default', async () => {
  const storage = fakeStorage({});
  const servers = [{ ip: { value: 'x' }, name: { value: 'X' } }];
  const quicklaunch = fakeQuicklaunch({ getItems: [okItems([])], addItem: [{ payload: { success: true } }] });
  const controller = createServerListController({
    bridge: fakeBridge(),
    quicklaunch,
    storage,
    jwt: 'j1',
    selectedMcVersion: '1.21.4',
  });
  await controller.load();
  controller.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(quicklaunch.calls.find(([m]) => m === 'addItem')[1].item.mc_version, '1.21.4');
  const fallbackController = createServerListController({
    bridge: fakeBridge(),
    quicklaunch: fakeQuicklaunch({ getItems: [okItems([])], addItem: [{ payload: { success: true } }] }),
    storage: fakeStorage({}),
    jwt: 'j1',
  });
  await fallbackController.load();
  fallbackController.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  const add = fallbackController.getState().slots[0];
  assert.equal(add.mc_version, DEFAULT_MC_VERSION);
  assert.equal(DEFAULT_MC_VERSION, '1.8.9');
});

test('ALREADY_EXISTS icon errors are not surfaced; other icon errors are', async () => {
  const bridge = fakeBridge();
  const servers = [{ ip: { value: 'x' }, name: { value: 'X' } }];
  const quicklaunch = fakeQuicklaunch({
    getItems: [okItems([])],
    addItem: [{ payload: { success: true, icon_error: 'ALREADY_EXISTS' } }],
  });
  const controller = createServerListController({ bridge, quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  controller.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(controller.getState().errorMessage, '');

  const failing = fakeQuicklaunch({
    getItems: [okItems([])],
    addItem: [{ payload: { success: true, icon_error: 'ICON_TOO_LARGE' } }],
  });
  const strict = createServerListController({ bridge: fakeBridge(), quicklaunch: failing, storage: fakeStorage({}), jwt: 'j1' });
  await strict.load();
  strict.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(strict.getState().errorMessage, 'ICON_TOO_LARGE');
});

test('server-list-error prefixes the recovered message and falls back to default seeding', async () => {
  const bridge = fakeBridge();
  const quicklaunch = fakeQuicklaunch({
    getItems: [
      okItems([]),
      // Second getItems response consumed by the post-seed refresh.
      okItems([{ position: 0, server_ip: 'd1', server_name: 'D1', mc_version: '1.8.9' }]),
    ],
    getDefaultItems: [{ payload: { success: true, items: [{ server_ip: 'd1', server_name: 'D1', mc_version: '1.8.9' }] } }],
    addItem: [{ payload: { success: true } }],
  });
  const controller = createServerListController({ bridge, quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  bridge.receives['server-list-error'][0]('servers.dat missing');
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(controller.getState().errorMessage, `${SERVER_LIST_STRINGS.serverListErrorPrefix}servers.dat missing`);
  assert.ok(quicklaunch.calls.some(([method]) => method === 'getDefaultItems'));
  assert.equal(controller.getState().slots[0].server_name, 'D1');
  assert.equal(controller.getState().slots[0].default_server, true);
});

test('"User not logged in" schedules the unbounded 6e4 ms retry', async () => {
  const timers = [];
  const quicklaunch = fakeQuicklaunch({ getItems: [{ payload: { err: 'User not logged in' } }] });
  const controller = createServerListController({
    bridge: fakeBridge(),
    quicklaunch,
    storage: fakeStorage({}),
    jwt: 'j1',
    scheduleTimer: (fn, ms) => timers.push([fn, ms]),
  });
  await controller.load();
  assert.equal(timers.length, 1);
  assert.equal(timers[0][1], ITEMS_RETRY_MS);
  assert.equal(ITEMS_RETRY_MS, 6e4);
});

test('addItem failures surface the payload error; a bare non-success surfaces the recovered import error', async () => {
  const bridge = fakeBridge();
  const servers = [{ ip: { value: 'x' }, name: { value: 'X' } }];
  // Recovered: payload.error -> x(payload.error) verbatim.
  const quicklaunch = fakeQuicklaunch({
    getItems: [okItems([])],
    addItem: [{ payload: { error: 'backend down' } }],
  });
  const controller = createServerListController({ bridge, quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  controller.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(controller.getState().errorMessage, 'backend down');
  // Recovered else branch (neither error nor success): importAddError.
  const fallback = fakeQuicklaunch({
    getItems: [okItems([])],
    addItem: [{ payload: { success: false } }],
  });
  const fallbackController = createServerListController({ bridge: fakeBridge(), quicklaunch: fallback, storage: fakeStorage({}), jwt: 'j1' });
  await fallbackController.load();
  fallbackController.handleReceived({ value: { servers: { value: { value: servers } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.equal(fallbackController.getState().errorMessage, SERVER_LIST_STRINGS.importAddError);
});

test('payload without the servers nesting seeds defaults (recovered else branch)', async () => {
  const bridge = fakeBridge();
  const quicklaunch = fakeQuicklaunch({
    getItems: [okItems([])],
    getDefaultItems: [{ payload: { success: true, items: [] } }],
  });
  const controller = createServerListController({ bridge, quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  controller.handleReceived({ value: { servers: { value: { value: null } } } });
  await new Promise((resolve) => setTimeout(resolve, 0));
  assert.ok(quicklaunch.calls.some(([method]) => method === 'getDefaultItems'));
});

test('success false without an error message shows the recovered check error', async () => {
  const quicklaunch = fakeQuicklaunch({ getItems: [{ payload: { success: false } }] });
  const controller = createServerListController({ bridge: fakeBridge(), quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  await controller.load();
  assert.equal(controller.getState().errorMessage, SERVER_LIST_STRINGS.checkError);
});

test('swapSlots swaps the two positions (recovered K drop handler)', () => {
  const controller = createServerListController({ bridge: fakeBridge(), quicklaunch: fakeQuicklaunch({ getItems: [okItems([])] }), storage: fakeStorage({}), jwt: 'j1' });
  controller.swapSlots(1, 3);
  const state = controller.getState();
  assert.equal(state.slots[1].position, 3);
  assert.equal(state.slots[3].position, 1);
});

test('recovered strings and call shapes appear verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  for (const value of Object.values(SERVER_LIST_STRINGS)) {
    assert.ok(bundleText.includes(value), `missing string: ${value}`);
  }
  assert.ok(bundleText.includes('get-server-list-file'));
  assert.ok(bundleText.includes('QuickLaunchService.getItems'));
  assert.ok(bundleText.includes('QuickLaunchService.getDefaultItems'));
  assert.ok(bundleText.includes('QuickLaunchService.addItem'));
  assert.ok(bundleText.includes('LAUNCHER_QUICK_LAUNCH_ADD'));
  assert.ok(bundleText.includes('await launcherApp.invokeLaunchAppMethod("getMinecraftDir")'));
  assert.ok(bundleText.includes('setTimeout(G,C)'));
  assert.ok(bundleText.includes('const w=10,k=3,C=6e4'));
  assert.ok(bundleText.includes('o.value.servers.value.value'));
});

// --- Round 2: slot item flows (40703), modals (86376/94523/15174) ---

const launchController = (options = {}) => {
  const launches = [];
  const modals = [];
  const dispatches = [];
  const mixpanel = [];
  const controller = createServerListController({
    bridge: fakeBridge(),
    quicklaunch: fakeQuicklaunch({}),
    storage: fakeStorage({ blcVersion: BLC_VERSION_BLC4 }),
    jwt: 'j1',
    launcher: { launch: (args) => launches.push(args) },
    onModal: (name) => modals.push(name),
    dispatch: (action) => dispatches.push(action),
    onMixpanel: (event, payload) => mixpanel.push([event, JSON.parse(payload)]),
    ...options,
  });
  return { controller, launches, modals, dispatches, mixpanel };
};

const fillSlot = (controller, position, overrides = {}) => {
  const state = controller.getState();
  state.slots[position] = { ...state.slots[position], server_name: `srv${position}`, server_ip: `ip${position}`, mc_version: '1.8.9', ...overrides };
};

test('launchSlot runs the recovered gate order and hands off multiplayer:<ip>', () => {
  const { controller, launches, modals, dispatches, mixpanel } = launchController();
  fillSlot(controller, 0);
  controller.launchSlot(0, { versions: [{ version: '1.8.9' }], uuid: 'u1' });
  assert.deepEqual(launches, [{ uuid: 'u1', mcVersion: '1.8.9', quickLaunchServer: 'multiplayer:ip0' }]);
  // MINECRAFT_LAUNCHING dispatch (81839 nV) precedes the orchestrator call.
  assert.deepEqual(dispatches, [{ type: 'MINECRAFT_LAUNCHING', payload: { processStatus: 'LAUNCHING' } }]);
  const [event, parsed] = mixpanel[0];
  assert.equal(event, MIXPANEL_LAUNCH_GAME);
  assert.equal(parsed.launch_type, 'server');
  assert.equal(parsed.$mcVersion, '1.8.9');
  assert.equal(parsed.serverIP, 'ip0');
  assert.equal(modals.length, 0);
});

test('launchSlot builds the recovered setAdditionalArgs chain with unset coercions', async () => {
  const bridge = fakeBridge();
  const controller = createServerListController({
    bridge,
    quicklaunch: fakeQuicklaunch({}),
    storage: fakeStorage({ blcVersion: BLC_VERSION_BLC4, client_memory: 4096 }),
    jwt: 'j1',
    launcherStatus: () => 'IDLE',
  });
  fillSlot(controller, 0);
  await controller.launchSlot(0);
  const call = bridge.launchCalls.find(([method]) => method === 'setAdditionalArgs');
  assert.equal(call[1], '-Xmx4096M');
  // 44743 J defaults; unsetTrue/unsetFalse coercions verbatim: show_servers
  // and offline_mode coerce to true when unset, debug/backup to false.
  assert.deepEqual(call.slice(2, 5), [DEFAULT_RESOLUTION.width, DEFAULT_RESOLUTION.height, true]);
  assert.equal(call[5], false);
  assert.equal(call[6], true);
  assert.deepEqual(call.slice(7, 9), ['forever', 'forever']);
  assert.equal(call[9], false);
  assert.equal(call[10], true);
  assert.equal(call[11], true);
  assert.equal(call[12], 102400);
  assert.equal(call.length, 13);
});

test('launchSlot gates: BLC3, imported slots, editing, status routing, versions, electron', () => {
  const wrongBlc = launchController({ storage: fakeStorage({ blcVersion: 3 }) });
  fillSlot(wrongBlc.controller, 0);
  wrongBlc.controller.launchSlot(0);
  assert.equal(wrongBlc.controller.getState().errorMessage, 'BLC3_IN_USE');

  const imported = launchController();
  fillSlot(imported.controller, 0, { imported_server: true });
  imported.controller.launchSlot(0);
  assert.deepEqual(imported.modals, ['quick-launch-add-edit-modal']);
  assert.equal(imported.launches.length, 0);

  const editing = launchController();
  fillSlot(editing.controller, 0);
  editing.controller.launchSlot(0, { isEditing: true });
  assert.deepEqual(editing.modals, ['quick-launch-add-edit-modal']);

  const patching = launchController({ launcherStatus: () => 'PATCHING', statusFlags: () => ({ jarPatcher: true, launchMessage: true, optifineInstaller: true }) });
  fillSlot(patching.controller, 0);
  patching.controller.launchSlot(0);
  assert.deepEqual(patching.modals, ['jar-patcher']);

  const badVersion = launchController();
  fillSlot(badVersion.controller, 0, { mc_version: '13.0' });
  badVersion.controller.launchSlot(0, { versions: [{ version: '1.8.9' }] });
  assert.equal(badVersion.controller.getState().errorMessage, 'VERSION_DOES_NOT_EXIST');
  assert.equal(badVersion.launches.length, 0);

  const offline = launchController({ bridge: fakeBridge({ available: false }) });
  fillSlot(offline.controller, 0);
  offline.controller.launchSlot(0);
  assert.deepEqual(offline.modals, ['launch-client']);
  assert.equal(offline.launches.length, 0);
});

test('launchSlot on a world slot hands off singleplayer:<folder|name>', () => {
  const { controller, launches, mixpanel } = launchController();
  fillSlot(controller, 0);
  const worlds = controller.getState().worldSlots;
  worlds[1] = { ...worlds[1], world_name: 'World', folder_name: 'WorldFolder', mc_version: '1.16.5' };
  controller.launchSlot(1, { family: 'world', versions: [{ version: '1.16.5' }] });
  assert.deepEqual(launches, [{ uuid: '', mcVersion: '1.16.5', quickLaunchServer: 'singleplayer:WorldFolder' }]);
  assert.equal(mixpanel[0][1].launch_type, 'single player');
});

test('removeItem clears the slot and emits the recovered REMOVE event', async () => {
  const quicklaunch = fakeQuicklaunch({ removeItem: [{ payload: { success: true } }] });
  const mixpanel = [];
  const controller = createServerListController({
    bridge: fakeBridge(),
    quicklaunch,
    storage: fakeStorage({ blcVersion: BLC_VERSION_BLC4 }),
    jwt: 'j1',
    onMixpanel: (event, payload) => mixpanel.push([event, JSON.parse(payload)]),
  });
  fillSlot(controller, 2, { default_server: true });
  await controller.removeItem(2);
  const state = controller.getState();
  assert.equal(state.slots[2].server_name, '');
  assert.equal(state.slots[2].default_server, false);
  assert.equal(quicklaunch.calls[0][0], 'removeItem');
  assert.deepEqual(quicklaunch.calls[0][1].item, { server_ip: 'ip2', server_name: 'srv2', mc_version: '1.8.9', position: 2 });
  const [event, parsed] = mixpanel[0];
  assert.equal(event, MIXPANEL_QUICK_LAUNCH_REMOVE);
  assert.equal(parsed.launch_type, 'server');
  assert.equal(parsed.$server_type, 'standard');
  assert.equal(parsed.serverIP, 'ip2');
});

test('removeItem surfaces payload errors and the %s fallback', async () => {
  const failing = fakeQuicklaunch({ removeItem: [{ payload: { error: 'NOT_EXISTS' } }] });
  const controller = createServerListController({ bridge: fakeBridge(), quicklaunch: failing, storage: fakeStorage({}), jwt: 'j1' });
  fillSlot(controller, 0);
  await controller.removeItem(0);
  assert.equal(controller.getState().errorMessage, 'NOT_EXISTS');
  const bare = fakeQuicklaunch({ removeItem: [{ payload: { success: false } }] });
  const fallback = createServerListController({ bridge: fakeBridge(), quicklaunch: bare, storage: fakeStorage({}), jwt: 'j1' });
  fillSlot(fallback, 0);
  await fallback.removeItem(0);
  assert.equal(fallback.getState().errorMessage, 'Unknown Error removing quick launch server: srv0');
});

test('saveServerEdits persists via updateItemBulk; failed_items keeps the empty-message quirk and refreshes', async () => {
  const quicklaunch = fakeQuicklaunch({
    updateItemBulk: [{ payload: { success: true, failed_items: [{ server_ip: 'ip9', error: 'INVALID_IP' }] } }],
    getItems: [okItems([{ position: 0, server_ip: 'ip0', server_name: 'srv0', mc_version: '1.8.9' }])],
  });
  const controller = createServerListController({ bridge: fakeBridge(), quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  fillSlot(controller, 0);
  fillSlot(controller, 1);
  await controller.saveServerEdits();
  const bulk = quicklaunch.calls.find(([m]) => m === 'updateItemBulk');
  assert.equal(bulk[1].items.length, 2);
  // Verbatim quirk: the recovered concat onto a const string surfaces ''.
  assert.equal(controller.getState().errorMessage, '');
  assert.equal(controller.getState().slots[0].server_name, 'srv0');
  assert.equal(controller.getState().slots[0].default_server, false);
  assert.equal(controller.getState().slots[3].server_name, '');
});

test('saveServerEdits without failed_items reports the reorder error on non-success', async () => {
  const quicklaunch = fakeQuicklaunch({ updateItemBulk: [{ payload: { success: false } }] });
  const controller = createServerListController({ bridge: fakeBridge(), quicklaunch, storage: fakeStorage({}), jwt: 'j1' });
  fillSlot(controller, 0);
  await controller.saveServerEdits();
  assert.equal(controller.getState().errorMessage, QUICK_LAUNCH_ITEM_STRINGS.reorderError);
});

test('upsertServerSlot adds with the ADD event and updates without one', async () => {
  const mixpanel = [];
  const quicklaunch = fakeQuicklaunch({
    addItem: [{ payload: { success: true, icon_texture: 'tex', default_server: false } }],
    updateItem: [{ payload: { success: true } }],
  });
  const controller = createServerListController({
    bridge: fakeBridge(),
    quicklaunch,
    storage: fakeStorage({}),
    jwt: 'j1',
    onMixpanel: (event, payload) => mixpanel.push([event, JSON.parse(payload)]),
  });
  await controller.upsertServerSlot(0, { serverName: 'New', serverIp: 'ipN', mcVersion: '1.16.5' });
  assert.equal(quicklaunch.calls[0][0], 'addItem');
  assert.equal(controller.getState().slots[0].server_name, 'New');
  assert.equal(controller.getState().slots[0].imported_server, false);
  assert.equal(mixpanel[0][0], MIXPANEL_QUICK_LAUNCH_ADD);
  assert.equal(mixpanel[0][1].$serverIP, 'ipN');
  await controller.upsertServerSlot(0, { serverName: 'Renamed', serverIp: 'ipN', mcVersion: '1.16.5' });
  assert.equal(quicklaunch.calls[1][0], 'updateItem');
  assert.equal(controller.getState().slots[0].server_name, 'Renamed');
  assert.equal(mixpanel.length, 1);
});

test('upsertServerSlot logs icon errors through the 18755 table and surfaces the %s messages', async () => {
  const errors = [];
  const quicklaunch = fakeQuicklaunch({
    addItem: [{ payload: { success: true, icon_error: 'PING_TIMEOUT' } }],
    updateItem: [{ payload: { success: false } }],
  });
  const controller = createServerListController({
    bridge: fakeBridge(),
    quicklaunch,
    storage: fakeStorage({}),
    jwt: 'j1',
    logger: { error: (...args) => errors.push(args.join(' ')), silly: () => {} },
  });
  await controller.upsertServerSlot(0, { serverName: 'A', serverIp: 'a', mcVersion: '1.8.9' });
  assert.equal(errors[0], `${SERVER_LIST_STRINGS.iconServiceError} ${ICON_ERROR_TABLE.PING_TIMEOUT}`);
  fillSlot(controller, 1);
  await controller.upsertServerSlot(1, { serverName: 'B', serverIp: 'b', mcVersion: '1.8.9' });
  assert.equal(controller.getState().errorMessage, 'Unknown Error updating quick launch server: b');
  const fresh = fakeQuicklaunch({ addItem: [{ payload: { success: false } }] });
  const bare = createServerListController({ bridge: fakeBridge(), quicklaunch: fresh, storage: fakeStorage({}), jwt: 'j1' });
  await bare.upsertServerSlot(2, { serverName: 'C', serverIp: 'c', mcVersion: '1.8.9' });
  assert.equal(bare.getState().errorMessage, QUICK_LAUNCH_ITEM_STRINGS.addError);
});

test('saveWorldSlot persists through set-single-player-worlds-json and emits ADD on first set', async () => {
  const bridge = fakeBridge();
  const mixpanel = [];
  const controller = createServerListController({
    bridge,
    quicklaunch: fakeQuicklaunch({}),
    storage: fakeStorage({}),
    jwt: 'j1',
    onMixpanel: (event, payload) => mixpanel.push([event, JSON.parse(payload)]),
  });
  await controller.saveWorldSlot(1, { worldName: 'World', folderName: 'Folder', mcVersion: '1.16.5', iconTexture: 'grass' });
  const invoke = bridge.invokes[0];
  assert.equal(invoke[0], SET_SINGLE_PLAYER_WORLDS_CHANNEL);
  assert.equal(invoke[1].minecraftPath, 'C:\\mc');
  assert.equal(invoke[1].newData[1].world_name, 'World');
  assert.equal(invoke[1].newData[1].mc_version, '1.16.5');
  const [event, parsed] = mixpanel[0];
  assert.equal(event, MIXPANEL_QUICK_LAUNCH_ADD);
  assert.equal(parsed.launch_type, 'single player');
  assert.equal(parsed.$worldName, 'World');
  await controller.saveWorldSlot(1, { worldName: 'Renamed', folderName: 'Folder', mcVersion: '1.16.5', iconTexture: 'grass' });
  assert.equal(mixpanel.length, 1, 'no ADD on second save');
});

test('removeWorldSlot clears and emits the single-player REMOVE event', async () => {
  const bridge = fakeBridge();
  const mixpanel = [];
  const controller = createServerListController({
    bridge,
    quicklaunch: fakeQuicklaunch({}),
    storage: fakeStorage({}),
    jwt: 'j1',
    onMixpanel: (event, payload) => mixpanel.push([event, JSON.parse(payload)]),
  });
  await controller.saveWorldSlot(0, { worldName: 'W', folderName: 'F', mcVersion: '1.8.9', iconTexture: 'grass' });
  mixpanel.length = 0;
  await controller.removeWorldSlot(0);
  assert.equal(controller.getState().worldSlots[0].world_name, '');
  assert.equal(bridge.invokes[bridge.invokes.length - 1][0], SET_SINGLE_PLAYER_WORLDS_CHANNEL);
  const [event, parsed] = mixpanel[0];
  assert.equal(event, MIXPANEL_QUICK_LAUNCH_REMOVE);
  assert.equal(parsed.launch_type, 'single player');
  assert.equal(parsed.$worldName, 'W');
});

test('world downgrade warning uses the recovered 26463 comparator and template', () => {
  assert.equal(compareVersions('1.8.9-foo', '1.8.9'), -1);
  assert.equal(compareVersions('1.8.9', '1.8.9-foo'), 1);
  assert.equal(compareVersions('1.9', '1.10'), -1);
  const imports = [{ levelName: 'World', levelVersion: '1.20.1', folderName: 'Folder' }];
  const controller = createServerListController({ bridge: fakeBridge(), quicklaunch: fakeQuicklaunch({}), storage: fakeStorage({}), jwt: 'j1' });
  controller.setSinglePlayerImports(imports);
  const worlds = controller.getState().worldSlots;
  worlds[0] = { ...worlds[0], world_name: 'World' };
  const warning = controller.getWorldVersionWarning(0, '1.16.5');
  assert.ok(warning.startsWith('"World" was last played in version 1.20.1; you set the version to 1.16.5.'));
  assert.equal(controller.getWorldVersionWarning(0, '1.21'), '');
  assert.equal(controller.getWorldVersionWarning(0, '1.16.5'), warning);
});

test('singlePlayerImports stays empty in the recovered static state', () => {
  const controller = createServerListController({ bridge: fakeBridge(), quicklaunch: fakeQuicklaunch({}), storage: fakeStorage({}), jwt: 'j1' });
  assert.deepEqual(controller.getState().singlePlayerImports, []);
  assert.deepEqual(createInitialWorldSlots().length, 3);
  assert.deepEqual(createRefreshServerSlots()[0].default_server, false);
});

test('15174 render rule and tables resolve codes at display time', () => {
  assert.equal(formatQuickLaunchError('VERSION_DOES_NOT_EXIST'), QUICK_LAUNCH_ERROR_TABLE.VERSION_DOES_NOT_EXIST);
  assert.equal(formatQuickLaunchError('ICON_TOO_LARGE'), 'ICON_TOO_LARGE');
  assert.equal(Object.keys(QUICK_LAUNCH_ERROR_TABLE).length, 12);
  assert.equal(Object.keys(ICON_ERROR_TABLE).length, 4);
  assert.equal(formatWorldDowngradeWarning('W', '1.20.1', '1.16.5').includes('we cannot guarantee that it will load or work.'), true);
});

test('round-2 call shapes and strings appear verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  const strings = [
    ...Object.values(QUICK_LAUNCH_ERROR_TABLE),
    ...Object.values(ICON_ERROR_TABLE),
    ...Object.values(QUICK_LAUNCH_ITEM_STRINGS),
  ];
  for (const value of strings) {
    assert.ok(bundleText.includes(value), `missing string: ${value}`);
  }
  for (const shape of [
    'QuickLaunchService.removeItem',
    'QuickLaunchService.updateItem',
    'QuickLaunchService.updateItemBulk',
    'LAUNCHER_QUICK_LAUNCH_REMOVE',
    'LAUNCHER_LAUNCH_GAME',
    'set-single-player-worlds-json',
    'multiplayer:${',
    'singleplayer:${',
    '-Xmx${m}M',
    'const l={width:854,height:480}',
    'IDLE:"IDLE",PATCHING:"PATCHING",LAUNCHING:"LAUNCHING",RUNNING:"RUNNING"',
    'MINECRAFT_LAUNCHING',
  ]) {
    assert.ok(bundleText.includes(shape), `missing shape: ${shape}`);
  }
});
