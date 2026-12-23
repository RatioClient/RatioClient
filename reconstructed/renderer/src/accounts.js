/**
 * Accounts / alts surface, recovered from the 4.5.12 bundle
 * (app/static/js/main.a563641a.js): the alt-manager dropdown (module 69672,
 * declared at offset 1812183), the alt-manager header variant (module 41612,
 * declared at offset 1755910), the register modal (module 63293, declared at
 * offset 2093261) and the logout actions (module 83586, declared at offset
 * 4669234 with the function-form module declaration that the arrow-form
 * module scan misses).
 *
 * Evidence:
 * - getAlts (69672, offset 1812919): invokeLaunchAppMethod("getAlts", cb);
 *   cb parses JSON — t && !t.error -> setProfiles({profiles, activeProfile})
 *   (parse failure -> t("Could not parse alts.")); -3 === t.error ->
 *   resetProfiles + showModal("mc-auth-modal") (parse failure of that branch
 *   -> the same message); every other shape -> t("Could not parse alts.").
 *   Dropdown header strings: t("No alts") / t("Select One").
 * - removeAlt (41612 offset 1759577 + 69672 offset 1818058):
 *   invokeLaunchAppMethod("removeAlt", uuid, cb); cb parses
 *   {success, error}: success && !error ->
 *   a) removing the active profile as the last profile: resetProfiles +
 *      hideDropdown("altManagerHeader") (69672: hideDropdown("altManager")
 *      + showModal("mc-auth-modal"));
 *   b) otherwise filter the uuid out; zero remaining -> hideDropdown
 *      (69672: + mc-auth-modal); one or more -> 69672 re-activates the
 *      first remaining profile (MX(filtered[0])) / 41612 applies its own
 *      y() re-activation (semantics unrecovered, modeled as the same
 *      set-active transition);
 *   c) then setProfiles({profiles: filtered, activeProfile}) — the recovered
 *      code re-sets the PREVIOUS activeProfile object even when it was just
 *      filtered out; preserved verbatim;
 *   every failure shape -> t("Could not remove alt.").
 * - saveActiveAlt (41612 offset 1757039 + 69672 offset 1816397):
 *   invokeLaunchAppMethod("saveActiveAlt", uuid, userID, cb); success &&
 *   !error -> for the profile with that uuid setActive({uuid, userID,
 *   displayName, email, accessToken}) + hideDropdown; else/throw ->
 *   t("Could not set active alt.").
 * - register (63293, offsets 2093978-2097100): loadAlts seeds the example
 *   profile list when launcherApp is unavailable (verbatim:
 *   [{userID:"1", uuid:"eef55197-d8f8-46d9-bab6-57818e38484d",
 *   displayName:"Badlion", accessToken:"ExampleToken"}]); getAlts failures
 *   show t("Could not parse profiles.") (thrown parse) / t("Could not parse
 *   profiles") (error payload — note the missing period in the recovered
 *   literal) + showModal("mc-auth-modal-register"). Submit gates in order:
 *   all fields required ("All fields are required."), email fields match
 *   ("Email fields do not match."), terms checkbox ("You must agree to the
 *   terms."); then validateSession(value, cb): 0 ->
 *   registerAccount(value, second, (code, errorString)): 0 -> success
 *   ("Registration Email Sent" box title); -5 -> "Failed to reach Badlion
 *   servers. Make sure no firewall or vpn software is blocking
 *   connections."; -108 -> mc-auth-modal-register + "Your Minecraft session
 *   has expired. Please login with your Minecraft credentials again.";
 *   default switches on errorString (INVALID_DATA/INVALID_EMAIL/
 *   BLOCKED_EMAIL/EMAIL_ALREADY_IN_USE/ALREADY_ACTIVATED/EMAIL_SENDING_
 *   FAILED/ALREADY_REGISTERED -> fixed messages, ALREADY_REGISTERED and the
 *   fallback also set a help link). validateSession codes -1/-2 ->
 *   showModal("error") + ERR_CANT_PARSE template + "There was an error
 *   creating your account, you may need to authenticate with Mojang and try
 *   again."; -11/-107 -> showModal("error") + ERR_CANT_CONTACT_MOJANG
 *   template; -108/-200/default -> mc-auth-modal-register + the recovered
 *   messages. The ERR_CANT_* constant VALUES were recovered in round 2:
 *   module 63293's p import resolves to module 32777 (offset 84), whose
 *   export A carries both strings verbatim.
 * - logout (83586, offset 4672315): dispatch LOGOUT_REQUEST ->
 *   auth.logout() -> LOGOUT_SUCCESS -> window.electronMode &&
 *   launcherApp -> invokeLaunchAppMethod("logout") and, when the window is
 *   NOT the chat window
 *   ("undefined" === typeof window?.electronIsChatWindow), invoke
 *   ("dispatch-auth-change-to-windows", !1) -> auth.logoutCallback?.();
 *   rejection -> LOGOUT_ERROR. The redux dispatches are modeled as
 *   onEvent("LOGOUT_REQUEST"|"LOGOUT_SUCCESS"|"LOGOUT_ERROR"); the auth
 *   gRPC client is injectable (the original calls a.BL.auth.logout()).
 *   The recovered UI trigger (module 85763, offset 1763228) is the
 *   user-menu dropdown item {title: t("Logout"), to: "/login"} whose
 *   onClick dispatches hideDropdown("user-menu") and then
 *   dispatch(coreModule.logout()) — the 83586 thunk. The user-menu
 *   presentation itself is part of the unrecovered React tree, so the
 *   controller below is the recovered behavior and stays unwired until a
 *   menu consumer exists.
 * - Register-modal open trigger (recovered, module 63293 offset 2098061):
 *   the register-entry box inside the legacy auth modal ("No profiles
 *   found. ...") renders a button with disabled/loading bound to the
 *   controller's saving state whose onClick runs preventDefault() and
 *   showModal("mc-auth-modal-register"); exposed as openRegisterModal().
 *   No other showModal("mc-auth-modal-register") site exists outside
 *   module 63293 (all eight bundle occurrences are inside it).
 *
 * Catalog note: bridge.js lists logout under module 83586 — verified here
 * (the invoke sits inside module 83586; the surrounding webpack include at
 * offset 4674175 references n(83586)). No catalog change was needed.
 *
 * The React presentation (ui-kit 82998) remains a documented gap; the DOM
 * below mirrors the recovered state transitions with plain nodes. The
 * dropdown/modal families (DarkModal/Dropdown from ui-kit) are rendered as
 * plain modals with the recovered state transitions.
 */
