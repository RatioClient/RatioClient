// Unit tests for src/broker-consumer.ts — the main-direction messageBroker
// consumer. Fixtures replicate the recovered shapes: two-callback
// registration (background.js:145-168), the parse/forward pipeline
// (153-166), and the copy-image handler (1884-1908). Provenance inline.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const {
  NativeEventHandler,
  handleBrokerData,
  registerMessageBroker,
  registerCopyImageHandler,
  registerMicrosoftPromptHandlers,
} = require('../dist/broker-consumer.js');

function fakeLogger() {
  const calls = { silly: [], info: [], error: [] };
  return {
    calls,
    silly: (...a) => calls.silly.push(a),
    info: (...a) => calls.info.push(a),
    error: (...a) => calls.error.push(a),
  };
}

function fakeWindow({ destroyed = false } = {}) {
  const win = {
    destroyed,
    sent: [],
    isDestroyed: () => win.destroyed,
    webContents: { send: (channel, data) => win.sent.push([channel, data]) },
  };
  return win;
}

// reference/ is bootstrap-generated (scripts/bootstrap_reference.sh), not
// git-tracked; catalog snapshots skip when the bundle is absent so the
// suite still runs on a fresh clone.
const BUNDLE_PATH = path.join(__dirname, '..', '..', '..', 'reference', 'asar', 'app', 'background.js');
const bundleAvailable = fs.existsSync(BUNDLE_PATH);

test('messageBroker is registered with exactly two callback arguments', () => {
  // background.js:148-167: launchApp.messageBroker((data) => {...}, () => {}).
  const registered = [];
  const launchApp = {
    messageBroker: (onData, onEnd) => {
      registered.push(onData, onEnd);
      return Promise.resolve(0);
    },
  };
  const events = new NativeEventHandler();
  registerMessageBroker(launchApp, events, { getWindow: () => null });

  assert.equal(registered.length, 2, 'two callbacks (onData, onEnd)');
  assert.equal(typeof registered[0], 'function');
  assert.equal(typeof registered[1], 'function');
  // The second callback is the recovered no-op end callback.
  assert.doesNotThrow(() => registered[1]());
  assert.equal(registered[1](), undefined);
});

test('broker pipeline forwards the whole string verbatim on obj.event', () => {
  // background.js:153-158: webContents.send(obj.event, data) with the
  // ORIGINAL string, then nativeEventHandler.emit(obj.event, data).
  const events = new NativeEventHandler();
  const win = fakeWindow();
  const seen = [];
  events.on('minecraft_start', (data) => seen.push(data));
  handleBrokerData('{"event":"minecraft_start"}', events, { getWindow: () => win });

  assert.deepEqual(win.sent, [['minecraft_start', '{"event":"minecraft_start"}']]);
  assert.deepEqual(seen, ['{"event":"minecraft_start"}'], 'verbatim string, not re-serialized');
});

test('broker pipeline drops unparseable data without throwing', () => {
  // background.js:164-166: exceptions are caught and logged silly.
  const events = new NativeEventHandler();
  const win = fakeWindow();
  const logger = fakeLogger();
  const emissions = [];
  events.on('copy-image', (data) => emissions.push(data));

  assert.doesNotThrow(() => handleBrokerData('not json at all', events, { getWindow: () => win, logger }));
  assert.deepEqual(win.sent, [], 'nothing forwarded for bad JSON');
  assert.deepEqual(emissions, [], 'no fan-out for bad JSON');
  assert.equal(logger.calls.silly.filter((a) => a[0] === 'Event manager caught exception').length, 1);
});

test('broker pipeline drops messages without an event field', () => {
  // background.js:159-163: `Invalid event JSON string` path.
  const events = new NativeEventHandler();
  const win = fakeWindow();
  const logger = fakeLogger();
  const emissions = [];
  events.on('copy-image', (data) => emissions.push(data));

  assert.doesNotThrow(() => handleBrokerData('{"path":"/tmp/x.png"}', events, { getWindow: () => win, logger }));
  assert.deepEqual(win.sent, []);
  assert.deepEqual(emissions, []);
  assert.equal(logger.calls.silly.filter((a) => String(a[0]).startsWith('Invalid event JSON string')).length, 1);
});

