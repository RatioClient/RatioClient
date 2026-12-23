// Window-surface IPC handlers.
//
// Reconstructed from the channel whitelist (ipc-channels.ts, recovered from
// app/preload.js) plus in-repo bundle evidence:
//
// - get-main-window-open / get-main-window-focused / get-chat-window-focused
//   are invoked by renderer module 82318 (recovered/renderer/README.md
//   whitelist table). No renderer-side payload handling was recovered for
//   that module, so the semantics follow the already-implemented sibling
//   get-chat-window-open (plain Electron window state, no payload).
// - main-window-show (modules 29179, 41362, 59160, 82318) and
//   main-window-hide (41362) mirror the existing show/hide/minimize chat
//   window handlers: Electron show()/hide() on the main window.
// - dispatch-auth-change-to-windows (invoke, module 83586) fans the payload
//   out to EVERY window on the 'receive-auth-change' channel: recovered
//   module 64294 registers a receive-auth-change listener in each window's
//   jsonStorage (logout clears jwt/ms_jwt; otherwise the token is stored
//   under jwt or ms_jwt depending on authTokenType). The payload is
//   forwarded verbatim — the renderer owns its interpretation.

export interface WindowStateHandle {
  isDestroyed(): boolean;
  isVisible(): boolean;
  isFocused(): boolean;
  show(): void;
  hide(): void;
}

export interface BroadcastWindow {
  isDestroyed(): boolean;
  webContents: { send(channel: string, data?: unknown): void };
}

export function getWindowOpen(win: WindowStateHandle | null): boolean {
  return Boolean(win && !win.isDestroyed() && win.isVisible());
}

export function getWindowFocused(win: WindowStateHandle | null): boolean {
  return Boolean(win && !win.isDestroyed() && win.isFocused());
}

export function showMainWindow(win: WindowStateHandle | null): boolean {
  if (!win || win.isDestroyed()) {
    return false;
  }
  win.show();
  return true;
}

export function hideMainWindow(win: WindowStateHandle | null): boolean {
  if (!win || win.isDestroyed()) {
    return false;
  }
  win.hide();
  return true;
}

export function dispatchAuthChangeToWindows(
  windows: BroadcastWindow[],
  authChange: unknown,
): boolean {
  // Module 64294 treats a falsy authChange as logout and reads
  // authTokenType ('jwt' | 'ms_jwt') otherwise; both shapes are forwarded
  // unchanged here.
  for (const win of windows) {
    if (!win.isDestroyed()) {
      win.webContents.send('receive-auth-change', authChange);
    }
  }
  return true;
}