import { createBridge } from './bridge.js';

export const ACCOUNTS_STRINGS = {
  noAlts: 'No alts',
  selectOne: 'Select One',
  couldNotParseAlts: 'Could not parse alts.',
  couldNotRemoveAlt: 'Could not remove alt.',
  couldNotSetActiveAlt: 'Could not set active alt.',
  couldNotParseProfiles: 'Could not parse profiles.',
  couldNotParseProfilesError: 'Could not parse profiles',
  allFieldsRequired: 'All fields are required.',
  emailFieldsDoNotMatch: 'Email fields do not match.',
  mustAgreeToTerms: 'You must agree to the terms.',
  registrationEmailSent: 'Registration Email Sent',
  changeBadlionEmail: 'Change Badlion Email',
  noProfilesFound:
    'No profiles found. Make sure you have logged into the Vanilla Minecraft launcher at least once and that you own Minecraft.',
  registerServerUnreachable:
    'Failed to reach Badlion servers. Make sure no firewall or vpn software is blocking connections.',
  sessionExpired: 'Your Minecraft session has expired. Please login with your Minecraft credentials again.',
  microsoftAuthError: 'There was an error when trying to authenticate with Microsoft servers. Please login again.',
  registerGenericError: 'Something went wrong when trying to register. Please login with your Minecraft credentials again.',
  accountCreationError:
    'There was an error creating your account, you may need to authenticate with Mojang and try again.',
  forgotPasswordLink: 'https://www.badlion.net/forgot/password',
  supportLink: 'https://support.badlion.net/hc/requests/new',
};

