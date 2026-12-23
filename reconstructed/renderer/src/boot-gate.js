/**
 * Boot gate + game settings bootstrap for the reconstructed renderer.
 *
 * Evidence:
 * - recovered module 80434 (application entry): boots the store/history and
 *   defines window.launcherLoadAdditionalArgs; the launcher main process
 *   pushes launch args into the native core through it; setAdditionalArgs /
 *   setJavaDir / setMinecraftDir are invoked from 80434 call sites.
 * - recovered module 41362: calls launcherApp.appLoaded() (and
 *   appLoadError) once the window is up; the same module also invokes
 *   "kill-application", "main-window-show" and listens on
 *   "backend-auth-state-complete" / "open-about-modal".
 * - recovered module 44743 (game settings bootstrap): resolves the launch
 *   defaults through seven launchApp getters (getDefaultJavaDir /
 *   getDefaultMemory / getDefaultMinecraftDir / getDesktopDimensions /
 *   getJavaDir / getMaxMemory / getMinecraftDir).
 */
import { createBridge } from './bridge.js';

/** window.launcherLoadAdditionalArgs equivalent (80434). */
export const installAdditionalArgsHook = (bridge = createBridge()) => {
  const pending = [];
  if (typeof window !== 'undefined') {
    window.launcherLoadAdditionalArgs = (...args) => {
      pending.push(args);
      return bridge.invokeLaunchAppMethod('setAdditionalArgs', ...args);
    };
  }
  return {
    flush: () => pending.splice(0, pending.length),
  };
};

/** Report the window as loaded (41362). Call once the UI is mounted. */
export const reportAppLoaded = (bridge = createBridge()) => {
  bridge.appLoaded();
};

/** Report a boot failure (41362 appLoadError call site). */
export const reportAppLoadError = (message, bridge = createBridge()) => {
  if (!bridge.available()) return;
  window.launcherApp.appLoadError(message);
};

/** Resolve the launch-environment defaults (44743 getter set). */
export const resolveGameSettingsDefaults = async (bridge = createBridge()) => {
  const [javaDir, defaultJavaDir, minecraftDir, defaultMinecraftDir, maxMemory, defaultMemory, desktopDimensions] =
    await Promise.all([
      bridge.invokeLaunchAppMethod('getJavaDir'),
      bridge.invokeLaunchAppMethod('getDefaultJavaDir'),
      bridge.invokeLaunchAppMethod('getMinecraftDir'),
      bridge.invokeLaunchAppMethod('getDefaultMinecraftDir'),
      bridge.invokeLaunchAppMethod('getMaxMemory'),
      bridge.invokeLaunchAppMethod('getDefaultMemory'),
      bridge.invokeLaunchAppMethod('getDesktopDimensions'),
    ]);
  return { javaDir, defaultJavaDir, minecraftDir, defaultMinecraftDir, maxMemory, defaultMemory, desktopDimensions };
};
