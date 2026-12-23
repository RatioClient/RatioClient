/**
 * Store and chat-window tests: jsonStorage persistence uses the whitelisted
 * channels, chat window never writes (64294), divider clamp and debounce
 * match the recovered 52234 constants.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { createJsonStorage, createStore } from '../src/store.js';
import { clampDividerPercent, debounce, DIVIDER_STORAGE_KEY, DEFAULT_LEFT_PANEL_WIDTH } from '../src/chat.js';

const fakeBridge = ({ isChatWindow } = {}) => {
  const writes = [];
  let database = { existing: 1 };
  const bridge = {
    available: () => true,
    invoke: async (channel, ...args) => {
      if (channel === 'json-storage-get-database') return database;
      if (channel === 'json-storage-set-value') {
        writes.push(args);
        database[args[0]] = args[1];
      }
      return null;
    },
    receive: () => () => {},
  };
  if (isChatWindow) {
    globalThis.window = { electronIsChatWindow: true };
  } else {
    globalThis.window = { electronIsChatWindow: undefined };
  }
  return { bridge, writes };
};

test('jsonStorage loads the database through the whitelisted channel', async () => {
  const { bridge } = fakeBridge();
  const storage = createJsonStorage(bridge);
  await storage.load();
  assert.equal(storage.get('existing'), 1);
});

test('jsonStorage writes go through json-storage-set-value', async () => {
  const { bridge, writes } = fakeBridge();
  const storage = createJsonStorage(bridge);
  await storage.load();
  await storage.set('chat_window_left_panel_width', 42);
  assert.deepEqual(writes, [[DIVIDER_STORAGE_KEY, 42]]);
  assert.equal(storage.get(DIVIDER_STORAGE_KEY), 42);
});

test('chat window never writes jsonStorage (64294)', async () => {
  const { bridge, writes } = fakeBridge({ isChatWindow: true });
  const storage = createJsonStorage(bridge);
  await storage.load();
  await storage.set(DIVIDER_STORAGE_KEY, 42);
  assert.deepEqual(writes, []);
});

test('store fans state updates out to subscribers', () => {
  const store = createStore({ auth: null });
  const seen = [];
  store.subscribe((state) => seen.push(state.auth));
  store.setState({ auth: 'jwt-token' });
  assert.deepEqual(seen, ['jwt-token']);
  assert.equal(store.getState().auth, 'jwt-token');
});

test('divider clamp matches the 25-50 percent bounds (52234)', () => {
  assert.equal(clampDividerPercent(10), 25);
  assert.equal(clampDividerPercent(30), 30);
  assert.equal(clampDividerPercent(80), 50);
  assert.equal(DEFAULT_LEFT_PANEL_WIDTH, 30);
});

test('debounce collapses bursts into one trailing call', async () => {
  let calls = 0;
  const bump = debounce(() => { calls += 1; }, 10);
  bump(); bump(); bump();
  await new Promise((resolve) => setTimeout(resolve, 30));
  assert.equal(calls, 1);
});
