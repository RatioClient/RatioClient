/**
 * Launcher-error flow (recovered module 94692) against a fake bridge.
 * Payload shapes come from the broker contract: the main process forwards
 * the whole broker message verbatim ({"event":...,"err":...} as a JSON
 * string), the handler destructures { err }; nonzero err opens the
 * launch-error-modal. Table strings are asserted verbatim against the
 * reference bundle when the bootstrapped reference workspace exists.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import {
  LAUNCH_ERROR_MESSAGES,
  LAUNCH_ERROR_STRINGS,
  handleLauncherErrorPayload,
  connectLaunchErrors,
} from '../src/launch-errors.js';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';

const here = dirname(fileURLToPath(import.meta.url));
const repoRoot = join(here, '..', '..', '..');
const bundlePath = join(repoRoot, 'reference', 'asar', 'app', 'static', 'js', 'main.a563641a.js');
const bundleExists = existsSync(bundlePath);

const brokerPayload = (payload) => JSON.stringify({ event: 'launcher-error', ...payload });

const fakeBridge = () => {
  const handlers = {};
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
    invoke: async () => null,
    invokeLaunchAppMethod: async () => null,
    restart: () => {},
  };
};

test('nonzero err opens the launch-error-modal with the table code', () => {
  const result = handleLauncherErrorPayload(brokerPayload({ err: -2 }));
  assert.deepEqual(result, { handled: true, code: '-2', showModal: true });
});

test('err 0 is consumed without opening the modal (recovered guard)', () => {
  const result = handleLauncherErrorPayload(brokerPayload({ err: 0 }));
  assert.deepEqual(result, { handled: false });
});

test('string "0" opens the modal (shipped 0 !== err numeric strictness, ported from the superseded consolidated variant)', () => {
  const result = handleLauncherErrorPayload(brokerPayload({ err: '0' }));
  assert.deepEqual(result, { handled: true, code: '0', showModal: true });
});

test('malformed payload throws (recovered handler has no parse guard)', () => {
  assert.throws(() => handleLauncherErrorPayload('not-json'), SyntaxError);
});

test('subscription mounts one modal and keeps it current until dismissed', () => {
  const bridge = fakeBridge();
  const shown = [];
  const unsub = connectLaunchErrors({}, bridge, {
    showModal: (result) => shown.push(result.code),
  });
  bridge.fire('launcher-error', brokerPayload({ err: -9 }));
  bridge.fire('launcher-error', brokerPayload({ err: -2 }));
  assert.deepEqual(shown, ['-9'], 'current-modal guard suppresses re-show');
  unsub();
});

test('unsubscribed bridge receives no further events', () => {
  const bridge = fakeBridge();
  const shown = [];
  const unsub = connectLaunchErrors({}, bridge, { showModal: (r) => shown.push(r.code) });
  unsub();
  bridge.fire('launcher-error', brokerPayload({ err: -1 }));
  assert.deepEqual(shown, []);
});

test('unavailable bridge wires nothing', () => {
  const shown = [];
  const unsub = connectLaunchErrors({}, { available: () => false, receive: () => () => {} }, {
    showModal: (r) => shown.push(r.code),
  });
  unsub();
  assert.deepEqual(shown, []);
});

test('every launch error table row is verbatim in the reference bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  const bundle = readFileSync(bundlePath, 'utf8');
  for (const [code, entry] of Object.entries(LAUNCH_ERROR_MESSAGES)) {
    if (entry.msg) {
      assert.ok(bundle.includes(entry.msg), `msg for ${code} not in bundle`);
    }
    assert.ok(entry.link === '' || bundle.includes(entry.link), `link for ${code} not in bundle`);
  }
  for (const string of Object.values(LAUNCH_ERROR_STRINGS)) {
    assert.ok(bundle.includes(string), `string not in bundle: ${string}`);
  }
});
