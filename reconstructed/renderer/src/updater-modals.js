/**
 * Updater / Minecraft-update / restart-machine modals for the reconstructed
 * renderer.
 *
 * Evidence:
 * - recovered module 49051 (electron-updater modal): active only when
 *   window.electronMode && window.electronAppOrUpdater === "app"; invokes
 *   "check-for-updates" on a poll interval, listens for "update-available",
 *   "update-not-available" and "error", and auto-hides the shown modal after
 *   60 seconds (6e4 ms in the recovered text); the restart button calls
 *   launcherApp.restart() (75222 call site).
 * - recovered module 83245 (minecraft-update-available modal): restart button
 *   calls launcherApp.restart(); countdown seconds come from the 69448 slice
 *   selector; the modal text is "A new Minecraft or Optifine update is
 *   available!".
 * - recovered module 98285 (restart-machine modals): the confirm action
 *   invokes launchApp.restartMachine; strings "Restart Required" /
 *   "Restart Now". The restart-machine modal family itself is reconstructed
 *   with the recovered strings and both variants (update/uninstall) in
 *   src/broker-events.js, driven by the restart_machine broker event; the
 *   stub here carried the error-modal-restart title (module 15041) and a
 *   paraphrased body that does not occur in the bundle, so it was removed
 *   during the broker-events reconciliation.
 */
import { createBridge } from './bridge.js';

export const UPDATER_POLL_INTERVAL_MS = 300000;
export const UPDATER_HIDE_TIMEOUT_MS = 60000;
export const UPDATER_MODAL_TITLE = 'Update Available';
export const UPDATER_MODAL_TEXT = 'An update is available for your client!';
export const MC_UPDATE_MODAL_TEXT = 'A new Minecraft or Optifine update is available!';

export const createUpdaterPoller = ({ bridge, onState }) => {
  let pollTimer = null;
  let hideTimer = null;
  let shown = false;

  const hide = () => {
    shown = false;
    if (hideTimer) {
      clearTimeout(hideTimer);
      hideTimer = null;
    }
    onState({ shown });
  };

  return {
    start() {
      if (typeof window === 'undefined' || !window.electronMode || window.electronAppOrUpdater !== 'app') {
        return;
      }
      bridge.receive('update-available', () => {
        shown = true;
        if (hideTimer) clearTimeout(hideTimer);
        hideTimer = setTimeout(hide, UPDATER_HIDE_TIMEOUT_MS);
        onState({ shown, updateAvailable: true });
      });
      bridge.receive('update-not-available', () => {
        if (hideTimer) clearTimeout(hideTimer);
        onState({ shown: false, updateAvailable: false });
      });
      bridge.receive('error', () => {
        if (hideTimer) clearTimeout(hideTimer);
        onState({ shown: false, updateAvailable: false, error: true });
      });
      pollTimer = setInterval(() => {
        bridge.invoke('check-for-updates');
      }, UPDATER_POLL_INTERVAL_MS);
    },
    stop() {
      if (pollTimer) clearInterval(pollTimer);
      if (hideTimer) clearTimeout(hideTimer);
    },
    restart: () => bridge.restart(),
    isShown: () => shown,
  };
};

export const mountUpdaterModal = (root, poller) => {
  const container = document.createElement('div');
  container.className = 'modal-overlay';
  container.id = 'updaterModal';

  const panel = document.createElement('div');
  panel.className = 'modal-panel';

  const title = document.createElement('h2');
  title.textContent = UPDATER_MODAL_TITLE;

  const text = document.createElement('p');
  text.textContent = UPDATER_MODAL_TEXT;

  const restartButton = document.createElement('button');
  restartButton.textContent = 'Restart Now';
  restartButton.className = 'btn btn-primary';
  restartButton.addEventListener('click', () => poller.restart());

  panel.append(title, text, restartButton);
  container.appendChild(panel);
  root.appendChild(container);

  const render = ({ shown }) => {
    container.classList.toggle('hidden', !shown);
  };
  return render;
};

export const mountMcUpdateModal = (root, { bridge, secondsRemaining, visible }) => {
  const container = document.createElement('div');
  container.className = visible ? 'modal-overlay' : 'modal-overlay hidden';
  container.id = 'mcUpdateModal';

  const panel = document.createElement('div');
  panel.className = 'modal-panel';

  const title = document.createElement('h2');
  title.textContent = 'Minecraft Update';

  const text = document.createElement('p');
  text.textContent = MC_UPDATE_MODAL_TEXT;

  const countdown = document.createElement('p');
  countdown.textContent = `Restarting in ${secondsRemaining}s`;

  const restartButton = document.createElement('button');
  restartButton.textContent = 'Restart Now';
  restartButton.className = 'btn btn-primary';
  restartButton.addEventListener('click', () => bridge.restart());

  panel.append(title, text, countdown, restartButton);
  container.appendChild(panel);
  root.appendChild(container);
  return container;
};

// The restart-machine modal family (recovered module 98285) lives in
// src/broker-events.js: mountRestartMachineModals with the recovered
// strings and both variants (update/uninstall), driven by the
// restart_machine broker event. The stub that stood here carried the
// error-modal-restart title (module 15041) and a paraphrased body that
// does not occur in the bundle; it was removed in that reconciliation.
