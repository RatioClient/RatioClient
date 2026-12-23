// Unit tests for src/oauth-window.ts — the Microsoft OAuth window lifecycle.
// Fixtures replicate the bundle mechanics: created BrowserWindow instances
// with registered will-redirect/closed listeners, the center-over-main-window
// math, and the main-window completion senders. Provenance inline.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const {
  MICROSOFT_OAUTH_AUTHORIZE_URL,
  NEW_MICROSOFT_OAUTH_AUTHORIZE_URL,
  MICROSOFT_OAUTH_REDIRECT_PREFIX,
  MICROSOFT_WINDOW_SETTINGS,
  NEW_MICROSOFT_WINDOW_SETTINGS,
  mapMicrosoftOAuthError,
  createOAuthWindowController,
} = require('../dist/oauth-window.js');

function fakeLogger() {
  const calls = { silly: [], info: [], error: [] };
  return {
    calls,
    silly: (...a) => calls.silly.push(a),
    info: (...a) => calls.info.push(a),
    error: (...a) => calls.error.push(a),
  };
}

function fakeMainWindow({ position = [100, 80], size = [1000, 700], destroyed = false } = {}) {
  const win = {
    destroyed,
    sent: [],
    isDestroyed: () => win.destroyed,
    webContents: { send: (channel, data) => win.sent.push([channel, data]) },
    getPosition: () => position,
    getSize: () => size,
  };
  return win;
}

// Mirrors Electron mechanics: destroy() kills the window without emitting
// 'closed'; close() emits it asynchronously — tests fire handlers.closed()
// explicitly to simulate the user-driven close.
function fakeOAuthWindow() {
  const win = {
    destroyed: false,
    handlers: {},
    loaded: null,
    closedBy: null,
    positionSet: null,
    menuRemoved: false,
    alwaysOnTop: null,
    parentSet: null,
    focusCount: 0,
    on(event, listener) {
      win.handlers[event] = listener;
    },
    removeMenu() {
      win.menuRemoved = true;
    },
    setPosition(x, y) {
      win.positionSet = [x, y];
    },
    setParentWindow(parent) {
      win.parentSet = parent;
    },
    setAlwaysOnTop(flag, level) {
      win.alwaysOnTop = [flag, level];
    },
    focus() {
      win.focusCount += 1;
    },
    loadURL(url, options) {
      win.loaded = { url, options };
      return Promise.resolve();
    },
    destroy() {
      win.destroyed = true;
      win.closedBy = 'destroy';
    },
    close() {
      win.closedBy = 'close';
    },
    isDestroyed: () => win.destroyed,
    webContents: {},
  };
  return win;
}

function buildController({ mainWindow = fakeMainWindow(), cookies } = {}) {
  const created = [];
  const nativeCalls = [];
  const logger = fakeLogger();
  const controller = createOAuthWindowController({
    createWindow: (settings) => {
      const win = fakeOAuthWindow();
      win.settings = settings;
      created.push(win);
      return win;
    },
    getMainWindow: () => mainWindow,
    callNative: (name, ...args) => nativeCalls.push([name, ...args]),
    // getCookies is lazy in production (the session only exists post-ready);
    // the fake cookie store is served through the same thunk interface.
    getCookies: cookies ? () => cookies : undefined,
    logger,
  });
  return { controller, created, nativeCalls, logger, mainWindow };
}

function redirect(win, url) {
  const event = { prevented: false, preventDefault() { event.prevented = true; } };
  win.handlers['will-redirect'](event, url);
  return event;
}

const DESKTOP_REDIRECT = 'https://login.live.com/oauth20_desktop.srf?code=THECODE';

