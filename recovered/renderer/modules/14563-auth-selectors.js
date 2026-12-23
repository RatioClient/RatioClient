/**
 * Recovery of module 14563 (main.a563641a.js) - formatted copy.
 * Auth/account selectors: getJwt, getMicrosoftJWT, getUuid, getUsername,
 * getPermissions, hasPermission, the role flags (isPremium, isTester,
 * isInsider, isNDATester, isPartner, isStoreAdmin, isSocial, isPremiumPlus),
 * hasBlc2/3/4Access, getBirthdateError, getSsoTokens. The reconstructed
 * surfaces take jwt/microsoftJwt through controller options pending a store.
 */
var webpackModule14563 = {
  14563: function (e, t, n) {
    "use strict";
    var r =
      (this && this.__importDefault) ||
      function (e) {
        return e && e.__esModule ? e : { default: e };
      };
    (Object.defineProperty(t, "__esModule", { value: !0 }),
      (t.getSsoTokens =
        t.getMicrosoftJWT =
        t.getJwt =
        t.getBirthdateError =
        t.hasBlc4Access =
        t.hasBlc3Access =
        t.hasBlc2Access =
        t.isSocial =
        t.isStoreAdmin =
        t.isPartner =
        t.isPremiumPlus =
        t.isNDATester =
        t.isTester =
        t.isInsider =
        t.isPremium =
        t.getUsername =
        t.hasPermission =
        t.getPermissions =
        t.getUuid =
        t.isAuthenticated =
        t.isInitializing =
        t.getAuth =
          void 0));
    const o = n(55799),
      a = r(n(74235));
    t.getAuth = (e) => e.core.auth;
    t.isInitializing = (e) => (0, t.getAuth)(e).initializing;
    t.isAuthenticated = (e) =>
      !1 !== (0, t.getAuth)(e).authenticated && (0, t.getAuth)(e).authenticated;
    t.getUuid = (e) => (0, t.getAuth)(e).uuid || "";
    t.getPermissions = (e) => (0, t.getAuth)(e).permissions || [];
    t.hasPermission = (e, n) => (0, t.getAuth)(e).permissions.includes(n);
    t.getUsername = (e) => (0, t.getAuth)(e).username || "";
    t.isPremium = (e) => (0, t.hasPermission)(e, "premium");
    t.isInsider = (e) => (0, t.hasPermission)(e, "insider");
    t.isTester = (e) => (0, t.hasPermission)(e, "tester");
    t.isNDATester = (e) => (0, t.hasPermission)(e, "ndatester");
    t.isPremiumPlus = (e) => (0, t.hasPermission)(e, "premiumplus");
    t.isPartner = (e) => (0, t.hasPermission)(e, "partner");
    t.isStoreAdmin = (e) => (0, t.hasPermission)(e, "storeadmin");
    t.isSocial = (e) => (0, t.hasPermission)(e, "social");
    t.hasBlc2Access = (e) => (0, t.hasPermission)(e, "blc2");
    t.hasBlc3Access = (e) => (0, t.hasPermission)(e, "blc3");
    t.hasBlc4Access = (e) => (0, t.hasPermission)(e, "blc4");
    t.getBirthdateError = (e) => (0, t.getAuth)(e).birthdateError || {};
    t.getJwt = () =>
      "undefined" !== typeof window && window.electronMode
        ? o.jsonStorage.get("jwt") || ""
        : a.default.get("jwtn") || "";
    t.getMicrosoftJWT = () =>
      "undefined" !== typeof window && window.electronMode
        ? o.jsonStorage.get("ms_jwt") || ""
        : a.default.get("ms_jwt") || "";
    t.getSsoTokens = (e) => e.core.auth.ssoTokens;
  },
};
