/**
 * Launch-error modal for the reconstructed renderer.
 *
 * Evidence: recovered module 94692 (main.a563641a.js, "launch-error-modal").
 * The handler subscribes through launcherApp.ipcBridge.receive
 * ("launcher-error", ...) guarded by window.electronMode &&
 * window.electronAppOrUpdater === "app" && launcherApp. The payload is the
 * raw broker-forward JSON string (the main process forwards the whole
 * message verbatim, background.js:155); the handler parses it and
 * destructures { err }: a truthy err stores err.toString() as the active
 * code, and only a non-zero err dispatches showModal("launch-error-modal"),
 * guarded against the modal already being current
 * ("launch-error-modal" !== currentModal).
 *
 * Rendering uses the recovered per-code table: an entry with a non-empty
 * link renders the message plus a "More Info" router link; an entry with an
 * empty link renders an "Understood" button that hides the modal. The
 * recovered component also contains a bug-report variant for a code "1"
 * outside the table, but that branch is unreachable there because 1 is a
 * table key; it is kept as a documented gap, not implemented.
 *
 * Broker classification: launcher-error is renderer-direction, delivered
 * only by the messageBroker forward (no send site in background.js;
 * whitelisted in preload.js API_BRIDGE_RECEIVE_WHITELIST_CHANNELS).
 */
import { createBridge } from './bridge.js';

export const LAUNCH_ERROR_STRINGS = {
  title: 'Launch Error',
  crashedAlert: 'Minecraft seems to have crashed. Read more information below.',
  understood: 'Understood',
  moreInfo: 'More Info',
  bugReport: 'Minecraft did not start properly. Please help us fix this problem and submit a bug report using the button below.',
};

