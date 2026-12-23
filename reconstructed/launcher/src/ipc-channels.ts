// Launcher IPC channel catalogs, recovered verbatim from the 4.5.12
// app/preload.js whitelists (API_BRIDGE_INVOKE_WHITELIST_CHANNELS 45-81,
// API_BRIDGE_RECEIVE_WHITELIST_CHANNELS 82-116).
//
// Channels the preload calls DIRECTLY (outside the whitelisted bridge) are
// exported separately: launch-app-invoke-method (preload.js:197),
// launch-app-invoke-callback-response (preload.js:172), get-app-loaded
// (209), get-app-load-error (213), get-app-version (205) and
// restart-application (218). The main process registers handlers for the
// whitelisted surface plus these direct channels; webview-mouseup
// (background.js:1847) and microsoft-new-oauth-cancel (background.js:2275)
// are the two registered-in-background handlers with no reachable renderer
// path and stay unwired.

export const INVOKE_CHANNELS = [
  'open-main-window',
  'main-window-show',
  'main-window-hide',
  'titlebar-minimize',
  'titlebar-close',
  'titlebar-resize',
  'kill-application',
  'badlion-shutdown',
  'check-for-updates',
  'json-storage-get-database',
  'json-storage-set-value',
  'microsoft-oauth-flow-start',
  'microsoft-oauth-cancel',
  'microsoft-new-oauth-flow-start',
  'microsoft-new-oauth-flow-account-info',
  'start-on-system-boot',
  'echo',
  'get-server-list-file',
  'get-single-player-list-file',
  'get-single-player-worlds-json',
  'set-single-player-worlds-json',
  'updater-mounted',
  'send-streams-request',
  'show-chat-window',
  'hide-chat-window',
  'minimize-chat-window',
  'get-main-window-open',
  'get-main-window-focused',
  'get-chat-window-open',
  'get-chat-window-focused',
  'dispatch-auth-change-to-windows',
  'settings-update',
  'chat-settings-update',
  'router-navigate',
  'backend-auth-state-complete',
] as const;

export const RECEIVE_CHANNELS = [
  'restart_machine',
  'window-focus',
  'json-storage-get-database',
  'json-storage-set-value',
  'minecraft_start',
  'minecraft_stop',
  'update-available',
  'download-progress',
  'update-downloaded',
  'update-not-available',
  'error',
  'sanity-error',
  'launcher-error',
  'check-auth',
  'microsoft-oauth-flow-end',
  'microsoft-new-oauth-flow-end',
  'microsoft-new-oauth-flow-end-with-info',
  'server-list-received',
  'server-list-error',
  'single-player-list-received',
  'single-player-list-error',
  'get-single-player-json-received',
  'set-single-player-json-received',
  'receive-streams-message',
  'main-window-ready',
  'receive-auth-change',
  'chat-window-set-view',
  'settings-update',
  'chat-settings-update',
  'router-navigate-received',
  'webview-mouseup-receive',
  'backend-auth-state-complete',
  'open-about-modal',
] as const;

// Renderer->native transport (preload.js:181-201): trailing function
// arguments are replaced with the sentinel token, an invocationHash keys the
// callbacks, and the main process returns invocations over the same channel
// while callbacks come back on the response channel (preload.js:172-177).
export const LAUNCH_APP_INVOKE_METHOD_CHANNEL = 'launch-app-invoke-method';
export const LAUNCH_APP_CALLBACK_RESPONSE_CHANNEL = 'launch-app-invoke-callback-response';
export const LAUNCH_APP_CALLBACK_SENTINEL = '__invokeLaunchAppMethod__callback__';

// Preload configuration block as shipped in app/preload.js:
//   { isDev: false, updaterEnabled: true, enableAutoupdaterLogger: true, logLevel: 'silly' }
export const PRELOAD_CONFIG_DEFAULTS = {
  isDev: false,
  updaterEnabled: true,
  enableAutoupdaterLogger: true,
  logLevel: 'silly',
} as const;
