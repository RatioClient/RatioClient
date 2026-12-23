// Microsoft OAuth flow driver: microsoftOAuth / newMicrosoftOAuth / cancelMicrosoftOAuth.
//
// Evidence (reference/asar/app/background.js):
//
// - The authorize URL is loaded by the MAIN process into a dedicated browser
//   window (lines 2116-2119): https://login.live.com/oauth20_authorize.srf with
//   client_id=00000000402b5328, response_type=code,
//   scope=service%3A%3Auser.auth.xboxlive.com%3A%3AMBI_SSL and redirect_uri=
//   https%3A%2F%2Flogin.live.com%2Foauth20_desktop.srf. reconnaissance/NETWORK.md
//   line 56 documents the authorize endpoint.
// - The main process intercepts the redirect (lines 2064-2095): a redirect to
//   oauth20_desktop.srf carrying `code` or `error` is captured, the window is
//   destroyed, and handleResponseCode(code, error) runs (lines 1952-1973).
//   OAuth error values are handled MAIN-side and never reach the native core:
//   access_denied -> flow error 1, server_error / temporarily_unavailable -> -22,
//   any other -> -23 (lines 1952-1963, 2003-2020). The native core is called
//   ONLY with a captured code: "Call C++ to do the rest (or show UI errors etc)".
// - launchApp.microsoftOAuth(code, onData) (line 1966): the native core performs
//   the login.live.com code exchange (documentation/PROGRESS.md: "Microsoft OAuth
//   flow reconstruction (login.live.com code exchange via native core)") and
//   later invokes onData with the flow result, which the main process forwards
//   to the renderer modal as 'microsoft-oauth-flow-end' unchanged (line 1969).
// - launchApp.newMicrosoftOAuth(accountInfo, onData) (line 1994): the "new"
//   flow hands the native core an account-info value produced by the renderer
//   (handleMSAccountInfo, line 1992); onData's payload is forwarded as
//   'microsoft-new-oauth-flow-end-with-info' (line 1998).
// - launchApp.cancelMicrosoftOAuth(onData) (lines 2105, 2214): fires when the
//   user closes the browser window before completing the flow; the main process
//   ignores the callback payload ("// Do nothing", line 2106).
// - No token endpoint exists anywhere in the shipped bundle (grep oauth20_token
//   over reference/asar/app: 0 hits): the exchange runs inside the native core
//   and its HTTP surface is not statically recoverable. The exchange is injected
//   (microsoftTokenExchanger); without one the driver rejects with an explicit
//   not-reconstructed error instead of inventing an endpoint or a token schema.
//
// Renderer call shapes (documented, still honest stubs in the registry):
// - getAuthStatus(cb): renderer switches the callback value as an integer
//   status code; handled cases 0 and -11 (main.a563641a.js).
// - validateSession(username, cb): on code 0 the renderer continues into
//   registerAccount (main.a563641a.js).
// - logout(): no arguments at all (main.a563641a.js).

export const MICROSOFT_OAUTH_AUTHORIZE_URL =
  'https://login.live.com/oauth20_authorize.srf' +
  '?client_id=00000000402b5328&response_type=code' +
  '&scope=service%3A%3Auser.auth.xboxlive.com%3A%3AMBI_SSL' +
  '&redirect_uri=https%3A%2F%2Flogin.live.com%2Foauth20_desktop.srf';

export const MICROSOFT_OAUTH_REDIRECT_PREFIX = 'https://login.live.com/oauth20_desktop.srf';

export type TokenExchanger = (code: string) => Promise<string>;

export interface OAuthSurfaceDeps {
  /**
   * Performs the native core's login.live.com code exchange for the
   * microsoftOAuth flow and returns the flow result payload the main process
   * forwards to the renderer verbatim. Not provided: the driver rejects with
   * the documented not-reconstructed error (no token endpoint is statically
   * recoverable from the shipped bundle).
   */
  microsoftTokenExchanger?: TokenExchanger;
  /**
   * Completes the newMicrosoftOAuth account link natively and returns the
   * result payload forwarded to the renderer. Same not-reconstructed caveat.
   */
  newMicrosoftAccountCompleter?: (accountInfo: string) => Promise<string>;
}