/** Recovered launch error code table (module 94692), verbatim. */
export const LAUNCH_ERROR_MESSAGES = {
  1: { msg: '', link: '' },
  0: { msg: '', link: '' },
  '-1': { msg: 'Intel Graphics Drivers are out of date. Please update them in order to properly use the Badlion Client.', link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver' },
  '-2': { msg: 'Your game has run out of memory. If this continues to happen please submit a bug report.', link: 'https://support.badlion.net/hc/articles/360013931420-Minecraft-has-Run-Out-of-Memory' },
  '-3': { msg: 'Your game has crashed due to plays.tv. We recommend uninstalling plays.tv as it is not stable with the Badlion Client.', link: 'https://help.plays.tv/support/solutions/articles/12000040373-how-to-do-a-full-uninstall-of-the-plays-app' },
  '-4': { msg: 'Your game has run out of memory. If this continues to happen please submit a bug report.', link: 'https://support.badlion.net/hc/articles/360013931420-Minecraft-has-Run-Out-of-Memory' },
  '-5': { msg: 'AMD Graphics Drivers are out of date. Please update them in order to properly use the Badlion Client.', link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver' },
  '-6': { msg: 'Nvidia Graphics Drivers are out of date. Please update them in order to properly use the Badlion Client.', link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver' },
  '-7': { msg: 'It appears your graphics drivers might be out of date. Please update them in order to properly use the Badlion Client.', link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver' },
  '-8': { msg: 'It appears your graphics drivers might be out of date. Please update them in order to properly use the Badlion Client.', link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver' },
  '-9': { msg: 'OBS seems to have caused your game to crash. We suggest you disable OBS and play without it or update their software.', link: 'https://support.badlion.net/hc/articles/360013931480-OBS-Crash' },
  '-10': { msg: 'It appears your sound drivers might be out of date. Please update them in order to properly use the Badlion Client.', link: 'https://support.badlion.net/hc/articles/360013991499-Sound-Driver-Crash' },
  '-11': { msg: 'Action! seems to have caused your game to crash. We suggest you disable Action and play without it or update their software.', link: '' },
  '-12': { msg: 'LonLifeLSP seems to have caused your game to crash. We suggest you disable LonLifeLSP and play without it or update their software.', link: '' },
  '-13': { msg: 'It looks like your Windows installation or graphics drivers are out of date. Please update them in order to properly use the Badlion Client.', link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver' },
  '-14': { msg: 'Your game crashed due to some graphics driver error. Please update your Mac to the latest version to ensure you have any fixes available.', link: 'https://support.apple.com/en-us/HT201541' },
  '-15': { msg: 'Your game crashed due to a macOS software error. Please ensure that your Mac is on the latest version of macOs to ensure you have any fixes available.', link: 'https://support.apple.com/en-us/HT201541' },
  '-16': { msg: 'You have too many files opened on your operating system. Close some applications or restart your computer to resolve the problem.', link: '' },
  '-17': { msg: 'We have detected a crash and reported it automatically to the Badlion servers. We are sorry about the inconvenience and hope to resolve the problems soon. Thanks for your understanding.', link: '' },
  '-18': { msg: "Your computer hardware is very old and as a result we are forced to use an old less stable version of Java. We can't fix this crash. Consider buying a new PC with better hardware.", link: '' },
};

/**
 * Recovered handler body: JSON.parse, destructure { err }; truthy err ->
 * code state, 0 !== err -> show the modal. Malformed JSON throws, mirroring
 * the recovered handler - the broker forward upstream drops unparseable
 * messages before they reach the renderer (background.js:150-166).
 */
export const handleLauncherErrorPayload = (data) => {
  const { err } = JSON.parse(data);
  if (!err) return { handled: false };
  return { handled: true, code: err.toString(), showModal: 0 !== err };
};

/**
 * Mount the launch-error modal for one code. Table entry with a link ->
 * "More Info" anchor; empty link -> "Understood" dismiss button. Codes
 * outside the table mount nothing (recovered fallback is unreachable).
 */
export const mountLaunchErrorModal = (root, bridge, code, onDismiss) => {
  const entry = LAUNCH_ERROR_MESSAGES[code];
  if (!entry) return null;

  const container = document.createElement('div');
  container.className = 'modal-overlay launch-error-modal';

  const panel = document.createElement('div');
  panel.className = 'modal-panel';

  const heading = document.createElement('h2');
  heading.textContent = LAUNCH_ERROR_STRINGS.title;

  const alert = document.createElement('p');
  alert.className = 'modal-alert';
  alert.textContent = LAUNCH_ERROR_STRINGS.crashedAlert;

  const text = document.createElement('p');
  text.textContent = entry.msg;

  panel.append(heading, alert, text);

  if (entry.link) {
    const link = document.createElement('a');
    link.className = 'btn btn-primary';
    link.href = entry.link;
    link.textContent = LAUNCH_ERROR_STRINGS.moreInfo;
    panel.appendChild(link);
  } else {
    const dismiss = document.createElement('button');
    dismiss.className = 'btn btn-warning';
    dismiss.textContent = LAUNCH_ERROR_STRINGS.understood;
    dismiss.addEventListener('click', () => {
      container.remove();
      if (onDismiss) onDismiss();
    });
    panel.appendChild(dismiss);
  }

  container.appendChild(panel);
  root.appendChild(container);
  return () => container.remove();
};

/**
 * Wire the recovered 94692 subscription. The current-modal guard
 * ("launch-error-modal" !== currentModal) becomes an open-modal flag: while
 * a launch-error modal is open, further events keep the existing modal.
 * The default mount clears the flag through the Understood dismissal.
 */
export const connectLaunchErrors = (root, bridge = createBridge(), options = {}) => {
  if (!bridge.available()) return () => {};
  let open = false;
  const mount = options.showModal || ((result) => {
    return mountLaunchErrorModal(root, bridge, result.code, () => { open = false; });
  });
  return bridge.receive('launcher-error', (data) => {
    const result = handleLauncherErrorPayload(data);
    if (!result.showModal || open) return;
    open = true;
    mount(result);
  });
};
