/**
 * Sanity-error flow (recovered module 49682) against a fake bridge.
 * Payload shapes come from the broker contract: the main process forwards
 * the whole broker message verbatim, the handler destructures { err } with
 * the -4 (server) and -10 (maliciousDriver) special cases. Table strings
 * are asserted verbatim against the reference bundle when the bootstrapped
 * reference workspace exists.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import {
  SANITY_ERROR_MESSAGES,
  SANITY_ERROR_STRINGS,
  handleSanityErrorPayload,
  sanityModalVariant,
  connectSanityErrors,
} from '../src/sanity-errors.js';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';

const here = dirname(fileURLToPath(import.meta.url));
const repoRoot = join(here, '..', '..', '..');
const bundlePath = join(repoRoot, 'reference', 'asar', 'app', 'static', 'js', 'main.a563641a.js');
const bundleExists = existsSync(bundlePath);

const brokerPayload = (payload) => JSON.stringify({ event: 'sanity-error', ...payload });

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

test('err -4 names the payload server (recovered special case)', () => {
  const result = handleSanityErrorPayload(brokerPayload({ err: -4, server: 'mc.hypixel.net' }));
  assert.equal(result.handled, true);
  assert.equal(result.code, '-4');
  assert.equal(result.server, 'mc.hypixel.net');
  assert.equal(
    result.message,
    'Something went wrong. It looks like the server "mc.hypixel.net" does not have BAC configured properly. Let them know so they can fix it.',
  );
  assert.equal(result.showModal, true);
});

test('err -4 without a server falls back to "Unknown"', () => {
  const result = handleSanityErrorPayload(brokerPayload({ err: -4 }));
  assert.equal(result.server, 'Unknown');
  assert.equal(
    result.message,
    'Something went wrong. It looks like the server "Unknown" does not have BAC configured properly. Let them know so they can fix it.',
  );
});

test('err -10 names the malicious driver (recovered special case)', () => {
  const result = handleSanityErrorPayload(brokerPayload({ err: -10, maliciousDriver: 'hack.sys' }));
  assert.equal(result.maliciousDriver, 'hack.sys');
  assert.equal(
    result.message,
    'Malicious Driver detected: "hack.sys". Make sure your computer drivers are all up to date to fix this problem. Contact support if you need further assistance.',
  );
  assert.equal(result.showModal, true);
});

test('plain codes keep the recovered table text', () => {
  const result = handleSanityErrorPayload(brokerPayload({ err: -1 }));
  assert.equal(result.message, SANITY_ERROR_MESSAGES['-1']);
  assert.equal(result.showModal, true);
});

test('err 0 never opens the modal (recovered truthy + strict guards)', () => {
  assert.deepEqual(handleSanityErrorPayload(brokerPayload({ err: 0 })), { handled: false });
});

test('malformed payload throws (recovered handler has no parse guard)', () => {
  assert.throws(() => handleSanityErrorPayload('not-json'), SyntaxError);
});

test('variant selection follows the recovered render branch order', () => {
  assert.equal(sanityModalVariant('-4'), 'bacError');
  assert.equal(sanityModalVariant('-9'), 'bacError');
  assert.equal(sanityModalVariant('-10'), 'bacError');
  assert.equal(sanityModalVariant('-5'), 'learnMore');
  assert.equal(sanityModalVariant('-8'), 'learnMore');
  assert.equal(sanityModalVariant('-1'), 'default');
  assert.equal(sanityModalVariant('-42'), 'default');
});

test('subscription mounts one modal and keeps it current until dismissed', () => {
  const bridge = fakeBridge();
  const shown = [];
  const unsub = connectSanityErrors({}, bridge, { showModal: (result) => shown.push(result.code) });
  bridge.fire('sanity-error', brokerPayload({ err: -7 }));
  bridge.fire('sanity-error', brokerPayload({ err: -1 }));
  assert.deepEqual(shown, ['-7'], 'current-modal guard suppresses re-show');
  unsub();
});

test('unavailable bridge wires nothing', () => {
  const shown = [];
  const unsub = connectSanityErrors({}, { available: () => false, receive: () => () => {} }, {
    showModal: (r) => shown.push(r.code),
  });
  unsub();
  assert.deepEqual(shown, []);
});

test('every sanity table string is verbatim in the reference bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  const bundle = readFileSync(bundlePath, 'utf8');
  for (const [code, entry] of Object.entries(SANITY_ERROR_MESSAGES)) {
    if (typeof entry === 'string') {
      if (entry) assert.ok(bundle.includes(entry), `entry for ${code} not in bundle`);
    } else {
      assert.ok(bundle.includes(entry.msg), `msg for ${code} not in bundle`);
      assert.ok(bundle.includes(entry.link), `link for ${code} not in bundle`);
    }
  }
  for (const string of Object.values(SANITY_ERROR_STRINGS)) {
    assert.ok(bundle.includes(string), `string not in bundle: ${string}`);
  }
});