export interface OAuthSurface {
  microsoftOAuth: (...args: unknown[]) => Promise<void>;
  newMicrosoftOAuth: (...args: unknown[]) => Promise<void>;
  cancelMicrosoftOAuth: (...args: unknown[]) => Promise<void>;
}

type FlowStatus = 'idle' | 'active' | 'cancelled' | 'done';

export function createOAuthSurface(deps: OAuthSurfaceDeps = {}): OAuthSurface {
  let microsoftStatus: FlowStatus = 'idle';
  let newMicrosoftStatus: FlowStatus = 'idle';

  const microsoftOAuth = (...args: unknown[]): Promise<void> => {
    const [code, onData] = args;
    if (
      args.length !== 2 ||
      typeof code !== 'string' ||
      code.length === 0 ||
      typeof onData !== 'function'
    ) {
      return Promise.reject(
        new Error('microsoftOAuth: expected (code: string, onData: function)'),
      );
    }
    const exchanger = deps.microsoftTokenExchanger;
    if (!exchanger) {
      // NOT-RECONSTRUCTED: the code exchange runs inside the native core; no
      // token endpoint is recoverable from the shipped bundle (no oauth20_token
      // evidence anywhere in reference/asar/app; reconnaissance/NETWORK.md
      // lists only the authorize endpoint). Reject instead of inventing one.
      microsoftStatus = 'idle';
      return Promise.reject(
        new Error(
          'microsoftOAuth: code exchange not reconstructed (native-side token endpoint not statically recoverable); provide microsoftTokenExchanger',
        ),
      );
    }
    microsoftStatus = 'active';
    return exchanger(code).then(
      (result) => {
        // A cancelled flow swallows the late exchange result: the main process
        // destroyed its window already and only forwards onData when the flow
        // finished un-cancelled.
        if (microsoftStatus === 'cancelled') {
          return;
        }
        microsoftStatus = 'done';
        (onData as (data: string) => void)(result);
      },
      (error) => {
        if (microsoftStatus === 'cancelled') {
          return;
        }
        microsoftStatus = 'idle';
        throw error;
      },
    );
  };

  const newMicrosoftOAuth = (...args: unknown[]): Promise<void> => {
    const [accountInfo, onData] = args;
    if (
      args.length !== 2 ||
      typeof accountInfo !== 'string' ||
      accountInfo.length === 0 ||
      typeof onData !== 'function'
    ) {
      return Promise.reject(
        new Error('newMicrosoftOAuth: expected (accountInfo: string, onData: function)'),
      );
    }
    const completer = deps.newMicrosoftAccountCompleter;
    if (!completer) {
      // NOT-RECONSTRUCTED: what the native core does with the renderer-produced
      // account info (Badlion account link protocol) is not statically
      // recoverable. Reject instead of inventing the completion.
      newMicrosoftStatus = 'idle';
      return Promise.reject(
        new Error(
          'newMicrosoftOAuth: native account-link completion not statically recoverable; provide newMicrosoftAccountCompleter',
        ),
      );
    }
    newMicrosoftStatus = 'active';
    return completer(accountInfo).then(
      (result) => {
        if (newMicrosoftStatus === 'cancelled') {
          return;
        }
        newMicrosoftStatus = 'done';
        (onData as (data: string) => void)(result);
      },
      (error) => {
        if (newMicrosoftStatus === 'cancelled') {
          return;
        }
        newMicrosoftStatus = 'idle';
        throw error;
      },
    );
  };

  const cancelMicrosoftOAuth = (...args: unknown[]): Promise<void> => {
    const [onData] = args;
    if (args.length !== 1 || typeof onData !== 'function') {
      return Promise.reject(
        new Error('cancelMicrosoftOAuth: expected one callback argument'),
      );
    }
    if (microsoftStatus === 'active') {
      microsoftStatus = 'cancelled';
    }
    if (newMicrosoftStatus === 'active') {
      newMicrosoftStatus = 'cancelled';
    }
    // The native-side cancel handshake is not statically recoverable; the
    // registered callback stays unused (the main process ignores it).
    return Promise.resolve();
  };

  return { microsoftOAuth, newMicrosoftOAuth, cancelMicrosoftOAuth };
}
