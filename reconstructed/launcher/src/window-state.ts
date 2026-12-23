// Window-state persistence factory, reconstructed from app/background.js
// 44-134 (module-scope `createWindow`). The bundle persists per-window
// bounds through fs-jetpack (background.js:11, "fs-jetpack" dependency):
// `window-state-<name>.json` inside the Electron userData directory, read
// on creation and saved atomically on every 'close'. This module replaces
// the jetpack calls with the equivalent fs contract (read JSON or
// undefined on missing/corrupt; atomic write via temp file + rename) so no
// new npm dependency enters the reconstruction.
//
// Call sites: `createWindow('main', windowSettings)` (888) and
// `createWindow('chat', chatWindowSettings)` (2346). The Microsoft OAuth
// windows are created directly and are NOT state-persisted.
//
// Recovered quirks preserved verbatim:
// - windowWithinBounds (87-98) requires ALL of x/y/width/height to be
//   TRUTHY — a window resting at x=0 or y=0 fails the check and is reset
//   to centered defaults on the next launch.
// - saveState (123-131) skips the position update while minimized or
//   maximized, but still writes the file.
// - The disabled non-resizable default-size block (76-78) is kept as a
//   comment, as in the bundle.

import { join } from 'path';

export interface WindowStateLogger {
  error: (...args: unknown[]) => void;
}

export interface WindowStateFs {
  readFileSync(path: string, encoding: string): string;
  writeFileSync(path: string, data: string): void;
  renameSync(from: string, to: string): void;
}

export interface WindowStateDisplay {
  bounds: { x: number; y: number; width: number; height: number };
}

export interface WindowStateScreen {
  getPrimaryDisplay(): WindowStateDisplay;
  getAllDisplays(): WindowStateDisplay[];
}

export interface WindowStateWinLike {
  getPosition(): number[];
  getSize(): number[];
  isMinimized(): boolean;
  isMaximized(): boolean;
  on(event: string, listener: () => void): void;
}

export type WindowStateBrowserWindow = new (options: Record<string, unknown>) => WindowStateWinLike;

export interface WindowStateDeps<W extends WindowStateWinLike = WindowStateWinLike> {
  fs: WindowStateFs;
  logger: WindowStateLogger;
  /** electron.app.getPath('userData') (45). */
  userDataPath: string;
  screen: WindowStateScreen;
  BrowserWindow: new (options: Record<string, unknown>) => W;
}

export function createWindow<W extends WindowStateWinLike>(deps: WindowStateDeps<W>, name: string, options: Record<string, unknown>): W {
  // const userDataDir = jetpack.cwd(electron.app.getPath('userData')) (45)
  const stateStoreFile = 'window-state-' + name + '.json';
  const stateStorePath = join(deps.userDataPath, stateStoreFile);
  const defaultSize = {
    width: options.width,
    height: options.height,
  };
  let state: Record<string, unknown> = {};
  let win: W;
  const restore = (): Record<string, unknown> => {
    let restoredState: Record<string, unknown> | undefined;
    try {
      // jetpack.read(stateStoreFile, 'json'): undefined for a missing file;
      // corrupt JSON surfaces here and falls into the bundle's catch.
      const parsed = JSON.parse(deps.fs.readFileSync(stateStorePath, 'utf8'));
      if (parsed) {
        const candidate = parsed as Record<string, unknown>;
        restoredState = candidate;
        // In case they are under our requirements (59-67)
        if (candidate.width && options.minWidth && (candidate.width as number) < (options.minWidth as number)) {
          candidate.width = options.minWidth;
        }
        if (candidate.height && options.minHeight && (candidate.height as number) < (options.minHeight as number)) {
          candidate.height = options.minHeight;
        }
      }
    } catch {
      // For some reason json can't be read (might be corrupted).
      // No worries, we have defaults.
    }
    // if (!options.resizable) {
    //   restoredState = Object.assign({}, restoredState, defaultSize);
    // }
    if (restoredState) {
      return Object.assign({}, defaultSize, restoredState);
    } else {
      return {};
    }
  };
  const getCurrentPosition = (): Record<string, unknown> => {
    const position = win.getPosition();
    const size = win.getSize();
    return {
      x: position[0],
      y: position[1],
      width: size[0],
      height: size[1],
    };
  };
  const windowWithinBounds = (windowState: Record<string, unknown>, bounds: { x: number; y: number; width: number; height: number }): boolean => {
    if (windowState.x && windowState.y && windowState.width && windowState.height) {
      return (
        (windowState.x as number) >= bounds.x &&
        (windowState.y as number) >= bounds.y &&
        (windowState.x as number) + (windowState.width as number) <= bounds.x + bounds.width &&
        (windowState.y as number) + (windowState.height as number) <= bounds.y + bounds.height
      );
    } else {
      return false;
    }
  };
  const resetToDefaults = (): Record<string, unknown> => {
    const bounds = deps.screen.getPrimaryDisplay().bounds;
    if (defaultSize && defaultSize.width && defaultSize.height) {
      return Object.assign({}, defaultSize, {
        x: (bounds.width - (defaultSize.width as number)) / 2,
        y: (bounds.height - (defaultSize.height as number)) / 2,
      });
    } else {
      return {};
    }
  };
  const ensureVisibleOnSomeDisplay = (windowState: Record<string, unknown>): Record<string, unknown> => {
    const visible = deps.screen.getAllDisplays().some((display) => {
      return windowWithinBounds(windowState, display.bounds);
    });
    if (!visible) {
      // Window is partially or fully not visible now.
      // Reset it to safe defaults.
      return resetToDefaults();
    }
    return windowState;
  };
  const saveState = (): void => {
    if (!win.isMinimized() && !win.isMaximized()) {
      state = Object.assign(state, getCurrentPosition());
    }
    try {
      // jetpack.write(stateStoreFile, state, { atomic: true }): serialize to
      // JSON and replace the file atomically (temp file + rename).
      const tempPath = stateStorePath + '.tmp';
      deps.fs.writeFileSync(tempPath, JSON.stringify(state));
      deps.fs.renameSync(tempPath, stateStorePath);
    } catch (e) {
      deps.logger.error('failed to save state', e);
    }
  };
  state = ensureVisibleOnSomeDisplay(restore());
  win = new deps.BrowserWindow(Object.assign({}, options, state));
  win.on('close', saveState);
  return win;
}
