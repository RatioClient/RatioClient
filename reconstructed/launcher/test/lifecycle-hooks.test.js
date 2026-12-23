// Lifecycle-hook tests for src/main-wiring.ts: second-instance handling,
// the quit hooks, the badlion:// protocol registration and the webview
// security hooks. Evidence windows (background.js) cited inline.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const os = require('node:os');
const path = require('node:path');
const { wireLauncherMain } = require('../dist/main-wiring.js');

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
    exitCodes: [],
    relaunched: 0,
    lock: true,
    switches: [],
    whenReady: () => ({ then: (cb) => { cb(); } }),
    on(ev, fn) {
      (app.handlers[ev] ??= []).push(fn);
    },
    quit() {
      app.quitCalls += 1;
    },
    exit(code) {
      app.exitCodes.push(code);
    },
    relaunch() {
      app.relaunched += 1;
    },
    requestSingleInstanceLock: () => app.lock,
    setAppUserModelId() {},
    isDefaultProtocolClient: () => false,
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
      maximize() {},
      unmaximize() {},
      isMinimized: () => false,
      isMaximized: () => false,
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
  const shellCalls = [];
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
    shell: { openExternal: async (href) => shellCalls.push(href) },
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
  return { deps, ipc, app, windowsCreated, native, shellCalls, db, trayInstances: FakeTray.instances, FakeTray, assetCacheStarts };
}

test('second-instance restores the main window only after updaterFinished', () => {
  // background.js:851-861: show/restore/focus requires
  // updaterFinished && mainWindow alive; before open-main-window the
  // updaterFinished flag is still false.
  const { deps, ipc, app, windowsCreated } = makeDeps();
  wireLauncherMain(deps);
  const handler = app.handlers['second-instance'][0];
  const main = windowsCreated[1];

  handler();
  assert.equal(main.shown, 0, 'no restore before updaterFinished (856)');

  ipc.handlers['open-main-window'](); // showMainWindow + updaterFinished = true (1298-1299)
  assert.equal(main.shown, 1, 'open-main-window itself shows the window (992)');
  handler();
  assert.deepEqual([main.shown, main.restored, main.focused], [2, 1, 2]);
});

test('will-quit force-quits when the main window never prompted', () => {
  // background.js:1831-1842: !mainWindowPrompted -> app.quit() again.
  const { deps, app, ipc } = makeDeps();
  wireLauncherMain(deps);
  const quitCallsBefore = app.quitCalls;

  ipc.handlers['open-main-window']();
  assert.equal(app.quitCalls, quitCallsBefore, 'open-main-window itself does not quit');
  app.handlers['will-quit'][0]();
  assert.equal(app.quitCalls, quitCallsBefore, 'prompted: no forced exit');

  const { deps: deps2, app: app2 } = makeDeps();
  wireLauncherMain(deps2);
  app2.handlers['will-quit'][0]();
  assert.ok(app2.quitCalls > 0, 'unprompted will-quit forces the exit');
});

test('window-all-closed quits the application', () => {
  // background.js:1843-1846, verbatim.
  const { deps, app } = makeDeps();
  wireLauncherMain(deps);
  const quitCallsBefore = app.quitCalls;
  app.handlers['window-all-closed'][0]();
  assert.equal(app.quitCalls, quitCallsBefore + 1);
});

test('open-url is always prevented', () => {
  // background.js:1825-1830: registered inside will-finish-launching.
  const { deps, app } = makeDeps();
  wireLauncherMain(deps);
  app.handlers['will-finish-launching'][0]();
  assert.ok(app.handlers['open-url'], 'open-url registered under will-finish-launching');
  const event = { prevented: false, preventDefault() { event.prevented = true; } };
  app.handlers['open-url'][0](event, 'badlion://somewhere');
  assert.equal(event.prevented, true);
});

test('badlion:// protocol is claimed and served from the app directory', () => {
  // background.js:1719-1722. The shipped handler slices 7 characters —
  // 'badlion' without the '://' — so the URL keeps a leading '://' when
  // joined; the skeleton preserves the recovered quirk verbatim.
  let protocolHandler = null;
  const { deps } = makeDeps({
    protocol: {
      registerFileProtocol: (_scheme, handler) => {
        protocolHandler = handler;
        return true;
      },
    },
  });
  wireLauncherMain(deps);
  assert.ok(protocolHandler, 'registerFileProtocol("badlion") registered');
  let result = null;
  protocolHandler({ url: 'badlion://sub/dir.js' }, (cb) => {
    result = cb;
  });
  assert.deepEqual(result, { path: '/app/dist/://sub/dir.js' });
});