test('authorize URL constants are pinned verbatim from the bundle', () => {
  // background.js:2116-2119 and 2226-2229 (concatenation kept in source).
  assert.equal(
    MICROSOFT_OAUTH_AUTHORIZE_URL,
    'https://login.live.com/oauth20_authorize.srf?client_id=00000000402b5328&response_type=code' +
      '&scope=service%3A%3Auser.auth.xboxlive.com%3A%3AMBI_SSL' +
      '&redirect_uri=https%3A%2F%2Flogin.live.com%2Foauth20_desktop.srf',
  );
  assert.equal(
    NEW_MICROSOFT_OAUTH_AUTHORIZE_URL,
    'https://login.live.com/oauth20_authorize.srf?client_id=59c53b06-0558-4c63-a921-cb18178ab98a&response_type=code' +
      '&scope=XboxLive.signin+offline_access+openid+email' +
      '&redirect_uri=https%3A%2F%2Flogin.live.com%2Foauth20_desktop.srf',
  );
  assert.equal(MICROSOFT_OAUTH_REDIRECT_PREFIX, 'https://login.live.com/oauth20_desktop.srf');
});

test('window settings constants match background.js:623-651', () => {
  assert.deepEqual(MICROSOFT_WINDOW_SETTINGS, {
    title: 'Sign in to your Microsoft account',
    resizable: true,
    minWidth: 750,
    minHeight: 550,
    width: 1000,
    height: 650,
    show: true,
    webPreferences: { nodeIntegration: false, devTools: false, sandbox: false },
  });
  assert.deepEqual(NEW_MICROSOFT_WINDOW_SETTINGS, {
    title: 'Sign in to your Microsoft account',
    resizable: true,
    minWidth: 750,
    minHeight: 550,
    width: 900,
    height: 700,
    show: true,
    webPreferences: { nodeIntegration: false, devTools: false, sandbox: false },
  });
});

test('open-microsoft-prompt creates the Minecraft-login window centered over the main window', () => {
  // background.js:1910-1913 -> createMicrosoftWindow(false); math at
  // 2031-2045; removeMenu 2049; loadURL 2116-2123; always-on-top 2108-2110.
  const { controller, created } = buildController();
  controller.openMicrosoftPrompt();

  assert.equal(created.length, 1);
  const win = created[0];
  assert.deepEqual(win.settings, MICROSOFT_WINDOW_SETTINGS);
  // mainWindow at [100, 80] sized 1000x700; prompt 1000x650.
  assert.deepEqual(win.positionSet, [100, 105]);
  assert.equal(win.menuRemoved, true);
  assert.deepEqual(win.alwaysOnTop, [true, 'pop-up-menu'], 'no parent: forced above the game');
  assert.equal(win.parentSet, null);
  assert.deepEqual(win.loaded, {
    url: MICROSOFT_OAUTH_AUTHORIZE_URL,
    options: { reloadIgnoringCache: true },
  });
  assert.equal(win.focusCount, 1);
});

test('createMicrosoftWindow without a main window is a no-op', () => {
  // background.js:2025-2028: "No main window, how are we here?"
  const { controller, created } = buildController({ mainWindow: null });
  controller.createMicrosoftWindow(true);
  assert.deepEqual(created, []);
});

test('re-opening the prompt focuses the existing window instead of creating another', () => {
  // background.js:2019 "Only one window at a time", else-branch focus
  // at 2110-2112.
  const { controller, created } = buildController();
  controller.openMicrosoftPrompt();
  controller.openMicrosoftPrompt();
  assert.equal(created.length, 1);
  assert.equal(created[0].focusCount, 2);
  assert.ok(created[0].loaded, 'exactly one loadURL');
});