/** registerAccount errorString table (module 63293), verbatim. */
export const REGISTER_ERROR_MESSAGES = {
  INVALID_DATA: 'Invalid data, try again.',
  INVALID_EMAIL: 'Invalid email, try again.',
  BLOCKED_EMAIL: 'Blocked email, try again.',
  EMAIL_ALREADY_IN_USE: 'Email already in use, try again.',
  ALREADY_ACTIVATED: 'Account already activated, try again.',
  EMAIL_SENDING_FAILED: 'Failed to send email, try again.',
  ALREADY_REGISTERED: 'Your account is already registered. Click here to reset your password instead.',
};

export const REGISTER_ERROR_LINKS = {
  ALREADY_REGISTERED: 'https://www.badlion.net/forgot/password',
  DEFAULT: 'https://support.badlion.net/hc/requests/new',
};

/**
 * Module 32777 export A (offset 84): the recovered ERR_CANT_* values, both
 * verbatim. ERR_CANT_PARSE mirrors the launcher_profiles.json table and
 * ERR_CANT_CONTACT_MOJANG the Mojang outage message; the register modal
 * interpolates them as `${constant} (${code}).`.
 */
export const ERR_CANT_PARSE =
  'Could not read or parse launcher_profiles.json from your Minecraft directory. If you have not run Minecraft before, please run it before using the Badlion Client or check your settings.';
export const ERR_CANT_CONTACT_MOJANG =
  "Cannot contact the Mojang Authentication Servers. Check Mojang's support portal to verify that they are offline.";
export const formatCantParseMessage = (code) => `${ERR_CANT_PARSE} (${code}).`;
export const formatCantContactMojangMessage = (code) => `${ERR_CANT_CONTACT_MOJANG} (${code}).`;

/** Example profile seeded when launcherApp is unavailable (63293, verbatim). */
export const EXAMPLE_PROFILE = {
  userID: '1',
  uuid: 'eef55197-d8f8-46d9-bab6-57818e38484d',
  displayName: 'Badlion',
  accessToken: 'ExampleToken',
};

/**
 * Alt-manager controller (modules 69672/41612). variant mirrors the two
 * recovered dropdown ids: "altManager" (69672, closes with the mc-auth-modal
 * on empty) and "altManagerHeader" (41612, no modal on empty).
 */
