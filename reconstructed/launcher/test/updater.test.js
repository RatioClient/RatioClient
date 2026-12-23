// Updater controller tests for src/updater.ts (round 3). The recovered
// semantics are asserted as behavior, not prose: payload fidelity
// (background.js 1182-1207), the per-type 500ms interval queue (1121-1154),
// the six-code exact network classification (1215-1221), the startup check
// with download-if-token (1245-1262), the bare IPC check (1390-1392) and the
// update-downloaded install path with the native suicide chain (1182-1208).
// Fakes implement the structural surfaces only; no electron is loaded.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const { UpdaterController, isNetworkError } = require('../dist/updater.js');

function makeAutoUpdater() {
  const calls = { quitAndInstall: [] };
  const listeners = {};
  return {
    calls,
    listeners,
    autoInstallOnAppQuit: undefined,
    autoDownload: undefined,
    logger: undefined,
    channel: undefined,
    feedUrl: undefined,
    setFeedURL(url) {
      this.feedUrl = url;
    },
    on(event, fn) {
      (listeners[event] ??= []).push(fn);
    },
    emit(event, ...args) {
      (listeners[event] ?? []).forEach((fn) => fn(...args));
    },
    async checkForUpdates() {
      return this.checkResult;
    },
    async downloadUpdate(token) {
      this.downloadCalls.push(token);
      return this.downloadResult;
    },
    quitAndInstall(isBeforeQuit, isSilent) {
      calls.quitAndInstall.push([isBeforeQuit, isSilent]);
    },
    checkResult: undefined,
    downloadCalls: [],
    downloadResult: undefined,
  };
}

function makeLog() {
  const entries = [];
  const record = (level) => (...args) => entries.push({ level, args });
  return { entries, info: record('info'), warn: record('warn'), error: record('error'), verbose: record('verbose'), silly: record('silly') };
}

function makeTimers() {
  const timers = {
    intervals: [],
    cleared: [],
    next: 1,
    setInterval(handler, ms) {
      const handle = { id: timers.next++, handler, ms };
      timers.intervals.push(handle);
      return handle;
    },
    clearInterval(handle) {
      timers.cleared.push(handle);
      timers.intervals = timers.intervals.filter((entry) => entry !== handle);
    },
    /** Run every pending interval whose delay matches ms; returns send count. */
    tick(ms = 500) {
      let ran = 0;
      for (const entry of [...timers.intervals]) {
        if (entry.ms === ms) {
          ran += 1;
          entry.handler();
        }
      }
      return ran;
    },
  };
  return timers;
}

function makeHooks(overrides = {}) {
  const calls = [];
  return {
    calls,
    isUpdaterWindowActive: () => true,
    removeShutdownListeners: () => calls.push('removeShutdownListeners'),
    suicide: (onDone) => {
      calls.push('suicide');
      onDone();
    },
    handleShutdown: () => calls.push('handleShutdown'),
    exit: () => calls.push('exit'),
    platform: 'win32',
    scheduleTimeout: (fn, ms) => {
      calls.push(['scheduleTimeout', ms]);
      fn();
    },
    scheduleImmediate: (fn) => {
      calls.push('scheduleImmediate');
      fn();
    },
    ...overrides,
  };
}

function makeController(overrides = {}) {
  const log = makeLog();
  const forwarded = [];
  const hooks = makeHooks(overrides.hooks);
  const timers = overrides.timers ?? makeTimers();
  const autoUpdater = overrides.autoUpdater ?? makeAutoUpdater();
  const controller = new UpdaterController(
    autoUpdater,
    log,
    (channel, data) => forwarded.push({ channel, data }),
    hooks,
    timers,
  );
  return { controller, autoUpdater, log, forwarded, hooks, timers };
}

test('init applies the recovered update configuration', () => {
  const { controller, autoUpdater, log } = makeController();
  controller.init();
  assert.equal(autoUpdater.autoInstallOnAppQuit, false); // 1158
  assert.equal(autoUpdater.autoDownload, false); // 1242 "we trigger it instead"
  assert.equal(autoUpdater.channel, 'latest');
  assert.equal(autoUpdater.feedUrl, 'https://example.com/');
  assert.equal(autoUpdater.logger, log);
});