test('a captured redirect code destroys the window and reaches microsoftOAuth', () => {
  // background.js:2088-2101 (preventDefault, closeDetected, destroy) and
  // 1966-1972 (launchApp.microsoftOAuth with the verbatim flow-end forward).
  const { controller, created, nativeCalls, mainWindow } = buildController();
  controller.openMicrosoftPrompt();
  const win = created[0];

  const event = redirect(win, DESKTOP_REDIRECT);
  assert.equal(event.prevented, true, 'the redirect itself is blocked');
  assert.equal(win.closedBy, 'destroy', 'the window is destroyed, not closed');
  assert.equal(win.destroyed, true);

  assert.equal(nativeCalls.length, 1);
  assert.equal(nativeCalls[0][0], 'microsoftOAuth');
  assert.equal(nativeCalls[0][1], 'THECODE');
  assert.equal(typeof nativeCalls[0][2], 'function');

  // The native onData payload is forwarded verbatim to the modal (1968-1971).
  nativeCalls[0][2]('{"profile":"x"}');
  assert.deepEqual(mainWindow.sent, [['microsoft-oauth-flow-end', '{"profile":"x"}']]);

  // closeDetected suppresses the cancel path on the later closed event.
  win.handlers.closed();
  assert.equal(nativeCalls.length, 1, 'no cancelMicrosoftOAuth after a completed flow');
  assert.deepEqual(mainWindow.sent.length, 1, 'no duplicate flow-end');
});

test('redirect URLs whose code/error text is not a parameter are ignored', () => {
  // background.js:2079-2083: the early return for 'response_type%3Dcode'
  // style URLs — the gate matches on indexOf but searchParams find nothing.
  const { controller, created, nativeCalls } = buildController();
  controller.openMicrosoftPrompt();
  const win = created[0];

  const event = redirect(win, 'https://login.live.com/oauth20_desktop.srf?foo=response_type%3Dcode');
  assert.equal(event.prevented, false, 'no preventDefault on the parameter-less URL');
  assert.equal(win.destroyed, false);
  assert.deepEqual(nativeCalls, []);
});

test('non-redirect navigations never touch the interception state', () => {
  const { controller, created, nativeCalls } = buildController();
  controller.openMicrosoftPrompt();
  const win = created[0];
  const event = redirect(win, 'https://account.live.com/SomeOtherPage');
  assert.equal(event.prevented, false);
  assert.equal(win.destroyed, false);
  assert.deepEqual(nativeCalls, []);
});

test('OAuth error values map to the recovered main-side flow codes', () => {
  // handleResponseCode 1952-1963 + sendMicrosoftOAuthFlowError 2003-2011:
  // access_denied -> 1, server_error / temporarily_unavailable -> -22,
  // anything else -> -23; never a native call.
  const cases = [
    ['access_denied', 1],
    ['server_error', -22],
    ['temporarily_unavailable', -22],
    ['interaction_required', -23],
  ];
  for (const [errorValue, expected] of cases) {
    const { controller, created, nativeCalls, mainWindow, logger } = buildController();
    controller.openMicrosoftPrompt();
    redirect(created[0], `https://login.live.com/oauth20_desktop.srf?error=${errorValue}`);

    assert.deepEqual(mainWindow.sent, [['microsoft-oauth-flow-end', `{"err":${expected}}`]]);
    assert.deepEqual(nativeCalls, [], 'OAuth errors never reach the native core');
    assert.ok(logger.calls.error.some((a) => a[0] === 'Microsoft Auth - Minecraft account error'));
  }
});

test('mapMicrosoftOAuthError leaves a captured code unmapped', () => {
  assert.equal(mapMicrosoftOAuthError('access_denied'), 1);
  assert.equal(mapMicrosoftOAuthError('server_error'), -22);
  assert.equal(mapMicrosoftOAuthError('temporarily_unavailable'), -22);
  assert.equal(mapMicrosoftOAuthError('something_else'), -23);
  assert.equal(mapMicrosoftOAuthError(null), null);
});