export const createAltsController = ({ bridge, variant = 'altManager', onStateChange = () => {} } = {}) => {
  let profiles = [];
  let activeProfile = null;
  let errorMessage = '';
  let dropdownOpen = false;
  const emit = () => onStateChange(getState());
  const getState = () => ({ profiles, activeProfile, errorMessage, dropdownOpen });

  const setProfiles = ({ profiles: next, activeProfile: nextActive }) => {
    profiles = next;
    activeProfile = nextActive;
    emit();
  };

  const resetProfiles = () => {
    // Recovered l.wH reset: empty profile list, no active profile.
    profiles = [];
    activeProfile = null;
    emit();
  };

  const hideDropdown = () => {
    dropdownOpen = false;
    emit();
  };

  // getAlts callback (69672 site). onAuthModal fires for error -3
  // (showModal("mc-auth-modal")).
  const handleGetAltsResponse = (raw, { onAuthModal = () => {} } = {}) => {
    let parsed;
    try {
      parsed = JSON.parse(raw);
    } catch {
      errorMessage = ACCOUNTS_STRINGS.couldNotParseAlts;
      emit();
      return;
    }
    if (parsed && !parsed.error) {
      try {
        const { profiles: next, activeProfile: nextActive } = parsed;
        setProfiles({ profiles: next, activeProfile: nextActive });
      } catch {
        errorMessage = ACCOUNTS_STRINGS.couldNotParseAlts;
        emit();
      }
      return;
    }
    if (parsed && parsed.error === -3) {
      try {
        resetProfiles();
        hideDropdown();
        onAuthModal();
      } catch {
        errorMessage = ACCOUNTS_STRINGS.couldNotParseAlts;
        emit();
      }
      return;
    }
    errorMessage = ACCOUNTS_STRINGS.couldNotParseAlts;
    emit();
  };

  const loadAlts = (options) => {
    if (!bridge.available()) return Promise.resolve();
    return bridge.invokeLaunchAppMethod('getAlts', (raw) => handleGetAltsResponse(raw, options));
  };

  // removeAlt callback (41612 + 69672). onEmpty mirrors the two variants:
  // 69672 hides "altManager" and shows mc-auth-modal; 41612 only hides
  // "altManagerHeader".
  const handleRemoveAltResponse = (raw, uuid, { onEmpty = () => {}, onActivateFirst = () => {} } = {}) => {
    let parsed;
    try {
      parsed = JSON.parse(raw);
    } catch {
      errorMessage = ACCOUNTS_STRINGS.couldNotRemoveAlt;
      emit();
      return;
    }
    if (parsed && parsed.success && !parsed.error) {
      if (activeProfile && activeProfile.uuid === uuid && profiles.length - 1 === 0) {
        resetProfiles();
        hideDropdown();
        onEmpty();
        return;
      }
      const remaining = [];
      profiles.forEach((profile) => {
        if (profile.uuid !== uuid) remaining.push(profile);
      });
      if (remaining.length === 0) {
        hideDropdown();
        onEmpty();
      } else if (remaining.length >= 1) {
        // 69672 dispatches MX(e[0]) (set active) before the setProfiles call
        // below; the setProfiles call then re-uses the PREVIOUS activeProfile
        // reference, so the recovered final state keeps the old object even
        // when it was just filtered out. Only the dispatch is transient.
        onActivateFirst(remaining[0]);
      }
      // Recovered quirk: setProfiles re-uses the previous activeProfile
      // object reference (see above); preserved verbatim.
      setProfiles({ profiles: remaining, activeProfile });
      return;
    }
    errorMessage = ACCOUNTS_STRINGS.couldNotRemoveAlt;
    emit();
  };

  const removeAlt = (uuid, options = {}) => {
    if (!uuid) {
      errorMessage = ACCOUNTS_STRINGS.couldNotRemoveAlt;
      emit();
      return Promise.resolve();
    }
    if (!bridge.available()) {
      errorMessage = ACCOUNTS_STRINGS.couldNotRemoveAlt;
      emit();
      return Promise.resolve();
    }
    return bridge.invokeLaunchAppMethod('removeAlt', uuid, (raw) => handleRemoveAltResponse(raw, uuid, options));
  };

  // saveActiveAlt callback (41612 + 69672).
  const handleSaveActiveAltResponse = (raw, uuid) => {
    let parsed;
    try {
      parsed = JSON.parse(raw);
    } catch {
      errorMessage = ACCOUNTS_STRINGS.couldNotSetActiveAlt;
      emit();
      return;
    }
    if (parsed && parsed.success && !parsed.error) {
      profiles.forEach((profile) => {
        if (profile.uuid === uuid) {
          activeProfile = {
            uuid: profile.uuid,
            userID: profile.userID,
            displayName: profile.displayName,
            email: profile.email,
            accessToken: profile.accessToken,
          };
          hideDropdown();
        }
      });
      emit();
      return;
    }
    errorMessage = ACCOUNTS_STRINGS.couldNotSetActiveAlt;
    emit();
  };

  const saveActiveAlt = (uuid, userID) => {
    if (!bridge.available()) {
      errorMessage = ACCOUNTS_STRINGS.couldNotSetActiveAlt;
      emit();
      return Promise.resolve();
    }
    return bridge.invokeLaunchAppMethod('saveActiveAlt', uuid, userID, (raw) => handleSaveActiveAltResponse(raw, uuid));
  };

  return {
    loadAlts,
    handleGetAltsResponse,
    removeAlt,
    saveActiveAlt,
    setProfiles,
    resetProfiles,
    hideDropdown,
    openDropdown: () => {
      dropdownOpen = true;
      emit();
    },
    getState,
  };
};

