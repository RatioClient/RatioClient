// Microsoft OAuth window lifecycle, reconstructed from app/background.js.
//
// The main process owns the browser flow: it creates the Microsoft sign-in
// windows (microsoftWindow / newMicrosoftWindow), loads the recovered
// authorize URLs, intercepts the oauth20_desktop.srf redirect, maps OAuth
// error values to flow error codes MAIN-side (they never reach the native
// core), and forwards the native flow result to the renderer completion
// channels verbatim.
//
// Evidence windows (reference/asar/app/background.js):
// - microsoftWindowSettings 623-637, newMicrosoftWindowSettings 638-651.
// - createMicrosoftWindow 2017-2113, createNewMicrosoftWindow 2115-2257:
//   single-window guard with focus re-entry (2019, 2110-2112), the
//   no-main-window guard (2025-2028), center-over-main-window math
//   (2031-2045), removeMenu (2049), optional parent (2051-2053),
//   will-redirect interception (2064-2095), closed-cancel path
//   (2104-2113 / 2209-2218), did-fail-load logging, loadURL with
//   reloadIgnoringCache (2116-2123 / 2226-2234), always-on-top
//   'pop-up-menu' for the Minecraft-login variant (2108-2110).
// - handleResponseCode 1952-1973, handleNewResponseCode 1975-1991,
//   handleMSAccountInfo 1991-2001; error senders 2003-2011 / 2013-2021.
//   access_denied -> 1, server_error / temporarily_unavailable -> -22,
//   any other OAuth error -> -23. Only a captured code reaches
//   launchApp.microsoftOAuth (1966-1972); the new flow hands the code
//   straight to the renderer (1984-1990) and completes through
//   handleMSAccountInfo -> launchApp.newMicrosoftOAuth (1992-2001).
// - IPC handlers 2259-2274: microsoft-oauth-flow-start ->
//   createMicrosoftWindow(), microsoft-oauth-cancel -> close-if-exists,
//   microsoft-new-oauth-flow-start, microsoft-new-oauth-flow-account-info.
//   microsoft-new-oauth-cancel (2276-2281) exists in background.js but has
//   NO preload whitelist entry (app/preload.js), so no renderer can invoke
//   it; the skeleton keeps the whitelist as shipped and does not wire it.
// - Cookie cleanup 1935-1951: live.com cookies are removed from the
//   default session whenever a Microsoft window closes (2104, 2209) and at
//   boot (1815).
//
// P3 window edge semantics (verified 2046-2139 / 2165-2252):
// - did-fail-load (2112-2114 / 2221-2223) is LOG-ONLY: logger.error with
//   the full event args, no preventDefault, no retry, no window close.
//   will-navigate / will-redirect / did-fail-load attach to webContents.
// - No ready-to-show handler: the recovered settings carry show: true
//   (630/645), so the window is visible from creation.
// - No focus/blur handlers on the Microsoft windows: the only focus calls
//   are the re-entry focus (2137/2250) and the post-creation focus
//   (2133/2246).
// - Taskbar/parenting: setParentWindow(mainWindow) only when
//   setParentAsMainWindow (2050-2052/2169-2171); otherwise
//   setAlwaysOnTop(true, 'pop-up-menu') (2130-2132/2243-2245); no
//   skipTaskbar anywhere in the recovered settings.
//
// The native-core OAuth driver (reconstructed/native-core/src/oauth.ts) is
// reached through the launchApp RPC surface (NativeClient.call in
// src/native-client.ts). The token exchange itself is NOT reconstructed —
// no token endpoint exists anywhere in the shipped bundle — so this module
// only forwards the captured code and the native onData payload verbatim.
// That is the documented not-reconstructed boundary; nothing here invents
// an exchange.

import { PRELOAD_CONFIG_DEFAULTS } from './ipc-channels';

