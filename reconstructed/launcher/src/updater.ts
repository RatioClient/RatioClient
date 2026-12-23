// electron-updater wiring, reconstructed from the 4.5.12 main bundle
// (app/background.js; line numbers cited from the extracted file):
// - autoInstallOnAppQuit = false, autoDownload = false (1158-1163, 1242:
//   "disable autodownload...we trigger it instead")
// - every updater event is forwarded through queueUpdaterMessage (1121-1154):
//   while the updater component is not mounted, each message type holds a
//   500ms setInterval retry (timers map 683-690); a new event of the same
//   type replaces the pending timer, so events coalesce per type with the
//   latest args winning. 'updater-mounted' (1393-1396) only flips the flag;
//   the pending timers pick it up on their next tick.
// - payload fidelity (1182-1207): only download-progress carries data;
//   checking-for-update, update-available, update-not-available,
//   update-downloaded and error are forwarded without arguments.
// - update-downloaded install path (1182-1208): when the active window is
//   the updater window (getActiveWindow() === updaterWindow, 842-848),
//   ensureSafeQuitAndInstall (1108-1120) removes the app 'window-all-closed'
//   listener and every window's close/closed listeners, then: on macOS
//   setImmediate -> quitAndInstall(true, true); on Windows setTimeout 1000ms
//   -> native suicide() callback -> quitAndInstall(true, true) ->
//   handleShutdown() -> app.exit(). "This sequence must remain unchanged or
//   the bloody processes do not terminate and so the install fails".
// - startup check (1245-1262): checkForUpdates().then(token ->
//   downloadUpdate(token)) with a classified catch that queues 'error'.
//   downloadUpdate (1223-1237) classifies its own failure the same way.
// - the 'check-for-updates' IPC handler (1390-1392) is a BARE, not-awaited
//   autoUpdater.checkForUpdates(): no download trigger and no catch.
// - isNetworkError (1215-1221) compares error.message EXACTLY against six
//   Chromium network codes (electron-builder issue 2398).
// - errors are forwarded as a bare 'error' event (1209-1213); the app keeps
//   running.

import { AppUpdater, CancellationToken, UpdateInfo } from 'electron-updater';
import { AUTO_DOWNLOAD, AUTO_INSTALL_ON_APP_QUIT, UPDATE_CHANNEL, UPDATE_FEED_URL } from './updater-config';

// Structural subset of the electron-log logger that electron-updater accepts.
interface UpdaterLogger {
  info(...args: unknown[]): void;
  warn(...args: unknown[]): void;
  error(...args: unknown[]): void;
  debug?(...args: unknown[]): void;
  verbose?(...args: unknown[]): void;
  silly?(...args: unknown[]): void;
}

// Every message type the updater forwards to the updater window (timers map,
// background.js 683-690). Order is the recovered declaration order.
const UPDATE_MESSAGE_KEYS = [
  'checking-for-update',
  'update-available',
  'update-not-available',
  'download-progress',
  'update-downloaded',
  'error',
] as const;

type UpdateMessageKey = (typeof UPDATE_MESSAGE_KEYS)[number];

// isNetworkError (background.js 1215-1221): exact message equality, not a
// substring match. Six codes, recovered verbatim.
const NETWORK_ERROR_MESSAGES = [
  'net::ERR_INTERNET_DISCONNECTED',
  'net::ERR_PROXY_CONNECTION_FAILED',
  'net::ERR_CONNECTION_RESET',
  'net::ERR_CONNECTION_CLOSE',
  'net::ERR_NAME_NOT_RESOLVED',
  'net::ERR_CONNECTION_TIMED_OUT',
];

export function isNetworkError(errorObject: unknown): boolean {
  const message = errorObject instanceof Error ? errorObject.message : String(errorObject);
  return NETWORK_ERROR_MESSAGES.some((code) => message === code);
}