/**
 * Register modal controller (module 63293). validate/register are the
 * renderer gRPC auth client (a.BL.grpc... via the streams transport in the
 * reconstruction); onModal mirrors the showModal dispatches
 * ("error", "mc-auth-modal-register"); onLink carries the recovered help
 * links (E(...)).
 */
export const createRegisterController = ({ bridge, validate, register, onModal = () => {}, onLink = () => {}, onStateChange = () => {} } = {}) => {
  let profiles = [];
  let loading = false;
  let success = false;
  let errorMessage = '';
  let warningMessage = '';
  let parseStatus = '';
  const emit = () => onStateChange(getState());
  const getState = () => ({ profiles, loading, success, errorMessage, warningMessage, parseStatus });

  // getAlts load (63293): the launcherApp-unavailable branch seeds the
  // example profile; failures open mc-auth-modal-register.
  const loadAlts = () => {
    loading = true;
    if (!bridge.available()) {
      loading = false;
      success = false;
      profiles = [EXAMPLE_PROFILE];
      emit();
      return Promise.resolve();
    }
    return bridge.invokeLaunchAppMethod('getAlts', (raw) => {
      loading = false;
      errorMessage = '';
      let parsed;
      try {
        parsed = JSON.parse(raw);
      } catch {
        errorMessage = ACCOUNTS_STRINGS.couldNotParseProfiles;
        onModal('mc-auth-modal-register');
        emit();
        return;
      }
      if (parsed && !parsed.error) {
        try {
          profiles = [...parsed.profiles];
        } catch {
          errorMessage = ACCOUNTS_STRINGS.couldNotParseProfiles;
          onModal('mc-auth-modal-register');
          emit();
          return;
        }
      } else {
        // Recovered literal without the trailing period.
        errorMessage = ACCOUNTS_STRINGS.couldNotParseProfilesError;
        onModal('mc-auth-modal-register');
      }
      emit();
    });
  };

  // registerAccount callback switch (code, errorString).
  const handleRegisterResponse = (code, errorString) => {
    if (code === 0) {
      success = true;
      emit();
      return;
    }
    if (code === -5) {
      errorMessage = ACCOUNTS_STRINGS.registerServerUnreachable;
      emit();
      return;
    }
    if (code === -108) {
      onModal('mc-auth-modal-register');
      warningMessage = ACCOUNTS_STRINGS.sessionExpired;
      emit();
      return;
    }
    const message = REGISTER_ERROR_MESSAGES[errorString];
    if (message) {
      errorMessage = message;
      // Only ALREADY_REGISTERED carries a help link in the recovered table.
      if (errorString === 'ALREADY_REGISTERED') onLink(REGISTER_ERROR_LINKS.ALREADY_REGISTERED);
      emit();
      return;
    }
    errorMessage = 'An unknown error occurred, try again or click here to contact support.';
    onLink(REGISTER_ERROR_LINKS.DEFAULT);
    emit();
  };

  // validateSession callback switch.
  const handleValidateResponse = (code, value, second) => {
    if (code === 0) {
      bridge.invokeLaunchAppMethod('registerAccount', value, second, (registerCode, errorString) =>
        handleRegisterResponse(registerCode, errorString),
      );
      return;
    }
    if (code === -1 || code === -2) {
      onModal('error');
      loading = false;
      errorMessage = ACCOUNTS_STRINGS.accountCreationError;
      // The recovered `${p.A.ERR_CANT_PARSE} (${code}).` status template.
      parseStatus = formatCantParseMessage(code);
      emit();
      return;
    }
    if (code === -11 || code === -107) {
      loading = false;
      onModal('error');
      parseStatus = formatCantContactMojangMessage(code);
      emit();
      return;
    }
    if (code === -108) {
      loading = false;
      onModal('mc-auth-modal-register');
      warningMessage = ACCOUNTS_STRINGS.sessionExpired;
      emit();
      return;
    }
    if (code === -200) {
      loading = false;
      onModal('mc-auth-modal-register');
      warningMessage = ACCOUNTS_STRINGS.microsoftAuthError;
      emit();
      return;
    }
    loading = false;
    onModal('mc-auth-modal-register');
    warningMessage = ACCOUNTS_STRINGS.registerGenericError;
    emit();
  };

  // Recovered submit gates, in order, then validateSession -> register.
  const submit = (value, second, third, { agreed }) => {
    if (!value || !second || !third) {
      errorMessage = ACCOUNTS_STRINGS.allFieldsRequired;
      emit();
      return Promise.resolve();
    }
    if (second !== third) {
      errorMessage = ACCOUNTS_STRINGS.emailFieldsDoNotMatch;
      emit();
      return Promise.resolve();
    }
    if (!agreed) {
      errorMessage = ACCOUNTS_STRINGS.mustAgreeToTerms;
      emit();
      return Promise.resolve();
    }
    loading = true;
    emit();
    if (!bridge.available()) return Promise.resolve();
    return validate(value, (code) => handleValidateResponse(code, value, second));
  };

  // Recovered trigger (63293 offset 2098061): the register-entry box's
  // button runs preventDefault() and showModal("mc-auth-modal-register").
  const openRegisterModal = () => {
    onModal('mc-auth-modal-register');
  };

  return { loadAlts, submit, openRegisterModal, getState };
};

