/**
 * check-auth broker flow for the reconstructed renderer: auth-status re-poll
 * plus the legacy "mc-auth-modal".
 *
 * Evidence: recovered module 13716 (main.a563641a.js, recovered at
 * recovered/renderer/modules/13716-mc-auth-modal.js). The modal component
 * registers, inside a mount effect guarded by window.electronMode &&
 * window.electronAppOrUpdater === "app" && launcherApp:
 * - one initial checkAuthStatus() call (only when no onAuth prop is set),
 * - launcherApp.ipcBridge.receive("check-auth", () => checkAuthStatus()).
 * checkAuthStatus skips while the auth modal is current
 * ("mc-auth-modal" !== currentModal) and re-polls through
 * launcherApp.invokeLaunchAppMethod("getAuthStatus", callback); the
 * callback switch treats 0 and -11 as healthy and shows the auth modal for
 * every other code. showAuthModal is guarded against the modal already
 * being current.
 *
 * The same component registers the legacy OAuth completion
 * (registerOAuthFlowEnd): "microsoft-oauth-flow-end" payloads are parsed and
 * destructured { err }; err 0 hides the modal and forwards the parsed
 * payload (profile fields at the top level) to the auth consumer; err 1 is
 * ignored; err -50 reads { xstsPayload }, parses its { XErr } and falls back
 * to -23 when missing; every other err becomes the displayed code.
 *
 * The recovered error table v (Mojang -1..-9, Microsoft -20..-24/-50/-100,
 * Xbox 5000/5001/8000/2148916233/2148916235/2148916238) and the help-link
 * table y are preserved verbatim, including the recovered render branch:
 * for codes above 1e3 the table text is only shown together with its help
 * link when the component's custom-message state is set; otherwise the
 * recovered component falls back to the -23 message (the custom-message
 * state is only ever reset to "" in the recovered module).
 *
 * Broker classification: check-auth is renderer-direction, delivered only by
 * the messageBroker forward (no send site in background.js; whitelisted in
 * preload.js API_BRIDGE_RECEIVE_WHITELIST_CHANNELS); its payload is
 * unconsumed - the recovered receive callback ignores it, so malformed
 * payloads still trigger the re-poll.
 */
import { createBridge } from './bridge.js';

export const AUTH_MODAL_STRINGS = {
  title: 'Login to Minecraft',
  loginButton: 'Login with Microsoft Account',
  processing: 'Processing login request...this may take a few moments.',
};

/** getAuthStatus codes the recovered switch treats as healthy. */
export const AUTH_STATUS_OK_CODES = [0, -11];

/** Recovered auth error message table (module 13716), verbatim. */
export const AUTH_ERROR_MESSAGES = {
  '-1': 'Could not read or parse launcher_profiles.json from your Minecraft directory. If you have not run Minecraft before, please run it before using the Badlion Client or check your settings.',
  '-2': 'Could not read or parse launcher_profiles.json from your Minecraft directory. If you have not run Minecraft before, please run it before using the Badlion Client or check your settings.',
  '-3': 'Could not read or parse launcher_profiles.json from your Minecraft directory. If you have not run Minecraft before, please run it before using the Badlion Client or check your settings.',
  '-4': 'Cannot contact the Mojang Authentication Servers. Maybe they are down? Check your internet connection for any issues.',
  '-5': 'Cannot contact the Mojang Authentication Servers. Maybe they are down? Check your internet connection for any issues.',
  '-6': 'No response when contacting Mojang.',
  '-7': 'Cannot contact the Mojang Authentication Servers. Maybe they are down? Check your internet connection for any issues.',
  '-8': 'Something went wrong',
  '-9': 'The Badlion Client only supports premium (paid) Minecraft accounts at this time.',
  '-20': 'Failed to reach the Microsoft authentication servers. Check your internet connection for any issues.',
  '-21': 'Something went wrong',
  '-22': 'The server is busy right now, try again in a few moments.',
  '-23': 'Something went wrong with the Microsoft login flow. Please contact a Badlion staff member for support if this issue persists.',
  '-24': 'We could not upgrade you to the newest launcher profile format. Please open and update your regular Minecraft launcher and then try again.',
  '-50': '',
  '-100': 'Invalid login credentials.',
  5000: 'This account does not appear to own Minecraft or have PC Gamepass. Click here to go to www.minecraft.net and purchase the game.',
  5001: 'This Microsoft account has never used Xbox services before. Please go to xbox.com and sign up for free.',
  8000: 'Mojang has disabled their authentication system for old accounts. Click here to migrate your account to a Microsoft account.',
  2148916233: 'This account does not appear to own Minecraft or have PC Gamepass. Click here to go to www.minecraft.net and purchase the game.',
  2148916235: 'You are trying to access Minecraft from a country that has been banned by Xbox Live.',
  2148916238: 'Your Microsoft is under the age of 18 and requires parental permission to use the Badlion Client. Please click here for more information.',
  DEFAULT: 'Invalid login provided or something else went wrong.',
};