export interface MicrosoftWindowSettings {
  title: string;
  resizable: boolean;
  minWidth: number;
  minHeight: number;
  width: number;
  height: number;
  show: boolean;
  webPreferences: {
    nodeIntegration: boolean;
    // config.isDev in the bundle; the shipped preload config pins isDev
    // false (src/ipc-channels.ts PRELOAD_CONFIG_DEFAULTS).
    devTools: boolean;
    sandbox: boolean;
  };
}

export interface OAuthCookie {
  name: string;
  domain?: string;
  path?: string;
  secure?: boolean;
}

export interface OAuthCookieStore {
  get(filter: Record<string, unknown>): Promise<OAuthCookie[]>;
  remove(url: string, name: string): Promise<void>;
}

export interface OAuthLogger {
  silly: (...args: unknown[]) => void;
  info: (...args: unknown[]) => void;
  error: (...args: unknown[]) => void;
}

/** Structural view of the main window (BrowserWindow at runtime). */
export interface OAuthMainWindow {
  isDestroyed(): boolean;
  webContents?: { send(channel: string, data?: unknown): void };
  getPosition(): number[];
  getSize(): number[];
}

/**
 * Structural view of the created Microsoft window. The controller attaches
 * the recovered listeners through on(); real BrowserWindow instances satisfy
 * this shape, tests register handlers on a fake.
 */
export interface OAuthWindowHandle {
  on(event: string, listener: (...args: unknown[]) => void): void;
  removeMenu(): void;
  setPosition(x: number, y: number): void;
  setParentWindow(parent: OAuthMainWindow | null): void;
  setAlwaysOnTop(flag: boolean, level?: string): void;
  focus(): void;
  loadURL(url: string, options?: unknown): Promise<void>;
  destroy(): void;
  close(): void;
  isDestroyed(): boolean;
  webContents?: {
    on(event: string, listener: (...args: unknown[]) => void): void;
  };
}

export interface OAuthWindowDeps {
  /** BrowserWindow factory (background.js:2046 / 2165). */
  createWindow(settings: MicrosoftWindowSettings): OAuthWindowHandle;
  /** mainWindow closure (background.js:2026). */
  getMainWindow(): OAuthMainWindow | null;
  /**
   * launchApp.<name> surface (background.js:1966, 1994, 2105, 2214) routed
   * through the native core child RPC (src/native-client.ts).
   */
  callNative(name: string, ...args: unknown[]): void;
  /**
   * Lazy access to session.defaultSession.cookies (background.js:1938). The
   * original reads the session at cleanup call time (1935-1951), and the
   * default session only exists once the app is ready — never capture it at
   * controller construction.
   */
  getCookies?: () => OAuthCookieStore | undefined;
  logger?: OAuthLogger;
}

export interface OAuthWindowController {
  /** nativeEventHandler.on('open-microsoft-prompt') (1910-1913). */
  openMicrosoftPrompt(): void;
  /** createMicrosoftWindow (2017-2113); ipc microsoft-oauth-flow-start (2259-2261). */
  createMicrosoftWindow(
    setParentAsMainWindow?: boolean,
    overridePosition?: number[],
    overrideSize?: number[],
  ): void;
  /**
   * nativeEventHandler.on('close-microsoft-prompt') (1914-1921) and ipc
   * microsoft-oauth-cancel (2262-2267).
   */
  closeMicrosoftPrompt(): void;
  /** createNewMicrosoftWindow (2115-2257); ipc microsoft-new-oauth-flow-start (2269-2271). */
  createNewMicrosoftWindow(
    setParentAsMainWindow?: boolean,
    overridePosition?: number[],
    overrideSize?: number[],
  ): void;
  /**
   * ipc microsoft-new-oauth-cancel (2276-2281). NOT wired to IPC: the
   * channel has no preload whitelist entry, so no renderer can invoke it.
   */
  closeNewMicrosoftPrompt(): void;
  /** handleMSAccountInfo (1991-2001); ipc microsoft-new-oauth-flow-account-info (2272-2274). */
  handleMicrosoftAccountInfo(accountInfo: unknown): void;
  /** removeMicrosoftCookies (1930-1951); called at boot (1815). */
  cleanupMicrosoftCookies(): void;
  /** handleShutdown teardown (1091-1100): destroy both Microsoft windows. */
  destroyMicrosoftWindows(): void;
}

