/**
 * Chat window entry for the reconstructed renderer.
 *
 * Evidence: recovered module 52234 (chat window root). Two-panel layout with
 * a draggable divider clamped to 25-50% and debounced persistence into
 * jsonStorage key "chat_window_left_panel_width" (default 30); consumes
 * ipcBridge.receive("chat-window-set-view") to switch the active section;
 * loads OS info through invokeLaunchAppMethod("getOperatingSystemInfo");
 * renders the title bar (17685) whose close/minimize are rerouted to
 * hide-chat-window / minimize-chat-window in this window role. jsonStorage
 * writes are disabled in the chat window (64294), so divider persistence
 * reads the stored width but only the main window writes it.
 */
import { createBridge } from './bridge.js';
import { createJsonStorage } from './store.js';
import { mountTitleBar } from './titlebar.js';

export const DIVIDER_MIN_PERCENT = 25;
export const DIVIDER_MAX_PERCENT = 50;
export const DEFAULT_LEFT_PANEL_WIDTH = 30;
export const DIVIDER_STORAGE_KEY = 'chat_window_left_panel_width';

/**
 * Divider clamp from the recovered component: keep the left panel width
 * within 25-50 percent of the window.
 */
export const clampDividerPercent = (percent) =>
  Math.min(DIVIDER_MAX_PERCENT, Math.max(DIVIDER_MIN_PERCENT, percent));

/** Debounce helper (the original uses lodash debounce, 53617). */
export const debounce = (fn, waitMs) => {
  let timer = null;
  return (...args) => {
    if (timer) clearTimeout(timer);
    timer = setTimeout(() => {
      timer = null;
      fn(...args);
    }, waitMs);
  };
};

export const bootstrapChatWindow = async (root, options = {}) => {
  const bridge = options.bridge || createBridge();
  const storage = options.storage || createJsonStorage(bridge);
  await storage.load();

  mountTitleBar(root, bridge);

  const container = document.createElement('div');
  container.className = 'chat-window';

  const leftPanel = document.createElement('div');
  leftPanel.className = 'chat-left-panel';
  const divider = document.createElement('div');
  divider.className = 'chat-divider';
  const rightPanel = document.createElement('div');
  rightPanel.className = 'chat-right-panel';

  container.append(leftPanel, divider, rightPanel);
  root.appendChild(container);

  const osInfo = await bridge.invokeLaunchAppMethod('getOperatingSystemInfo');

  const storedWidth = storage.get(DIVIDER_STORAGE_KEY);
  let leftPercent = clampDividerPercent(storedWidth === undefined ? DEFAULT_LEFT_PANEL_WIDTH : storedWidth);
  const applyWidth = () => {
    leftPanel.style.width = `${leftPercent}%`;
    rightPanel.style.width = `${100 - leftPercent}%`;
  };
  applyWidth();

  const persistWidth = debounce((percent) => storage.set(DIVIDER_STORAGE_KEY, percent), 300);
  divider.addEventListener('mousedown', (event) => {
    event.preventDefault();
    const onMove = (moveEvent) => {
      const rect = container.getBoundingClientRect();
      leftPercent = clampDividerPercent(((moveEvent.clientX - rect.left) / rect.width) * 100);
      applyWidth();
    };
    const onUp = () => {
      window.removeEventListener('mousemove', onMove);
      window.removeEventListener('mouseup', onUp);
      persistWidth(leftPercent);
    };
    window.addEventListener('mousemove', onMove);
    window.addEventListener('mouseup', onUp);
  });

  // "chat-window-set-view" receive switches the active section (52234).
  if (bridge.available()) {
    bridge.receive('chat-window-set-view', (view) => {
      container.dataset.view = String(view);
    });
  }

  return { bridge, storage, osInfo, setLeftPercent: (p) => { leftPercent = clampDividerPercent(p); applyWidth(); }, getLeftPercent: () => leftPercent };
};
