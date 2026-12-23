// Main-process wiring, reconstructed from the 4.5.12 bundle (app/background.js).
//
// wireLauncherMain executes the recovered boot sequence in two phases and
// records every registration step (asserted by test/boot-order.test.js):
//
// 1. asyncMain body phase (runs synchronously, before the ready callback):
//    GPU switches 735-743, the application menu 757-836, the
//    single-instance lock + second-instance handler 849-861, every
//    ipcMain.handle/on registration 1273-1689 + 2253-2323, the
//    nativeEventHandler consumers 1884-1921, and the OAuth window
//    controller. json-storage listeners registered here too: the bundle
//    registers them at module scope (529-547) before the child fork.
// 2. whenReady phase (app.whenReady().then, 1690-1882):
//    setAppUserModelId 1691, --setlogin argv handling 1692-1705, the
//    single-instance guard 1707-1711, badlion:// protocol 1714-1722,
//    --login opensMinimized 1724-1729, screen shrink 1755-1761, the
//    updater window 1763-1810, initMainWindow 884-931/1813, cookie cleanup
//    1815, the before-quit/will-finish-launching+open-url/will-quit/
//    window-all-closed hooks 1817-1846, web-contents-created security
//    hooks 1853-1871, the chat window 1873, and the streams broker
//    registration 1875-1881.
//
// launchApp.messageBroker registers on the main window's dom-ready or
// ready-to-show, whichever fires first (916/927, one-shot via the
// mainWindowLoaded flag) — i.e. AFTER window creation, never at boot.
//
// launchApp surface: every native interaction goes through the injected
// native client (src/native-client.ts NativeClient.call — the Proxy
// equivalent of callNativeFunction 704-732). The token exchange below the
// OAuth windows is the documented not-reconstructed boundary; rejected
// surfaces are cited at their registration sites below.

import {
  createOAuthWindowController,
  OAuthCookieStore,
  OAuthLogger,
  OAuthWindowController,
} from './oauth-window';
import {
  LAUNCH_APP_CALLBACK_SENTINEL,
  INVOKE_CHANNELS,
  LAUNCH_APP_INVOKE_METHOD_CHANNEL,
  LAUNCH_APP_CALLBACK_RESPONSE_CHANNEL,
} from './ipc-channels';
import { validateLaunchMethodCall } from './launch-marshalling';
import type { AssetCacheServer } from './asset-cache';
import {
  NativeEventHandler,
  registerCopyImageHandler,
  registerMessageBroker,
  registerMicrosoftPromptHandlers,
} from './broker-consumer';
import {
  handleGetSinglePlayerWorldsJson,
  handleSetSinglePlayerWorldsJson,
  SinglePlayerDeps,
} from './single-player';
import {
  handleGetServerListFile,
  handleGetSinglePlayerListFile,
  ServerListDeps,
} from './server-list';
import { parseNbt } from './nbt';
import { createWindow, WindowStateDeps } from './window-state';
import { registerStreamsMessageBroker } from './streams';
import { PRELOAD_CONFIG_DEFAULTS } from './ipc-channels';

// -- Window settings, recovered verbatim (background.js:581-671) --

export const MAIN_WINDOW_MIN_WIDTH = 1260; // 581
export const MAIN_WINDOW_MIN_HEIGHT = 725; // 582 (isMac ? 720 : 725)
export const SESSION_NAME_CHAT_WINDOW = 'persist:session-chat-window'; // 583

export const MAIN_WINDOW_SETTINGS = {
  // default app window settings (585-602)
  title: 'Badlion Client',
  backgroundColor: '#38434d',
  resizable: true,
  maximizable: true,
  fullscreenable: true,
  minWidth: MAIN_WINDOW_MIN_WIDTH,
  minHeight: MAIN_WINDOW_MIN_HEIGHT,
  show: false,
  webPreferences: {
    devTools: PRELOAD_CONFIG_DEFAULTS.isDev,
    sandbox: false,
    webviewTag: true,
  },
};

export const UPDATER_WINDOW_SETTINGS = {
  // updater window settings (604-621)
  title: 'Badlion Client Updater',
  backgroundColor: '#38434d',
  resizable: false,
  minWidth: 350,
  minHeight: 350,
  maxWidth: 350,
  maxHeight: 350,
  width: 350,
  height: 350,
  frame: false,
  show: false,
  webPreferences: {
    devTools: PRELOAD_CONFIG_DEFAULTS.isDev,
    sandbox: false,
  },
};

export const CHAT_WINDOW_SETTINGS = {
  // chat window settings (652-671)
  title: 'Badlion Chat',
  resizable: true,
  fullscreenable: false,
  minWidth: 400,
  minHeight: 550,
  width: 1000,
  height: 720,
  maxWidth: 1300,
  maxHeight: 1100,
  show: false,
  webPreferences: {
    devTools: PRELOAD_CONFIG_DEFAULTS.isDev,
    sandbox: false,
    partition: SESSION_NAME_CHAT_WINDOW,
  },
};

// -- Structural surfaces (kept electron-free so tests can inject fakes) --

export interface WiringWebContents {
  on(event: string, listener: (...args: unknown[]) => void): void;
  send(channel: string, data?: unknown): void;
  getUserAgent(): string;
  id?: number;
}

export interface WiringWindow {
  on(event: string, listener: (...args: unknown[]) => void): void;
  removeMenu(): void;
  show(): void;
  hide(): void;
  focus(): void;
  restore(): void;
  minimize(): void;
  maximize(): void;
  unmaximize(): void;
  isMinimized(): boolean;
  isMaximized(): boolean;
  isVisible(): boolean;
  isFocused(): boolean;
  isDestroyed(): boolean;
  close(): void;
  destroy(): void;
  getBounds(): { width: number; height: number };
  setBounds(bounds: { width: number; height: number }): void;
  getPosition(): number[];
  getSize(): number[];
  loadFile(path: string): Promise<void>;
  loadURL(url: string, options?: unknown): Promise<void>;
  setPosition(x: number, y: number): void;
  setParentWindow(parent: WiringWindow | null): void;
  setAlwaysOnTop(flag: boolean, level?: string): void;
  webContents: WiringWebContents;
}

export type WiringBrowserWindowCtor = new (settings: Record<string, unknown>) => WiringWindow;

export interface WiringIpcEvent {
  sender?: {
    id?: number;
    isDestroyed(): boolean;
    send(channel: string, ...args: unknown[]): void;
  };
}

export interface WiringIpcMain {
  handle(channel: string, handler: (event: WiringIpcEvent, ...args: unknown[]) => unknown): void;
  on(channel: string, handler: (event: WiringIpcEvent, ...args: unknown[]) => void): void;
}

