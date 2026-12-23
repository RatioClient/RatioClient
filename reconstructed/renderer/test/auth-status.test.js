/**
 * check-auth broker flow (recovered module 13716) against a fake bridge.
 * The check-auth payload is unconsumed (the recovered receive callback
 * ignores it); the observable contract is the getAuthStatus re-poll with
 * 0/-11 handling and the legacy mc-auth-modal mapping. Payload shapes for
 * microsoft-oauth-flow-end come from the recovered registerOAuthFlowEnd
 * ({err, xstsPayload, profile fields at the top level}). Strings are
 * asserted verbatim against the reference bundle when the bootstrapped
 * reference workspace exists.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import {
  AUTH_ERROR_MESSAGES,
  AUTH_ERROR_LINKS,
  AUTH_MODAL_STRINGS,
  AUTH_STATUS_OK_CODES,
  resolveAuthError,
  createAuthStatusWatcher,
} from '../src/auth-status.js';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';

const here = dirname(fileURLToPath(import.meta.url));
const repoRoot = join(here, '..', '..', '..');
const bundlePath = join(repoRoot, 'reference', 'asar', 'app', 'static', 'js', 'main.a563641a.js');
const bundleExists = existsSync(bundlePath);

const fakeBridge = () => {
  const handlers = {};
  const authCallbacks = [];
  const invokes = [];
  return {
    available: () => true,
    receive: (channel, callback) => {
      handlers[channel] = callback;
      return () => delete handlers[channel];
    },
    fire: (channel, data) => {
      const handler = handlers[channel];
      if (handler) handler(data);
    },
    invoke: async (...args) => {
      invokes.push(args);
      return null;
    },
    invokeLaunchAppMethod: async (method, ...args) => {
      if (method === 'getAuthStatus' && typeof args[0] === 'function') {
        authCallbacks.push(args[0]);
      }
      return null;
    },
    authCallbacks,
    authReply: (code) => {
      const callback = authCallbacks.shift();
      if (callback) callback(code);
    },
    invokes,
    restart: () => {},
    setJWT: () => {},
  };
};

test('getAuthStatus re-poll treats 0 and -11 as healthy', () => {
  const bridge = fakeBridge();
  const problems = [];
  const controller = createAuthStatusWatcher(bridge, { onProblem: (code) => problems.push(code) });
  controller.pollAuthStatus();
  bridge.authReply(0);
  controller.pollAuthStatus();
  bridge.authReply(-11);
  assert.deepEqual(problems, []);
  assert.equal(controller.isModalOpen(), false);
  assert.equal(bridge.authCallbacks.length, 0);
});

test('any other getAuthStatus code shows the auth modal', () => {
  const bridge = fakeBridge();
  const problems = [];
  const controller = createAuthStatusWatcher(bridge, { onProblem: (code) => problems.push(code) });
  controller.pollAuthStatus();
  bridge.authReply(-4);
  assert.deepEqual(problems, [-4]);
  assert.equal(controller.isModalOpen(), true);
  assert.equal(controller.getErrorCode(), -4);
});

test('polling is skipped while the auth modal is current', () => {
  const bridge = fakeBridge();
  const controller = createAuthStatusWatcher(bridge, {});
  controller.pollAuthStatus();
  bridge.authReply(-9);
  controller.pollAuthStatus();
  assert.equal(bridge.authCallbacks.length, 0, 'guard: "mc-auth-modal" !== currentModal');
});

test('check-auth payloads are unconsumed: garbage still re-polls', () => {
  const bridge = fakeBridge();
  const controller = createAuthStatusWatcher(bridge, {});
  controller.subscribe();
  const pollsBefore = bridge.authCallbacks.length;
  bridge.fire('check-auth', 'not-even-json');
  bridge.fire('check-auth', JSON.stringify({ event: 'check-auth' }));
  assert.equal(bridge.authCallbacks.length, pollsBefore + 2);
});

test('subscribe polls once on mount and wires both channels', () => {
  const bridge = fakeBridge();
  const controller = createAuthStatusWatcher(bridge, {});
  const unsub = controller.subscribe();
  assert.ok(bridge.authCallbacks.length >= 1, 'initial checkAuthStatus call');
  assert.ok(typeof unsub === 'function');
  unsub();
});

test('flow-end err 0 hides the modal and forwards the parsed payload', () => {
  const bridge = fakeBridge();
  const authenticated = [];
  const controller = createAuthStatusWatcher(bridge, { onAuthenticated: (payload) => authenticated.push(payload) });
  controller.pollAuthStatus();
  bridge.authReply(-4);
  assert.equal(controller.isModalOpen(), true);
  controller.handleAuthFlowEnd(JSON.stringify({ event: 'microsoft-oauth-flow-end', err: 0, uuid: 'u1', name: 'Notch' }));
  assert.equal(controller.isModalOpen(), false);
  assert.deepEqual(authenticated, [{ event: 'microsoft-oauth-flow-end', err: 0, uuid: 'u1', name: 'Notch' }]);
});

test('flow-end err 1 is ignored (recovered empty branch)', () => {
  const bridge = fakeBridge();
  const authenticated = [];
  const controller = createAuthStatusWatcher(bridge, { onAuthenticated: (p) => authenticated.push(p) });
  controller.handleAuthFlowEnd(JSON.stringify({ err: 1 }));
  assert.deepEqual(authenticated, []);
  assert.equal(controller.getErrorCode(), 0);
});

test('flow-end err -50 reads XErr with the -23 fallback', () => {
  const bridge = fakeBridge();
  const controller = createAuthStatusWatcher(bridge, {});
  controller.handleAuthFlowEnd(JSON.stringify({ err: -50, xstsPayload: JSON.stringify({ XErr: 25105 }) }));
  assert.equal(controller.getErrorCode(), 25105);
  controller.handleAuthFlowEnd(JSON.stringify({ err: -50 }));
  assert.equal(controller.getErrorCode(), -23);
  controller.handleAuthFlowEnd(JSON.stringify({ err: -50, xstsPayload: JSON.stringify({ XErr: 0 }) }));
  assert.equal(controller.getErrorCode(), -23, 'XErr || -23');
});

test('flow-end other codes become the displayed error code', () => {
  const bridge = fakeBridge();
  const controller = createAuthStatusWatcher(bridge, {});
  controller.handleAuthFlowEnd(JSON.stringify({ err: -100 }));
  assert.equal(controller.getErrorCode(), -100);
});

test('legacy flow start/cancel use the recovered legacy channels', async () => {
  const bridge = fakeBridge();
  const controller = createAuthStatusWatcher(bridge, {});
  await controller.startLegacyFlow();
  await controller.cancelLegacyFlow();
  assert.deepEqual(bridge.invokes.map(([channel]) => channel), [
    'microsoft-oauth-flow-start',
    'microsoft-oauth-cancel',
  ]);
});

test('legacy start is guarded by the loading state', async () => {
  const bridge = fakeBridge();
  const controller = createAuthStatusWatcher(bridge, {});
  controller.startLegacyFlow();
  await controller.startLegacyFlow();
  assert.equal(bridge.invokes.length, 1, 'loading guard blocks the second start');
});

test('resolveAuthError follows the recovered render branch', () => {
  assert.equal(resolveAuthError(0), null);
  assert.equal(resolveAuthError(-4).message, AUTH_ERROR_MESSAGES['-4']);
  assert.equal(resolveAuthError(-1).message, AUTH_ERROR_MESSAGES['-1']);
  assert.equal(resolveAuthError(-30).message, AUTH_ERROR_MESSAGES.DEFAULT, 'unknown code -> DEFAULT');
  // Codes above 1e3 fall back to the -23 message without the custom state.
  assert.equal(resolveAuthError(5000).message, AUTH_ERROR_MESSAGES['-23']);
  assert.equal(resolveAuthError(5000).link, undefined);
  assert.deepEqual(resolveAuthError(5000, 'custom'), {
    message: AUTH_ERROR_MESSAGES[5000],
    link: AUTH_ERROR_LINKS[5000],
  });
});

test('recovered ok-code set is exactly [0, -11]', () => {
  assert.deepEqual(AUTH_STATUS_OK_CODES, [0, -11]);
});

test('every auth modal string is verbatim in the reference bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  const bundle = readFileSync(bundlePath, 'utf8');
  for (const [code, message] of Object.entries(AUTH_ERROR_MESSAGES)) {
    if (message) assert.ok(bundle.includes(message), `message for ${code} not in bundle`);
  }
  for (const link of Object.values(AUTH_ERROR_LINKS)) {
    assert.ok(bundle.includes(link), `link not in bundle: ${link}`);
  }
  for (const string of Object.values(AUTH_MODAL_STRINGS)) {
    assert.ok(bundle.includes(string), `string not in bundle: ${string}`);
  }
  assert.ok(bundle.includes('Invalid login provided or something else went wrong.'), 'DEFAULT message not in bundle');
});
