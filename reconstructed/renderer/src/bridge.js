/**
 * Renderer bridge client for the reconstructed launcher windows.
 *
 * Evidence: recovered/renderer/README.md ("Window-role globals and the
 * launcherApp bridge"), the original preload reference/asar/app/preload.js,
 * and the reconstructed preload (reconstructed/launcher/src/preload.ts) which
 * marshals trailing callback arguments of invokeLaunchAppMethod over the
 * 'launch-app-callback' channel. Method and channel names below are the
 * exact strings observed at the recovered call sites; nothing is invented.
 */

/** launchApp methods invoked from the renderer, with their call-site modules. */
export const LAUNCH_APP_METHODS = {
  cancelBackgroundPatching: [75097],
  checkForBackgroundJarUpdates: [65094],
  checkForJarUpdates: [65094],
  closeClient: [7643],
  customJarVersion: [7968],
  getAlts: [63293, 69672],
  getAuthStatus: [13716],
  getAvailableVersions: [34380],
  getDefaultJavaDir: [44743],
  getDefaultMemory: [44743],
  getDefaultMinecraftDir: [44743],
  getDesktopDimensions: [44743],
  getJavaDir: [44743],
  getMaxMemory: [44743],
  getMinecraftDir: [40703, 44743, 53813, 94523],
  getOperatingSystemInfo: [41362, 52234],
  hasOptifineInstalled: [63016],
  installOptifine: [63016],
  isAnticheatInstalled: [7742],
  isBLCLaunchedOnBoot: [53833],
  isClientOpen: [29179, 63016, 75222, 82318],
  launchClient: [73952],
  logout: [83586],
  openPathSelector: [89219],
  registerAccount: [63293],
  removeAlt: [41612, 69672],
  restartMachine: [98285],
  saveActiveAlt: [41612, 69672],
  setAdditionalArgs: [40703, 55928, 80434, 89219],
  setJavaDir: [80434, 89219],
  setMinecraftDir: [80434, 89219],
  submitLogs: [70402],
  uninstallAnticheat: [7742],
  validateSession: [63293],
};

/** Channels the original preload lets renderers invoke or sendSync. */
export const INVOKE_CHANNELS = [
  'chat-settings-update',
  'check-for-updates',
  'dispatch-auth-change-to-windows',
  'echo',
  'get-chat-window-focused',
  'get-chat-window-open',
  'get-main-window-focused',
  'get-main-window-open',
  'get-server-list-file',
  'hide-chat-window',
  'json-storage-get-database',
  'json-storage-set-value',
  'kill-application',
  'main-window-hide',
  'main-window-show',
  'microsoft-new-oauth-flow-account-info',
  'microsoft-new-oauth-flow-start',
  'microsoft-oauth-cancel',
  'microsoft-oauth-flow-start',
  'router-navigate',
  'send-streams-request',
  'set-single-player-worlds-json',
  'settings-update',
  'show-chat-window',
  'start-on-system-boot',
  'titlebar-close',
  'titlebar-minimize',
  'titlebar-resize',
];

/**
 * Channels the original preload lets renderers subscribe to
 * (API_BRIDGE_RECEIVE_WHITELIST_CHANNELS). minecraft_start, minecraft_stop
 * and restart_machine were recovered by the broker-events whitelist sweep
 * (preload.js:83/87/88; receive registrations in main.a563641a.js; the
 * broker forward at background.js:155 is their only delivery path).
 */
export const RECEIVE_CHANNELS = [
  'backend-auth-state-complete',
  'chat-window-set-view',
  'check-auth',
  'error',
  'launcher-error',
  'minecraft_start',
  'minecraft_stop',
  'microsoft-new-oauth-flow-end',
  'microsoft-new-oauth-flow-end-with-info',
  'microsoft-oauth-flow-end',
  'open-about-modal',
  'receive-auth-change',
  'restart_machine',
  'router-navigate-received',
  'sanity-error',
  'server-list-error',
  'server-list-received',
  'settings-update',
  'update-available',
  'update-not-available',
  'webview-mouseup-receive',
  'window-focus',
];

const isElectronRenderer = () =>
  typeof window !== 'undefined' && window.electronMode === true && window.launcherApp;

/**
 * Thin wrapper over window.launcherApp. Every call is guarded like the
 * original bundle does ("undefined" !== typeof launcherApp && window.electronMode).
 */
export const createBridge = () => ({
  available: () => Boolean(isElectronRenderer()),

  /** invokeLaunchAppMethod passthrough; callbacks marshal per the preload. */
  invokeLaunchAppMethod: (method, ...args) => {
    const app = isElectronRenderer();
    if (!app) return Promise.reject(new Error('launcherApp unavailable'));
    if (!Object.prototype.hasOwnProperty.call(LAUNCH_APP_METHODS, method)) {
      window.launcherApp.logger.error(`launchApp method not in recovered catalog: ${method}`);
    }
    return window.launcherApp.invokeLaunchAppMethod(method, ...args);
  },

  invoke: (channel, ...args) => {
    if (!isElectronRenderer()) return Promise.reject(new Error('launcherApp unavailable'));
    return window.launcherApp.ipcBridge.invoke(channel, ...args);
  },

  receive: (channel, callback) => {
    if (!isElectronRenderer()) return () => {};
    return window.launcherApp.ipcBridge.receive(channel, callback);
  },

  restart: () => isElectronRenderer() && window.launcherApp.restart(),
  shutdown: () => isElectronRenderer() && window.launcherApp.shutdown(),
  appLoaded: () => isElectronRenderer() && window.launcherApp.appLoaded(),
  setJWT: (jwt) => isElectronRenderer() && window.launcherApp.setJWT(jwt),
  openExternalLink: (href) => isElectronRenderer() && window.launcherApp.openExternalLink(href),

  /**
   * gRPC stream access. The original renderer calls appUtils.BL.grpc.*
   * streams through the preload surface streams.{request,send,listen,
   * unlisten}; the reconstructed preload exposes the same surface and
   * routes requests to the native core's sendStreamsMessage entry.
   */
  streamsRequest: (service, method, payload) => {
    if (!isElectronRenderer()) return Promise.reject(new Error('launcherApp unavailable'));
    return window.launcherApp.streams.request(service, method, payload);
  },
});
