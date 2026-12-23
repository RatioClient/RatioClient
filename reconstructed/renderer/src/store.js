/**
 * Renderer state store with jsonStorage persistence.
 *
 * Evidence: recovered module 64294 - jsonStorage bridge singleton + legacy
 * migration. The original exposes appUtils.jsonStorage.get/set backed by the
 * whitelisted 'json-storage-get-database' / 'json-storage-set-value' invoke
 * channels (call sites 4294 and 64294), listens on 'receive-auth-change'
 * (4294, 64294, 83586) and disables persistence in the chat window
 * (window.electronIsChatWindow, observed in 64294).
 */
import { createBridge, INVOKE_CHANNELS, RECEIVE_CHANNELS } from './bridge.js';

export const createJsonStorage = (bridge = createBridge()) => {
  let database = {};

  const load = async () => {
    if (!bridge.available()) return {};
    database = await bridge.invoke('json-storage-get-database');
    return database;
  };

  return {
    load,
    get: (key) => database[key],
    set: async (key, value) => {
      database[key] = value;
      // Chat window never writes jsonStorage (64294 evidence).
      if (typeof window !== 'undefined' && window.electronIsChatWindow !== undefined) return;
      if (!bridge.available()) return;
      await bridge.invoke('json-storage-set-value', key, value);
    },
  };
};

/** Minimal pub/sub store standing in for the original Redux store (80434). */
export const createStore = (initialState = {}) => {
  let state = { ...initialState };
  const listeners = new Set();

  return {
    getState: () => state,
    setState(patch) {
      state = { ...state, ...(typeof patch === 'function' ? patch(state) : patch) };
      for (const listener of listeners) listener(state);
    },
    subscribe(listener) {
      listeners.add(listener);
      return () => listeners.delete(listener);
    },
  };
};

/** Auth-change fan-out the original wires through 'receive-auth-change'. */
export const connectAuthChanges = (store, bridge = createBridge()) => {
  if (!bridge.available() || !RECEIVE_CHANNELS.includes('receive-auth-change')) return () => {};
  return bridge.receive('receive-auth-change', (auth) => {
    store.setState({ auth });
  });
};

export const WHITELIST_CHECK = { INVOKE_CHANNELS, RECEIVE_CHANNELS };
