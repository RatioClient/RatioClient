/**
 * Sanity-error modal for the reconstructed renderer.
 *
 * Evidence: recovered module 49682 (main.a563641a.js, "sanity-error-modal").
 * The handler subscribes through launcherApp.ipcBridge.receive
 * ("sanity-error", ...) guarded by window.electronMode &&
 * window.electronAppOrUpdater === "app" && launcherApp. The payload is the
 * raw broker-forward JSON string (the main process forwards the whole
 * message verbatim, background.js:155); the handler parses it and
 * destructures { err }: a truthy err stores err.toString() as the active
 * code, special-cases -4 and -10, and shows the modal unless err is "0"
 * (recovered strict comparison; numeric 0 already fails the truthy check).
 * The show dispatch is guarded against the modal already being current.
 *
 * Recovered special cases, mutating the code table at runtime:
 * - err -4: reads { server }, defaulting to "Unknown", and replaces the
 *   -4 entry with the server-naming message.
 * - err -10: reads { maliciousDriver } and replaces the -10 entry with the
 *   driver-naming message.
 * This reconstruction formats the message per event instead of mutating the
 * shared table; the observable per-event text is identical.
 *
 * Modal variants (recovered render branch order): codes "-4"/"-9"/"-10"
 * render the "BAC Error" variant with the (possibly overridden) table text;
 * object table entries ({msg, link}) render the "Sanity Check" variant with
 * the entry message and a "Learn More" action; every other code renders the
 * "Sanity Check" variant whose alert passes d[code] || code as the "%s"
 * substitution of the recovered i18n call, followed by the correction hint.
 *
 * Broker classification: sanity-error is renderer-direction, delivered only
 * by the messageBroker forward (no send site in background.js; whitelisted
 * in preload.js API_BRIDGE_RECEIVE_WHITELIST_CHANNELS).
 */
import { createBridge } from './bridge.js';

export const SANITY_ERROR_STRINGS = {
  bacErrorTitle: 'BAC Error',
  sanityTitle: 'Sanity Check',
  understood: 'Understood',
  learnMore: 'Learn More',
  unknownServer: 'Unknown',
  serverMessage: 'Something went wrong. It looks like the server "%s" does not have BAC configured properly. Let them know so they can fix it.',
  driverMessage: 'Malicious Driver detected: "%s". Make sure your computer drivers are all up to date to fix this problem. Contact support if you need further assistance.',
  brokenAlert: 'Something went wrong when trying to use the Badlion Client.',
  defaultAlert: 'Something went wrong when trying to use the Badlion Client. Error code: %s',
  defaultHint: 'Please correct the issue above or bad things might happen.',
};

/** Recovered sanity code table (module 49682), verbatim; -4/-10 start empty. */
export const SANITY_ERROR_MESSAGES = {
  '-1': 'You are low on disk space on the Badlion Client installation drive. Please free up some space or the Badlion Client might become unstable.',
  '-2': 'You are low on disk space on your Minecraft installation drive. Please free up some space or the Badlion Client might become unstable.',
  '-3': 'The Badlion Client is not compatible in a virtual machine environment. Please disable any tools that might enable VM services such as Windows Sandbox, VMWare, VirtualBox, Hyper-V, etc.',
  '-4': '',
  '-5': { msg: 'We cannot resolve the Badlion Client servers using your DNS. The client will not work properly until this issue is resolved. Please use the button below to learn more and how to fix this problem.', link: 'https://www.badlion.net/wiki/dns' },
  '-6': 'We can not connect to the BAC servers. Please ensure that there is no firewall blocking connections or that your internet is not having any connectivity issues.',
  '-7': 'Your HOSTS file contains mojang.com or badlion.net in it. Please note that cracked account authenticators and messing with this file could cause the Badlion Client to not function properly.',
  '-8': { msg: 'It appears your graphics drivers might be out of date. Please update them in order to properly use the Badlion Client.', link: 'https://support.badlion.net/hc/articles/360013931840-Updating-Windows-and-Graphics-Driver' },
  '-9': 'Your anticheat installation appears to be corrupted or tampered with. Please disable any conflicting software or contact support if you require further assistance.',
  '-10': '',
};

/** The recovered i18n "%s" substitution shape. */
export const formatSanityDetail = (template, value) => template.replace('%s', value);