export interface WiringApp {
  whenReady(): PromiseLike<void>;
  on(event: string, listener: (...args: unknown[]) => void): void;
  quit(): void;
  exit(code?: number): void;
  relaunch(): void;
  requestSingleInstanceLock(): boolean;
  setAppUserModelId(id: string): void;
  isDefaultProtocolClient(protocol: string): boolean;
  setAsDefaultProtocolClient(protocol: string): void;
  setLoginItemSettings(settings: { openAtLogin: boolean }): void;
  disableHardwareAcceleration(): void;
  getVersion(): string;
  commandLine?: { appendSwitch(name: string, value?: string): void };
}

/**
 * A Session instance in the shape the original actually uses: the webRequest
 * interception surface (901-910) and the cookies store (1935-1950).
 */
export interface WiringSessionInstance {
  cookies: OAuthCookieStore;
  webRequest: {
    onBeforeSendHeaders(
    listener: (details: unknown, callback: (result: unknown) => void) => void,
  ): void;
    onHeadersReceived(
      filter: unknown,
      listener: (details: unknown, callback: (result: unknown) => void) => void,
    ): void;
  };
}

/**
 * The electron.session namespace spelling the original uses: instances are
 * addressed as session.defaultSession (901, 910, 1935-1940) while the chat
 * window fixes run over session.fromPartition (2346). Passing the namespace
 * keeps the access points verbatim (the first real-runtime boot caught the
 * conflation: defaultSession instances have no fromPartition).
 */
export interface WiringSessionNamespace {
  defaultSession: WiringSessionInstance;
  fromPartition(partition: string): WiringSessionInstance;
}

export interface WiringLogger extends OAuthLogger {
  verbose: (...args: unknown[]) => void;
  debug: (...args: unknown[]) => void;
}

export interface WiringNative {
  call(name: string, ...args: unknown[]): Promise<unknown>;
  stop(): void;
}

export interface WiringStore {
  store: Record<string, unknown>;
  get(key: string): unknown;
  set(key: string, value: unknown): void;
  delete(key: string): void;
}

export interface WiringUpdaterController {
  init(): void;
  checkForUpdates(): Promise<void>;
  /** Bare, not-awaited check for the 'check-for-updates' IPC channel (1390-1392): no download trigger, no catch. */
  bareCheckForUpdates(): void;
  onMounted(): void;
}

export interface WiringDeps {
  app: WiringApp;
  BrowserWindow: WiringBrowserWindowCtor;
  ipcMain: WiringIpcMain;
  Menu: { buildFromTemplate(template: unknown): unknown; setApplicationMenu(menu: unknown): void };
  protocol: {
    registerFileProtocol(
      scheme: string,
      handler: (request: { url: string }, callback: (result: { path?: string }) => void) => void,
    ): unknown;
  };
  screen: { getPrimaryDisplay(): { size: { width: number; height: number } }; getAllDisplays(): Array<{ bounds: { x: number; y: number; width: number; height: number } }> } | null;
  session: WiringSessionNamespace | null;
  /**
   * The session is read lazily by the wiring (the original touches
   * session.defaultSession only inside initMainWindow, 901-910, and the
   * cookie cleanup, 1935-1950 — both post-ready). main.ts supplies a getter
   * so a pre-ready load report never evaluates defaultSession.
   */
  clipboard: { writeImage(image: unknown): void };
  nativeImage: { createFromPath(path: string): { isEmpty(): boolean } };
  /** electron.Tray; the tray surface is created in showMainWindow (1048). */
  Tray: TrayConstructor;
  shell: { openExternal(href: string): Promise<unknown> };
  native: WiringNative;
  store: WiringStore;
  logger: WiringLogger;
  updaterController: WiringUpdaterController | null;
  /** Shared window holder so the updater forward can reach the windows. */
  windows: { updaterWindow: WiringWindow | null; mainWindow: WiringWindow | null };
  loadError: string | null;
  platform: NodeJS.Platform;
  argv: string[];
  /** App directory the badlion:// file protocol serves from (__dirname). */
  dirname: string;
  /** electron.app.getPath('userData') — window-state files live here (45). */
  userDataPath: string;
  /** electron.app.getPath('appData') — the asset cache dir lives here (1712). */
  appDataPath: string;
  /**
   * Asset cache webserver starter (1731-1754). Injected so tests never bind
   * the real port; production passes src/asset-cache.ts startAssetCacheServer.
   */
  startAssetCacheServer: (options: { appDataPath: string }, logger: WiringLogger) => AssetCacheServer;
  /** Interval/clear injection so tests never leak real timers. */
  timers?: {
    setInterval(handler: () => void, ms: number): unknown;
    clearInterval(handle: unknown): void;
  };
}

export interface LauncherWiringHandle {
  /** Every recorded registration step, in execution order. */
  readonly steps: readonly string[];
  /** Emulates app.shutdown destruction for lifecycle tests. */
  shutdown(): void;
  /** Clears the visibility analytics interval (skeleton hygiene). */
  stopAnalyticsTimer(): void;
}

// Tray surface (1048-1055): tooltip, context menu, double-click show.
export interface TrayLike {
  setToolTip(toolTip: string): void;
  setContextMenu(menu: unknown): void;
  on(event: string, listener: () => void): void;
  destroy(): void;
}

export type TrayConstructor = new (icon: unknown) => TrayLike;

const timers_ = (deps: WiringDeps) =>
  deps.timers ?? {
    setInterval: (handler: () => void, ms: number) => setInterval(handler, ms),
    clearInterval: (handle: unknown) => clearInterval(handle as ReturnType<typeof setInterval>),
  };

/**
 * fixWebsocketCookiesOnSession (background.js:866-883): keep the AWSALB
 * sticky-session cookie usable by appending SameSite=None; Secure on
 * owlmessenger.badlion.net responses.
 */
function fixWebsocketCookiesOnSession(session: WiringSessionInstance): void {
  session.webRequest.onHeadersReceived(
    { urls: ['https://owlmessenger.badlion.net/*/*'] },
    (details, callback) => {
      const headers = details as { responseHeaders?: Record<string, string[]> };
      const cookies = headers.responseHeaders ? headers.responseHeaders['set-cookie'] : null;
      if (cookies) {
        const newCookie = Array.from(cookies).map((cookie) => cookie.concat('; SameSite=None; Secure'));
        if (headers.responseHeaders) {
          headers.responseHeaders['set-cookie'] = [...newCookie];
        }
        callback({ responseHeaders: headers.responseHeaders });
      } else {
        callback({ cancel: false });
      }
    },
  );
}