test('closing the window before completing cancels natively and reports err 1', () => {
  // closed handler 2104-2113: cancelMicrosoftOAuth with a do-nothing
  // callback, then sendMicrosoftOAuthFlowError(1).
  const { controller, created, nativeCalls, mainWindow } = buildController();
  controller.openMicrosoftPrompt();
  const win = created[0];

  win.handlers.closed();
  assert.equal(win.closedBy, null, 'the closed handler does not close anything itself');
  assert.equal(nativeCalls.length, 1);
  assert.equal(nativeCalls[0][0], 'cancelMicrosoftOAuth');
  assert.equal(typeof nativeCalls[0][1], 'function');
  assert.doesNotThrow(() => nativeCalls[0][1](), 'the cancel callback does nothing');
  assert.deepEqual(mainWindow.sent, [['microsoft-oauth-flow-end', '{"err":1}']]);
});

test('close-microsoft-prompt closes an alive window and ignores missing ones', () => {
  // background.js:1914-1921: close only when the window exists, is not
  // destroyed, and has webContents.
  const { controller, created } = buildController();
  assert.doesNotThrow(() => controller.closeMicrosoftPrompt(), 'no window yet: no-op');
  assert.deepEqual(created, [], 'the close path never creates a window');

  controller.openMicrosoftPrompt();
  const win = created[0];
  controller.closeMicrosoftPrompt();
  assert.equal(win.closedBy, 'close');
  assert.equal(win.destroyed, false, 'close() does not destroy synchronously');

  // A destroyed window (redirect path) is left alone.
  const { controller: c2, created: created2 } = buildController();
  c2.openMicrosoftPrompt();
  created2[0].destroy();
  c2.closeMicrosoftPrompt();
  assert.equal(created2[0].closedBy, 'destroy', 'no additional close call on a destroyed window');

  // A window without webContents is left alone (1916-1920 guard).
  const { controller: c3, created: created3 } = buildController();
  c3.openMicrosoftPrompt();
  created3[0].webContents = null;
  c3.closeMicrosoftPrompt();
  assert.equal(created3[0].closedBy, null);
});

test('microsoft-oauth-cancel shares the close-microsoft-prompt semantics', () => {
  // background.js:2262-2267: the ipc cancel handler uses the same
  // close-if-exists body as the broker event (1914-1921).
  const { controller, created } = buildController();
  controller.openMicrosoftPrompt();
  controller.closeMicrosoftPrompt();
  assert.equal(created[0].closedBy, 'close');
});

test('the new-flow window loads its own URL and hands the code straight to the renderer', () => {
  // createNewMicrosoftWindow 2115-2257; handleNewResponseCode 1975-1991:
  // NO native call for the code itself — completion happens through
  // microsoft-new-oauth-flow-account-info (2272-2274).
  const { controller, created, nativeCalls, mainWindow } = buildController();
  controller.createNewMicrosoftWindow();

  assert.equal(created.length, 1);
  assert.deepEqual(created[0].settings, NEW_MICROSOFT_WINDOW_SETTINGS);
  assert.deepEqual(created[0].loaded, {
    url: NEW_MICROSOFT_OAUTH_AUTHORIZE_URL,
    options: { reloadIgnoringCache: true },
  });

  redirect(created[0], 'https://login.live.com/oauth20_desktop.srf?code=NEWCODE');
  assert.deepEqual(nativeCalls, [], 'the new flow does not call the native core on capture');
  assert.deepEqual(mainWindow.sent, [['microsoft-new-oauth-flow-end', 'NEWCODE']]);

  // Error path: same mapping as the legacy flow, different channel.
  const { controller: c2, created: created2, mainWindow: main2 } = buildController();
  c2.createNewMicrosoftWindow();
  redirect(created2[0], 'https://login.live.com/oauth20_desktop.srf?error=access_denied');
  assert.deepEqual(main2.sent, [['microsoft-new-oauth-flow-end', '{"err":1}']]);
});

