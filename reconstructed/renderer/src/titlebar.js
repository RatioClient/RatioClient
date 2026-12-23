/**
 * Frameless-window title bar for the reconstructed renderer.
 *
 * Evidence: recovered module 17685. Three buttons invoke whitelisted IPC
 * channels directly through ipcBridge.invoke: titlebar-close /
 * titlebar-resize / titlebar-minimize in the main window; in the chat window
 * (window.electronIsChatWindow defined) close maps to hide-chat-window and
 * minimize to minimize-chat-window, and the resize button is omitted.
 */
import { createBridge, INVOKE_CHANNELS } from './bridge.js';

export const titleBarEventFor = (name, isChatWindow) => {
  if (name === 'titleBarClose') return isChatWindow ? 'hide-chat-window' : 'titlebar-close';
  if (name === 'titleBarResize') return 'titlebar-resize';
  if (name === 'titleBarMinimize') return isChatWindow ? 'minimize-chat-window' : 'titlebar-minimize';
  return null;
};

export const mountTitleBar = (root, bridge = createBridge()) => {
  const isChatWindow = typeof window !== 'undefined' && typeof window.electronIsChatWindow !== 'undefined';

  const bar = document.createElement('div');
  bar.id = 'titleBar';
  bar.className = 'title-bar';

  const buttons = [
    { name: 'titleBarClose', className: 'title-btn close', chatEvent: true },
    { name: 'titleBarResize', className: 'title-btn resize', omitInChat: true },
    { name: 'titleBarMinimize', className: 'title-btn minimize', chatEvent: true },
  ];

  for (const spec of buttons) {
    if (isChatWindow && spec.omitInChat) continue;
    const button = document.createElement('button');
    button.id = spec.name;
    button.className = spec.className;
    const channel = titleBarEventFor(spec.name, isChatWindow);
    button.addEventListener('click', () => {
      if (!channel || !INVOKE_CHANNELS.includes(channel)) return;
      bridge.invoke(channel);
    });
    bar.appendChild(button);
  }

  root.appendChild(bar);
  return bar;
};
