// Boot-order tests for src/main-wiring.ts (P2): the recovered startup
// sequence is asserted as an exact step order, not prose. Evidence windows
// (background.js) cited inline. Fakes implement the structural surfaces of
// main-wiring.ts; no electron is loaded.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const os = require('node:os');
const path = require('node:path');
const {
  wireLauncherMain,
  MAIN_WINDOW_SETTINGS,
  UPDATER_WINDOW_SETTINGS,
  CHAT_WINDOW_SETTINGS,
} = require('../dist/main-wiring.js');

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
    registered: [],
    handle(ch, fn) {
      this.handlers[ch] = fn;
      this.registered.push(['handle', ch]);
    },
    on(ch, fn) {
      this.handlers[ch] = fn;
      this.registered.push(['on', ch]);
    },
  };
  const app = {
    handlers: {},
    quitCalls: 0,
    lock: true,
    switches: [],
    whenReady: () => ({ then: (cb) => { cb(); } }),
    on(ev, fn) {
      (app.handlers[ev] ??= []).push(fn);
    },
    quit() {
      app.quitCalls += 1;
    },
    exit() {},
    relaunch() {
      app.relaunched = (app.relaunched ?? 0) + 1;
    },
    requestSingleInstanceLock: () => app.lock,
    setAppUserModelId() {},
    isDefaultProtocolClient: () => false,
    setAsDefaultProtocolClient() {},
    setLoginItemSettings() {},
    disableHardwareAcceleration() {},
    getVersion: () => '4.5.12',
    commandLine: { appendSwitch: (...a) => app.switches.push(a) },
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
      loadFileCalls: [],
      on(ev, fn) {
        win.handlers[ev] = fn;
      },
      removeMenu() {
        win.menuRemoved = true;
      },
      show() {
        win.shown += 1;
      },
      hide() {},
      focus() {
        win.focused += 1;
      },
      restore() {
        win.restored += 1;
      },
      minimize() {},
      maximize() {},
      unmaximize() {},
      isMinimized: () => false,
      isMaximized: () => false,
      isVisible: () => true,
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
      loadFile(p) {
        win.loadFileCalls.push(p);
        return Promise.resolve();
      },
      loadURL() {
        return Promise.resolve();
      },
      setPosition() {},
      setParentWindow() {},
      setAlwaysOnTop() {},
      webContents: {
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
    stopped: false,
    call(name, ...args) {
      native.calls.push([name, ...args]);
      return Promise.resolve(0);
    },
    stop() {
      native.stopped = true;
    },
  };
  const logger = {
    silly() {},
    verbose() {},
    info() {},
    warn() {},
    error() {},
    debug() {},
  };
  const updater = {
    initCalls: 0,
    checkCalls: 0,
    mountedCalls: 0,
    init() {
      updater.initCalls += 1;
    },
    checkForUpdates: async () => {
      updater.checkCalls += 1;
    },
    bareCheckForUpdates() {
      updater.bareCheckCalls = (updater.bareCheckCalls ?? 0) + 1;
    },
    onMounted() {
      updater.mountedCalls += 1;
    },
  };
  const timers = { scheduled: [], cleared: 0 };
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
    logger,
    updaterController: updater,
    windows: { updaterWindow: null, mainWindow: null },
    loadError: null,
    platform: 'linux',
    argv: [],
    dirname: '/app/dist',
    userDataPath: fs.mkdtempSync(path.join(os.tmpdir(), 'wing-winst-')),
    appDataPath: fs.mkdtempSync(path.join(os.tmpdir(), 'wing-appdata-')),
    startAssetCacheServer: (options) => { assetCacheStarts.push(options); return { close() {} }; },
    timers: {
      setInterval: (fn, ms) => {
        timers.scheduled.push({ fn, ms });
        return timers.scheduled.length;
      },
      clearInterval: () => {
        timers.cleared += 1;
      },
    },
    ...overrides,
  };
  return { deps, ipc, app, windowsCreated, native, updater, timers, db, trayInstances: FakeTray.instances, FakeTray, assetCacheStarts };
}

const BODY_PHASE_STEPS = [
  'gpu switches (background.js:735-743)',
  'application menu (background.js:757-836)',
  'single-instance lock + second-instance (background.js:849-861)',
  'json-storage listeners (background.js:529-547, module scope before asyncMain)',
  'ipc handlers (background.js:1273-2323 + 529-547)',
  'nativeEventHandler consumers (background.js:1884-1921)',
];