// background.js:623-637, verbatim (devTools from the shipped isDev=false).
export const MICROSOFT_WINDOW_SETTINGS: MicrosoftWindowSettings = {
  title: 'Sign in to your Microsoft account',
  resizable: true,
  minWidth: 750,
  minHeight: 550,
  width: 1000,
  height: 650,
  show: true,
  webPreferences: {
    nodeIntegration: false,
    devTools: PRELOAD_CONFIG_DEFAULTS.isDev,
    sandbox: false,
  },
};

// background.js:638-651, verbatim.
export const NEW_MICROSOFT_WINDOW_SETTINGS: MicrosoftWindowSettings = {
  title: 'Sign in to your Microsoft account',
  resizable: true,
  minWidth: 750,
  minHeight: 550,
  width: 900,
  height: 700,
  show: true,
  webPreferences: {
    nodeIntegration: false,
    devTools: PRELOAD_CONFIG_DEFAULTS.isDev,
    sandbox: false,
  },
};

// background.js:2116-2119, verbatim (concatenation kept as shipped).
export const MICROSOFT_OAUTH_AUTHORIZE_URL =
  'https://login.live.com/oauth20_authorize.srf?' +
  'client_id=00000000402b5328&response_type=code' +
  '&scope=service%3A%3Auser.auth.xboxlive.com%3A%3AMBI_SSL' +
  '&redirect_uri=https%3A%2F%2Flogin.live.com%2Foauth20_desktop.srf';

// background.js:2226-2229, verbatim (new-flow client id; the prod/test app
// ids in the 2224-2225 comments are alternatives, not shipped values).
export const NEW_MICROSOFT_OAUTH_AUTHORIZE_URL =
  'https://login.live.com/oauth20_authorize.srf?' +
  'client_id=59c53b06-0558-4c63-a921-cb18178ab98a&response_type=code' +
  '&scope=XboxLive.signin+offline_access+openid+email' +
  '&redirect_uri=https%3A%2F%2Flogin.live.com%2Foauth20_desktop.srf';

// Redirect gate prefix (background.js:2065-2068, 2184-2187).
export const MICROSOFT_OAUTH_REDIRECT_PREFIX = 'https://login.live.com/oauth20_desktop.srf';

/**
 * Main-side OAuth error -> flow error code (handleResponseCode 1952-1963,
 * handleNewResponseCode 1975-1983). Returns null when no OAuth error is
 * present so the caller can proceed with the captured code.
 */
export function mapMicrosoftOAuthError(error: string | null): number | null {
  if (error === 'access_denied') {
    // "this is sent when they hit the back button to cancel"
    return 1;
  }
  if (error === 'server_error' || error === 'temporarily_unavailable') {
    return -22;
  }
  if (error) {
    return -23;
  }
  return null;
}

interface WindowFlow {
  window: OAuthWindowHandle | null;
  readonly settings: MicrosoftWindowSettings;
  readonly authorizeUrl: string;
  readonly handleResponse: (code: string | null, error: string | null) => void;
  readonly sendFlowError: (errorCode: number) => void;
  /** Bundle log label ('microsoftWindow' / 'newMicrosoftWindow'). */
  readonly logLabel: string;
}

