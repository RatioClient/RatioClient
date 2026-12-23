/**
 * Login screen for the reconstructed renderer - Microsoft OAuth flow.
 *
 * Evidence: recovered module 35943 ("Sign up / Login with Microsoft", new
 * OAuth flow). Flow: ipcBridge.invoke("microsoft-new-oauth-flow-start") opens
 * the OAuth window; "microsoft-new-oauth-flow-end" delivers either a JSON
 * error payload ({err: 1} = window closed -> "Microsoft login window closed.",
 * other codes -> "Microsoft login error: %s.") or "microsoft-new-oauth-flow-
 * end-with-info" delivers the auth token; the token is forwarded into the
 * microsoftAuth gRPC stream ({auth_token, fill_ip: true, source: "mwlauncher"})
 * which answers NEED_2FA / NEED_BIRTHDATE / NEED_PARENT_EMAIL /
 * NEED_AFFILIATE_CODE / NEED_CONFIRM; on success
 * "microsoft-new-oauth-flow-account-info" is invoked with account_info and
 * launcherApp.setJWT is called only when window.electronAppOrUpdater === "app".
 * The legacy modal path (recovered module 13716) listens on "check-auth" and
 * cancels via "microsoft-oauth-cancel".
 */
import { createBridge } from './bridge.js';

export const MICROSOFT_AUTH_STREAM_REQUEST = { fill_ip: true, source: 'mwlauncher' };

export const AUTH_STREAM_ERRORS = {
  NEED_2FA: '2fa',
  NEED_BIRTHDATE: 'birthdate',
  NEED_PARENT_EMAIL: 'parentEmail',
  NEED_AFFILIATE_CODE: 'affiliateCode',
  NEED_CONFIRM: 'confirm',
};

export const createLoginController = (options = {}) => {
  const bridge = options.bridge || createBridge();
  const onAuthenticated = options.onAuthenticated || (() => {});
  const onError = options.onError || (() => {});
  const onNeedStep = options.onNeedStep || (() => {});
  let authStreamOpen = false;

  const formatLoginError = (err) =>
    err === 1 ? 'Microsoft login window closed.' : `Microsoft login error: ${err}.`;

  const handleAuthStreamReply = (reply) => {
    if (reply && AUTH_STREAM_ERRORS[reply.state]) {
      onNeedStep(reply.state, reply);
      return;
    }
    authStreamOpen = false;
    if (!reply || !reply.auth) {
      onError(formatLoginError(reply && reply.err));
      return;
    }
    bridge
      .invoke('microsoft-new-oauth-flow-account-info', reply.account_info)
      .then(() => {
        // setJWT is guarded to the main window role in the original (35943).
        if (typeof window === 'undefined' || window.electronAppOrUpdater === 'app') {
          bridge.setJWT(reply.auth);
        }
        onAuthenticated(reply);
      })
      .catch((error) => onError(String(error)));
  };

  return {
    /** Opens the OAuth window and wires the completion listeners. */
    start() {
      if (!bridge.available()) {
        onError('launcherApp unavailable');
        return;
      }
      bridge.receive('microsoft-new-oauth-flow-end', (payload) => {
        if (-1 !== payload.indexOf('err')) {
          const { err } = JSON.parse(payload);
          onError(formatLoginError(err));
        }
      });
      bridge.receive('microsoft-new-oauth-flow-end-with-info', (payload) => {
        const { auth_token } = JSON.parse(payload);
        // Original forwards the token into the microsoftAuth stream; the
        // reconstructed bridge routes it through the streams request channel.
        authStreamOpen = true;
        bridge
          .streamsRequest('auth.Auth', 'microsoftAuth', {
            auth_token,
            ...MICROSOFT_AUTH_STREAM_REQUEST,
          })
          .then(handleAuthStreamReply)
          .catch((error) => {
            authStreamOpen = false;
            onError(String(error));
          });
      });
      bridge.invoke('microsoft-new-oauth-flow-start');
    },

    isStreamOpen: () => authStreamOpen,

    /** Legacy modal path (13716): getAuthStatus + microsoft-oauth-cancel. */
    checkLegacyAuth() {
      return bridge.invokeLaunchAppMethod('getAuthStatus');
    },
    cancelLegacyFlow() {
      return bridge.invoke('microsoft-oauth-cancel');
    },
  };
};

/** DOM rendering of the login screen. */
export const mountLoginScreen = (root, controller) => {
  const container = document.createElement('div');
  container.className = 'login-screen';

  const logo = document.createElement('h1');
  logo.textContent = 'Wing';
  logo.className = 'login-logo';

  const hint = document.createElement('p');
  hint.textContent = 'Sign up / Login with Microsoft';
  hint.className = 'login-hint';

  const errorLine = document.createElement('p');
  errorLine.className = 'login-error';

  const button = document.createElement('button');
  button.textContent = 'Sign up / Login with Microsoft';
  button.className = 'btn btn-primary';
  button.addEventListener('click', () => controller.start());

  container.append(logo, hint, button, errorLine);
  root.appendChild(container);

  return {
    showError: (text) => {
      errorLine.textContent = text;
    },
    unmount: () => container.remove(),
  };
};
