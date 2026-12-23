// Quick-launch single-player worlds json handlers, reconstructed from
// app/background.js:1623-1689.
//
// - get-single-player-worlds-json (1623-1671): reads
//   badlion_quick_launch_worlds_v2.json under the renderer-supplied
//   Minecraft path; a missing file is written with the empty payload '{[]}'
//   and the empty payload is sent to the renderer (1655-1660); parse
//   failures on an EMPTY file rewrite '{[]}' (1633-1647), other parse
//   failures send the '{[]}' payload (1648-1651); a missing Minecraft path
//   sends the recovered error string (1662-1666); no main window logs
//   'No main window during get-single-player-worlds-file call.' (1668-1670).
// - set-single-player-worlds-json (1673-1689): writes JSON.stringify(newData)
//   into the same file; missing path sends the same error string.
//
// The directory-walking list handler (get-single-player-list-file,
// 1591-1621 + processFoldersInDirectory 1518-1590 + readLevelFile
// 1483-1516) is reconstructed in src/server-list.ts over the
// self-contained NBT reader (src/nbt.ts); the constants below are shared
// with it.

import { join } from 'path';

export interface SinglePlayerLogger {
  silly: (...args: unknown[]) => void;
  error: (...args: unknown[]) => void;
}

export interface SinglePlayerWindow {
  isDestroyed(): boolean;
  webContents?: { send(channel: string, data?: unknown): void };
}

export interface SinglePlayerFs {
  existsSync(path: string): boolean;
  readFile(
    path: string,
    encoding: string,
    callback: (err: NodeJS.ErrnoException | null, data?: string) => void,
  ): void;
  writeFile(
    path: string,
    data: string,
    callback: (err: NodeJS.ErrnoException | null) => void,
  ): void;
  writeFileSync(path: string, data: string): void;
}

export interface SinglePlayerDeps {
  fs: SinglePlayerFs;
  logger: SinglePlayerLogger;
  getMainWindow(): SinglePlayerWindow | null;
}

export const QUICK_LAUNCH_WORLDS_FILE = 'badlion_quick_launch_worlds_v2.json';
export const EMPTY_QUICK_LAUNCH_PAYLOAD = '{[]}';
export const MISSING_PATH_ERROR = `Your minecraft path isn't set correctly or missing.`;

const hasMainChannel = (win: SinglePlayerWindow | null): win is SinglePlayerWindow =>
  Boolean(win && !win.isDestroyed() && win.webContents);

/**
 * get-single-player-worlds-json (background.js:1623-1671).
 */
export function handleGetSinglePlayerWorldsJson(
  deps: SinglePlayerDeps,
  minecraftPath: unknown,
): void {
  const mainWindow = deps.getMainWindow();
  if (!hasMainChannel(mainWindow)) {
    deps.logger.error('No main window during get-single-player-worlds-file call.');
    return;
  }
  const send = mainWindow.webContents!.send.bind(mainWindow.webContents);
  if (minecraftPath === undefined) {
    send('single-player-list-error', MISSING_PATH_ERROR);
    return;
  }
  const filePath = join(String(minecraftPath), QUICK_LAUNCH_WORLDS_FILE);
  if (!deps.fs.existsSync(filePath)) {
    // Write to the file an empty file (1656-1657)
    deps.fs.writeFileSync(filePath, EMPTY_QUICK_LAUNCH_PAYLOAD);
    // Send empty file to frontend (1658-1659)
    send('get-single-player-json-received', EMPTY_QUICK_LAUNCH_PAYLOAD);
    return;
  }
  deps.fs.readFile(filePath, 'utf8', (err, data) => {
    void err;
    try {
      send('get-single-player-json-received', JSON.parse(data as string));
    } catch {
      if (data === '') {
        deps.fs.writeFile(filePath, EMPTY_QUICK_LAUNCH_PAYLOAD, (writeErr) => {
          try {
            send('get-single-player-json-received', EMPTY_QUICK_LAUNCH_PAYLOAD);
          } catch {
            const result =
              'Your launcher quick launch worlds file does not exist. Unable to create a launcher quick launch worlds file.';
            deps.logger.silly(`launcher quick launch worlds create failure. Error: ${writeErr}`);
            send('single-player-list-error', result);
          }
        });
        deps.logger.silly(`get quick launch worlds failure. Error: ${err}`);
      } else {
        // data is empty somehow, send them an empty file (1648-1651)
        send('get-single-player-json-received', EMPTY_QUICK_LAUNCH_PAYLOAD);
      }
    }
  });
}

/**
 * set-single-player-worlds-json (background.js:1673-1689). The renderer
 * sends {minecraftPath, newData} in one argument.
 */
export function handleSetSinglePlayerWorldsJson(
  deps: SinglePlayerDeps,
  channel: unknown,
): void {
  const { minecraftPath, newData } = (channel ?? {}) as {
    minecraftPath?: unknown;
    newData?: unknown;
  };
  const mainWindow = deps.getMainWindow();
  if (!hasMainChannel(mainWindow)) {
    deps.logger.error('No main window during set-single-player-worlds-file call.');
    return;
  }
  const send = mainWindow.webContents!.send.bind(mainWindow.webContents);
  if (minecraftPath === undefined) {
    send('single-player-list-error', MISSING_PATH_ERROR);
    return;
  }
  deps.fs.writeFileSync(
    join(String(minecraftPath), QUICK_LAUNCH_WORLDS_FILE),
    JSON.stringify(newData),
  );
}