/**
 * Recovered handler body: JSON.parse, destructure { err }; truthy err ->
 * code state with the -4/-10 payload reads, modal unless err is "0".
 * Malformed JSON throws, mirroring the recovered handler - the broker
 * forward upstream drops unparseable messages before they reach the
 * renderer (background.js:150-166).
 */
export const handleSanityErrorPayload = (data) => {
  const payload = JSON.parse(data);
  const { err } = payload;
  if (!err) return { handled: false };
  const code = err.toString();
  let server;
  let maliciousDriver;
  let message = SANITY_ERROR_MESSAGES[code];
  if (-4 === err) {
    server = payload.server;
    if (!server) server = SANITY_ERROR_STRINGS.unknownServer;
    message = formatSanityDetail(SANITY_ERROR_STRINGS.serverMessage, server);
  } else if (-10 === err) {
    maliciousDriver = payload.maliciousDriver;
    message = formatSanityDetail(SANITY_ERROR_STRINGS.driverMessage, maliciousDriver);
  }
  return { handled: true, code, message, server, maliciousDriver, showModal: '0' !== err };
};

/** Recovered variant selection: BAC Error, Learn More, or default. */
export const sanityModalVariant = (code) => {
  if (code === '-4' || code === '-9' || code === '-10') return 'bacError';
  const entry = SANITY_ERROR_MESSAGES[code];
  if (entry && typeof entry === 'object') return 'learnMore';
  return 'default';
};

/**
 * Mount the sanity-error modal for one handled payload result. All three
 * variants are noClose in the recovered component: only their buttons
 * dismiss (Understood) or navigate (Learn More).
 */
export const mountSanityErrorModal = (root, bridge, result, onDismiss) => {
  const variant = sanityModalVariant(result.code);
  const container = document.createElement('div');
  container.className = 'modal-overlay sanity-error-modal';

  const panel = document.createElement('div');
  panel.className = 'modal-panel';

  const heading = document.createElement('h2');
  const alert = document.createElement('p');
  alert.className = 'modal-alert';

  if (variant === 'bacError') {
    heading.textContent = SANITY_ERROR_STRINGS.bacErrorTitle;
    alert.textContent = result.message;
    panel.append(heading, alert);
  } else if (variant === 'learnMore') {
    const entry = SANITY_ERROR_MESSAGES[result.code];
    heading.textContent = SANITY_ERROR_STRINGS.sanityTitle;
    alert.textContent = SANITY_ERROR_STRINGS.brokenAlert;
    const text = document.createElement('p');
    text.textContent = entry.msg;
    const link = document.createElement('a');
    link.className = 'btn btn-primary';
    link.href = entry.link;
    link.textContent = SANITY_ERROR_STRINGS.learnMore;
    link.addEventListener('click', () => {
      container.remove();
      if (onDismiss) onDismiss();
    });
    panel.append(heading, alert, text, link);
  } else {
    heading.textContent = SANITY_ERROR_STRINGS.sanityTitle;
    alert.textContent = formatSanityDetail(
      SANITY_ERROR_STRINGS.defaultAlert,
      SANITY_ERROR_MESSAGES[result.code] || result.code,
    );
    const hint = document.createElement('p');
    hint.textContent = SANITY_ERROR_STRINGS.defaultHint;
    const dismiss = document.createElement('button');
    dismiss.className = 'btn btn-primary';
    dismiss.textContent = SANITY_ERROR_STRINGS.understood;
    dismiss.addEventListener('click', () => {
      container.remove();
      if (onDismiss) onDismiss();
    });
    panel.append(heading, alert, hint, dismiss);
  }

  container.appendChild(panel);
  root.appendChild(container);
  return () => container.remove();
};

/**
 * Wire the recovered 49682 subscription. The current-modal guard
 * ("sanity-error-modal" !== currentModal) becomes an open-modal flag; the
 * default mount clears it through the Understood / Learn More dismissal.
 */
export const connectSanityErrors = (root, bridge = createBridge(), options = {}) => {
  if (!bridge.available()) return () => {};
  let open = false;
  const mount = options.showModal || ((result) => {
    return mountSanityErrorModal(root, bridge, result, () => { open = false; });
  });
  return bridge.receive('sanity-error', (data) => {
    const result = handleSanityErrorPayload(data);
    if (!result.showModal || open) return;
    open = true;
    mount(result);
  });
};