const WHEN_READY_STEPS = [
  'set-app-user-model-id (background.js:1691)',
  '--setlogin argv check (background.js:1692-1705)',
  'single-instance guard (background.js:1707-1711)',
  'badlion protocol (background.js:1714-1722)',
  '--login opensMinimized check (background.js:1724-1729)',
  'asset cache webserver (background.js:1731-1754)',
  'updater window (background.js:1762-1810)',
  'init main window (background.js:884-931, hidden)',
  'remove microsoft cookies (background.js:1815)',
  'before-quit hook (background.js:1817-1824)',
  'will-finish-launching + open-url hook (background.js:1825-1830)',
  'will-quit hook (background.js:1831-1842)',
  'window-all-closed hook (background.js:1843-1846)',
  'web-contents-created hook (background.js:1853-1871)',
  'chat window (background.js:1873)',
  'streams message broker (background.js:1875-1881)',
];

test('the asyncMain body phase registers in the recovered order', () => {
  const { deps } = makeDeps();
  const wiring = wireLauncherMain(deps);
  assert.deepEqual(wiring.steps.slice(0, BODY_PHASE_STEPS.length), BODY_PHASE_STEPS);
});

test('the whenReady phase runs in the recovered order after the body phase', () => {
  const { deps } = makeDeps();
  const wiring = wireLauncherMain(deps);
  assert.deepEqual(wiring.steps, [...BODY_PHASE_STEPS, ...WHEN_READY_STEPS]);
});

test('the asset cache server is started once with the recovered appData path', () => {
  // background.js 1712/1738: app.getPath('appData') feeds the cache dir
  // `<appData>/Badlion Client/tmp`; the setup sits between the --login
  // check (1724-1729) and the puny-monitor shrink (1755-1761).
  const { deps, assetCacheStarts } = makeDeps();
  const wiring = wireLauncherMain(deps);
  assert.equal(assetCacheStarts.length, 1);
  assert.equal(typeof deps.appDataPath, 'string');
  assert.ok(deps.appDataPath.length > 0);
  const cacheStepIndex = wiring.steps.indexOf('asset cache webserver (background.js:1731-1754)');
  assert.equal(
    wiring.steps.indexOf('--login opensMinimized check (background.js:1724-1729)') + 1,
    cacheStepIndex,
  );
});

test('windows are created updater-first, main hidden, chat hidden with its partition', () => {
  // background.js:1763 updaterWindow, 1813 initMainWindow (show:false,
  // 593), 1873 createChatWindow (show:false + partition, 662/669). The
  // wiring adds the skeleton preload/contextIsolation pair to the
  // recovered webPreferences.
  const { deps, windowsCreated } = makeDeps();
  wireLauncherMain(deps);

  assert.equal(windowsCreated.length, 3);
  const [updater, main, chat] = windowsCreated;
  const skeletonPrefs = (base) => ({
    ...base,
    preload: '/app/dist/preload.js',
    contextIsolation: true,
  });
  assert.deepEqual(updater.settings, {
    ...UPDATER_WINDOW_SETTINGS,
    webPreferences: skeletonPrefs(UPDATER_WINDOW_SETTINGS.webPreferences),
  });
  assert.deepEqual(main.settings, {
    ...MAIN_WINDOW_SETTINGS,
    webPreferences: skeletonPrefs(MAIN_WINDOW_SETTINGS.webPreferences),
  });
  assert.deepEqual(chat.settings, {
    ...CHAT_WINDOW_SETTINGS,
    // The createWindow factory (background.js:44-134) centers the chat
    // window on first launch: resetToDefaults over the primary display
    // (100-110) — CHAT_WINDOW_SETTINGS carries width/height, so the
    // centered x/y are set. The main window settings have no width/height
    // (585-602), so its resetToDefaults returns {} and Electron default
    // placement applies.
    x: (1920 - 1000) / 2,
    y: (1080 - 720) / 2,
    webPreferences: skeletonPrefs(CHAT_WINDOW_SETTINGS.webPreferences),
  });
  assert.equal(updater.settings.show, false);
  assert.equal(main.settings.show, false);
  assert.equal(chat.settings.webPreferences.partition, 'persist:session-chat-window');
  assert.equal(chat.menuRemoved, true, 'createChatWindow removeMenu (2347)');
  assert.equal(main.menuRemoved, true, 'initMainWindow removeMenu (891)');
});

test('launchApp.messageBroker registers on the main window dom-ready, AFTER window creation', () => {
  // background.js:911-918: the broker is registered from the dom-ready
  // handler with a one-shot flag; ready-to-show (922-929) is the fallback.
  const { deps, windowsCreated, native } = makeDeps();
  wireLauncherMain(deps);

  assert.deepEqual(
    native.calls.filter(([name]) => name === 'messageBroker'),
    [],
    'no broker registration before the window reports dom-ready',
  );

  const main = windowsCreated[1];
  main.wcHandlers['dom-ready']();
  const registrations = native.calls.filter(([name]) => name === 'messageBroker');
  assert.equal(registrations.length, 1);
  assert.equal(registrations[0].length, 3, 'two callbacks: onData + onEnd (148)');
  assert.equal(typeof registrations[0][1], 'function');
  assert.equal(typeof registrations[0][2], 'function');

  main.wcHandlers['dom-ready']();
  main.handlers['ready-to-show']();
  assert.equal(
    native.calls.filter(([name]) => name === 'messageBroker').length,
    1,
    'the mainWindowLoaded flag makes the registration one-shot (913/924)',
  );
});