// Install path dependencies (background.js 1182-1208, 1108-1120). The
// controller stays electron-free: the wiring supplies the window comparison,
// listener removal, native suicide bridge, shutdown routine and app exit.
export interface UpdaterInstallHooks {
  /** getActiveWindow() === updaterWindow (842-848): visible main window wins over the updater window. */
  isUpdaterWindowActive(): boolean;
  /** ensureSafeQuitAndInstall (1108-1120): remove app 'window-all-closed' and every window close/closed listener. */
  removeShutdownListeners(): void;
  /** launchApp.suicide callback bridge (1197-1204). */
  suicide(onDone: () => void): void;
  /** handleShutdown (1077-1105): destroy windows and flush state. */
  handleShutdown(): void;
  /** app.exit(). */
  exit(): void;
  /** process.platform. */
  platform: NodeJS.Platform;
  /** setTimeout seam so tests never leak real timers (Windows install delay). */
  scheduleTimeout(fn: () => void, ms: number): void;
  /** setImmediate seam (macOS install path). */
  scheduleImmediate(fn: () => void): void;
}

export interface UpdaterTimers {
  setInterval(handler: () => void, ms: number): unknown;
  clearInterval(handle: unknown): void;
}

const defaultTimers: UpdaterTimers = {
  setInterval: (handler, ms) => setInterval(handler, ms),
  clearInterval: (handle) => clearInterval(handle as ReturnType<typeof setInterval>),
};

export class UpdaterController {
  private readonly hooks: UpdaterInstallHooks;
  private readonly timers: UpdaterTimers;
  private mounted = false;
  private readonly queueTimers: { [key in UpdateMessageKey]: unknown | null };

  constructor(
    private readonly autoUpdater: AppUpdater,
    private readonly log: UpdaterLogger,
    private readonly forward: (channel: string, data?: unknown) => void,
    hooks: UpdaterInstallHooks,
    timers: UpdaterTimers = defaultTimers,
  ) {
    this.hooks = hooks;
    this.timers = timers;
    this.queueTimers = {
      'checking-for-update': null,
      'update-available': null,
      'update-not-available': null,
      'download-progress': null,
      'update-downloaded': null,
      error: null,
    };
  }

  // queueUpdaterMessage (1121-1154): send immediately once mounted; while
  // unmounted, poll every 500ms per message type until the mount flag lands.
  private queueUpdateMessage(message: UpdateMessageKey, ...args: unknown[]): void {
    const sendMessage = (): void => {
      this.log.info(`Updater is mounted. Sending "${message}"...`);
      this.forward(message, ...args);
    };
    if (this.mounted) {
      sendMessage();
      return;
    }
    this.log.info(`Updater: Did not send "${message}" message as the updater component was not yet mounted.`);
    const oldTimer = this.queueTimers[message];
    if (oldTimer) {
      this.timers.clearInterval(oldTimer);
    }
    this.queueTimers[message] = this.timers.setInterval(() => {
      if (this.mounted) {
        const pending = this.queueTimers[message];
        if (pending) {
          this.timers.clearInterval(pending);
          this.queueTimers[message] = null;
        }
        sendMessage();
      } else {
        this.log.info(`Updater has not yet mounted. Message "${message}" queued...`);
      }
    }, 500);
  }