/** Recovered per-code help links (module 13716), verbatim. */
export const AUTH_ERROR_LINKS = {
  5000: 'https://www.minecraft.net/',
  5001: 'https://www.xbox.com/',
  8000: 'https://help.minecraft.net/hc/en-us/articles/4403181904525-How-to-Migrate-Your-Mojang-Account-to-a-Microsoft-Account',
  2148916233: 'https://www.minecraft.net/',
  2148916238: 'https://support.badlion.net/hc/articles/360018435560',
};

/**
 * Recovered error-content resolution: codes above 1e3 only surface their
 * table text with the help link when a custom message is set; without one
 * the recovered component shows the -23 message. Everything else shows
 * table[code] || DEFAULT as a plain alert. code 0 renders no error content.
 */
export const resolveAuthError = (code, customError = '') => {
  if (code === 0) return null;
  if (code > 1000) {
    if (customError) return { message: AUTH_ERROR_MESSAGES[code], link: AUTH_ERROR_LINKS[code] };
    return { message: AUTH_ERROR_MESSAGES['-23'], link: undefined };
  }
  return { message: AUTH_ERROR_MESSAGES[code] || AUTH_ERROR_MESSAGES.DEFAULT, link: undefined };
};

/**
 * Controller for the check-auth re-poll and the legacy OAuth completion.
 * The redux showModal/hideModal guards become explicit modal-open state.
 */
export const createAuthStatusWatcher = (bridge, options = {}) => {
  const onProblem = options.onProblem || (() => {});
  const onAuthenticated = options.onAuthenticated || (() => {});
  let modalOpen = false;
  let loading = false;
  let errorCode = 0;

  const showAuthModal = (code) => {
    if (modalOpen) return;
    modalOpen = true;
    errorCode = code;
    onProblem(code);
  };

  const closeModal = () => {
    modalOpen = false;
    loading = false;
    errorCode = 0;
  };

  /** checkAuthStatus (13716): skipped while the auth modal is current. */
  const pollAuthStatus = () => {
    if (modalOpen) return;
    bridge.invokeLaunchAppMethod('getAuthStatus', (code) => {
      if (code === 0 || code === -11) return;
      showAuthModal(code);
    });
  };

  /** registerOAuthFlowEnd (13716): legacy OAuth completion mapping. */
  const handleAuthFlowEnd = (data) => {
    const payload = JSON.parse(data);
    const { err } = payload;
    loading = false;
    if (0 === err) {
      closeModal();
      onAuthenticated(payload);
      return;
    }
    if (1 === err) return;
    if (-50 === err) {
      if (payload.xstsPayload) {
        const { XErr } = JSON.parse(payload.xstsPayload);
        errorCode = XErr || -23;
      } else {
        errorCode = -23;
      }
      return;
    }
    errorCode = err;
  };

  /** Login button: recovered sets the loading state, then invokes. */
  const startLegacyFlow = () => {
    if (loading) return;
    loading = true;
    return bridge.invoke('microsoft-oauth-flow-start');
  };

  /** DarkModal onClose (13716): reset state + microsoft-oauth-cancel. */
  const cancelLegacyFlow = () => {
    closeModal();
    return bridge.invoke('microsoft-oauth-cancel');
  };

  return {
    pollAuthStatus,
    handleAuthFlowEnd,
    startLegacyFlow,
    cancelLegacyFlow,
    closeModal,
    isModalOpen: () => modalOpen,
    getErrorCode: () => errorCode,
    isLoading: () => loading,
    /**
     * Mount-effect equivalent: subscribe to both channels, then run the one
     * initial poll (the recovered component polls on mount when no onAuth
     * prop is set). Returns the unsubscribe function.
     */
    subscribe: () => {
      const unsubs = [
        bridge.receive('check-auth', () => pollAuthStatus()),
        bridge.receive('microsoft-oauth-flow-end', (data) => handleAuthFlowEnd(data)),
      ];
      pollAuthStatus();
      return () => unsubs.forEach((unsub) => unsub());
    },
  };
};

