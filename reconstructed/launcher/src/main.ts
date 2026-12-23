// Main process entry for the reconstructed launcher.
//
// Topology recovered from the 4.5.12 bundle (app/background.js): the native
// host child is forked at module scope (2364-2366), asyncMain only runs
// once the child reports its load status (2369-2379), and the whole main
// process — window creation, IPC handlers, app hooks — is wired from there.
// A child load failure still wires the process (asyncMain(msg.error),
// 2377): the windows exist but every launchApp-method invocation reports
// the recovered "launchApp was not available" error and get-app-loaded
// returns false.
//
// The recovered boot sequence itself lives in src/main-wiring.ts (boot
// order pinned by test/boot-order.test.js); this file only assembles the
// electron deps. The token exchange below the OAuth windows stays the
// documented not-reconstructed boundary (src/oauth-window.ts header).

import { app, BrowserWindow, clipboard, ipcMain, Menu, nativeImage, protocol, screen, session, shell, Tray } from 'electron';
import log from 'electron-log';
import Store from 'electron-store';
import { wireLauncherMain, LauncherWiringHandle, WiringDeps } from './main-wiring';
import { startAssetCacheServer } from './asset-cache';
import { NativeClient } from './native-client';
import { UpdaterController, UpdaterInstallHooks } from './updater';
import { RECEIVE_CHANNELS } from './ipc-channels';

type StoreSchema = Record<string, unknown>;

// Module scope: fork the native host before anything else (2364).
const native = new NativeClient();
native.start();

const jsonDatabase = new Store<StoreSchema>({ name: 'settings' });

// getActiveWindow order (background.js:842-848): the VISIBLE main window
// wins over the updater window. Guarded by the renderer receive whitelist
// (skeleton transport guard).
const windows: { updaterWindow: unknown; mainWindow: unknown } = {
  updaterWindow: null,
  mainWindow: null,
};
const sendToActiveWindow = (channel: string, data?: unknown): void => {
  const main = windows.mainWindow as WiringDeps['windows']['mainWindow'];
  const updater = windows.updaterWindow as WiringDeps['windows']['updaterWindow'];
  const target =
    main && !main.isDestroyed() && main.isVisible() ? main : updater;
  if (
    target &&
    !target.isDestroyed() &&
    target.webContents &&
    RECEIVE_CHANNELS.includes(channel as (typeof RECEIVE_CHANNELS)[number])
  ) {
    target.webContents.send(channel, data);
  }
};

// Install-path hooks for the update-downloaded branch (background.js
// 1182-1208). getActiveWindow() === updaterWindow means the visible main
// window did NOT win the getActiveWindow order (842-848) and the updater
// window is alive; handleShutdown is late-bound from the wiring handle (the
// recovered handleShutdown is a wiring-local function, 1077-1105).
const installHooks: UpdaterInstallHooks = {
  isUpdaterWindowActive: () => {
    const main = windows.mainWindow as WiringDeps['windows']['mainWindow'] | null;
    const updater = windows.updaterWindow as WiringDeps['windows']['updaterWindow'] | null;
    return !(main && !main.isDestroyed() && main.isVisible()) && !!(updater && !updater.isDestroyed());
  },
  removeShutdownListeners: () => {
    // ensureSafeQuitAndInstall (1108-1120).
    app.removeAllListeners('window-all-closed');
    for (const window of BrowserWindow.getAllWindows()) {
      window.removeAllListeners('close');
      window.removeAllListeners('closed');
    }
  },
  suicide: (onDone: () => void) => {
    native
      .call('suicide', onDone)
      .catch((error: unknown) => log.error('native suicide failed', error));
  },
  // Bound to the wiring handle below; installs can only occur once the
  // process is wired, so the late binding matches the recovered lifetime.
  handleShutdown: () => {
    log.error('handleShutdown called before wiring completed');
  },
  exit: () => app.exit(),
  platform: process.platform,
  scheduleTimeout: (fn, ms) => setTimeout(fn, ms),
  scheduleImmediate: (fn) => setImmediate(fn),
};

// eslint-disable-next-line @typescript-eslint/no-var-requires
const autoUpdater = require('electron-updater').autoUpdater;
const updater = new UpdaterController(autoUpdater, log, sendToActiveWindow, installHooks);

let wired = false;
native.on('load', (result: { status: string; error?: string }) => {
  if (wired) {
    return;
  }
  wired = true;
  const loadError =
    result?.status === 'error' ? (result.error ?? 'native core failed to load') : null;
  if (loadError) {
    log.error('native core load error', loadError);
  } else {
    log.info('loaded launcher.node');
  }

  const deps = {
    app: app as unknown as WiringDeps['app'],
    BrowserWindow: BrowserWindow as unknown as WiringDeps['BrowserWindow'],
    ipcMain: ipcMain as unknown as WiringDeps['ipcMain'],
    Menu: Menu as unknown as WiringDeps['Menu'],
    protocol: protocol as unknown as WiringDeps['protocol'],
    screen: screen as unknown as WiringDeps['screen'],
    // The wiring receives the electron.session namespace, spelled exactly
    // like the original: instances as session.defaultSession (901, 910,
    // 1935-1940) and the chat partition over session.fromPartition (2346).
    // The namespace object itself is readable pre-ready; defaultSession is
    // only dereferenced at those post-ready access points (a pre-ready
    // defaultSession access crashes the boot with "Session can only be
    // received when app is ready" — caught by the first real-runtime boot
    // under Xvfb, where the native host reports its load error immediately).
    get session() {
      return session as unknown as WiringDeps['session'];
    },
    clipboard,
    nativeImage,
    Tray: Tray as unknown as WiringDeps['Tray'],
    shell,
    native,
    store: jsonDatabase as unknown as WiringDeps['store'],
    logger: log as unknown as WiringDeps['logger'],
    updaterController: updater,
    windows: windows as WiringDeps['windows'],
    loadError,
    platform: process.platform,
    argv: process.argv.slice(1),
    dirname: __dirname,
    userDataPath: app.getPath('userData'),
    appDataPath: app.getPath('appData'),
    startAssetCacheServer,
  } satisfies WiringDeps;

  const wiring: LauncherWiringHandle = wireLauncherMain(deps);
  installHooks.handleShutdown = () => wiring.shutdown();
  log.info('launcher wired', { steps: wiring.steps.length });
});

log.transports.file.level = 'silly';