test('webview contents get the security hooks and external origins open externally', () => {
  // background.js:1853-1871.
  const { deps, app, shellCalls } = makeDeps();
  wireLauncherMain(deps);
  const hook = app.handlers['web-contents-created'][0];

  const wcHandlers = {};
  const contents = {
    getType: () => 'webview',
    on: (ev, fn) => {
      wcHandlers[ev] = fn;
    },
  };
  hook({}, contents);

  const prefs = { preload: '/somewhere.js', nodeIntegration: true };
  wcHandlers['will-attach-webview']({}, prefs);
  assert.equal(prefs.preload, undefined, 'preload stripped (1858)');
  assert.equal(prefs.nodeIntegration, false, 'nodeIntegration disabled (1860)');

  const nav = { prevented: false, preventDefault() { nav.prevented = true; } };
  wcHandlers['will-navigate'](nav, 'https://evil.example.com/page');
  assert.equal(nav.prevented, true, 'non-support origins are blocked in-webview (1866)');
  assert.deepEqual(shellCalls, ['https://evil.example.com/page']);

  const nav2 = { prevented: false, preventDefault() { nav2.prevented = true; } };
  wcHandlers['will-navigate'](nav2, 'https://support.badlion.net/article');
  assert.equal(nav2.prevented, false, 'support.badlion.net stays in-webview');
  assert.equal(shellCalls.length, 1);
});

test('closing the updater window before the main prompt drives the native suicide path', () => {
  // background.js:1798-1810: !mainWindowPrompted -> launchApp.suicide,
  // then handleShutdown destroys everything and stops the native child.
  const { deps, windowsCreated, native } = makeDeps();
  wireLauncherMain(deps);
  const updaterWin = windowsCreated[0];

  updaterWin.handlers.closed();
  const suicide = native.calls.find(([n]) => n === 'suicide');
  assert.ok(suicide, 'suicide pushed to the native core');
  assert.equal(typeof suicide[1], 'function');
  suicide[1](); // the callback runs handleShutdown
  assert.ok(native.stopped, 'native host stopped by shutdown (skeleton hygiene)');
  assert.ok(windowsCreated.every((w) => w.destroyed), 'all windows destroyed');
});

test('badlion-shutdown runs the recovered handleShutdown teardown', () => {
  // background.js:2282-2284 + 1077-1105.
  const { deps, ipc, windowsCreated, native } = makeDeps();
  wireLauncherMain(deps);
  ipc.handlers['badlion-shutdown']();
  assert.ok(windowsCreated.every((w) => w.destroyed));
  assert.ok(native.stopped);
});

test('restart-application relaunches and closes or shuts down depending on the main window', () => {
  // background.js:1306-1322.
  const { deps, ipc, app, windowsCreated, native } = makeDeps();
  wireLauncherMain(deps);

  ipc.handlers['restart-application']();
  assert.equal(app.relaunched, 1, 'app.relaunch (1309)');
  assert.equal(windowsCreated[1].closedBy, 'close', 'mainWindow.close() (1315)');

  const { deps: deps2, ipc: ipc2, app: app2, windowsCreated: created2, native: native2 } = makeDeps();
  wireLauncherMain(deps2);
  created2[1].destroy(); // no main window anymore
  ipc2.handlers['restart-application']();
  assert.equal(app2.relaunched, 1);
  assert.ok(native2.stopped, 'handleShutdown path (1319)');
});

test('before-quit persists the chat window visibility once', () => {
  // background.js:1817-1824 + saveChatWindowState 2354-2362; read back at
  // showMainWindow (993).
  const { deps, app, ipc, windowsCreated, db } = makeDeps();
  wireLauncherMain(deps);
  const chat = windowsCreated[2];
  ipc.handlers['show-chat-window'](); // chat visible (2324-2342)

  app.handlers['before-quit'][0]();
  assert.equal(db['show_chat_window'], true, 'chat window alive and visible at quit');
  const savedAfterFirst = db['show_chat_window'];
  app.handlers['before-quit'][0]();
  assert.equal(db['show_chat_window'], savedAfterFirst, 'one-shot via chatWindowStateSavedOnQuit');
  assert.equal(typeof savedAfterFirst, 'boolean');
});