test('broker pipeline survives handler exceptions and keeps delivering', () => {
  // A throwing consumer (clipboard failure inside copy-image) is caught by
  // the onData try/catch (background.js:164-166); the renderer forward at
  // 153-156 already happened, and later messages still reach the renderer.
  const events = new NativeEventHandler();
  const win = fakeWindow();
  registerCopyImageHandler(events, {
    nativeImage: { createFromPath: () => ({ isEmpty: () => false }) },
    clipboard: {
      writeImage: () => {
        throw new Error('clipboard unavailable');
      },
    },
  });

  assert.doesNotThrow(() =>
    handleBrokerData('{"event":"copy-image","path":"/shots/wing.png"}', events, { getWindow: () => win }),
  );
  handleBrokerData('{"event":"launcher-error"}', events, { getWindow: () => win });
  assert.deepEqual(win.sent, [
    ['copy-image', '{"event":"copy-image","path":"/shots/wing.png"}'],
    ['launcher-error', '{"event":"launcher-error"}'],
  ]);
});

test('broker forward is skipped without a window but fan-out still runs', () => {
  // background.js:154-156: the send sits behind `if (window)`; the emit
  // does not.
  const events = new NativeEventHandler();
  const emissions = [];
  events.on('check-auth', (data) => emissions.push(data));
  handleBrokerData('{"event":"check-auth"}', events, { getWindow: () => null });

  assert.deepEqual(emissions, ['{"event":"check-auth"}']);
});

test('copy-image copies a non-empty image and acks sendScreenshot(true)', () => {
  // background.js:1893-1901: createFromPath, clipboard.writeImage,
  // sendScreenshot(true, cb) with the 'successfully copied image' log.
  const events = new NativeEventHandler();
  const logger = fakeLogger();
  const created = [];
  const written = [];
  const acks = [];
  registerCopyImageHandler(events, {
    nativeImage: {
      createFromPath: (p) => {
        created.push(p);
        return { isEmpty: () => false };
      },
    },
    clipboard: { writeImage: (img) => written.push(img) },
    sendScreenshot: (success, cb) => acks.push([success, cb]),
    logger,
  });

  events.emit('copy-image', '{"path":"/shots/wing.png"}');
  assert.deepEqual(created, ['/shots/wing.png']);
  assert.equal(written.length, 1, 'image written to clipboard');
  assert.equal(acks.length, 1);
  assert.equal(acks[0][0], true);
  acks[0][1]();
  assert.deepEqual(logger.calls.info, [['successfully copied image', '/shots/wing.png']]);
});

test('copy-image with a missing path logs the recovered error and never acks', () => {
  // background.js:1889-1892: 'received bad image data' and a bare return
  // BEFORE any sendScreenshot call.
  const events = new NativeEventHandler();
  const logger = fakeLogger();
  const acks = [];
  const created = [];
  registerCopyImageHandler(events, {
    nativeImage: {
      createFromPath: (p) => {
        created.push(p);
        return { isEmpty: () => false };
      },
    },
    clipboard: { writeImage: () => {} },
    sendScreenshot: (success, cb) => acks.push([success, cb]),
    logger,
  });

  events.emit('copy-image', '{}');
  assert.deepEqual(created, [], 'no image created for a missing path');
  assert.deepEqual(acks, [], 'no sendScreenshot ack on the bad path');
  assert.deepEqual(logger.calls.error, [['received bad image data', '{}']]);
});

test('copy-image with an empty image logs Received invalid image and acks false', () => {
  // background.js:1902-1907: sendScreenshot(false, cb) whose callback does
  // nothing.
  const events = new NativeEventHandler();
  const logger = fakeLogger();
  const acks = [];
  const written = [];
  registerCopyImageHandler(events, {
    nativeImage: { createFromPath: () => ({ isEmpty: () => true }) },
    clipboard: { writeImage: (img) => written.push(img) },
    sendScreenshot: (success, cb) => acks.push([success, cb]),
    logger,
  });

  events.emit('copy-image', '{"path":"/shots/empty.png"}');
  assert.deepEqual(written, [], 'empty image is not written to the clipboard');
  assert.equal(acks.length, 1);
  assert.equal(acks[0][0], false);
  assert.deepEqual(logger.calls.error, [['Received invalid image', '/shots/empty.png']]);
  assert.doesNotThrow(() => acks[0][1](), 'failure ack callback does nothing');
});