/** DOM rendering of the legacy auth modal ("mc-auth-modal"). */
export const mountAuthModal = (root, controller) => {
  const container = document.createElement('div');
  container.className = 'modal-overlay mc-auth-modal';

  const panel = document.createElement('div');
  panel.className = 'modal-panel';

  const heading = document.createElement('h2');
  heading.textContent = AUTH_MODAL_STRINGS.title;

  // Recovered error content: plain alert, or the alert wrapped in the help
  // link (buttons.N_ {to: y[code]}) when resolveAuthError returned one.
  const resolved = resolveAuthError(controller.getErrorCode());
  const errorLine = document.createElement('p');
  errorLine.className = 'modal-alert';
  if (resolved) {
    if (resolved.link) {
      const alertLink = document.createElement('a');
      alertLink.className = 'modal-alert';
      alertLink.href = resolved.link;
      alertLink.textContent = resolved.message;
      panel.appendChild(alertLink);
    } else {
      errorLine.textContent = resolved.message;
      panel.appendChild(errorLine);
    }
  }

  const button = document.createElement('button');
  button.className = 'btn btn-primary';
  button.textContent = AUTH_MODAL_STRINGS.loginButton;
  button.addEventListener('click', () => {
    controller.startLegacyFlow();
    if (controller.isLoading()) {
      button.disabled = true;
      errorLine.textContent = AUTH_MODAL_STRINGS.processing;
      if (!errorLine.isConnected) panel.appendChild(errorLine);
    }
  });

  // The recovered DarkModal carries its own close affordance wired to the
  // onClose handler (reset state + microsoft-oauth-cancel); the glyph is
  // presentation-only, the behavior is the recovered onClose body.
  const close = document.createElement('button');
  close.className = 'btn modal-close';
  close.setAttribute('aria-label', 'Close');
  close.textContent = '\u00d7';
  close.addEventListener('click', () => {
    controller.cancelLegacyFlow();
    container.remove();
  });

  panel.append(button, close);
  container.appendChild(panel);
  root.appendChild(container);
  return () => container.remove();
};

/**
 * Wire the recovered 13716 mount effect into the app window. The watcher
 * subscribes to check-auth and microsoft-oauth-flow-end, polls once on
 * mount, and mounts the auth modal for every getAuthStatus code outside
 * 0/-11. The recovered subscribe is receive-based; this module never
 * invents channels (both are whitelisted and catalogued for 13716).
 */
export const connectAuthStatusWatcher = (root, bridge = createBridge(), options = {}) => {
  if (!bridge.available()) return () => {};
  const mountModal = options.mountModal || ((controller) => mountAuthModal(root, controller));
  const controller = createAuthStatusWatcher(bridge, {
    ...options,
    onProblem: () => mountModal(controller),
  });
  const unsubscribe = controller.subscribe();
  return () => {
    unsubscribe();
    controller.closeModal();
  };
};
