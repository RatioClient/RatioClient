// Main-direction ipc surface tests for src/main-wiring.ts (P1): every
// recovered handler behavior with fakes (no electron). Evidence windows
// (background.js / preload.js) cited inline. The single-player handlers run
// against a real temp directory because the wiring uses the real fs.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const os = require('node:os');
const path = require('node:path');
const zlib = require('node:zlib');
const {
  wireLauncherMain,
} = require('../dist/main-wiring.js');
const {
  LAUNCH_APP_INVOKE_METHOD_CHANNEL,
  LAUNCH_APP_CALLBACK_RESPONSE_CHANNEL,
  LAUNCH_APP_CALLBACK_SENTINEL,
} = require('../dist/ipc-channels.js');

class FakeTray {
  constructor(icon) {
    FakeTray.instances.push(this);
    this.icon = icon;
    this.toolTip = null;
    this.menu = null;
    this.handlers = {};
    this.destroyCalls = 0;
  }
  setToolTip(t) { this.toolTip = t; }
  setContextMenu(m) { this.menu = m; }
  on(ev, fn) { this.handlers[ev] = fn; }
  destroy() { this.destroyCalls += 1; }
}
FakeTray.instances = [];

function makeDeps(overrides = {}) {
  const assetCacheStarts = [];
  const ipc = {
    handlers: {},
    ons: {},
    registered: [],
    handle(ch, fn) {
      this.handlers[ch] = fn;
      this.registered.push(['handle', ch]);
    },
    on(ch, fn) {
      this.ons[ch] = fn;
      this.handlers[ch] = fn;
      this.registered.push(['on', ch]);
    },
  };
  const app = {
    handlers: {},
    quitCalls: 0,
    lock: true,
    whenReady: () => ({ then: (cb) => { cb(); } }),
    on(ev, fn) {
      (app.handlers[ev] ??= []).push(fn);
    },
    quit() {
      app.quitCalls += 1;
    },
    exit() {},
    relaunch() {},
    requestSingleInstanceLock: () => app.lock,
    setAppUserModelId() {},
    isDefaultProtocolClient: () => true,
    setAsDefaultProtocolClient() {},
    setLoginItemSettings(settings) {
      app.loginItemSettings = settings;
    },
    disableHardwareAcceleration() {},
    getVersion: () => '4.5.12',
    commandLine: { appendSwitch: () => {} },
  };
  const windowsCreated = [];
  function BrowserWindow(settings) {
    const win = {
      settings,
      handlers: {},
      wcHandlers: {},
      sent: [],
      shown: 0,
      focused: 0,
      restored: 0,
      closedBy: null,
      destroyed: false,
      minimized: false,
      maximized: false,
      visible: settings.show === true,
      loadFileCalls: [],
      on(ev, fn) {
        win.handlers[ev] = fn;
      },
      removeMenu() {},
      show() {
        win.visible = true;
        win.shown += 1;
      },
      hide() {
        win.visible = false;
      },
      focus() {
        win.focused += 1;
      },
      restore() {
        win.restored += 1;
      },
      minimize() {},
      maximize() {
        win.maximized = true;
      },
      unmaximize() {
        win.maximized = false;
      },
      isMinimized: () => win.minimized,
      isMaximized: () => win.maximized,
      isVisible: () => win.visible,
      isFocused: () => true,
      isDestroyed: () => win.destroyed,
      close() {
        win.closedBy = 'close';
      },
      destroy() {
        win.destroyed = true;
      },
      getBounds: () => ({ width: 1260, height: 725 }),
      setBounds() {},
      getPosition: () => [0, 0],
      getSize: () => [1260, 725],
      loadFile() {
        return Promise.resolve();
      },
      loadURL() {
        return Promise.resolve();
      },
      setPosition() {},
      setParentWindow() {},
      setAlwaysOnTop() {},
      webContents: {
        id: windowsCreated.length + 1,
        on(ev, fn) {
          win.wcHandlers[ev] = fn;
        },
        send(ch, data) {
          win.sent.push([ch, data]);
        },
        getUserAgent: () => 'UA/1.0',
      },
    };
    windowsCreated.push(win);
    return win;
  }
  const db = {};
  const native = {
    calls: [],
    callResults: {},
    call(name, ...args) {
      native.calls.push([name, ...args]);
      const result = native.callResults[name];
      return result === undefined ? Promise.resolve(0) : Promise.resolve(result);
    },
    stop() {},
  };
  const deps = {
    app,
    BrowserWindow,
    ipcMain: ipc,
    Menu: { buildFromTemplate: () => ({}), setApplicationMenu: () => {} },
    protocol: { registerFileProtocol: () => true },
    screen: {
      getPrimaryDisplay: () => ({ size: { width: 1920, height: 1080 }, bounds: { x: 0, y: 0, width: 1920, height: 1080 } }),
      getAllDisplays: () => [{ bounds: { x: 0, y: 0, width: 1920, height: 1080 } }],
    },
    session: {
      defaultSession: {
        cookies: { get: async () => [], remove: async () => {} },
        webRequest: { onBeforeSendHeaders: () => {}, onHeadersReceived: () => {} },
      },
      fromPartition: () => ({ webRequest: { onBeforeSendHeaders: () => {}, onHeadersReceived: () => {} } }),
    },
    clipboard: { writeImage() {} },
    nativeImage: { createFromPath: () => ({ isEmpty: () => true }) },
    Tray: FakeTray,
    shell: { openExternal: async () => {} },
    native,
    store: { store: db, get: (k) => db[k], set: (k, v) => { db[k] = v; }, delete: (k) => { delete db[k]; } },
    logger: { silly() {}, verbose() {}, info() {}, warn() {}, error() {}, debug() {} },
    updaterController: { init() {}, checkForUpdates: async () => {}, bareCheckForUpdates() {}, onMounted() {} },
    windows: { updaterWindow: null, mainWindow: null },
    loadError: null,
    platform: 'linux',
    argv: [],
    dirname: '/app/dist',
    userDataPath: fs.mkdtempSync(path.join(os.tmpdir(), 'wing-winst-')),
    appDataPath: fs.mkdtempSync(path.join(os.tmpdir(), 'wing-appdata-')),
    startAssetCacheServer: (options) => { assetCacheStarts.push(options); return { close() {} }; },
    timers: { setInterval: () => 0, clearInterval: () => {} },
    ...overrides,
  };
  return { deps, ipc, app, windowsCreated, native, db, trayInstances: FakeTray.instances, FakeTray, assetCacheStarts };
}

