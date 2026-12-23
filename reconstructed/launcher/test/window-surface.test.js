// Unit tests for src/window-surface.ts. Fixtures replicate the payload
// shapes the recovered bundle produces: module 64294's receive-auth-change
// handling (logout clears jwt/ms_jwt; token payloads carry {jwt,
// authTokenType: 'jwt' | 'ms_jwt'}) and the plain Electron window state the
// module 82318 call sites read. Provenance inline.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const {
  getWindowOpen,
  getWindowFocused,
  showMainWindow,
  hideMainWindow,
  dispatchAuthChangeToWindows,
} = require('../dist/window-surface.js');

function fakeWindow({ visible = false, focused = false } = {}) {
  const calls = { show: 0, hide: 0 };
  const win = {
    destroyed: false,
    calls,
    isDestroyed: () => win.destroyed,
    isVisible: () => visible,
    isFocused: () => focused,
    show: () => {
      calls.show += 1;
    },
    hide: () => {
      calls.hide += 1;
    },
  };
  return win;
}

test('window state getters mirror the get-chat-window-open sibling semantics', () => {
  const live = fakeWindow({ visible: true, focused: true });
  assert.equal(getWindowOpen(live), true);
  assert.equal(getWindowFocused(live), true);

  const hidden = fakeWindow({ visible: false, focused: true });
  assert.equal(getWindowOpen(hidden), false, 'hidden window is not open');
  assert.equal(getWindowFocused(hidden), true);

  const unfocused = fakeWindow({ visible: true, focused: false });
  assert.equal(getWindowFocused(unfocused), false);
  assert.equal(getWindowOpen(unfocused), true);
});

test('window state getters are false for null and destroyed windows', () => {
  assert.equal(getWindowOpen(null), false);
  assert.equal(getWindowFocused(null), false);

  const destroyed = fakeWindow({ visible: true, focused: true });
  destroyed.destroyed = true;
  assert.equal(getWindowOpen(destroyed), false);
  assert.equal(getWindowFocused(destroyed), false);
});

test('show/hide only act on live windows and report what they did', () => {
  const live = fakeWindow();
  assert.equal(showMainWindow(live), true);
  assert.equal(live.calls.show, 1);
  assert.equal(hideMainWindow(live), true);
  assert.equal(live.calls.hide, 1);

  assert.equal(showMainWindow(null), false);
  assert.equal(hideMainWindow(null), false);

  const destroyed = fakeWindow();
  destroyed.destroyed = true;
  assert.equal(showMainWindow(destroyed), false);
  assert.equal(hideMainWindow(destroyed), false);
  assert.equal(destroyed.calls.show, 0, 'no show call on a destroyed window');
});

test('auth-change fan-out delivers the payload verbatim to every live window', () => {
  // Module 83586 invokes dispatch-auth-change-to-windows; module 64294
  // subscribes receive-auth-change in every window's jsonStorage.
  const sent = [];
  const makeWin = (destroyed) => ({
    isDestroyed: () => destroyed,
    webContents: { send: (channel, data) => sent.push([channel, data]) },
  });
  const windows = [makeWin(false), makeWin(true), makeWin(false)];

  const payload = { jwt: 'token-value', authTokenType: 'ms_jwt' };
  assert.equal(dispatchAuthChangeToWindows(windows, payload), true);

  assert.deepEqual(sent, [
    ['receive-auth-change', payload],
    ['receive-auth-change', payload],
  ]);
});

test('auth-change fan-out forwards the logout shape unchanged', () => {
  // 64294 treats a falsy authChange as logout and clears jwt/ms_jwt; the
  // main side must not re-shape or drop it.
  const sent = [];
  const windows = [
    { isDestroyed: () => false, webContents: { send: (c, d) => sent.push([c, d]) } },
  ];
  assert.equal(dispatchAuthChangeToWindows(windows, null), true);
  assert.deepEqual(sent, [['receive-auth-change', null]]);
});