test('account info reaches newMicrosoftOAuth and its result is forwarded verbatim', () => {
  // handleMSAccountInfo 1991-2001.
  const { controller, nativeCalls, mainWindow } = buildController();
  controller.handleMicrosoftAccountInfo('account-info-value');

  assert.equal(nativeCalls.length, 1);
  assert.equal(nativeCalls[0][0], 'newMicrosoftOAuth');
  assert.equal(nativeCalls[0][1], 'account-info-value');
  nativeCalls[0][2]('{"auth_token":"T"}');
  assert.deepEqual(mainWindow.sent, [['microsoft-new-oauth-flow-end-with-info', '{"auth_token":"T"}']]);
});

test('falsy account info never reaches the native core', () => {
  // background.js:1992 `if (launchApp && accountInfo)`.
  const { controller, nativeCalls } = buildController();
  controller.handleMicrosoftAccountInfo(null);
  controller.handleMicrosoftAccountInfo('');
  assert.deepEqual(nativeCalls, []);
});

test('closing a Microsoft window removes only live.com cookies from the session', async () => {
  // Cookie cleanup 1930-1951: buildCookieUrl keeps https for secure
  // cookies and prefixes www for dot-domains; non-live.com cookies stay.
  const removed = [];
  const cookies = {
    get: async () => [
      { name: 'MSAuth', domain: '.live.com', path: '/', secure: true },
      { name: 'WSAuth', domain: 'login.live.com', path: '/', secure: true },
      { name: 'unrelated', domain: 'example.com', path: '/', secure: false },
      { name: 'noDomain', path: '/' },
    ],
    remove: async (url, name) => removed.push([url, name]),
  };
  const { controller, created } = buildController({ cookies });
  controller.openMicrosoftPrompt();
  created[0].handlers.closed();
  await new Promise((resolve) => setImmediate(resolve));

  assert.deepEqual(removed, [
    ['https://www.live.com/', 'MSAuth'],
    ['https://login.live.com/', 'WSAuth'],
  ]);
});

test('the legacy window can parent to the main window and skip always-on-top', () => {
  // setParentAsMainWindow truthy (2051-2053) skips the game-overlay
  // always-on-top branch (2108-2110).
  const { controller, created } = buildController();
  controller.createMicrosoftWindow(true);
  const win = created[0];
  assert.ok(win.parentSet, 'parent assigned');
  assert.equal(win.alwaysOnTop, null, 'no always-on-top when parented');
});

test('override position and size replace the main-window centering inputs', () => {
  // createMicrosoftWindow(setParentAsMainWindow, overridePosition,
  // overrideSize) 2032-2037.
  const { controller, created } = buildController();
  controller.createMicrosoftWindow(false, [0, 0], [800, 600]);
  // windowX = 0 + (800 - 1000) / 2 = -100; windowY = 0 + (600 - 650) / 2 = -25.
  assert.deepEqual(created[0].positionSet, [-100, -25]);
});

// -- P3 window edge semantics (round 2 sweep) --

test('did-fail-load is log-only: no teardown, no retry, no native call', () => {
  // background.js:2112-2114: logger.error with the full event args and
  // nothing else. Same body for the new flow at 2221-2223.
  const { controller, created, nativeCalls, logger, mainWindow } = buildController();
  controller.openMicrosoftPrompt();
  const win = created[0];

  win.handlers['did-fail-load']({ errorCode: -3 }, -3, 'ERR_ABORTED', MICROSOFT_OAUTH_AUTHORIZE_URL, true, 1, 1);
  assert.ok(
    logger.calls.error.some((a) => a[0] === 'microsoftWindow did-fail-load'),
    'the recovered log label',
  );
  assert.equal(win.destroyed, false, 'no window teardown');
  assert.equal(win.closedBy, null, 'no close call');
  assert.deepEqual(nativeCalls, [], 'no cancel/retry reaches the native core');
  assert.deepEqual(mainWindow.sent, [], 'no flow error is sent');

  // The new flow logs under its own label.
  const { controller: c2, created: created2, logger: logger2 } = buildController();
  c2.createNewMicrosoftWindow();
  created2[0].handlers['did-fail-load']({ errorCode: -2 }, -2, 'ERR_FAILED', NEW_MICROSOFT_OAUTH_AUTHORIZE_URL, true, 1, 1);
  assert.ok(logger2.calls.error.some((a) => a[0] === 'newMicrosoftWindow did-fail-load'));
});