export function wireLauncherMain(deps: WiringDeps): LauncherWiringHandle {
  const steps: string[] = [];
  const record = (label: string): void => {
    steps.push(label);
  };
  const timers = timers_(deps);
  const isMac = deps.platform === 'darwin';
  const isWindows = deps.platform === 'win32';

  // -- asyncMain body phase (background.js:699-2363, synchronous) --

  // GPU hardware acceleration flag (735-738).
  if (deps.store.get('disable_electron_gpu')) {
    deps.logger.info('disable_electron_gpu flag is present. Disabling GPU hardware acceleration.');
    deps.app.disableHardwareAcceleration();
  }
  // Startup switches (740-743).
  deps.app.commandLine?.appendSwitch('disable-gpu-sandbox');
  deps.app.commandLine?.appendSwitch('autoplay-policy', 'no-user-gesture-required');
  deps.app.commandLine?.appendSwitch('disable-http-cache');
  record('gpu switches (background.js:735-743)');

  // Window variables (745-755) and boot flags (679-682).
  let updaterWindow: WiringWindow | null = null;
  let mainWindow: WiringWindow | null = null;
  let chatWindow: WiringWindow | null = null;
  let updaterWindowLoaded = false;
  let mainWindowLoaded = false;
  let mainWindowPrompted = false;
  let mainWindowVisible = false;
  let lastMainWindowVisible = false;
  let opensMinimized = false;
  let updaterFinished = false;
  let updaterMounted = false;
  let chatWindowStateSavedOnQuit = false;
  let analyticsTimer: unknown = null;
  // Save the tray (837-838, module scope in the bundle).
  let tray: TrayLike | null = null;

  // Window-state persistence (createWindow, background.js:44-134): the
  // jetpack calls are replaced by the equivalent fs contract; the bounds
  // files live in the Electron userData directory (45).
  const windowStateDeps: WindowStateDeps<WiringWindow> = {
    fs: require('fs') as WindowStateDeps['fs'],
    logger: deps.logger,
    userDataPath: deps.userDataPath,
    screen: deps.screen as unknown as WindowStateDeps['screen'],
    BrowserWindow: deps.BrowserWindow,
  };

  // getActiveWindow (842-848): the visible main window wins over the
  // updater window.
  const getActiveWindow = (): WiringWindow | null => {
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.isVisible()) return mainWindow;
    if (updaterWindow && !updaterWindow.isDestroyed()) return updaterWindow;
    return null;
  };

  // Application menu (757-836). The macOS app-menu About item is the only
  // sender of the 'open-about-modal' channel (765-772).
  const menu = deps.Menu.buildFromTemplate([
    ...(isMac
      ? [
          {
            label: 'Wing',
            submenu: [
              {
                label: 'About Wing Client',
                click: () => {
                  if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
                    // Send an IPC event to show the custom about modal (770)
                    mainWindow.webContents.send('open-about-modal');
                  }
                },
              },
              { type: 'separator' },
              { role: 'services' },
              { type: 'separator' },
              { role: 'hide' },
              { role: 'hideOthers' },
              { role: 'unhide' },
              { type: 'separator' },
              { role: 'quit' },
            ],
          },
        ]
      : []),
    { label: 'File', submenu: [isMac ? { role: 'close' } : { role: 'quit' }] },
    {
      label: 'Edit',
      submenu: [
        { role: 'undo' },
        { role: 'redo' },
        { type: 'separator' },
        { role: 'cut' },
        { role: 'copy' },
        { role: 'paste' },
        ...(isMac
          ? [{ role: 'pasteAndMatchStyle' }, { role: 'delete' }, { role: 'selectAll' }, { type: 'separator' }]
          : [{ role: 'delete' }, { type: 'separator' }, { role: 'selectAll' }]),
      ],
    },
    {
      label: 'View',
      // Disable zooming (828-833)
      submenu: [
        { role: 'resetZoom', enabled: false },
        { role: 'zoomIn', enabled: false },
        { role: 'zoomOut', enabled: false },
      ],
    },
  ]);
  deps.Menu.setApplicationMenu(menu);
  record('application menu (background.js:757-836)');

  // Single-instance lock + second-instance handler (849-861).
  const acquiredLock = deps.app.requestSingleInstanceLock();
  deps.app.on('second-instance', () => {
    deps.logger.silly('SECOND INSTANCE FOUND');
    deps.logger.info('second-instance event received', {
      updaterFinished,
    });
    if (updaterFinished && mainWindow && !mainWindow.isDestroyed()) {
      mainWindow.show();
      mainWindow.restore();
      mainWindow.focus();
    }
  });
  record('single-instance lock + second-instance (background.js:849-861)');

  // Native fan-out surface (143-144) + consumers (1884-1921).
  const nativeEvents = new NativeEventHandler();
  const launchAppSurface = {
    messageBroker: (onData: (data: string) => void, onEnd: () => void) =>
      deps.native.call('messageBroker', onData, onEnd),
  };

  // OAuth window controller (2021-2257; evidence in src/oauth-window.ts).
  const oauthWindows: OAuthWindowController = createOAuthWindowController({
    createWindow: (settings) => new deps.BrowserWindow(settings as unknown as Record<string, unknown>),
    getMainWindow: () => mainWindow,
    callNative: (name, ...args) => {
      deps.native.call(name, ...args).catch((error: unknown) => {
        deps.logger.error(`native call ${name} failed`, error);
      });
    },
    // The original reads session.defaultSession.cookies at cleanup call time
    // (1935-1950), not at controller construction; keep that lazy so a
    // pre-ready load report never evaluates defaultSession.
    getCookies: () => deps.session?.defaultSession?.cookies,
    logger: deps.logger,
  });

  // saveChatWindowState (2354-2362): one-shot persistence of the chat
  // window visibility for the next boot (read at showMainWindow, 993).
  const saveChatWindowState = (): void => {
    if (!chatWindowStateSavedOnQuit && chatWindow) {
      deps.logger.silly('Save chat window state on quit');
      deps.store.set('show_chat_window', !chatWindow.isDestroyed() && chatWindow.isVisible());
      chatWindowStateSavedOnQuit = true;
    }
  };

  // handleShutdown (1077-1105): destroys the tray first (1079-1082), then
  // every window, mirroring the bundle's teardown order.
  const handleShutdown = (): void => {
    deps.logger.info('handleShutdown called');
    // Destroy tray if present
    if (tray) {
      tray.destroy();
    }
    if (updaterWindow && !updaterWindow.isDestroyed() && updaterWindow.webContents) {
      updaterWindow.destroy();
    }
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      mainWindow.destroy();
    }
    oauthWindows.destroyMicrosoftWindows();
    if (chatWindow && !chatWindow.isDestroyed() && chatWindow.webContents) {
      saveChatWindowState();
      chatWindow.destroy();
    }
    deps.native.stop();
  };

  // showMainWindow (932-1076): bounds clamp, focus relay registration,
  // updater-window teardown, the opensMinimized gate, the tray block
  // (1003-1056), 'main-window-ready' and the 1s visibility analytics
  // interval (1063-1075).
  const showMainWindow = (): void => {
    if (!mainWindow) {
      return;
    }
    // Grow main window if it gets smaller than the minimum allowed
    // dimensions (936-944)
    const mainWindowBounds = mainWindow.getBounds();
    if (mainWindowBounds.width < MAIN_WINDOW_MIN_WIDTH || mainWindowBounds.height < MAIN_WINDOW_MIN_HEIGHT) {
      mainWindow.setBounds({ width: MAIN_WINDOW_MIN_WIDTH, height: MAIN_WINDOW_MIN_HEIGHT });
    }
    // To make sure we can close updater and shut down the app still (946)
    mainWindowPrompted = true;
    // Fire off events to know when we are focused or not (947-963)
    mainWindow.on('blur', () => {
      deps.logger.silly('main window lost focus');
      if (mainWindow && mainWindow.webContents && !mainWindow.isDestroyed()) {
        mainWindow.webContents.send('window-focus', 'lost-focus');
      }
      mainWindowVisible = false;
    });
    mainWindow.on('focus', () => {
      deps.logger.silly('main window gained focus');
      if (mainWindow && mainWindow.webContents && !mainWindow.isDestroyed()) {
        mainWindow.webContents.send('window-focus', 'gain-focus');
      }
      mainWindowVisible = true;
    });
    // close all windows when main window is closed (964-982)
    mainWindow.on('closed', () => {
      deps.logger.silly('main window closed, nulling.');
      mainWindow = null;
      deps.windows.mainWindow = null;
      oauthWindows.closeMicrosoftPrompt();
      oauthWindows.closeNewMicrosoftPrompt();
      if (chatWindow && !chatWindow.isDestroyed()) {
        chatWindow.close();
      }
    });
    // close the updater window if it still exists (983-990)
    if (updaterWindow && !updaterWindow.isDestroyed() && updaterWindow.webContents) {
      deps.logger.silly('updater window still open, closing.');
      updaterWindow.close();
      updaterWindow = null;
      deps.windows.updaterWindow = null;
    }
    if (!opensMinimized) {
      mainWindow.show();
      if (deps.store.get('show_chat_window')) {
        showChatWindow();
      }
      deps.logger.silly('main window shown, focusing.');
      mainWindow.focus();
      deps.logger.silly('main window focused.');
    } else {
      deps.logger.silly('Not showing main window as `opensMinimized` was true.');
    }
    // Tray + context menu (1003-1056): built once per showMainWindow call;
    // the bundle keeps both show/minimize visible and never recreates the
    // menu (1004).
    const contextMenu = deps.Menu.buildFromTemplate([
      // Probably safer to have both show/minimize visible at all times and don't recreate context menu
      {
        label: 'Show Badlion Client',
        click: () => {
          if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
            mainWindow.show();
          }
        },
      },
      {
        label: 'Minimize to Tray',
        click: () => {
          if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
            mainWindow.hide();
          }
        },
      },
      { type: 'separator' },
      {
        label: 'Quit',
        click: () => {
          // Triggers our 'close' callback event above to shut down tray/C++ properly
          if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
            mainWindow.close();
          }
        },
      },
    ]);
    let iconpath: string | undefined;
    // Windows uses .ico (1036-1042). The bundle resolves against its app
    // dir (__dirname); the reconstruction keeps the window shells and
    // recovered icon assets in resources/.
    if (isWindows) {
      iconpath = `${deps.dirname}/../resources/icon.ico`;
    } else {
      iconpath = `${deps.dirname}/../resources/small/small.png`;
    }
    deps.logger.info('path to icon', iconpath);
    if (iconpath) {
      tray = new deps.Tray(deps.nativeImage.createFromPath(iconpath));
      tray.setToolTip('Badlion Client');
      tray.setContextMenu(contextMenu);
      // Show window on tray icon click
      tray.on('double-click', () => {
        if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
          mainWindow.show();
        }
      });
    }
    deps.logger.info('main window shown.');
    mainWindow.webContents.send('main-window-ready');
    // Visibility analytics (1063-1075): report transitions once per second.
    analyticsTimer = timers.setInterval(() => {
      if (mainWindow && !mainWindow.isDestroyed()) {
        if (mainWindowVisible !== lastMainWindowVisible) {
          lastMainWindowVisible = mainWindowVisible;
          const data = JSON.stringify({ isVisible: lastMainWindowVisible });
          deps.native.call('sendAnalyticStats', data, () => {
            // not doing anything atm (1071)
          });
        }
      }
    }, 1000);
  };

  // showChatWindow (2324-2342). Function declaration: the bundle relies on
  // the same call-time resolution from showMainWindow (993).
  function showChatWindow(): void {
    if (!chatWindow || chatWindow.isDestroyed()) {
      createChatWindow();
    }
    if (!chatWindow) {
      deps.logger.error('Could not create chat window');
      return;
    }
    deps.logger.verbose('Show chat window');
    if (chatWindow.isVisible()) {
      chatWindow.focus();
    } else {
      chatWindow.show();
    }
    if (chatWindow.isMinimized()) {
      chatWindow.maximize();
    }
  }

  // initMainWindow (884-931). The window is created through the recovered
  // createWindow factory (background.js:44-134, call site 888) so its
  // bounds restore from window-state-main.json in the userData directory.
  const initMainWindow = (mainWindowSettings: Record<string, unknown>): void => {
    mainWindow = createWindow(windowStateDeps, 'main', {
      ...mainWindowSettings,
      webPreferences: {
        ...(mainWindowSettings['webPreferences'] as Record<string, unknown>),
        preload: `${deps.dirname}/preload.js`,
        contextIsolation: true,
      },
    });
    deps.windows.mainWindow = mainWindow;
    // Remove menu (new API in Electron 5.X) to render our custom titlebar (890-891)
    mainWindow.removeMenu();
    const UA = mainWindow.webContents.getUserAgent(); // 893
    mainWindow
      .loadFile(`${deps.dirname}/../resources/app.html`)
      .catch((e: unknown) => deps.logger.info('error loading url for mainWindow', e)); // 897-899
    if (deps.session) {
      deps.session.defaultSession.webRequest.onBeforeSendHeaders((details: unknown, callback: (result: unknown) => void) => {
        const headers = details as { requestHeaders?: Record<string, string> };
        callback({
          cancel: false,
          requestHeaders: {
            ...(headers.requestHeaders ?? {}),
            'User-Agent': UA,
          },
        });
      }); // 901-909
      fixWebsocketCookiesOnSession(deps.session.defaultSession); // 910
    }
    mainWindow.webContents.on('dom-ready', () => {
      deps.logger.silly('main window web contents dom ready');
      if (!mainWindowLoaded) {
        mainWindowLoaded = true;
        // Setup message broker (913-917)
        registerMessageBroker(launchAppSurface, nativeEvents, {
          getWindow: () => mainWindow,
          logger: deps.logger,
        });
      }
    });
    mainWindow.webContents.on('did-fail-load', (...args: unknown[]) => {
      deps.logger.error('mainWindow did-fail-load', ...args); // 919-921, log-only
    });
    mainWindow.on('ready-to-show', () => {
      deps.logger.silly('main window web contents ready to show');
      if (!mainWindowLoaded) {
        mainWindowLoaded = true;
        // Setup message broker (924-928)
        registerMessageBroker(launchAppSurface, nativeEvents, {
          getWindow: () => mainWindow,
          logger: deps.logger,
        });
      }
    });
    deps.logger.info('main window initialized.'); // 930
  };

  // createChatWindow (2343-2353): requires the main window, separate
  // session partition with the websocket-cookie fix. Created through the
  // createWindow factory (background.js:44-134, call site 2346).
  function createChatWindow(): void {
    if ((chatWindow && !chatWindow.isDestroyed()) || !mainWindow) return;
    chatWindow = createWindow(windowStateDeps, 'chat', {
      ...CHAT_WINDOW_SETTINGS,
      webPreferences: {
        ...CHAT_WINDOW_SETTINGS.webPreferences,
        preload: `${deps.dirname}/preload.js`,
        contextIsolation: true,
      },
    });
    chatWindow.removeMenu(); // 2347
    if (deps.session) {
      const chatSession = deps.session.fromPartition(SESSION_NAME_CHAT_WINDOW);
      if (chatSession && typeof chatSession === 'object') {
        fixWebsocketCookiesOnSession(chatSession);
      }
    }
    chatWindow
      .loadFile(`${deps.dirname}/../resources/chat.html`)
      .catch((e: unknown) => deps.logger.info('error loading url for chatWindow', e)); // 2349-2351
    deps.logger.verbose('chat window url loaded.');
  }

  // -- ipcMain registrations (body phase) --
  record('json-storage listeners (background.js:529-547, module scope before asyncMain)');

  // json-storage-get-database is answered synchronously via
  // event.returnValue (530-536). The bundle also exposes the channel in the
  // invoke whitelist, and the reconstructed renderer calls it with invoke()
  // (renderer src/store.js), so an equivalent .handle registration answers
  // both transports with the same payload.
  const databaseSnapshot = () => (deps.store.store ? { ...deps.store.store } : null);
  deps.ipcMain.on('json-storage-get-database', (event) => {
    (event as { returnValue?: unknown }).returnValue = databaseSnapshot();
  });
  deps.ipcMain.handle('json-storage-get-database', () => databaseSnapshot());
  deps.ipcMain.handle('json-storage-set-value', (_event, key: unknown, value: unknown) => {
    if (typeof key === 'string') {
      if (value === undefined) {
        deps.store.delete(key); // 540
      } else {
        deps.store.set(key, value); // 543
      }
    }
  });

  // Renderer->native transport (launch-app-invoke-method 1273-1293).
  deps.ipcMain.handle(
    LAUNCH_APP_INVOKE_METHOD_CHANNEL,
    async (event, method: unknown, invocationHash: unknown, ...args: unknown[]) => {
      if (deps.loadError) {
        deps.logger.error(
          `Could not invoke launchApp method '${method}' because launchApp was not available`,
        );
        return undefined;
      }
      // This handles any callback arguments by invoking the callback
      // (referenced by its hash) back in the originating renderer thread
      // (1278-1282).
      const sender = event.sender;
      const callbackHandler = (index: number) => (...callbackArgs: unknown[]) => {
        if (sender && !sender.isDestroyed()) {
          sender.send(LAUNCH_APP_CALLBACK_RESPONSE_CHANNEL, invocationHash, { index, callbackArgs });
        }
      };
      const argsParsed = args.map((arg, index) =>
        arg === LAUNCH_APP_CALLBACK_SENTINEL ? callbackHandler(index) : arg,
      );
      // Skeleton safety net (launch-marshalling.ts): reject calls whose
      // arguments do not match the recovered wire shapes before they cross
      // the child RPC boundary. Unknown methods pass through, like the
      // bundle's verbatim Proxy contract.
      const marshalling = validateLaunchMethodCall(String(method), argsParsed);
      if (!marshalling.ok) {
        deps.logger.error(`Could not invoke launchApp method '${method}'`, marshalling.error);
        return undefined;
      }
      try {
        // Invoke the method (1287-1288)
        return await deps.native.call(String(method), ...argsParsed);
      } catch (e) {
        deps.logger.error(`Could not invoke launchApp method '${method}'`, e); // 1290-1292
      }
      return undefined;
    },
  );

  deps.ipcMain.handle('get-app-loaded', () => !deps.loadError); // 1294
  deps.ipcMain.handle('get-app-load-error', () => deps.loadError); // 1295
  deps.ipcMain.handle('get-app-version', () => deps.app.getVersion()); // 1296
  deps.ipcMain.handle('open-main-window', () => {
    showMainWindow(); // 1298
    updaterFinished = true; // 1299
  });
  // kill the app (1301-1304)
  deps.ipcMain.handle('kill-application', () => {
    deps.app.quit();
  });
  // restart the app (1305-1322)
  deps.ipcMain.handle('restart-application', () => {
    deps.logger.silly('restart-application received.');
    deps.app.relaunch(); // 1309
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      deps.logger.silly('restart-application - mainWindow exists - invoking .close().');
      mainWindow.close(); // 1315
    } else {
      deps.logger.silly('restart-application - mainWindow does not exist - invoking handleShutdown().');
      handleShutdown(); // 1319
    }
  });
  // minimize the main window (1323-1329)
  deps.ipcMain.handle('main-window-hide', () => {
    deps.logger.silly('main-window-hide received.');
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      mainWindow.hide();
    }
  });
  // maximize the main window (1330-1340)
  deps.ipcMain.handle('main-window-show', () => {
    deps.logger.silly('main-window-show received.');
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      mainWindow.show();
      if (mainWindow.isMinimized()) {
        mainWindow.maximize(); // 1335-1337
      }
      mainWindow.focus(); // 1338
    }
  });
  // close app on title bar close event (1341-1348)
  deps.ipcMain.handle('titlebar-close', () => {
    deps.logger.silly('titlebar-close received. closing window.');
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      mainWindow.close();
    }
  });
  // maximize/resize app on title bar resize event (1349-1359): a
  // maximize/unmaximize TOGGLE — the handler takes no size arguments.
  deps.ipcMain.handle('titlebar-resize', () => {
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      if (mainWindow.isMaximized()) {
        mainWindow.unmaximize(); // 1353
      } else {
        mainWindow.maximize(); // 1356
      }
    }
  });
  // minimize app on title bar minimize event (1360-1365)
  deps.ipcMain.handle('titlebar-minimize', () => {
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      mainWindow.minimize();
    }
  });
  // Set if the application should start on boot or not (1366-1382)
  deps.ipcMain.handle('start-on-system-boot', (_event, val: unknown) => {
    deps.logger.silly('start-on-system-boot received with value', val);
    if (typeof val === 'string' && isWindows) {
      deps.native
        .call('launchBLCOnBoot', val, (result: unknown) => {
          deps.logger.silly('start-on-system-boot result:', result); // 1372-1374
        })
        .catch((error: unknown) => deps.logger.error('launchBLCOnBoot failed', error));
    } else if (typeof val === 'boolean' && isMac) {
      deps.app.setLoginItemSettings({ openAtLogin: val }); // 1378-1380
    }
  });
  // Echo messages back to renderer (1383-1389). The bundle's only echo
  // self-invocation targets check-auth.
  deps.ipcMain.handle('echo', (_event, channel: unknown, ...args: unknown[]) => {
    deps.logger.info('received echo request', channel, args);
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      mainWindow.webContents.send(channel as string, args);
    }
  });
  deps.ipcMain.handle('check-for-updates', () => {
    // 1390-1392: the bundle calls bare autoUpdater.checkForUpdates() here -
    // not awaited, no download trigger and no catch. The startup check
    // (1245-1262) is the only path that downloads and classifies failures.
    deps.updaterController?.bareCheckForUpdates();
  });
  deps.ipcMain.handle('updater-mounted', () => {
    deps.logger.info('Received updater-mounted event.');
    updaterMounted = true; // 1395
    deps.updaterController?.onMounted();
  });
  // dispatch-auth-change-to-windows (1397-1402): the bundle delivers to the
  // CHAT WINDOW only (despite the name).
  deps.ipcMain.handle('dispatch-auth-change-to-windows', (_event, data: unknown) => {
    deps.logger.info('dispatch auth change to all windows', data);
    if (chatWindow && !chatWindow.isDestroyed()) {
      chatWindow.webContents.send('receive-auth-change', data);
    }
  });
  // router-navigate (1403-1407): relay to the main window channel.
  deps.ipcMain.handle('router-navigate', (_event, route: unknown) => {
    if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
      mainWindow.webContents.send('router-navigate-received', route);
    }
  });
  // get-server-list-file (1409-1457) and get-single-player-list-file
  // (1591-1621): directory/NBT discovery handlers, reconstructed in
  // src/server-list.ts with the self-contained NBT reader (src/nbt.ts)
  // standing in for the bundle's prismarine-nbt 2.5.0 dependency
  // (background.js:15, reference package.json "prismarine-nbt": "2.5.0").
  const serverListDeps: ServerListDeps = {
    fs: require('fs') as ServerListDeps['fs'],
    logger: deps.logger,
    getMainWindow: () => mainWindow,
    parseNbt,
  };
  deps.ipcMain.handle('get-server-list-file', (_event, channel: unknown) => {
    handleGetServerListFile(serverListDeps, channel);
  });
  deps.ipcMain.handle('get-single-player-list-file', (_event, channel: unknown) => {
    handleGetSinglePlayerListFile(serverListDeps, channel);
  });
  // Quick-launch worlds json (1623-1689): pure fs, reconstructed.
  const singlePlayerDeps: SinglePlayerDeps = {
    fs: require('fs') as SinglePlayerDeps['fs'],
    logger: deps.logger,
    getMainWindow: () => mainWindow,
  };
  deps.ipcMain.handle('get-single-player-worlds-json', (_event, channel: unknown) => {
    handleGetSinglePlayerWorldsJson(singlePlayerDeps, channel);
  });
  deps.ipcMain.handle('set-single-player-worlds-json', (_event, channel: unknown) => {
    handleSetSinglePlayerWorldsJson(singlePlayerDeps, channel);
  });

  // Updater channels (1121-1268 live in src/updater.ts via the injected
  // controller; updater-mounted/check-for-updates are registered above).

  // backend-auth-state-complete (2253-2258): main-side relay.
  deps.ipcMain.handle('backend-auth-state-complete', (_event, success: unknown) => {
    deps.logger.debug('backend-auth-state-complete', success);
    if (mainWindow && mainWindow.webContents && !mainWindow.isDestroyed()) {
      mainWindow.webContents.send('backend-auth-state-complete', success);
    }
  });
  // Microsoft OAuth window lifecycle (2259-2274). microsoft-new-oauth-cancel
  // (2275-2281) exists in the background bundle but has NO preload
  // whitelist entry (preload.js:45-81), so no renderer can reach it — kept
  // unwired (same treatment as webview-mouseup, background.js:1847).
  deps.ipcMain.handle('microsoft-oauth-flow-start', () => {
    oauthWindows.createMicrosoftWindow();
  });
  deps.ipcMain.handle('microsoft-oauth-cancel', () => {
    oauthWindows.closeMicrosoftPrompt();
  });
  deps.ipcMain.handle('microsoft-new-oauth-flow-start', () => {
    oauthWindows.createNewMicrosoftWindow();
  });
  deps.ipcMain.handle('microsoft-new-oauth-flow-account-info', (_event, data: unknown) => {
    oauthWindows.handleMicrosoftAccountInfo(data);
  });
  deps.ipcMain.handle('badlion-shutdown', () => {
    handleShutdown(); // 2282-2284
  });
  deps.ipcMain.handle('show-chat-window', (_event, data: unknown) => {
    showChatWindow();
    if (data) {
      chatWindow?.webContents?.send('chat-window-set-view', data); // 2287-2289
    }
  });
  deps.ipcMain.handle('minimize-chat-window', () => {
    if (chatWindow && !chatWindow.isDestroyed()) {
      chatWindow.minimize();
    }
  });
  deps.ipcMain.handle('hide-chat-window', () => {
    if (chatWindow && !chatWindow.isDestroyed()) {
      deps.logger.verbose('Hide chat window'); // 2298
      chatWindow.hide();
    }
  });
  deps.ipcMain.handle('get-main-window-open', () =>
    Boolean(mainWindow && !mainWindow.isDestroyed() && mainWindow.isVisible()),
  );
  deps.ipcMain.handle('get-main-window-focused', () =>
    Boolean(
      mainWindow &&
        !mainWindow.isDestroyed() &&
        mainWindow.isVisible() &&
        mainWindow.isFocused(),
    ),
  );
  deps.ipcMain.handle('get-chat-window-open', () =>
    Boolean(chatWindow && !chatWindow.isDestroyed() && chatWindow.isVisible()),
  );
  deps.ipcMain.handle('get-chat-window-focused', () =>
    Boolean(
      chatWindow && !chatWindow.isDestroyed() && chatWindow.isVisible() && chatWindow.isFocused(),
    ),
  );
  // settings-update / chat-settings-update (2312-2323): cross-window
  // relays — a message from the main window goes to the chat window and
  // vice versa, under the same channel name.
  const crossWindowRelay = (channel: string) => (_event: WiringIpcEvent, data: unknown) => {
    const targetWindow = _event.sender?.id === mainWindow?.webContents?.id ? chatWindow : mainWindow;
    if (targetWindow && !targetWindow.isDestroyed()) {
      targetWindow.webContents.send(channel, data);
    }
  };
  deps.ipcMain.handle('settings-update', crossWindowRelay('settings-update'));
  deps.ipcMain.handle('chat-settings-update', crossWindowRelay('chat-settings-update'));

  // Whitelist guard: every remaining INVOKE_CHANNELS entry must be handled
  // above or explicitly rejected. webview-mouseup (1847) and
  // microsoft-new-oauth-cancel (2275) are intentionally absent — no
  // whitelist path.
  const handled = new Set<string>([
    'json-storage-get-database',
    'json-storage-set-value',
    'get-app-loaded',
    'get-app-load-error',
    'get-app-version',
    'open-main-window',
    'kill-application',
    'restart-application',
    'main-window-hide',
    'main-window-show',
    'titlebar-close',
    'titlebar-resize',
    'titlebar-minimize',
    'start-on-system-boot',
    'echo',
    'check-for-updates',
    'updater-mounted',
    'dispatch-auth-change-to-windows',
    'router-navigate',
    'get-server-list-file',
    'get-single-player-list-file',
    'get-single-player-worlds-json',
    'set-single-player-worlds-json',
    'backend-auth-state-complete',
    'microsoft-oauth-flow-start',
    'microsoft-oauth-cancel',
    'microsoft-new-oauth-flow-start',
    'microsoft-new-oauth-flow-account-info',
    'badlion-shutdown',
    'show-chat-window',
    'minimize-chat-window',
    'hide-chat-window',
    'get-main-window-open',
    'get-main-window-focused',
    'get-chat-window-open',
    'get-chat-window-focused',
    'settings-update',
    'chat-settings-update',
    // Registered in the whenReady phase by the streams broker
    // (background.js:196); a second handler would make Electron throw.
    'send-streams-request',
  ]);
  for (const channel of INVOKE_CHANNELS) {
    if (!handled.has(channel)) {
      deps.ipcMain.handle(channel, () => {
        throw new Error(`channel not reconstructed yet: ${channel}`);
      });
    }
  }
  record('ipc handlers (background.js:1273-2323 + 529-547)');
  // Written at 1395; the mount-queue semantics live in src/updater.ts.
  void updaterMounted;

  // Main-direction broker consumers (1884-1921): copy-image + the two
  // Microsoft prompt events (src/broker-consumer.ts).
  registerCopyImageHandler(nativeEvents, {
    nativeImage: deps.nativeImage,
    clipboard: deps.clipboard,
    sendScreenshot: (success, cb) => {
      deps.native.call('sendScreenshot', success, cb).catch((error: unknown) => {
        deps.logger.error('sendScreenshot failed', error);
      });
    },
    logger: deps.logger,
  });
  registerMicrosoftPromptHandlers(nativeEvents, {
    onOpen: () => oauthWindows.openMicrosoftPrompt(),
    onClose: () => oauthWindows.closeMicrosoftPrompt(),
  });
  record('nativeEventHandler consumers (background.js:1884-1921)');

  // -- whenReady phase (background.js:1690-1882) --

  deps.app.whenReady().then(() => {
    deps.app.setAppUserModelId('net.badlion.client'); // 1691
    record('set-app-user-model-id (background.js:1691)');

    // Rerun and prompt for admin access if --setlogin (1692-1705)
    const args = deps.argv;
    const loginIndex = args.indexOf('--setlogin');
    if (isWindows) {
      if (args.includes('--setlogin')) {
        deps.logger.silly('--setlogin was found. sending arg to native method');
      }
      if (loginIndex !== -1 && args[loginIndex + 1]) {
        // No early return: the bundle continues booting and quits later
        // from the launchBLCOnBoot callback (1700-1704).
        deps.native
          .call('launchBLCOnBoot', args[loginIndex + 1], (result: unknown) => {
            deps.logger.silly('start-on-system-boot result:', result);
            deps.app.quit(); // kill the instance (1702)
          })
          .catch((error: unknown) => deps.logger.error('launchBLCOnBoot failed', error));
      }
    }
    record('--setlogin argv check (background.js:1692-1705)');

    // We didn't get the lock, which means we are a secondary instance
    // trying to start (1706-1711)
    if (!acquiredLock) {
      deps.logger.info("quitting since we didn't get the lock");
      deps.app.quit();
      record('single-instance guard: secondary instance quits (background.js:1707-1711)');
      return;
    }
    record('single-instance guard (background.js:1707-1711)');

    // New Badlion Protocol (1713-1722)
    if (!deps.app.isDefaultProtocolClient('badlion')) {
      deps.app.setAsDefaultProtocolClient('badlion');
    }
    deps.protocol.registerFileProtocol('badlion', (request, callback) => {
      const url = request.url.substring(7); // Remove 'badlion://'
      callback({ path: `${deps.dirname}/${url}` });
    });
    record('badlion protocol (background.js:1714-1722)');

    // Check command-line arguments if C++ set --login to true (1723-1729)
    if (args.includes('--login')) {
      deps.logger.silly('--login was found, starting minimized.');
      opensMinimized = true;
    }
    record('--login opensMinimized check (background.js:1724-1729)');

    // Asset cache webserver (1731-1754): one express route proxying
    // assets.badlion.net/client/launcher_cache/<asset_id> through the
    // shipped LRU file cache (128 MiB at <appData>/Badlion Client/tmp),
    // listening on PORT + 1 = 6466 (PORT is 6465, background.js:840). The
    // windows never load from it (loadFile at 897/1769/2349).
    deps.startAssetCacheServer({ appDataPath: deps.appDataPath }, deps.logger);
    record('asset cache webserver (background.js:1731-1754)');

    // Shrink main screen if they have a puny monitor (1755-1761)
    const mainWindowSettings: Record<string, unknown> = { ...MAIN_WINDOW_SETTINGS };
    if (deps.screen) {
      const mainScreen = deps.screen.getPrimaryDisplay();
      const dimensions = mainScreen.size;
      if (dimensions.width < 1400 || dimensions.height < 800) {
        mainWindowSettings['width'] = MAIN_WINDOW_MIN_WIDTH;
        mainWindowSettings['height'] = MAIN_WINDOW_MIN_HEIGHT;
      }
    }

    // create the updater window (1762-1810)
    updaterWindow = new deps.BrowserWindow({ ...UPDATER_WINDOW_SETTINGS, webPreferences: { ...UPDATER_WINDOW_SETTINGS.webPreferences, preload: `${deps.dirname}/preload.js`, contextIsolation: true } });
    deps.windows.updaterWindow = updaterWindow;
    updaterWindow
      .loadFile(`${deps.dirname}/../resources/index.html`)
      .catch((e: unknown) => deps.logger.info('error loading url for updaterWindow', e)); // 1769-1771
    const onUpdaterReady = (): void => {
      if (!updaterWindowLoaded && updaterWindow) {
        updaterWindowLoaded = true;
        if (!opensMinimized) {
          updaterWindow.show(); // 1778/1792
        }
        deps.logger.info('init auto updater');
        deps.updaterController?.init(); // initAutoUpdater 1156-1268
        void deps.updaterController?.checkForUpdates(); // 1243-1256 startup check
      }
    };
    updaterWindow.webContents.on('dom-ready', () => {
      deps.logger.info('updater dom is ready to show');
      onUpdaterReady();
    }); // 1773-1783
    updaterWindow.webContents.on('did-fail-load', (...args2: unknown[]) => {
      deps.logger.error('did-fail-load', ...args2); // 1784-1786, log-only
    });
    updaterWindow.on('ready-to-show', () => {
      deps.logger.info('updater window is ready to show');
      onUpdaterReady();
    }); // 1787-1797
    updaterWindow.on('closed', () => {
      // Close the main window too...shut down (1798-1810)
      if (!mainWindowPrompted) {
        deps.logger.info('closing window since updater was prematurely killed');
        deps.native
          .call('suicide', () => {
            deps.logger.info('done with C++ logic, quitting the application now');
            handleShutdown(); // 1806
          })
          .catch((error: unknown) => deps.logger.error('native suicide failed', error));
      }
    });
    record('updater window (background.js:1762-1810)');

    // Create Main Window but just don't show it yet (1812-1813)
    initMainWindow(mainWindowSettings);
    record('init main window (background.js:884-931, hidden)');

    // Clean up old cookies (1814-1815)
    oauthWindows.cleanupMicrosoftCookies();
    record('remove microsoft cookies (background.js:1815)');

    // Closing via the start bar (1816-1824)
    deps.app.on('before-quit', () => {
      deps.logger.info('before-quit received');
      // Destroy tray if present
      if (tray) {
        tray.destroy();
      }
      saveChatWindowState();
    });
    record('before-quit hook (background.js:1817-1824)');

    // Protocol handler for osx (1825-1830)
    deps.app.on('will-finish-launching', () => {
      deps.app.on('open-url', (_event, _url) => {
        (_event as { preventDefault(): void }).preventDefault();
      });
    });
    record('will-finish-launching + open-url hook (background.js:1825-1830)');

    deps.app.on('will-quit', () => {
      deps.logger.verbose(
        `will-quit received, quitting. (mainWindowPrompted=${mainWindowPrompted ? 'true' : 'false'})`,
      );
      // Destroy tray if present (1833-1835)
      if (tray) {
        tray.destroy();
      }
      // Sometimes if you close the client fast enough, will not fire off
      // before-quit or window-all-closed (1836-1841)
      if (!mainWindowPrompted) {
        deps.logger.verbose('will-quit forcing exit since main window never started.');
        deps.app.quit();
      }
      // Skeleton hygiene: the bundle's forked child dies with the process;
      // the explicit stop avoids orphaned native-host children.
      deps.native.stop();
    });
    record('will-quit hook (background.js:1831-1842)');

    deps.app.on('window-all-closed', () => {
      deps.logger.verbose('window-all-closed received, quitting.');
      deps.app.quit(); // 1843-1846, verbatim
    });
    record('window-all-closed hook (background.js:1843-1846)');

    // Within webviews prevent navigation to other websites conditionally
    // (1852-1871)
    deps.app.on('web-contents-created', (_event, contents) => {
      const wc = contents as {
        getType(): string;
        on(event: string, listener: (...args: unknown[]) => void): void;
      };
      if (wc.getType() === 'webview') {
        wc.on('will-attach-webview', (_e, webPreferences) => {
          const prefs = webPreferences as { preload?: unknown; nodeIntegration?: boolean };
          // Strip away preload scripts if unused or verify their location
          // is legitimate (1857-1858)
          delete prefs.preload;
          // Disable Node.js integration (1859-1860)
          prefs.nodeIntegration = false;
        });
        wc.on('will-navigate', (_e, url) => {
          const parsedUrl = new URL(String(url)); // 1863
          if (parsedUrl.origin !== 'https://support.badlion.net') {
            // Open externally in another browser (1865-1867)
            (_e as { preventDefault(): void }).preventDefault();
            void deps.shell.openExternal(parsedUrl.href);
          }
        });
      }
    });
    record('web-contents-created hook (background.js:1853-1871)');

    // Create the chat window (1872-1873)
    createChatWindow();
    record('chat window (background.js:1873)');

    // Register streams message broker (1874-1881): pushes setStreamsCallback
    // to the native core and registers send-streams-request (src/streams.ts).
    registerStreamsMessageBroker({
      launchApp: {
        sendStreamsMessage: (payload: string) => deps.native.call('sendStreamsMessage', payload) as Promise<unknown>,
        setStreamsCallback: (onData: (data: string) => void) => deps.native.call('setStreamsCallback', onData) as Promise<unknown>,
      },
      ipcMain: deps.ipcMain,
      logger: deps.logger,
      mainWindow,
      chatWindow,
    });
    record('streams message broker (background.js:1875-1881)');
  });

  return {
    steps,
    shutdown: handleShutdown,
    stopAnalyticsTimer: () => {
      if (analyticsTimer !== null) {
        timers.clearInterval(analyticsTimer);
        analyticsTimer = null;
      }
    },
  };
}