test('init registers the six updater event forwarders with recovered payload fidelity', () => {
  const { controller, autoUpdater, forwarded } = makeController();
  controller.init();
  controller.onMounted();
  // Payload-less events (1182-1207): no arguments.
  autoUpdater.emit('checking-for-update');
  autoUpdater.emit('update-available', { version: '4.5.13' });
  autoUpdater.emit('update-not-available', { version: '4.5.12' });
  autoUpdater.emit('update-downloaded', { version: '4.5.13' });
  autoUpdater.emit('error', new Error('boom'));
  // download-progress carries the progress data (1196-1198).
  autoUpdater.emit('download-progress', { percent: 42 });
  assert.deepEqual(forwarded.map((entry) => entry.channel), [
    'checking-for-update',
    'update-available',
    'update-not-available',
    'update-downloaded',
    'error',
    'download-progress',
  ]);
  for (const entry of forwarded) {
    if (entry.channel === 'download-progress') {
      assert.deepEqual(entry.data, { percent: 42 });
    } else {
      assert.equal(entry.data, undefined);
    }
  }
});

test('unmounted events are held by a per-type 500ms interval and flush on the next tick after mount', () => {
  const { controller, autoUpdater, forwarded, timers, log } = makeController();
  controller.init();
  autoUpdater.emit('update-available');
  assert.equal(forwarded.length, 0);
  assert.match(log.entries.at(-1).args[0], /Did not send "update-available"/);
  const pending = timers.intervals[0];
  assert.equal(pending.ms, 500);
  controller.onMounted(); // 1393-1396: flag only, no explicit flush
  assert.equal(forwarded.length, 0);
  timers.tick();
  assert.equal(forwarded.length, 1);
  assert.equal(forwarded[0].channel, 'update-available');
  assert.deepEqual(timers.cleared, [pending]);
});

test('repeated unmounted events of one type coalesce: latest args win', () => {
  const { controller, autoUpdater, forwarded, timers } = makeController();
  controller.init();
  autoUpdater.emit('download-progress', { percent: 10 });
  const firstTimer = timers.intervals[0];
  autoUpdater.emit('download-progress', { percent: 25 });
  assert.deepEqual(timers.cleared, [firstTimer]); // old timer replaced
  controller.onMounted();
  timers.tick();
  assert.equal(forwarded.length, 1);
  assert.deepEqual(forwarded[0].data, { percent: 25 });
});

test('mounted events send immediately without scheduling a timer', () => {
  const { controller, autoUpdater, forwarded, timers } = makeController();
  controller.init();
  controller.onMounted();
  autoUpdater.emit('update-not-available');
  assert.equal(forwarded.length, 1);
  assert.equal(forwarded[0].channel, 'update-not-available');
  assert.equal(timers.intervals.length, 0);
});

test('startup check downloads only when the result carries a cancellation token', async () => {
  const token = { cancel: () => {} };
  const { controller, autoUpdater } = makeController();
  controller.init();
  autoUpdater.checkResult = { cancellationToken: token };
  await controller.checkForUpdates();
  assert.deepEqual(autoUpdater.downloadCalls, [token]);

  const second = makeController();
  second.autoUpdater.checkResult = { cancellationToken: undefined };
  await second.controller.checkForUpdates();
  assert.deepEqual(second.autoUpdater.downloadCalls, []);
  assert.ok(second.log.entries.some((entry) => entry.args[0] === 'no update available at this time'));
});

test('startup check failure is classified and queues a bare error event', async () => {
  const { controller, autoUpdater, forwarded, log } = makeController();
  controller.init();
  controller.onMounted();
  autoUpdater.checkForUpdates = async () => {
    throw new Error('net::ERR_NAME_NOT_RESOLVED');
  };
  await controller.checkForUpdates();
  assert.ok(forwarded.some((entry) => entry.channel === 'error'));
  assert.ok(
    log.entries.some((entry) => entry.args[0] === 'Network Error when checking for updates'),
    'network classification message expected',
  );
});