/**
 * Logout controller (module 83586). auth is the injectable renderer auth
 * client ({logout() -> promise}); isChatWindow follows the bundle role
 * detection and electron mirrors the recovered
 * window.electronMode && "undefined" !== typeof launcherApp guard (both
 * injectable so tests run offline). The dispatch-auth-change-to-windows
 * invoke carries !1 and only runs outside chat windows.
 */
export const createLogoutController = ({
  bridge,
  auth,
  isChatWindow = typeof window !== 'undefined' && window.electronIsChatWindow !== undefined,
  electron = typeof window !== 'undefined' && window.electronMode === true && typeof window.launcherApp !== 'undefined',
  onEvent = () => {},
} = {}) => {
  const logout = () => {
    onEvent('LOGOUT_REQUEST');
    return Promise.resolve()
      .then(() => auth.logout())
      .then(() => {
        onEvent('LOGOUT_SUCCESS');
        if (!electron) return;
        bridge.invokeLaunchAppMethod('logout');
        if (!isChatWindow) {
          bridge.invoke('dispatch-auth-change-to-windows', false);
        }
        if (auth.logoutCallback) auth.logoutCallback();
      })
      .catch(() => onEvent('LOGOUT_ERROR'));
  };
  return { logout };
};

/** Plain-DOM rendering of the alt-manager dropdown (69672). */
export const mountAltManagerDropdown = (root, controller) => {
  const container = document.createElement('div');
  container.className = 'alt-manager-dropdown';
  const header = document.createElement('div');
  header.className = 'alt-manager-header';
  const list = document.createElement('div');
  list.className = 'alt-manager-list';

  const render = ({ profiles: current, activeProfile }) => {
    header.textContent = current && current.length > 0 ? ACCOUNTS_STRINGS.selectOne : ACCOUNTS_STRINGS.noAlts;
    list.replaceChildren();
    (current || []).forEach((profile) => {
      const row = document.createElement('div');
      row.className = 'alt-manager-row';
      row.textContent = profile.displayName;
      if (activeProfile && activeProfile.uuid === profile.uuid) row.classList.add('active');
      const select = document.createElement('button');
      select.textContent = 'Use';
      select.className = 'btn btn-secondary';
      select.addEventListener('click', () => controller.saveActiveAlt(profile.uuid, profile.userID));
      const remove = document.createElement('button');
      remove.textContent = '\u00d7';
      remove.className = 'btn modal-close';
      remove.setAttribute('aria-label', `Remove ${profile.displayName}`);
      remove.addEventListener('click', () =>
        controller.removeAlt(profile.uuid, {
          onEmpty: () => {
            container.dispatchEvent(new CustomEvent('alts-emptied'));
          },
        }),
      );
      row.append(select, remove);
      list.appendChild(row);
    });
  };

  const unsubscribe = controller.subscribe?.(render) || (() => {});
  container.append(header, list);
  root.appendChild(container);
  return { container, render, unsubscribe };
};