test('no ready-to-show, focus or blur handlers are registered on the prompt windows', () => {
  // P3: the recovered settings carry show:true (630/645) and the creation
  // body (2046-2139/2165-2252) registers no ready-to-show and no
  // focus/blur listeners; the only focus calls are direct .focus() calls.
  const { controller, created } = buildController();
  controller.openMicrosoftPrompt();
  controller.createNewMicrosoftWindow();
  for (const win of created) {
    for (const banned of ['ready-to-show', 'focus', 'blur']) {
      assert.equal(win.handlers[banned], undefined, `no ${banned} handler`);
    }
  }
});

test('navigation listeners attach to webContents when the surface provides it', () => {
  // background.js registers will-navigate/will-redirect/did-fail-load on
  // webContents (2057/2064/2112 and 2173/2184/2221); 'closed' stays on the
  // window (2097/2206).
  const created = [];
  const controller = createOAuthWindowController({
    createWindow: (settings) => {
      const win = fakeOAuthWindow();
      const wcHandlers = {};
      win.wcHandlers = wcHandlers;
      win.webContents = {
        on: (event, listener) => {
          wcHandlers[event] = listener;
        },
      };
      win.settings = settings;
      created.push(win);
      return win;
    },
    getMainWindow: () => fakeMainWindow(),
    callNative: () => {},
    logger: fakeLogger(),
  });
  controller.openMicrosoftPrompt();
  const win = created[0];
  assert.deepEqual(
    Object.keys(win.wcHandlers).sort(),
    ['did-fail-load', 'will-navigate', 'will-redirect'],
    'navigation events attach to webContents',
  );
  assert.deepEqual(Object.keys(win.handlers), ['closed'], 'closed stays window-level');

  // The webContents-attached redirect interception behaves identically.
  const event = { prevented: false, preventDefault() { event.prevented = true; } };
  win.wcHandlers['will-redirect'](event, DESKTOP_REDIRECT);
  assert.equal(event.prevented, true);
});

test('destroyMicrosoftWindows kills both prompt windows without the cancel path', () => {
  // handleShutdown (1091-1100) destroys the Microsoft windows directly —
  // destroy() never fires 'closed', so no cancelMicrosoftOAuth and no
  // flow-error send.
  const { controller, created, nativeCalls, mainWindow } = buildController();
  controller.openMicrosoftPrompt();
  controller.createNewMicrosoftWindow();
  assert.equal(created.length, 2);

  controller.destroyMicrosoftWindows();
  assert.ok(created.every((w) => w.destroyed));
  assert.deepEqual(nativeCalls, [], 'no cancel on the shutdown path');
  assert.deepEqual(mainWindow.sent, [], 'no flow-error fan-out on the shutdown path');

  // Idempotent: a second call is a no-op.
  assert.doesNotThrow(() => controller.destroyMicrosoftWindows());
});

test('cleanupMicrosoftCookies runs without a window (boot-time cleanup)', () => {
  // background.js:1815 calls removeMicrosoftCookies() at boot, before any
  // prompt window exists.
  const removed = [];
  const cookies = {
    get: async () => [{ name: 'MSAuth', domain: '.live.com', path: '/', secure: true }],
    remove: async (url, name) => removed.push([url, name]),
  };
  const { controller } = buildController({ cookies });
  assert.doesNotThrow(() => controller.cleanupMicrosoftCookies());
  return new Promise((resolve) => setImmediate(resolve)).then(() => {
    assert.deepEqual(removed, [['https://www.live.com/', 'MSAuth']]);
  });
});