test('network classification is exact-match against the six recovered codes', () => {
  assert.equal(isNetworkError(new Error('net::ERR_INTERNET_DISCONNECTED')), true);
  assert.equal(isNetworkError(new Error('net::ERR_PROXY_CONNECTION_FAILED')), true);
  assert.equal(isNetworkError(new Error('net::ERR_CONNECTION_RESET')), true);
  assert.equal(isNetworkError(new Error('net::ERR_CONNECTION_CLOSE')), true);
  assert.equal(isNetworkError(new Error('net::ERR_NAME_NOT_RESOLVED')), true);
  assert.equal(isNetworkError(new Error('net::ERR_CONNECTION_TIMED_OUT')), true);
  // Exact equality, not substring (1215-1221).
  assert.equal(isNetworkError(new Error('prefix net::ERR_CONNECTION_RESET suffix')), false);
  assert.equal(isNetworkError(new Error('some other failure')), false);
});

test('download failure logs the verbatim recovered wording and queues error', async () => {
  const { controller, autoUpdater, forwarded, log } = makeController();
  controller.init();
  controller.onMounted();
  autoUpdater.downloadUpdate = async () => {
    throw new Error('net::ERR_CONNECTION_RESET');
  };
  autoUpdater.checkResult = { cancellationToken: { cancel: () => {} } };
  await controller.checkForUpdates();
  // downloadUpdate is fire-and-forget in the recovered flow (1245-1250);
  // its classification settles a microtask later.
  await new Promise((resolve) => setImmediate(resolve));
  const networkLine = log.entries.find((entry) => String(entry.args[0]).includes('Network Error'));
  // 1230-1236: the bundle's own wording quirk in the download path.
  assert.equal(networkLine.args[0], 'Network Error when checking downloading update');
  assert.ok(forwarded.some((entry) => entry.channel === 'error'));
});

test('non-network startup failure logs Unknown Error with the stack and queues error', async () => {
  const { controller, autoUpdater, forwarded, log } = makeController();
  controller.init();
  controller.onMounted();
  const failure = new Error('unexpected');
  autoUpdater.checkForUpdates = async () => {
    throw failure;
  };
  await controller.checkForUpdates();
  assert.ok(log.entries.some((entry) => entry.args[0] === 'Unknown Error when checking for updates'));
  assert.ok(log.entries.some((entry) => entry.args[0] === failure.stack));
  assert.ok(forwarded.some((entry) => entry.channel === 'error'));
});

test('bareCheckForUpdates is a bare check: no download and no catch', async () => {
  const { controller, autoUpdater, forwarded } = makeController();
  controller.init();
  autoUpdater.checkResult = { cancellationToken: { cancel: () => {} } };
  controller.bareCheckForUpdates();
  // Give the not-awaited promise a tick to settle.
  await new Promise((resolve) => setImmediate(resolve));
  assert.deepEqual(autoUpdater.downloadCalls, []); // no download trigger (1390-1392)
  assert.equal(forwarded.length, 0); // no classification, no queued error
});

test('update-downloaded with the updater window active runs the Windows install chain', () => {
  const { controller, autoUpdater, hooks } = makeController();
  controller.init();
  autoUpdater.emit('update-downloaded');
  // ensureSafeQuitAndInstall (1108-1120) runs before the install scheduling.
  assert.equal(hooks.calls[0], 'removeShutdownListeners');
  assert.deepEqual(hooks.calls[1], ['scheduleTimeout', 1000]);
  // Windows chain: suicide -> quitAndInstall(true, true) -> handleShutdown -> exit.
  assert.deepEqual(hooks.calls[2], 'suicide');
  assert.deepEqual(autoUpdater.calls.quitAndInstall, [[true, true]]);
  assert.deepEqual(hooks.calls.slice(3), ['handleShutdown', 'exit']);
});

test('update-downloaded on macOS installs via setImmediate without the native chain', () => {
  const { controller, autoUpdater, hooks } = makeController({ hooks: { platform: 'darwin' } });
  controller.init();
  autoUpdater.emit('update-downloaded');
  assert.deepEqual(hooks.calls, ['removeShutdownListeners', 'scheduleImmediate']);
  assert.deepEqual(autoUpdater.calls.quitAndInstall, [[true, true]]);
  assert.ok(!hooks.calls.includes('suicide'));
  assert.ok(!hooks.calls.includes('exit'));
});

test('update-downloaded with the main window active does not install', () => {
  const { controller, autoUpdater, hooks } = makeController({
    hooks: { isUpdaterWindowActive: () => false },
  });
  controller.init();
  autoUpdater.emit('update-downloaded');
  assert.deepEqual(hooks.calls, []);
  assert.deepEqual(autoUpdater.calls.quitAndInstall, []);
});