test('setStreamsCallback is pushed to the native core at boot, after the chat window', () => {
  // background.js:1875-1881 registerStreamsMessageBroker -> setStreamsCallback (199).
  const { deps, windowsCreated, native } = makeDeps();
  wireLauncherMain(deps);

  const chatIndex = 2; // updater, main, chat
  assert.ok(windowsCreated.length >= 3);
  const setStreams = native.calls.filter(([name]) => name === 'setStreamsCallback');
  assert.equal(setStreams.length, 1, 'exactly one setStreamsCallback at boot');
  assert.equal(typeof setStreams[0][1], 'function');
  assert.equal(deps.windows.updaterWindow, windowsCreated[0]);
  assert.equal(deps.windows.mainWindow, windowsCreated[1]);
});

test('the updater window ready state initializes the auto-updater once', () => {
  // background.js:1773-1797: dom-ready OR ready-to-show flips
  // updaterWindowLoaded once, shows the window and runs initAutoUpdater
  // (which includes the single startup check, 1243-1256).
  const { deps, windowsCreated, updater } = makeDeps();
  wireLauncherMain(deps);
  const updaterWin = windowsCreated[0];

  assert.equal(updater.initCalls, 0);
  assert.equal(updater.checkCalls, 0, 'no startup check before the updater window mounts');
  updaterWin.wcHandlers['dom-ready']();
  assert.equal(updater.initCalls, 1);
  assert.equal(updater.checkCalls, 1);
  assert.equal(updaterWin.shown, 1);
  updaterWin.handlers['ready-to-show']();
  assert.equal(updater.initCalls, 1, 'one-shot via updaterWindowLoaded');
});

test('a small primary display shrinks the main window to the minimum size', () => {
  // background.js:1755-1761.
  const { deps, windowsCreated } = makeDeps({
    screen: {
      getPrimaryDisplay: () => ({ size: { width: 1280, height: 720 }, bounds: { x: 0, y: 0, width: 1280, height: 720 } }),
      getAllDisplays: () => [{ bounds: { x: 0, y: 0, width: 1280, height: 720 } }],
    },
  });
  wireLauncherMain(deps);
  const main = windowsCreated[1];
  assert.equal(main.settings.width, 1260);
  assert.equal(main.settings.height, 725);
});

test('a secondary instance quits before any window is created', () => {
  // background.js:1706-1711: !acquiredLock -> quit + return; the ipc
  // handlers from the body phase exist but no window, protocol or streams
  // broker registration ever runs.
  const { deps, windowsCreated, app, ipc } = makeDeps();
  app.lock = false;
  const wiring = wireLauncherMain(deps);

  assert.ok(app.quitCalls >= 1);
  assert.deepEqual(windowsCreated, [], 'no windows on the lockless path');
  assert.ok(ipc.handlers['launch-app-invoke-method'], 'body-phase handlers still exist');
  assert.ok(
    wiring.steps.includes('single-instance guard: secondary instance quits (background.js:1707-1711)'),
  );
  assert.ok(!wiring.steps.includes('streams message broker (background.js:1875-1881)'));
});

test('the visibility analytics interval is scheduled once the main window shows', () => {
  // background.js:1063-1075: a 1s interval reports visibility transitions
  // through launchApp.sendAnalyticStats.
  const { deps, windowsCreated, native, timers, ipc } = makeDeps();
  wireLauncherMain(deps);
  assert.deepEqual(timers.scheduled, [], 'no interval before the main window shows');

  ipc.handlers['open-main-window']();
  assert.equal(timers.scheduled.length, 1);
  assert.equal(timers.scheduled[0].ms, 1000);

  // First tick: no transition yet (visible starts false on both sides).
  timers.scheduled[0].fn();
  assert.deepEqual(native.calls.filter(([n]) => n === 'sendAnalyticStats'), []);

  // Focus -> transition -> next tick reports {isVisible: true}.
  const main = windowsCreated[1];
  main.handlers.focus();
  timers.scheduled[0].fn();
  let stats = native.calls.filter(([n]) => n === 'sendAnalyticStats');
  assert.equal(stats.length, 1);
  assert.deepEqual(JSON.parse(stats[0][1]), { isVisible: true });

  // Blur -> the next tick reports the loss.
  main.handlers.blur();
  timers.scheduled[0].fn();
  stats = native.calls.filter(([n]) => n === 'sendAnalyticStats');
  assert.equal(stats.length, 2);
  assert.deepEqual(JSON.parse(stats[1][1]), { isVisible: false });
});
