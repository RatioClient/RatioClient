/**
 * Bridge surface snapshot test: the reconstructed renderer may only use
 * launchApp methods and IPC channels present in the recovered catalog
 * (recovered/renderer/README.md). Guards against invented bridge names.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { LAUNCH_APP_METHODS, INVOKE_CHANNELS, RECEIVE_CHANNELS } from '../src/bridge.js';

// From recovered/renderer/README.md, section "launchApp methods invoked
// from the renderer (invokeLaunchAppMethod)".
const CATALOG_METHODS = [
  'cancelBackgroundPatching', 'checkForBackgroundJarUpdates', 'checkForJarUpdates', 'closeClient',
  'customJarVersion', 'getAlts', 'getAuthStatus', 'getAvailableVersions', 'getDefaultJavaDir',
  'getDefaultMemory', 'getDefaultMinecraftDir', 'getDesktopDimensions', 'getJavaDir', 'getMaxMemory',
  'getMinecraftDir', 'getOperatingSystemInfo', 'hasOptifineInstalled', 'installOptifine',
  'isAnticheatInstalled', 'isBLCLaunchedOnBoot', 'isClientOpen', 'launchClient', 'logout',
  'openPathSelector', 'registerAccount', 'removeAlt', 'restartMachine', 'saveActiveAlt',
  'setAdditionalArgs', 'setJavaDir', 'setMinecraftDir', 'submitLogs', 'uninstallAnticheat',
  'validateSession',
];

const CATALOG_INVOKE = [
  'chat-settings-update', 'check-for-updates', 'dispatch-auth-change-to-windows', 'echo',
  'get-chat-window-focused', 'get-chat-window-open', 'get-main-window-focused', 'get-main-window-open',
  'get-server-list-file', 'hide-chat-window', 'json-storage-get-database', 'json-storage-set-value',
  'kill-application', 'main-window-hide', 'main-window-show', 'microsoft-new-oauth-flow-account-info',
  'microsoft-new-oauth-flow-start', 'microsoft-oauth-cancel', 'microsoft-oauth-flow-start',
  'router-navigate', 'send-streams-request',
  'set-single-player-worlds-json', 'settings-update', 'show-chat-window', 'start-on-system-boot',
  'titlebar-close', 'titlebar-minimize', 'titlebar-resize',
];

const CATALOG_RECEIVE = [
  'backend-auth-state-complete', 'chat-window-set-view', 'check-auth', 'error', 'launcher-error',
  // minecraft_start / minecraft_stop / restart_machine: broker-events
  // whitelist sweep (preload.js:83/87/88, receive registrations in
  // main.a563641a.js); the recovered README catalog predates the sweep.
  'minecraft_start', 'minecraft_stop',
  'microsoft-new-oauth-flow-end', 'microsoft-new-oauth-flow-end-with-info', 'microsoft-oauth-flow-end',
  'open-about-modal', 'receive-auth-change', 'restart_machine', 'router-navigate-received', 'sanity-error',
  'server-list-error', 'server-list-received', 'settings-update', 'update-available',
  'update-not-available', 'webview-mouseup-receive', 'window-focus',
];

test('every launchApp method exists in the recovered catalog', () => {
  for (const method of Object.keys(LAUNCH_APP_METHODS)) {
    assert.ok(CATALOG_METHODS.includes(method), `invented method: ${method}`);
  }
});

test('every catalog method is covered', () => {
  for (const method of CATALOG_METHODS) {
    assert.ok(Object.keys(LAUNCH_APP_METHODS).includes(method), `missing method: ${method}`);
  }
});

test('every invoke channel exists in the recovered catalog', () => {
  for (const channel of INVOKE_CHANNELS) {
    assert.ok(CATALOG_INVOKE.includes(channel), `invented invoke channel: ${channel}`);
  }
});

test('every receive channel exists in the recovered catalog', () => {
  for (const channel of RECEIVE_CHANNELS) {
    assert.ok(CATALOG_RECEIVE.includes(channel), `invented receive channel: ${channel}`);
  }
});

test('titlebar channels are whitelisted for invoke', () => {
  for (const channel of ['titlebar-close', 'titlebar-minimize', 'titlebar-resize', 'hide-chat-window']) {
    assert.ok(INVOKE_CHANNELS.includes(channel));
  }
});

test('broker-fed handler channels are whitelisted for renderer receive (ported from the superseded consolidated variant)', () => {
  for (const channel of ['check-auth', 'sanity-error', 'launcher-error', 'microsoft-oauth-flow-end']) {
    assert.ok(RECEIVE_CHANNELS.includes(channel), `${channel} must be whitelisted`);
  }
});