/** Plain-DOM rendering of the register modal (module 63293). */
export const mountRegisterModal = (root, controller) => {
  const container = document.createElement('div');
  container.className = 'modal-overlay hidden';
  container.id = 'registerModal';

  const panel = document.createElement('div');
  panel.className = 'modal-panel';

  const title = document.createElement('h2');
  title.textContent = ACCOUNTS_STRINGS.changeBadlionEmail;

  const form = document.createElement('form');
  const inputs = ['first', 'second', 'third'].map((name) => {
    const input = document.createElement('input');
    input.name = name;
    input.className = 'register-input';
    form.appendChild(input);
    return input;
  });

  const agree = document.createElement('input');
  agree.type = 'checkbox';
  agree.name = 'agree';
  form.appendChild(agree);

  const errorLine = document.createElement('p');
  errorLine.className = 'modal-alert';

  const warningLine = document.createElement('p');
  warningLine.className = 'modal-alert';

  const submitButton = document.createElement('button');
  submitButton.type = 'submit';
  submitButton.textContent = 'Register';
  submitButton.className = 'btn btn-primary';
  submitButton.addEventListener('click', (event) => {
    event.preventDefault();
    controller.submit(inputs[0].value, inputs[1].value, inputs[2].value, { agreed: agree.checked });
  });

  form.append(...inputs, agree, submitButton);
  panel.append(title, form, errorLine, warningLine);
  container.appendChild(panel);
  root.appendChild(container);

  const unsubscribe =
    controller.subscribe?.((state) => {
      errorLine.textContent = state.errorMessage || '';
      warningLine.textContent = state.warningMessage || '';
      title.textContent = state.success ? ACCOUNTS_STRINGS.registrationEmailSent : ACCOUNTS_STRINGS.changeBadlionEmail;
    }) || (() => {});

  return { container, unsubscribe };
};

/**
 * Wire the recovered mount effects into the app window: the alt-manager
 * dropdown loads its alts on mount (69672 getAlts) and the register modal
 * loads its profile list (63293). The logout controller is exposed for the
 * header consumer; its trigger lives in the unrecovered React presentation,
 * so nothing is invented here.
 */
export const connectAccounts = (root, { bridge = createBridge(), validate, register, auth } = {}) => {
  if (!bridge.available()) return () => {};
  const alts = createAltsController({ bridge, variant: 'altManager' });
  const dropdown = mountAltManagerDropdown(root, alts);
  alts.loadAlts({
    onAuthModal: () => dropdown.container.dispatchEvent(new CustomEvent('auth-modal-required')),
  });

  const registerController = createRegisterController({ bridge, validate, register });
  const registerView = mountRegisterModal(root, registerController);
  registerController.loadAlts();

  const logoutController = auth ? createLogoutController({ bridge, auth }) : null;
  return () => {
    dropdown.unsubscribe();
    registerView.unsubscribe();
  };
};