test('copy-image without a launchApp surface skips the ack but still copies', () => {
  // background.js:1895/1903: every sendScreenshot call sits behind
  // `if (launchApp)`.
  const events = new NativeEventHandler();
  const written = [];
  registerCopyImageHandler(events, {
    nativeImage: { createFromPath: () => ({ isEmpty: () => false }) },
    clipboard: { writeImage: (img) => written.push(img) },
  });

  events.emit('copy-image', '{"path":"/shots/wing.png"}');
  assert.equal(written.length, 1);
});

test('prompt handler registration covers the recovered open/close sites', () => {
  // background.js:1910-1921: open-microsoft-prompt -> createMicrosoftWindow(false),
  // close-microsoft-prompt -> close-if-exists. The controller wiring is
  // observed through the recorded calls.
  const events = new NativeEventHandler();
  const calls = [];
  registerMicrosoftPromptHandlers(events, {
    onOpen: () => calls.push('open'),
    onClose: () => calls.push('close'),
  });

  events.emit('open-microsoft-prompt', '{"event":"open-microsoft-prompt"}');
  events.emit('close-microsoft-prompt', '{"event":"close-microsoft-prompt"}');
  assert.deepEqual(calls, ['open', 'close']);
});

test('the main-direction handler set equals the bundle registration set', () => {
  // The bundle registers EXACTLY three nativeEventHandler.on handlers
  // (background.js:1884, 1910, 1914). The reconstructed consumer must
  // attach exactly those names and no others.
  const events = new NativeEventHandler();
  registerCopyImageHandler(events, {
    nativeImage: { createFromPath: () => ({ isEmpty: () => true }) },
    clipboard: { writeImage: () => {} },
  });
  registerMicrosoftPromptHandlers(events, { onOpen: () => {}, onClose: () => {} });

  assert.deepEqual(
    events.eventNames().sort(),
    ['close-microsoft-prompt', 'copy-image', 'open-microsoft-prompt'].sort(),
  );
});

test('catalog snapshot: bundle handler names match the reconstructed set', { skip: !bundleAvailable }, () => {
  // Extract every nativeEventHandler.on('<name>') literal from the shipped
  // background.js and require equality with the consumer registration set.
  const bundle = fs.readFileSync(BUNDLE_PATH, 'utf8');
  const bundleNames = [...bundle.matchAll(/nativeEventHandler\.on\('([^']+)'/g)].map((m) => m[1]);
  assert.deepEqual(
    [...new Set(bundleNames)].sort(),
    ['close-microsoft-prompt', 'copy-image', 'open-microsoft-prompt'].sort(),
  );
});

test('catalog snapshot: oauth completion channels exist in the bundle send sites', { skip: !bundleAvailable }, () => {
  // Every renderer channel the oauth-window controller sends must exist as
  // a webContents.send('<channel>') literal in the shipped bundle — no
  // invented channel strings.
  const bundle = fs.readFileSync(BUNDLE_PATH, 'utf8');
  const sendChannels = new Set([...bundle.matchAll(/webContents\.send\('([^']+)'/g)].map((m) => m[1]));
  for (const channel of [
    'microsoft-oauth-flow-end',
    'microsoft-new-oauth-flow-end',
    'microsoft-new-oauth-flow-end-with-info',
  ]) {
    assert.ok(sendChannels.has(channel), `${channel} must be a bundle send site`);
  }
});

test('catalog snapshot: oauth invoke channels exist in the shipped preload whitelist', { skip: !bundleAvailable }, () => {
  // reference/asar/app/preload.js whitelists exactly the four OAuth invoke
  // channels wired in main.ts; microsoft-new-oauth-cancel is absent (the
  // background handler exists but no renderer can reach it).
  const preloadPath = path.join(__dirname, '..', '..', '..', 'reference', 'asar', 'app', 'preload.js');
  assert.ok(fs.existsSync(preloadPath), 'shipped preload.js present');
  const preload = fs.readFileSync(preloadPath, 'utf8');
  for (const channel of [
    'microsoft-oauth-flow-start',
    'microsoft-oauth-cancel',
    'microsoft-new-oauth-flow-start',
    'microsoft-new-oauth-flow-account-info',
  ]) {
    assert.ok(preload.includes(`'${channel}'`), `${channel} must be in the shipped invoke whitelist`);
  }
  assert.ok(!preload.includes(`'microsoft-new-oauth-cancel'`));
});