  init(): void {
    this.log.info('initializing autoupdater.');
    // Force installs to only happen when the client is being opened (1158).
    this.autoUpdater.autoInstallOnAppQuit = AUTO_INSTALL_ON_APP_QUIT;
    // disable autodownload...we trigger it instead (1242).
    this.autoUpdater.autoDownload = AUTO_DOWNLOAD;
    this.autoUpdater.logger = this.log;
    this.autoUpdater.channel = UPDATE_CHANNEL;
    this.autoUpdater.setFeedURL(UPDATE_FEED_URL);

    this.autoUpdater.on('checking-for-update', () => this.queueUpdateMessage('checking-for-update'));
    // 1189-1191: the original forwards no payload with update-available.
    this.autoUpdater.on('update-available', () => this.queueUpdateMessage('update-available'));
    // 1192-1194: no payload with update-not-available either.
    this.autoUpdater.on('update-not-available', () => this.queueUpdateMessage('update-not-available'));
    this.autoUpdater.on('download-progress', (data) => this.queueUpdateMessage('download-progress', data));
    this.autoUpdater.on('update-downloaded', () => {
      // 1182-1187: forwarded WITHOUT the update info payload.
      this.queueUpdateMessage('update-downloaded');
      if (this.hooks.isUpdaterWindowActive()) {
        this.log.verbose?.('updater is the active window, quitting and installing.');
        // Prevent hanging on macOS in newer versions (1191-1193).
        this.hooks.removeShutdownListeners();
        this.log.info('calling quitAndInstall');
        if (this.hooks.platform === 'darwin') {
          this.hooks.scheduleImmediate(() => {
            this.autoUpdater.quitAndInstall(true, true);
            this.log.info('mac app quit & install was called');
          });
        } else {
          // This sequence must remain unchanged or the bloody processes do
          // not terminate and so the install fails... (1194-1204)
          this.hooks.scheduleTimeout(() => {
            this.hooks.suicide(() => {
              this.autoUpdater.quitAndInstall(true, true);
              this.log.info('app quit & install was called');
              this.hooks.handleShutdown();
              this.hooks.exit();
            });
          }, 1000);
        }
      }
    });
    this.autoUpdater.on('error', (e) => {
      this.log.verbose?.('autoUpdater error received', e);
      this.log.verbose?.('sending error to active window.');
      // 1209-1213: bare 'error', no payload.
      this.queueUpdateMessage('error');
    });
  }

  // Startup check (1245-1262): check, download when the result carries a
  // cancellation token, and classify failures with a queued 'error'.
  async checkForUpdates(): Promise<void> {
    this.log.info('check for updates');
    try {
      const info = await this.autoUpdater.checkForUpdates();
      this.log.info('finish check for updates', info);
      // If we have a cancellation token, that means we have something to download.
      if (info?.cancellationToken) {
        this.downloadUpdate(info.cancellationToken);
      } else {
        this.log.info('no update available at this time');
      }
    } catch (error) {
      this.logUpdateFailure(true, error);
      this.queueUpdateMessage('error');
    }
  }

  // The 'check-for-updates' IPC handler (1390-1392): a bare, not-awaited
  // check with no download trigger and no catch. Kept separate from the
  // startup path on purpose.
  bareCheckForUpdates(): void {
    void this.autoUpdater.checkForUpdates();
  }

  // downloadUpdate (1223-1237): log the target file; classify failures with
  // the same six-code table and queue 'error'.
  private downloadUpdate(cancellationToken: CancellationToken): void {
    this.autoUpdater
      .downloadUpdate(cancellationToken)
      .then((file) => {
        // Do nothing, let the other handlers deal with it.
        this.log.info('update downloaded to', file);
      })
      .catch((error: unknown) => {
        this.logUpdateFailure(false, error);
        this.queueUpdateMessage('error');
      });
  }

  // Shared classification logging (1248-1257, 1230-1236): network errors get
  // the dedicated message, everything else logs "Unknown Error" plus the
  // stack. The recovered wording is verbatim, including the bundle's own
  // "when checking downloading update" quirk in the download path.
  private logUpdateFailure(checking: boolean, error: unknown): void {
    if (isNetworkError(error)) {
      this.log.error(checking ? 'Network Error when checking for updates' : 'Network Error when checking downloading update', error);
    } else {
      this.log.error(checking ? 'Unknown Error when checking for updates' : 'Unknown Error when checking downloading update');
      this.log.error(error == null ? 'unknown' : (error instanceof Error ? error.stack || error.toString() : String(error)));
    }
  }

  // Renderer reported that the updater UI mounted (1393-1396): flip the flag
  // only. Pending per-type timers pick it up on their next tick; there is no
  // explicit flush in the original.
  onMounted(): void {
    this.mounted = true;
  }
}