export function createOAuthWindowController(deps: OAuthWindowDeps): OAuthWindowController {
  // Cookie cleanup (background.js:1930-1951). Fires whenever a Microsoft
  // window closes (2104, 2209) and at boot (1815); live.com cookies are
  // removed from the default session.
  const buildCookieUrl = (cookie: OAuthCookie): string => {
    let url = '';
    url += cookie.secure ? 'https://' : 'http://';
    url += cookie.domain && cookie.domain.charAt(0) === '.' ? 'www' : '';
    url += cookie.domain;
    url += cookie.path;
    return url;
  };
  const removeMicrosoftCookie = (cookie: OAuthCookie): void => {
    if (cookie && cookie.domain && cookie.domain.indexOf('live.com') !== -1) {
      const url = buildCookieUrl(cookie);
      void deps.getCookies?.()?.remove(url, cookie.name);
    }
  };
  const removeMicrosoftCookies = (): void => {
    const cookies = deps.getCookies?.();
    if (!cookies) {
      return;
    }
    cookies
      .get({})
      .then((list) => {
        list.forEach(removeMicrosoftCookie);
      })
      .catch((error: unknown) => {
        deps.logger?.info('Cookie error', error);
      });
    deps.logger?.info('old microsoft cookies removed');
  };

  const sendToMainWindow = (channel: string, data: string): void => {
    const mainWindow = deps.getMainWindow();
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      mainWindow.webContents.send(channel, data);
    }
  };

  // sendMicrosoftOAuthFlowError (background.js:2003-2011); the response is
  // the JSON string the renderer modal parses (module 13716, { err }).
  const sendMicrosoftOAuthFlowEnd = (data: string): void => {
    sendToMainWindow('microsoft-oauth-flow-end', data);
  };
  const sendMicrosoftOAuthFlowError = (errorCode: number): void => {
    deps.logger?.error('Microsoft Auth - Minecraft account error', errorCode);
    sendMicrosoftOAuthFlowEnd(JSON.stringify({ err: errorCode }));
  };

  const sendNewMicrosoftOAuthFlowEnd = (data: string): void => {
    sendToMainWindow('microsoft-new-oauth-flow-end', data);
  };
  const sendNewMicrosoftOAuthFlowError = (errorCode: number): void => {
    deps.logger?.error('Microsoft Auth Badlion account error', errorCode);
    sendNewMicrosoftOAuthFlowEnd(JSON.stringify({ err: errorCode }));
  };

  const sendNewMicrosoftOAuthFlowEndWithInfo = (data: string): void => {
    sendToMainWindow('microsoft-new-oauth-flow-end-with-info', data);
  };

  // handleResponseCode (background.js:1952-1973). OAuth errors are handled
  // MAIN-side and never reach the native core; only a captured code is
  // handed to launchApp.microsoftOAuth, whose onData payload the main
  // process forwards verbatim to the renderer modal.
  const handleResponseCode = (code: string | null, error: string | null): void => {
    const flowError = mapMicrosoftOAuthError(error);
    if (flowError !== null) {
      sendMicrosoftOAuthFlowError(flowError);
      return;
    }
    // Call C++ (1965). The code exchange itself is not reconstructed (no
    // token endpoint is statically recoverable; native-core/src/oauth.ts).
    if (code) {
      deps.callNative('microsoftOAuth', code, (data: string) => {
        // forward to modal to end the oauth flow (1968)
        sendMicrosoftOAuthFlowEnd(data);
      });
    }
  };

  // handleNewResponseCode (background.js:1975-1991). No native call: the
  // captured code goes straight to the renderer, which answers through
  // microsoft-new-oauth-flow-account-info.
  const handleNewResponseCode = (code: string | null, error: string | null): void => {
    const flowError = mapMicrosoftOAuthError(error);
    if (flowError !== null) {
      sendNewMicrosoftOAuthFlowError(flowError);
      return;
    }
    const mainWindow = deps.getMainWindow();
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      mainWindow.webContents.send('microsoft-new-oauth-flow-end', code);
    }
  };

  // handleMSAccountInfo (background.js:1991-2001).
  const handleMSAccountInfo = (accountInfo: unknown): void => {
    if (accountInfo) {
      deps.callNative('newMicrosoftOAuth', accountInfo, (data: string) => {
        // forward to modal to end the oauth flow (1997)
        sendNewMicrosoftOAuthFlowEndWithInfo(data);
      });
    }
  };

  const flows: Record<'microsoft' | 'new', WindowFlow> = {
    microsoft: {
      window: null,
      settings: MICROSOFT_WINDOW_SETTINGS,
      authorizeUrl: MICROSOFT_OAUTH_AUTHORIZE_URL,
      handleResponse: handleResponseCode,
      sendFlowError: sendMicrosoftOAuthFlowError,
      logLabel: 'microsoftWindow',
    },
    new: {
      window: null,
      settings: NEW_MICROSOFT_WINDOW_SETTINGS,
      authorizeUrl: NEW_MICROSOFT_OAUTH_AUTHORIZE_URL,
      handleResponse: handleNewResponseCode,
      sendFlowError: sendNewMicrosoftOAuthFlowError,
      logLabel: 'newMicrosoftWindow',
    },
  };

  // close-if-exists semantics shared by the broker event (1914-1921) and
  // the ipc cancel handlers (2262-2267, 2276-2281).
  const closeIfAlive = (flow: WindowFlow): void => {
    if (flow.window && !flow.window.isDestroyed() && flow.window.webContents) {
      flow.window.close();
    }
  };

  // webContents-level attachment (background.js:2057, 2064, 2112 / 2173,
  // 2184, 2221): the navigation events are registered on the webContents
  // object, not the window. Fakes without webContents.on fall back to the
  // window-level emitter.
  const attachWebContentsEvent = (
    win: OAuthWindowHandle,
    event: string,
    listener: (...args: unknown[]) => void,
  ): void => {
    if (win.webContents && typeof win.webContents.on === 'function') {
      win.webContents.on(event, listener);
    } else {
      win.on(event, listener);
    }
  };

  // Shared window body of createMicrosoftWindow (2017-2113) and
  // createNewMicrosoftWindow (2115-2257); the two flows differ only in
  // settings, authorize URL and completion handlers.
  const openWindowForFlow = (
    flow: WindowFlow,
    setParentAsMainWindow: boolean,
    overridePosition?: number[],
    overrideSize?: number[],
  ): void => {
    // Only one window at a time (2019); window exists, show it (2110-2112).
    if (flow.window) {
      flow.window.focus();
      return;
    }
    const mainWindow = deps.getMainWindow();
    // No main window, how are we here? (2025-2028) The recovered settings
    // width/height guard is vacuous on the recovered constants.
    if (!mainWindow) {
      return;
    }
    const currentPosition =
      overridePosition && overrideSize ? overridePosition : mainWindow.getPosition();
    const currentSize = overridePosition && overrideSize ? overrideSize : mainWindow.getSize();
    const windowX = Math.round(currentPosition[0] + (currentSize[0] - flow.settings.width) / 2);
    const windowY = Math.round(currentPosition[1] + (currentSize[1] - flow.settings.height) / 2);
    const win = deps.createWindow(flow.settings);
    flow.window = win;
    win.setPosition(windowX, windowY);
    // Don't show the drop downs etc (2049)
    win.removeMenu();
    if (setParentAsMainWindow) {
      win.setParentWindow(mainWindow);
    }
    let closeDetected = false;
    // The security allow-list check is commented out in the bundle
    // (2050-2060): the listener is registered but performs no check.
    attachWebContentsEvent(win, 'will-navigate', () => {});
    attachWebContentsEvent(win, 'will-redirect', (...args: unknown[]) => {
      const event = args[0] as { preventDefault(): void };
      const url = String(args[1]);
      // Successful oAuth flow (2065-2068)
      const matched =
        (url.startsWith(MICROSOFT_OAUTH_REDIRECT_PREFIX) && url.indexOf('code') !== -1) ||
        url.indexOf('error') !== -1;
      if (!matched) {
        return;
      }
      const parsed = new URL(url);
      const code = parsed.searchParams.get('code');
      const error = parsed.searchParams.get('error');
      // Early return if nothing found, can happen if 'code' or 'error' is
      // found in the url but isn't a parameter, like in github auth for
      // example: 'response_type%3Dcode' (2079-2083)
      if (!code && !error) {
        return;
      }
      deps.logger?.info('microsoft redirect url', parsed);
      if (error) {
        deps.logger?.info('got microsoft oauth error', error);
      }
      // Don't actually redirect (2088)
      event.preventDefault();
      // We are going to close it ourselves, don't trigger something wrong (2090)
      closeDetected = true;
      // Kill the window we made (2092-2097)
      if (flow.window && !flow.window.isDestroyed() && flow.window.webContents) {
        flow.window.destroy();
      }
      // Call C++ to do the rest (or show UI errors etc) (2099-2101)
      if (code || error) {
        flow.handleResponse(code, error);
      }
    });
    win.on('closed', () => {
      // Clean house (2104-2107)
      removeMicrosoftCookies();
      flow.window = null;
      if (!closeDetected) {
        closeDetected = true;
        // Notify C++ that they cancelled the login process (2109-2112)
        deps.callNative('cancelMicrosoftOAuth', () => {
          // Do nothing
        });
        flow.sendFlowError(1);
      }
    });
    attachWebContentsEvent(win, 'did-fail-load', (...args: unknown[]) => {
      // Log-only (2112-2114 / 2221-2223): no preventDefault, no retry, no
      // window teardown.
      deps.logger?.error(`${flow.logLabel} did-fail-load`, ...args);
    });
    win.loadURL(flow.authorizeUrl, {
      // reloadIgnoringCache (2119-2121): electron issue 28208
      reloadIgnoringCache: true,
    })
      .then(() => {
        // do nothing
      })
      .catch((error: unknown) => {
        deps.logger?.error('error loading microsoft url', error);
      });
    // MC in game try to force it to stay on top of the game (2108-2110)
    if (!setParentAsMainWindow) {
      win.setAlwaysOnTop(true, 'pop-up-menu');
    }
    win.focus();
  };

  const createMicrosoftWindow = (
    setParentAsMainWindow?: boolean,
    overridePosition?: number[],
    overrideSize?: number[],
  ): void => {
    openWindowForFlow(flows.microsoft, Boolean(setParentAsMainWindow), overridePosition, overrideSize);
  };

  const createNewMicrosoftWindow = (
    setParentAsMainWindow?: boolean,
    overridePosition?: number[],
    overrideSize?: number[],
  ): void => {
    openWindowForFlow(flows.new, Boolean(setParentAsMainWindow), overridePosition, overrideSize);
  };

  return {
    // nativeEventHandler.on('open-microsoft-prompt'): createMicrosoftWindow(false)
    openMicrosoftPrompt: () => {
      createMicrosoftWindow(false);
    },
    createMicrosoftWindow,
    closeMicrosoftPrompt: () => {
      closeIfAlive(flows.microsoft);
    },
    createNewMicrosoftWindow,
    closeNewMicrosoftPrompt: () => {
      closeIfAlive(flows.new);
    },
    handleMicrosoftAccountInfo: handleMSAccountInfo,
    // removeMicrosoftCookies at boot (1815).
    cleanupMicrosoftCookies: removeMicrosoftCookies,
    // handleShutdown teardown (1091-1100): destroy() kills the windows
    // without the closed-cancel path, exactly like the bundle's shutdown.
    destroyMicrosoftWindows: () => {
      for (const flow of [flows.microsoft, flows.new]) {
        if (flow.window && !flow.window.isDestroyed() && flow.window.webContents) {
          flow.window.destroy();
          flow.window = null;
        }
      }
    },
  };
}
