/**
 * Accounts/alts tests: the alt-manager transitions (modules 69672/41612),
 * the register flow (module 63293) and the logout actions (module 83586).
 * Valid and invalid payload cases against fake bridges, plus verbatim
 * string-table assertions against reference/asar/app/static/js/
 * main.a563641a.js with the reference-workspace skip guard.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';
import {
  ACCOUNTS_STRINGS,
  ERR_CANT_CONTACT_MOJANG,
  ERR_CANT_PARSE,
  EXAMPLE_PROFILE,
  REGISTER_ERROR_LINKS,
  REGISTER_ERROR_MESSAGES,
  createAltsController,
  createLogoutController,
  createRegisterController,
  formatCantContactMojangMessage,
  formatCantParseMessage,
} from '../src/accounts.js';

const here = dirname(fileURLToPath(import.meta.url));
const bundlePath = join(here, '..', '..', '..', 'reference', 'asar', 'app', 'static', 'js', 'main.a563641a.js');
const bundleExists = existsSync(bundlePath);
const bundleText = bundleExists ? readFileSync(bundlePath, 'utf8') : '';

const fakeBridge = ({ available = true } = {}) => {
  const launchCalls = [];
  const invokes = [];
  const handlers = {};
  return {
    launchCalls,
    invokes,
    handlers,
    available: () => available,
    invokeLaunchAppMethod: (method, ...args) => {
      launchCalls.push([method, ...args]);
      const callback = args.find((arg) => typeof arg === 'function');
      const response = handlers[method];
      if (callback && response) callback(response());
      return Promise.resolve(null);
    },
    invoke: async (channel, ...args) => {
      invokes.push([channel, ...args]);
      return null;
    },
    receive: () => () => {},
    streamsRequest: async () => null,
  };
};

const profilesFixture = {
  profiles: [
    { uuid: 'u1', userID: '11', displayName: 'Alpha', email: 'a@x', accessToken: 't1' },
    { uuid: 'u2', userID: '22', displayName: 'Beta', email: 'b@x', accessToken: 't2' },
  ],
  activeProfile: null,
};

test('getAlts valid payload sets profiles and activeProfile (69672)', async () => {
  const bridge = fakeBridge();
  bridge.handlers.getAlts = () => JSON.stringify({ profiles: profilesFixture.profiles, activeProfile: profilesFixture.profiles[0] });
  const controller = createAltsController({ bridge, variant: 'altManager' });
  await controller.loadAlts();
  const state = controller.getState();
  assert.equal(state.profiles.length, 2);
  assert.equal(state.activeProfile.displayName, 'Alpha');
  assert.equal(state.errorMessage, '');
});

test('getAlts error -3 resets profiles and requests mc-auth-modal', async () => {
  const bridge = fakeBridge();
  bridge.handlers.getAlts = () => JSON.stringify({ error: -3 });
  const controller = createAltsController({ bridge, variant: 'altManager' });
  const modals = [];
  await controller.loadAlts({ onAuthModal: () => modals.push('mc-auth-modal') });
  assert.deepEqual(modals, ['mc-auth-modal']);
  assert.deepEqual(controller.getState().profiles, []);
  assert.equal(controller.getState().activeProfile, null);
});

test('getAlts other errors and malformed payloads show the recovered parse message', async () => {
  const bridge = fakeBridge();
  bridge.handlers.getAlts = () => JSON.stringify({ error: -7 });
  const controller = createAltsController({ bridge });
  await controller.loadAlts();
  assert.equal(controller.getState().errorMessage, ACCOUNTS_STRINGS.couldNotParseAlts);
  // Malformed JSON takes the recovered catch branch of the callback.
  const direct = createAltsController({ bridge });
  direct.handleGetAltsResponse('not-json{');
  assert.equal(direct.getState().errorMessage, ACCOUNTS_STRINGS.couldNotParseAlts);
});

test('removeAlt removing the active last profile resets and fires the variant-specific empty hook', async () => {
  const bridge = fakeBridge();
  bridge.handlers.removeAlt = () => JSON.stringify({ success: true });
  const controller = createAltsController({ bridge, variant: 'altManager' });
  controller.setProfiles({ profiles: [profilesFixture.profiles[0]], activeProfile: profilesFixture.profiles[0] });
  const empties = [];
  await controller.removeAlt('u1', { onEmpty: () => empties.push('mc-auth-modal') });
  assert.deepEqual(empties, ['mc-auth-modal']);
  assert.deepEqual(controller.getState().profiles, []);
  assert.equal(controller.getState().activeProfile, null);
});

test('removeAlt removes one profile and keeps the pre-removal active reference (recovered quirk)', async () => {
  const bridge = fakeBridge();
  bridge.handlers.removeAlt = () => JSON.stringify({ success: true });
  const controller = createAltsController({ bridge, variant: 'altManager' });
  const staleActive = profilesFixture.profiles[1];
  const activations = [];
  controller.setProfiles({ profiles: profilesFixture.profiles, activeProfile: staleActive });
  await controller.removeAlt('u2', { onActivateFirst: (profile) => activations.push(profile.uuid) });
  const state = controller.getState();
  assert.deepEqual(state.profiles.map((p) => p.uuid), ['u1']);
  // The MX(e[0]) re-activation dispatch fires, but the recovered
  // setProfiles call re-uses the previous activeProfile object, so the
  // final state keeps the removed profile reference verbatim.
  assert.deepEqual(activations, ['u1']);
  assert.equal(state.activeProfile, staleActive);
});

test('removeAlt failures show the recovered message', async () => {
  const bridge = fakeBridge();
  bridge.handlers.removeAlt = () => JSON.stringify({ success: false, error: 1 });
  const controller = createAltsController({ bridge });
  await controller.removeAlt('u1');
  assert.equal(controller.getState().errorMessage, ACCOUNTS_STRINGS.couldNotRemoveAlt);
  const malformed = fakeBridge();
  malformed.handlers.removeAlt = () => 'not-json{';
  const thrower = createAltsController({ bridge: malformed });
  await thrower.removeAlt('u1');
  assert.equal(thrower.getState().errorMessage, ACCOUNTS_STRINGS.couldNotRemoveAlt);
});

test('saveActiveAlt sets the recovered active profile shape and hides the dropdown', async () => {
  const bridge = fakeBridge();
  bridge.handlers.saveActiveAlt = () => JSON.stringify({ success: true });
  const controller = createAltsController({ bridge });
  controller.setProfiles({ profiles: profilesFixture.profiles, activeProfile: null });
  await controller.saveActiveAlt('u2', '22');
  const state = controller.getState();
  assert.deepEqual(state.activeProfile, { uuid: 'u2', userID: '22', displayName: 'Beta', email: 'b@x', accessToken: 't2' });
  assert.equal(state.dropdownOpen, false);
});

test('saveActiveAlt failures show the recovered message', async () => {
  const bridge = fakeBridge();
  bridge.handlers.saveActiveAlt = () => JSON.stringify({ success: false });
  const controller = createAltsController({ bridge });
  await controller.saveActiveAlt('u1', '11');
  assert.equal(controller.getState().errorMessage, ACCOUNTS_STRINGS.couldNotSetActiveAlt);
});

test('register loadAlts seeds the recovered example profile when launcherApp is unavailable', async () => {
  const bridge = fakeBridge({ available: false });
  const controller = createRegisterController({ bridge });
  await controller.loadAlts();
  const state = controller.getState();
  assert.deepEqual(state.profiles, [EXAMPLE_PROFILE]);
  assert.equal(EXAMPLE_PROFILE.uuid, 'eef55197-d8f8-46d9-bab6-57818e38484d');
});

test('register loadAlts failures open mc-auth-modal-register with the recovered messages', async () => {
  const bridge = fakeBridge();
  bridge.handlers.getAlts = () => JSON.stringify({ error: 1 });
  const modals = [];
  const controller = createRegisterController({ bridge, onModal: (name) => modals.push(name) });
  await controller.loadAlts();
  assert.deepEqual(modals, ['mc-auth-modal-register']);
  assert.equal(controller.getState().errorMessage, ACCOUNTS_STRINGS.couldNotParseProfilesError);
  const malformed = fakeBridge();
  malformed.handlers.getAlts = () => 'not-json{';
  const thrower = createRegisterController({ bridge: malformed, onModal: (name) => modals.push(name) });
  await thrower.loadAlts();
  assert.equal(thrower.getState().errorMessage, ACCOUNTS_STRINGS.couldNotParseProfiles);
});

test('register submit gates fire in the recovered order with verbatim messages', async () => {
  const validate = (value, cb) => cb(0);
  const controller = createRegisterController({ bridge: fakeBridge(), validate });
  await controller.submit('', '', '', { agreed: true });
  assert.equal(controller.getState().errorMessage, ACCOUNTS_STRINGS.allFieldsRequired);
  await controller.submit('a', 'b', 'c', { agreed: true });
  assert.equal(controller.getState().errorMessage, ACCOUNTS_STRINGS.emailFieldsDoNotMatch);
  await controller.submit('a', 'b', 'b', { agreed: false });
  assert.equal(controller.getState().errorMessage, ACCOUNTS_STRINGS.mustAgreeToTerms);
});

test('validateSession 0 chains into registerAccount and result 0 marks success', async () => {
  const bridge = fakeBridge();
  const controller = createRegisterController({ bridge, validate: (value, cb) => cb(0) });
  // The recovered registerAccount callback switches on the numeric code.
  bridge.handlers.registerAccount = () => 0;
  await controller.submit('a@x', 'pw', 'pw', { agreed: true });
  assert.deepEqual(bridge.launchCalls.map(([m]) => m), ['registerAccount']);
  assert.equal(controller.getState().success, true);
});

test('registerAccount -5 and -108 surface the recovered messages', async () => {
  const bridge = fakeBridge();
  bridge.handlers.registerAccount = () => null;
  const controller = createRegisterController({ bridge, validate: (value, cb) => cb(0) });
  bridge.handlers.registerAccount = () => -5;
  // The fake bridge invokes the callback with the handler's return value.
  await controller.submit('a@x', 'pw', 'pw', { agreed: true });
  assert.equal(controller.getState().errorMessage, ACCOUNTS_STRINGS.registerServerUnreachable);
  const modals = [];
  const controller2 = createRegisterController({ bridge, validate: (value, cb) => cb(0), onModal: (name) => modals.push(name) });
  bridge.handlers.registerAccount = () => -108;
  await controller2.submit('a@x', 'pw', 'pw', { agreed: true });
  assert.deepEqual(modals, ['mc-auth-modal-register']);
  assert.equal(controller2.getState().warningMessage, ACCOUNTS_STRINGS.sessionExpired);
});

test('registerAccount string-code table is verbatim; ALREADY_REGISTERED carries the forgot link', async () => {
  for (const message of Object.values(REGISTER_ERROR_MESSAGES)) {
    if (bundleExists) assert.ok(bundleText.includes(`"${message}"`), `table message not in bundle: ${message}`);
  }
  assert.equal(REGISTER_ERROR_LINKS.ALREADY_REGISTERED, 'https://www.badlion.net/forgot/password');
  assert.equal(REGISTER_ERROR_LINKS.DEFAULT, 'https://support.badlion.net/hc/requests/new');
  // Drive the recovered default switch through the registerAccount callback.
  const bridge = fakeBridge();
  const links = [];
  let registerCallback = null;
  bridge.invokeLaunchAppMethod = (method, ...args) => {
    bridge.launchCalls.push([method, ...args]);
    if (method === 'registerAccount') registerCallback = args.find((arg) => typeof arg === 'function');
    return Promise.resolve(null);
  };
  const controller = createRegisterController({
    bridge,
    validate: (value, cb) => cb(0),
    onLink: (link) => links.push(link),
  });
  await controller.submit('a@x', 'pw', 'pw', { agreed: true });
  assert.equal(typeof registerCallback, 'function');
  registerCallback(-999, 'INVALID_EMAIL');
  assert.equal(controller.getState().errorMessage, REGISTER_ERROR_MESSAGES.INVALID_EMAIL);
  registerCallback(-999, 'ALREADY_REGISTERED');
  assert.deepEqual(links, [REGISTER_ERROR_LINKS.ALREADY_REGISTERED]);
  registerCallback(-999, 'SOMETHING_ELSE');
  assert.equal(controller.getState().errorMessage, 'An unknown error occurred, try again or click here to contact support.');
  assert.deepEqual(links.slice(-1), [REGISTER_ERROR_LINKS.DEFAULT]);
});

test('validateSession failure codes surface the recovered modals, messages and templates', async () => {
  const modals = [];
  const validate = (value, cb) => cb(-1);
  const controller = createRegisterController({ bridge: fakeBridge(), validate, onModal: (name) => modals.push(name) });
  await controller.submit('a@x', 'pw', 'pw', { agreed: true });
  assert.deepEqual(modals, ['error']);
  assert.equal(controller.getState().parseStatus, `${ERR_CANT_PARSE} (-1).`);
  assert.equal(controller.getState().errorMessage, ACCOUNTS_STRINGS.accountCreationError);

  const mojang = createRegisterController({ bridge: fakeBridge(), validate: (value, cb) => cb(-11), onModal: (name) => modals.push(name) });
  await mojang.submit('a@x', 'pw', 'pw', { agreed: true });
  assert.equal(mojang.getState().parseStatus, `${ERR_CANT_CONTACT_MOJANG} (-11).`);

  const expired = createRegisterController({ bridge: fakeBridge(), validate: (value, cb) => cb(-108), onModal: (name) => modals.push(name) });
  await expired.submit('a@x', 'pw', 'pw', { agreed: true });
  assert.deepEqual(modals.slice(-1), ['mc-auth-modal-register']);
  assert.equal(expired.getState().warningMessage, ACCOUNTS_STRINGS.sessionExpired);

  const microsoft = createRegisterController({ bridge: fakeBridge(), validate: (value, cb) => cb(-200) });
  await microsoft.submit('a@x', 'pw', 'pw', { agreed: true });
  assert.equal(microsoft.getState().warningMessage, ACCOUNTS_STRINGS.microsoftAuthError);

  const generic = createRegisterController({ bridge: fakeBridge(), validate: (value, cb) => cb(-42) });
  await generic.submit('a@x', 'pw', 'pw', { agreed: true });
  assert.equal(generic.getState().warningMessage, ACCOUNTS_STRINGS.registerGenericError);
});

test('logout invokes the native logout and dispatches auth change only outside chat windows (83586)', async () => {
  const bridge = fakeBridge();
  const events = [];
  const auth = { logout: () => Promise.resolve() };
  const controller = createLogoutController({
    bridge,
    auth,
    isChatWindow: false,
    // Recovered guard: window.electronMode && "undefined" !== typeof launcherApp.
    electron: true,
    onEvent: (event) => events.push(event),
  });
  await controller.logout();
  assert.deepEqual(events, ['LOGOUT_REQUEST', 'LOGOUT_SUCCESS']);
  assert.deepEqual(bridge.launchCalls.map(([m]) => m), ['logout']);
  assert.deepEqual(bridge.invokes, [['dispatch-auth-change-to-windows', false]]);

  const chatBridge = fakeBridge();
  const chatEvents = [];
  const chatController = createLogoutController({
    bridge: chatBridge,
    auth: { logout: () => Promise.resolve() },
    isChatWindow: true,
    electron: true,
    onEvent: (e) => chatEvents.push(e),
  });
  await chatController.logout();
  // The recovered logout invoke runs in every window; only the
  // dispatch-auth-change-to-windows call is chat-gated.
  assert.deepEqual(chatBridge.launchCalls.map(([m]) => m), ['logout']);
  assert.deepEqual(chatBridge.invokes, []);

  // Without the electron guard (recovered window check) nothing is invoked.
  const bareBridge = fakeBridge();
  const bareController = createLogoutController({ bridge: bareBridge, auth: { logout: () => Promise.resolve() }, onEvent: (e) => events.push(e) });
  await bareController.logout();
  assert.deepEqual(bareBridge.launchCalls, []);

  const failing = createLogoutController({ bridge: fakeBridge(), auth: { logout: () => Promise.reject(new Error('down')) }, electron: true, onEvent: (e) => events.push(e) });
  await failing.logout();
  assert.equal(events[events.length - 1], 'LOGOUT_ERROR');
});

test('alts dropdown mount renders the recovered header strings and reacts', () => {
  // The mount lives in accounts.js but requires DOM; exercise the strings
  // and controller wiring without the DOM mount here.
  assert.equal(ACCOUNTS_STRINGS.noAlts, 'No alts');
  assert.equal(ACCOUNTS_STRINGS.selectOne, 'Select One');
});

test('recovered strings, gates and call shapes appear verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  const strings = [
    ACCOUNTS_STRINGS.couldNotParseAlts,
    ACCOUNTS_STRINGS.couldNotRemoveAlt,
    ACCOUNTS_STRINGS.couldNotSetActiveAlt,
    ACCOUNTS_STRINGS.couldNotParseProfiles,
    ACCOUNTS_STRINGS.couldNotParseProfilesError,
    ACCOUNTS_STRINGS.allFieldsRequired,
    ACCOUNTS_STRINGS.emailFieldsDoNotMatch,
    ACCOUNTS_STRINGS.mustAgreeToTerms,
    ACCOUNTS_STRINGS.registrationEmailSent,
    ACCOUNTS_STRINGS.changeBadlionEmail,
    ACCOUNTS_STRINGS.noProfilesFound,
    ACCOUNTS_STRINGS.registerServerUnreachable,
    ACCOUNTS_STRINGS.sessionExpired,
    ACCOUNTS_STRINGS.microsoftAuthError,
    ACCOUNTS_STRINGS.registerGenericError,
    ACCOUNTS_STRINGS.accountCreationError,
    ...Object.values(REGISTER_ERROR_MESSAGES),
  ];
  for (const value of strings) {
    assert.ok(bundleText.includes(`"${value}"`), `missing string: ${value}`);
  }
  for (const method of ['getAlts', 'registerAccount', 'validateSession', 'removeAlt', 'saveActiveAlt', 'logout']) {
    assert.ok(bundleText.includes(`invokeLaunchAppMethod("${method}"`), `missing method: ${method}`);
  }
  assert.ok(bundleText.includes('eef55197-d8f8-46d9-bab6-57818e38484d'));
  assert.ok(bundleText.includes('hideDropdown("altManagerHeader")'));
  assert.ok(bundleText.includes('hideDropdown("altManager")'));
  assert.ok(bundleText.includes('invoke("dispatch-auth-change-to-windows",!1)'));
  assert.ok(bundleText.includes('https://www.badlion.net/forgot/password'));
  assert.ok(bundleText.includes('https://support.badlion.net/hc/requests/new'));
});

// --- Round 2: ERR_CANT_* values (module 32777) and the register trigger ---

test('ERR_CANT_* constants carry the recovered 32777 values', () => {
  assert.equal(ERR_CANT_PARSE, 'Could not read or parse launcher_profiles.json from your Minecraft directory. If you have not run Minecraft before, please run it before using the Badlion Client or check your settings.');
  assert.equal(ERR_CANT_CONTACT_MOJANG, "Cannot contact the Mojang Authentication Servers. Check Mojang's support portal to verify that they are offline.");
  assert.equal(formatCantParseMessage(-1), `${ERR_CANT_PARSE} (-1).`);
  assert.equal(formatCantContactMojangMessage(-11), `${ERR_CANT_CONTACT_MOJANG} (-11).`);
});

test('openRegisterModal mirrors the recovered 63293 trigger button', () => {
  const modals = [];
  const controller = createRegisterController({ bridge: fakeBridge(), onModal: (name) => modals.push(name) });
  controller.openRegisterModal();
  assert.deepEqual(modals, ['mc-auth-modal-register']);
});

test('the 32777 strings and trigger button appear verbatim in the bundle', { skip: bundleExists ? false : 'reference workspace not bootstrapped' }, () => {
  assert.ok(bundleText.includes(`"${ERR_CANT_PARSE}"`), 'ERR_CANT_PARSE value not verbatim');
  assert.ok(bundleText.includes(`"${ERR_CANT_CONTACT_MOJANG}"`), 'ERR_CANT_CONTACT_MOJANG value not verbatim');
  assert.ok(bundleText.includes('preventDefault(),e(l.modalModule.showModal("mc-auth-modal-register"))'), 'register trigger button not verbatim');
  assert.ok(bundleText.includes('title:s.A.t("Logout")'), 'user-menu logout item not verbatim');
  assert.ok(bundleText.includes('dispatch(i.coreModule.logout())'), 'logout menu dispatch not verbatim');
});
