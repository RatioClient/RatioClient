/**
 * Error modal family for the reconstructed renderer.
 *
 * Evidence: recovered module 15041 - error modal family including the
 * jar-update error-modal-handler variant. Strings preserved from the
 * recovered module: "Error", "Warning", "Restart Required", "Restart Now",
 * "Cancel", "Understood", "Submit Bug Report", "Submit Logs?", "Submitting
 * Logs", "Updater". The jar-update handler wires the restart action to
 * launcherApp.restart() (call sites 15041/75222); the bug-report action
 * navigates through the bug report flow (recovered module 70402, submitLogs).
 */
import { createBridge } from './bridge.js';

export const ERROR_MODAL_STRINGS = {
  error: 'Error',
  warning: 'Warning',
  restartRequired: 'Restart Required',
  restartNow: 'Restart Now',
  cancel: 'Cancel',
  understood: 'Understood',
  submitBugReport: 'Submit Bug Report',
  submitLogs: 'Submit Logs?',
  submittingLogs: 'Submitting Logs',
  updater: 'Updater',
};

/**
 * Error presentation contract shared by every modal variant.
 * kind: "error" | "warning"; actions: restart | submitLogs | dismiss;
 * link: optional external link anchor (94692 table entries carry links);
 * noClose: render without dismiss buttons (49682 sanity modal ships noClose);
 * onClose: invoked when the modal is removed.
 */
export const showErrorModal = (root, { bridge, kind, title, message, actions, link, noClose, onClose }) => {
  const container = document.createElement('div');
  container.className = `modal-overlay ${kind === 'warning' ? 'warning' : ''}`.trim();

  const panel = document.createElement('div');
  panel.className = 'modal-panel';

  const heading = document.createElement('h2');
  heading.textContent = title || ERROR_MODAL_STRINGS[kind] || ERROR_MODAL_STRINGS.error;

  const text = document.createElement('p');
  text.textContent = message;

  panel.append(heading, text);

  if (link) {
    const anchor = document.createElement('a');
    anchor.href = link;
    anchor.target = '_blank';
    anchor.rel = 'noreferrer';
    anchor.className = 'btn';
    anchor.textContent = link;
    panel.appendChild(anchor);
  }

  if (!noClose) {
    for (const action of actions || ['dismiss']) {
      const button = document.createElement('button');
      button.className = `btn ${action === 'restart' ? 'btn-danger' : ''}`.trim();
      if (action === 'restart') {
        button.textContent = ERROR_MODAL_STRINGS.restartNow;
        button.addEventListener('click', () => bridge.restart());
      } else if (action === 'submitLogs') {
        button.textContent = ERROR_MODAL_STRINGS.submitBugReport;
        button.addEventListener('click', () => bridge.invokeLaunchAppMethod('submitLogs'));
      } else {
        button.textContent = ERROR_MODAL_STRINGS.understood;
        button.addEventListener('click', () => {
          container.remove();
          if (onClose) onClose();
        });
      }
      panel.appendChild(button);
    }
  }

  container.appendChild(panel);
  root.appendChild(container);
  return () => {
    container.remove();
    if (onClose) onClose();
  };
};

/**
 * Wire the whitelisted "error" receive surface into the modal (49051 call
 * site). The "launcher-error" surface belongs to its own recovered module
 * (94692, launch-error-modal) and is wired by src/launch-errors.js; the
 * "sanity-error" surface belongs to module 49682 (src/sanity-errors.js).
 */
export const connectErrorHandler = (root, bridge = createBridge()) => {
  const unsubs = [];
  if (bridge.available()) {
    unsubs.push(
      bridge.receive('error', () => {
        showErrorModal(root, { bridge, kind: 'error', title: ERROR_MODAL_STRINGS.updater, message: '', actions: ['dismiss'] });
      }),
    );
  }
  return () => unsubs.forEach((unsub) => unsub());
};