const fakeEvent = (senderId) => ({
  sender: { id: senderId, isDestroyed: () => false, send() {} },
});

test('launch-app-invoke-method marshals sentinel arguments into sender callbacks', () => {
  // background.js:1273-1293 + preload.js:181-201.
  const { deps, ipc, native, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const main = windowsCreated[1];
  const senderSends = [];
  const event = {
    sender: {
      id: main.webContents.id,
      isDestroyed: () => false,
      send: (channel, ...args) => senderSends.push([channel, ...args]),
    },
  };
  native.callResults.getAuthStatus = '{"status":"ok"}';

  const promise = ipc.handlers[LAUNCH_APP_INVOKE_METHOD_CHANNEL](
    event,
    'getAuthStatus',
    'hash-1',
    LAUNCH_APP_CALLBACK_SENTINEL,
    'extra',
  );
  // The sentinel became a callback pushed to the native core (1279-1285).
  const call = native.calls.find(([n]) => n === 'getAuthStatus');
  assert.ok(call, 'method invoked on the native core');
  assert.equal(typeof call[1], 'function');
  assert.equal(call[2], 'extra');

  // The callback fires the recovered response channel (1281).
  call[1]('cb-payload-a', 'cb-payload-b');
  assert.deepEqual(senderSends, [
    [LAUNCH_APP_CALLBACK_RESPONSE_CHANNEL, 'hash-1', { index: 0, callbackArgs: ['cb-payload-a', 'cb-payload-b'] }],
  ]);

  return promise.then((result) => {
    assert.equal(result, '{"status":"ok"}', 'the invocation result is the handler return value');
  });
});

test('launch-app-invoke-method guards a failed native load and shape violations', async () => {
  // 1274-1277 (loadError) plus the skeleton marshalling validation before
  // the child RPC boundary (launch-marshalling.ts).
  const { deps: badDeps, ipc: badIpc, native: badNative } = makeDeps({ loadError: 'load failed' });
  wireLauncherMain(badDeps);
  const result = await badIpc.handlers[LAUNCH_APP_INVOKE_METHOD_CHANNEL](
    fakeEvent(1),
    'getAuthStatus',
    'hash',
  );
  assert.equal(result, undefined);
  assert.ok(
    !badNative.calls.some(([n]) => n === 'getAuthStatus'),
    'no native call under a load error',
  );

  // launchClient has a recovered 8-argument shape; violating it must never
  // cross the RPC boundary.
  const { deps, ipc, native } = makeDeps();
  wireLauncherMain(deps);
  const bad = await ipc.handlers[LAUNCH_APP_INVOKE_METHOD_CHANNEL](
    fakeEvent(1),
    'launchClient',
    'hash',
    'only-one-arg',
  );
  assert.equal(bad, undefined);
  assert.ok(!native.calls.some(([n]) => n === 'launchClient'), 'rejected before the RPC');
});

test('get-app-loaded / get-app-load-error / get-app-version report the boot state', () => {
  // background.js:1294-1296.
  const { deps, ipc, app } = makeDeps();
  wireLauncherMain(deps);
  assert.equal(ipc.handlers['get-app-loaded'](), true);
  assert.equal(ipc.handlers['get-app-load-error'](), null);
  assert.equal(ipc.handlers['get-app-version'](), app.getVersion());

  const { deps: badDeps, ipc: badIpc } = makeDeps({ loadError: 'child exited with code 1' });
  wireLauncherMain(badDeps);
  assert.equal(badIpc.handlers['get-app-loaded'](), false);
  assert.equal(badIpc.handlers['get-app-load-error'](), 'child exited with code 1');
});

test('titlebar-resize toggles maximize state and takes no size arguments', () => {
  // background.js:1350-1359 (the bundle handler is `() => {...}`).
  const { deps, ipc, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const main = windowsCreated[1];

  ipc.handlers['titlebar-resize'](fakeEvent(main.webContents.id));
  assert.equal(main.maximized, true);
  ipc.handlers['titlebar-resize'](fakeEvent(main.webContents.id));
  assert.equal(main.maximized, false);
});

test('titlebar-close and titlebar-minimize target the main window only', () => {
  // background.js:1342-1348 / 1361-1365.
  const { deps, ipc, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const [updater, main] = windowsCreated;

  ipc.handlers['titlebar-close']();
  assert.equal(main.closedBy, 'close');
  assert.equal(updater.closedBy, null, 'the updater window is not closed by titlebar-close');
  ipc.handlers['titlebar-minimize']();
  assert.equal(main.shown, 0);
});

test('main-window-show maximizes a minimized window and focuses it', () => {
  // background.js:1331-1340.
  const { deps, ipc, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const main = windowsCreated[1];
  main.minimized = true;
  ipc.handlers['main-window-show']();
  assert.equal(main.shown, 1);
  assert.equal(main.maximized, true, 'isMinimized -> maximize (1335-1337)');
  assert.equal(main.focused, 1, 'focus (1338)');
});

test('start-on-system-boot routes by platform exactly like the bundle', () => {
  // background.js:1367-1382: string + Windows -> launchBLCOnBoot,
  // boolean + macOS -> setLoginItemSettings, everything else no-op.
  const { deps, ipc, app, native } = makeDeps({ platform: 'win32' });
  wireLauncherMain(deps);
  ipc.handlers['start-on-system-boot'](fakeEvent(1), 'no');
  const call = native.calls.find(([n]) => n === 'launchBLCOnBoot');
  assert.ok(call, 'Windows string value reaches the native core');
  assert.equal(call[1], 'no');
  assert.equal(typeof call[2], 'function');

  const { deps: macDeps, ipc: macIpc, app: macApp, native: macNative } = makeDeps({ platform: 'darwin' });
  wireLauncherMain(macDeps);
  macIpc.handlers['start-on-system-boot'](fakeEvent(1), true);
  assert.deepEqual(macApp.loginItemSettings, { openAtLogin: true });
  assert.ok(!macNative.calls.some(([n]) => n === 'launchBLCOnBoot'));

  const { deps: linuxDeps, ipc: linuxIpc, app: linuxApp, native: linuxNative } = makeDeps({ platform: 'linux' });
  wireLauncherMain(linuxDeps);
  linuxIpc.handlers['start-on-system-boot'](fakeEvent(1), true);
  assert.equal(linuxApp.loginItemSettings, undefined);
  assert.ok(!linuxNative.calls.some(([n]) => n === 'launchBLCOnBoot'));
});

test('echo forwards the argument array to the main window', () => {
  // background.js:1384-1389; the bundle's only echo self-invocation
  // targets check-auth.
  const { deps, ipc, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const main = windowsCreated[1];
  ipc.handlers['echo'](fakeEvent(main.webContents.id), 'check-auth', 'a', 'b');
  assert.deepEqual(main.sent, [['check-auth', ['a', 'b']]]);
});

test('router-navigate and backend-auth-state-complete relay to the main window', () => {
  // background.js:1403-1407 / 2253-2258.
  const { deps, ipc, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const main = windowsCreated[1];
  ipc.handlers['router-navigate'](fakeEvent(main.webContents.id), '/settings');
  ipc.handlers['backend-auth-state-complete'](fakeEvent(main.webContents.id), true);
  assert.deepEqual(main.sent, [
    ['router-navigate-received', '/settings'],
    ['backend-auth-state-complete', true],
  ]);
});

test('dispatch-auth-change-to-windows delivers to the CHAT window only', () => {
  // background.js:1397-1402: the bundle sends receive-auth-change to
  // chatWindow despite the channel name.
  const { deps, ipc, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const [updater, main, chat] = windowsCreated;
  ipc.handlers['dispatch-auth-change-to-windows'](fakeEvent(main.webContents.id), { jwt: 'T' });
  assert.deepEqual(chat.sent, [['receive-auth-change', { jwt: 'T' }]]);
  assert.deepEqual(main.sent, [], 'the main window is not a target');
  assert.deepEqual(updater.sent, []);
});

test('settings-update relays across windows based on the sender id', () => {
  // background.js:2312-2317: sender == main window -> chat window, else
  // -> main window. Same body for chat-settings-update (2318-2323).
  const { deps, ipc, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const [, main, chat] = windowsCreated;

  ipc.handlers['settings-update'](fakeEvent(main.webContents.id), { zoom: 1 });
  assert.deepEqual(chat.sent, [['settings-update', { zoom: 1 }]]);
  assert.deepEqual(main.sent, []);

  ipc.handlers['settings-update'](fakeEvent(999), { zoom: 2 });
  assert.deepEqual(main.sent, [['settings-update', { zoom: 2 }]]);

  ipc.handlers['chat-settings-update'](fakeEvent(chat.webContents.id), { fontSize: 12 });
  assert.deepEqual(main.sent.filter((s) => s[0] === 'chat-settings-update'), [
    ['chat-settings-update', { fontSize: 12 }],
  ]);
});

test('json-storage set-value deletes on undefined and stores otherwise', () => {
  // background.js:537-546.
  const { deps, ipc, db } = makeDeps();
  wireLauncherMain(deps);
  ipc.handlers['json-storage-set-value'](fakeEvent(1), 'client_memory', 4096);
  assert.equal(db['client_memory'], 4096);
  ipc.handlers['json-storage-set-value'](fakeEvent(1), 'client_memory', undefined);
  assert.equal('client_memory' in db, false, 'value === undefined -> delete (540)');
});

test('json-storage-get-database answers sendSync and invoke with the same snapshot', () => {
  // background.js:530-536 answers via event.returnValue; the skeleton also
  // registers the invoke handler the reconstructed renderer uses.
  const { deps, ipc, db } = makeDeps();
  db['existing'] = 'value';
  wireLauncherMain(deps);
  const syncEvent = { sender: { isDestroyed: () => false, send() {} } };
  ipc.ons['json-storage-get-database'](syncEvent);
  assert.deepEqual(syncEvent.returnValue, { existing: 'value' });
  assert.deepEqual(ipc.handlers['json-storage-get-database'](), { existing: 'value' });
});

test('single-player worlds json: missing file is created empty, valid files are parsed', async () => {
  // background.js:1623-1671 against a real temp directory (the wiring uses
  // the real fs module). readFile delivery is asynchronous, so each
  // assertion after a handler call waits a tick.
  const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-sp-'));
  const waitFor = async (cond) => {
    for (let i = 0; i < 100; i++) {
      if (cond()) return;
      await new Promise((resolve) => setTimeout(resolve, 5));
    }
    assert.ok(cond(), 'condition never met');
  };
  try {
    const { deps, ipc, windowsCreated } = makeDeps();
    wireLauncherMain(deps);
    const main = windowsCreated[1];

    // Missing file -> writeFileSync '{[]}' + send '{[]}' (1655-1660).
    ipc.handlers['get-single-player-worlds-json'](fakeEvent(main.webContents.id), dir);
    assert.equal(
      fs.readFileSync(path.join(dir, 'badlion_quick_launch_worlds_v2.json'), 'utf8'),
      '{[]}',
    );
    assert.deepEqual(main.sent, [['get-single-player-json-received', '{[]}']]);

    // Valid content -> parsed payload (1630).
    fs.writeFileSync(path.join(dir, 'badlion_quick_launch_worlds_v2.json'), '{"worlds":[1]}');
    ipc.handlers['get-single-player-worlds-json'](fakeEvent(main.webContents.id), dir);
    await waitFor(() => main.sent.length >= 2);
    assert.deepEqual(main.sent[1], ['get-single-player-json-received', { worlds: [1] }]);

    // Empty content -> rewrite '{[]}' (1633-1647).
    fs.writeFileSync(path.join(dir, 'badlion_quick_launch_worlds_v2.json'), '');
    ipc.handlers['get-single-player-worlds-json'](fakeEvent(main.webContents.id), dir);
    await waitFor(() => main.sent.length >= 3);
    assert.equal(
      fs.readFileSync(path.join(dir, 'badlion_quick_launch_worlds_v2.json'), 'utf8'),
      '{[]}',
    );
    assert.deepEqual(main.sent[2], ['get-single-player-json-received', '{[]}']);

    // set-single-player-worlds-json writes JSON.stringify(newData) (1678).
    ipc.handlers['set-single-player-worlds-json'](fakeEvent(main.webContents.id), {
      minecraftPath: dir,
      newData: { worlds: ['New World'] },
    });
    assert.equal(
      fs.readFileSync(path.join(dir, 'badlion_quick_launch_worlds_v2.json'), 'utf8'),
      '{"worlds":["New World"]}',
    );

    // Missing path -> the recovered error string (1662-1666).
    ipc.handlers['get-single-player-worlds-json'](fakeEvent(main.webContents.id), undefined);
    assert.deepEqual(main.sent.at(-1), [
      'single-player-list-error',
      `Your minecraft path isn't set correctly or missing.`,
    ]);
  } finally {
    fs.rmSync(dir, { recursive: true, force: true });
  }
});

test('the nbt list channels run the recovered discovery flow and unreachable channels stay unwired', async () => {
  // get-server-list-file (1409) / get-single-player-list-file (1591) run
  // through src/server-list.ts (round 4): real fs against a temp dir, with
  // the wired main window receiving the sends. webview-mouseup (1847) and
  // microsoft-new-oauth-cancel (2275) have no preload whitelist entry.
  const { deps, ipc, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const main = windowsCreated[1];
  const listDir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-surface-sl-'));
  try {
    fs.mkdirSync(path.join(listDir, 'saves'));
    ipc.handlers['get-server-list-file'](fakeEvent(main.webContents.id), listDir);
    assert.deepEqual(main.sent, [['server-list-error', `Your servers.dat file isn't set correctly or missing.`]]);

    fs.writeFileSync(
      path.join(listDir, 'servers.dat'),
      zlib.gzipSync(
        // Root compound with an empty servers list of compounds.
        Buffer.concat([
          Buffer.from([0x0a, 0x00, 0x00]),
          Buffer.from([0x09, 0x00, 0x07]),
          Buffer.from('servers'),
          Buffer.from([0x0a]),
          Buffer.from([0x00, 0x00, 0x00, 0x00]),
          Buffer.from([0x00]),
        ]),
      ),
    );
    ipc.handlers['get-server-list-file'](fakeEvent(main.webContents.id), listDir);
    // The NBT parse is asynchronous; wait for the send.
    for (let i = 0; main.sent.length < 2 && i < 100; i++) {
      await new Promise((resolve) => setTimeout(resolve, 5));
    }
    assert.equal(main.sent[1][0], 'server-list-received');
    const tree = main.sent[1][1];
    assert.equal(tree.type, 'compound');
    assert.deepEqual(tree.value.servers.value.value, []);

    ipc.handlers['get-single-player-list-file'](fakeEvent(main.webContents.id), undefined);
    assert.deepEqual(main.sent.at(-1), ['single-player-list-error', `Your minecraft path isn't set correctly or missing.`]);
    assert.equal(ipc.handlers['webview-mouseup'], undefined);
    assert.equal(ipc.handlers['microsoft-new-oauth-cancel'], undefined);
    assert.ok(ipc.handlers['send-streams-request'], 'registered by the streams broker (196)');
  } finally {
    fs.rmSync(listDir, { recursive: true, force: true });
  }
});

test('show-chat-window forwards the view payload to the chat window', () => {
  // background.js:2285-2290.
  const { deps, ipc, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const chat = windowsCreated[2];
  ipc.handlers['show-chat-window'](fakeEvent(1), 'chat-view-2');
  assert.equal(chat.shown, 1, 'showChatWindow (2286)');
  assert.deepEqual(chat.sent, [['chat-window-set-view', 'chat-view-2']]);
});

test('window-state getters match the recovered guards', () => {
  // background.js:2302-2311: focused also requires visible; both windows
  // boot hidden (593/662) and answer true only after being shown.
  const { deps, ipc, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const [updater, main, chat] = windowsCreated;
  assert.equal(ipc.handlers['get-main-window-open'](), false, 'hidden at boot');
  assert.equal(ipc.handlers['get-chat-window-open'](), false, 'hidden at boot');
  ipc.handlers['open-main-window']();
  assert.equal(ipc.handlers['get-main-window-open'](), true);
  assert.equal(ipc.handlers['get-main-window-focused'](), true);
  ipc.handlers['show-chat-window']();
  assert.equal(ipc.handlers['get-chat-window-open'](), true);
  assert.equal(ipc.handlers['get-chat-window-focused'](), true);
  assert.equal(updater.shown, 0, 'no window state getter touches the updater window');
});

test('oauth lifecycle channels reach the controller methods', () => {
  // background.js:2259-2274.
  const { deps, ipc, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  ipc.handlers['microsoft-oauth-flow-start'](fakeEvent(1));
  const promptWindow = windowsCreated[3]; // updater, main, chat, microsoft prompt
  assert.equal(promptWindow.settings.title, 'Sign in to your Microsoft account');
  ipc.handlers['microsoft-oauth-cancel'](fakeEvent(1));
  assert.equal(promptWindow.closedBy, 'close');
  ipc.handlers['microsoft-new-oauth-flow-account-info'](fakeEvent(1), 'account-info');
  assert.ok(
    deps.native.calls.some(([n, payload]) => n === 'newMicrosoftOAuth' && payload === 'account-info'),
  );
});

// -- catalog snapshots (skip gracefully when reference/ is absent) --

const BUNDLE_DIR = path.join(__dirname, '..', '..', '..', 'reference', 'asar', 'app');
const bundleAvailable = fs.existsSync(path.join(BUNDLE_DIR, 'background.js'));

test('catalog snapshot: INVOKE_CHANNELS equals the shipped preload invoke whitelist', { skip: !bundleAvailable }, () => {
  const preload = fs.readFileSync(path.join(BUNDLE_DIR, 'preload.js'), 'utf8');
  const block = preload.match(/API_BRIDGE_INVOKE_WHITELIST_CHANNELS = \[([^\]]*)\]/)[1];
  const shipped = [...block.matchAll(/'([^']+)'/g)].map((m) => m[1]);
  const { INVOKE_CHANNELS } = require('../dist/ipc-channels.js');
  assert.deepEqual([...INVOKE_CHANNELS], shipped);
  assert.equal(INVOKE_CHANNELS.includes('invoke-launch-app-method'), false);
});

test('catalog snapshot: RECEIVE_CHANNELS equals the shipped preload receive whitelist', { skip: !bundleAvailable }, () => {
  const preload = fs.readFileSync(path.join(BUNDLE_DIR, 'preload.js'), 'utf8');
  const block = preload.match(/API_BRIDGE_RECEIVE_WHITELIST_CHANNELS = \[([^\]]*)\]/)[1];
  const shipped = [...block.matchAll(/'([^']+)'/g)].map((m) => m[1]);
  const { RECEIVE_CHANNELS } = require('../dist/ipc-channels.js');
  assert.deepEqual([...RECEIVE_CHANNELS], shipped);
  assert.equal(RECEIVE_CHANNELS.includes('launch-app-callback'), false, 'no invented transport channel');
});

test('catalog snapshot: the launchApp transport strings are the shipped ones', { skip: !bundleAvailable }, () => {
  const preload = fs.readFileSync(path.join(BUNDLE_DIR, 'preload.js'), 'utf8');
  assert.equal(LAUNCH_APP_INVOKE_METHOD_CHANNEL, 'launch-app-invoke-method');
  assert.equal(LAUNCH_APP_CALLBACK_RESPONSE_CHANNEL, 'launch-app-invoke-callback-response');
  assert.equal(LAUNCH_APP_CALLBACK_SENTINEL, '__invokeLaunchAppMethod__callback__');
  assert.ok(preload.includes("'launch-app-invoke-method'"), 'preload.js:197');
  assert.ok(preload.includes("'launch-app-invoke-callback-response'"), 'preload.js:172');
  assert.ok(preload.includes("'__invokeLaunchAppMethod__callback__'"), 'preload.js:183');
});

test('catalog snapshot: the registered invoke channels equal the bundle handler set minus the unreachable two', { skip: !bundleAvailable }, () => {
  const bundle = fs.readFileSync(path.join(BUNDLE_DIR, 'background.js'), 'utf8');
  const bundleChannels = [...bundle.matchAll(/ipcMain\.(?:handle|on)\('([^']+)'/g)].map((m) => m[1]);
  const bundleSet = new Set(bundleChannels);
  const { deps, ipc } = makeDeps();
  wireLauncherMain(deps);
  const registered = new Set(ipc.registered.map(([, ch]) => ch));
  // webview-mouseup (1847) and microsoft-new-oauth-cancel (2275) are
  // registered in the background bundle but unreachable from the renderer.
  bundleSet.delete('webview-mouseup');
  bundleSet.delete('microsoft-new-oauth-cancel');
  for (const channel of bundleSet) {
    assert.ok(registered.has(channel), `${channel} must be registered by the wiring`);
  }
  // The skeleton's only extra registration is the invoke-compat
  // json-storage-get-database .handle alongside the recovered .on.
  for (const channel of registered) {
    assert.ok(
      bundleSet.has(channel) || channel === 'json-storage-get-database',
      `${channel} must exist in the shipped bundle`,
    );
  }
});

test('the tray surface is created by showMainWindow with the recovered menu and icons (1003-1056)', () => {
  // background.js:1003-1056. The tray is created inside showMainWindow with
  // the verbatim three-item context menu, the platform-dependent icon path
  // (Windows uses .ico), the 'Badlion Client' tooltip and the
  // double-click show handler.
  const menuTemplates = [];
  const { deps, ipc, windowsCreated, trayInstances } = makeDeps({
    Menu: {
      buildFromTemplate: (template) => {
        menuTemplates.push(template);
        return { template };
      },
      setApplicationMenu: () => {},
    },
    nativeImage: { createFromPath: (p) => ({ isEmpty: () => true, sourcePath: p }) },
  });
  wireLauncherMain(deps);
  const main = windowsCreated[1];

  trayInstances.length = 0; // FakeTray.instances is shared across tests
  ipc.handlers['open-main-window']();
  assert.equal(trayInstances.length, 1);
  const tray = trayInstances[0];
  // The bundle passes nativeImage.createFromPath(iconpath) to the Tray.
  assert.equal(tray.icon.sourcePath, '/app/dist/../resources/small/small.png');
  assert.equal(tray.toolTip, 'Badlion Client');
  assert.ok(tray.menu, 'context menu attached');

  const template = menuTemplates.at(-1);
  assert.deepEqual(
    template.map((item) => item.label ?? item.type),
    ['Show Badlion Client', 'Minimize to Tray', 'separator', 'Quit'],
  );

  // Menu item behaviors (1006-1034).
  main.shown = 0;
  template[0].click();
  assert.equal(main.shown, 1, 'Show Badlion Client -> mainWindow.show()');
  template[1].click();
  assert.equal(main.visible, false, 'Minimize to Tray -> mainWindow.hide()');
  template[3].click();
  assert.equal(main.closedBy, 'close', 'Quit -> mainWindow.close()');

  // double-click shows the window (1052-1055).
  tray.handlers['double-click']();
  assert.equal(main.shown, 2, 'double-click -> mainWindow.show()');
});

test('the tray icon path uses the Windows .ico asset on win32 (1036-1042)', () => {
  const { deps, ipc, trayInstances } = makeDeps({
    platform: 'win32',
    nativeImage: { createFromPath: (p) => ({ isEmpty: () => true, sourcePath: p }) },
  });
  wireLauncherMain(deps);
  trayInstances.length = 0;
  ipc.handlers['open-main-window']();
  assert.equal(trayInstances.length, 1);
  assert.equal(trayInstances[0].icon.sourcePath, '/app/dist/../resources/icon.ico');
});

test('the tray is destroyed on shutdown, before-quit and will-quit (1080, 1820, 1833)', () => {
  const { deps, ipc, app, trayInstances } = makeDeps();
  wireLauncherMain(deps);
  trayInstances.length = 0;
  ipc.handlers['open-main-window']();
  const tray = trayInstances[0];
  assert.equal(tray.destroyCalls, 0);

  ipc.handlers['badlion-shutdown']();
  assert.equal(tray.destroyCalls, 1, 'handleShutdown destroys the tray first (1079-1082)');

  app.handlers['before-quit'].forEach((fn) => fn());
  assert.equal(tray.destroyCalls, 2, 'before-quit destroys the tray (1820-1822)');

  app.handlers['will-quit'].forEach((fn) => fn());
  assert.equal(tray.destroyCalls, 3, 'will-quit destroys the tray (1833-1835)');
});
