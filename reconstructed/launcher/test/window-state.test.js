// Window-state persistence tests for src/window-state.ts (round 6), the
// recovered createWindow factory (background.js 44-134). jetpack's read/
// write contract is replaced by the equivalent fs behavior (read JSON or
// undefined; atomic write via temp file + rename); every recovered quirk
// is pinned as behavior — the truthy x/y bounds check (87-98), the
// minimized/maximized save skip (124-126) and the corrupt-file fallback.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const os = require('node:os');
const path = require('node:path');
const { createWindow } = require('../dist/window-state.js');

function makeEnv(overrides = {}) {
  const userDataPath = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-wstate-'));
  const created = [];
  const logs = [];
  const browserCalls = [];
  const displayBounds = [{ x: 0, y: 0, width: 1920, height: 1080 }];
  class FakeWin {
    constructor(options) {
      this.options = options;
      this.handlers = {};
      this.position = [100, 200];
      this.size = [1260, 725];
      this.minimized = false;
      this.maximized = false;
      created.push(this);
    }
    getPosition() { return this.position.slice(); }
    getSize() { return this.size.slice(); }
    isMinimized() { return this.minimized; }
    isMaximized() { return this.maximized; }
    on(event, fn) { this.handlers[event] = fn; }
    close() { if (this.handlers.close) this.handlers.close(); }
  }
  const deps = {
    fs,
    logger: { error: (...args) => logs.push(args) },
    userDataPath,
    screen: {
      getPrimaryDisplay: () => ({ bounds: { x: 0, y: 0, width: 1920, height: 1080 } }),
      getAllDisplays: () => displayBounds.map((b) => ({ bounds: { ...b } })),
    },
    BrowserWindow: FakeWin,
  };
  return { ...deps, ...overrides, created, logs, browserCalls, userDataPath };
}

const OPTIONS = { width: 1260, height: 725, minWidth: 1260, minHeight: 725, show: false };

test('createWindow restores saved bounds when they sit inside a display', () => {
  const env = makeEnv();
  fs.writeFileSync(
    path.join(env.userDataPath, 'window-state-main.json'),
    JSON.stringify({ x: 500, y: 200, width: 1400, height: 800 }),
  );
  const win = createWindow(env, 'main', OPTIONS);
  assert.deepEqual(
    { width: win.options.width, height: win.options.height, x: win.options.x, y: win.options.y },
    { width: 1400, height: 800, x: 500, y: 200 },
  );
  // Restored values override the option defaults; everything else passes
  // through (129: Object.assign({}, options, state)).
  assert.equal(win.options.show, false);
  assert.ok(win.handlers.close, 'close listener saves state');
});

test('createWindow clamps restored sizes below minWidth/minHeight (61-67)', () => {
  const env = makeEnv();
  fs.writeFileSync(
    path.join(env.userDataPath, 'window-state-main.json'),
    JSON.stringify({ x: 10, y: 10, width: 640, height: 480 }),
  );
  const win = createWindow(env, 'main', OPTIONS);
  assert.equal(win.options.width, 1260);
  assert.equal(win.options.height, 725);
});

test('a window at x=0 or y=0 is treated as out of bounds (truthy check quirk, 88)', () => {
  const env = makeEnv();
  fs.writeFileSync(
    path.join(env.userDataPath, 'window-state-main.json'),
    JSON.stringify({ x: 0, y: 0, width: 1400, height: 800 }),
  );
  const win = createWindow(env, 'main', OPTIONS);
  // windowWithinBounds requires truthy x AND y, so the state resets to the
  // centered defaults instead of restoring (112-121).
  assert.equal(win.options.x, (1920 - 1260) / 2);
  assert.equal(win.options.y, (1080 - 725) / 2);
  assert.equal(win.options.width, 1260);
});

test('a state outside every display resets to centered defaults (113-120)', () => {
  const env = makeEnv();
  fs.writeFileSync(
    path.join(env.userDataPath, 'window-state-main.json'),
    JSON.stringify({ x: -5000, y: -5000, width: 1400, height: 800 }),
  );
  const win = createWindow(env, 'main', OPTIONS);
  assert.equal(win.options.x, (1920 - 1260) / 2);
  assert.equal(win.options.y, (1080 - 725) / 2);
});

test('a corrupt or missing state file resets to the centered defaults (51-74, 112-121)', () => {
  // restore() returns {} for a missing/corrupt file, and
  // ensureVisibleOnSomeDisplay then resets the empty state to the centered
  // defaults — the recovered first-launch behavior.
  const env = makeEnv();
  fs.writeFileSync(path.join(env.userDataPath, 'window-state-main.json'), 'not json{');
  const win = createWindow(env, 'main', OPTIONS);
  assert.equal(win.options.x, (1920 - 1260) / 2);
  assert.equal(win.options.y, (1080 - 725) / 2);
  assert.equal(win.options.width, 1260);
  assert.equal(win.options.height, 725);

  const env2 = makeEnv();
  const win2 = createWindow(env2, 'main', OPTIONS);
  assert.equal(win2.options.x, (1920 - 1260) / 2);
  assert.equal(win2.options.y, (1080 - 725) / 2);
});

test('closing writes the current bounds atomically; minimized/maximized windows skip the update (123-131)', () => {
  const env = makeEnv();
  const win = createWindow(env, 'main', OPTIONS);
  win.position = [333, 222];
  win.size = [1300, 760];
  win.close();
  const file = path.join(env.userDataPath, 'window-state-main.json');
  const saved = JSON.parse(fs.readFileSync(file, 'utf8'));
  assert.deepEqual(saved, { x: 333, y: 222, width: 1300, height: 760 });
  assert.ok(!fs.existsSync(file + '.tmp'), 'atomic write leaves no temp file');

  // Minimized: the position update is skipped, the file still writes.
  const env2 = makeEnv();
  const win2 = createWindow(env2, 'main', OPTIONS);
  win2.position = [1, 2];
  win2.minimized = true;
  win2.close();
  const saved2 = JSON.parse(fs.readFileSync(path.join(env2.userDataPath, 'window-state-main.json'), 'utf8'));
  assert.deepEqual(saved2, { x: (1920 - 1260) / 2, y: (1080 - 725) / 2, width: 1260, height: 725 });

  // Maximized: same skip.
  const env3 = makeEnv();
  const win3 = createWindow(env3, 'main', OPTIONS);
  win3.position = [9, 9];
  win3.maximized = true;
  win3.close();
  const saved3 = JSON.parse(fs.readFileSync(path.join(env3.userDataPath, 'window-state-main.json'), 'utf8'));
  assert.equal(saved3.x, (1920 - 1260) / 2);
});

test('a failed state write logs the recovered error and keeps the window alive (129-131)', () => {
  const env = makeEnv({
    fs: {
      ...fs,
      writeFileSync: (p, d) => { throw new Error('disk full'); },
    },
  });
  const win = createWindow(env, 'main', OPTIONS);
  assert.doesNotThrow(() => win.close());
  assert.equal(env.logs.length, 1);
  assert.equal(env.logs[0][0], 'failed to save state');
  assert.match(String(env.logs[0][1]), /disk full/);
});
