/**
 * Recovery of module 55799 (main.a563641a.js) - formatted copy.
 * BL/utils barrel: the BL gRPC namespace, jsonStorage (64294 singleton),
 * RunAsType, currency, browser/OS detection, popupCenter,
 * prettyTimestamp, secsToDigital/timeToDigital, camelToUnderscore - the
 * module every recovered component imports jsonStorage and BL through.
 */
var webpackModule55799 = {
  55799: function (e, t, n) {
    "use strict";
    var r =
      (this && this.__importDefault) ||
      function (e) {
        return e && e.__esModule ? e : { default: e };
      };
    (Object.defineProperty(t, "__esModule", { value: !0 }),
      (t.useCookies =
        t.RunAsType =
        t.popupCenter =
        t.camelToUnderscore =
        t.getOS =
        t.getBrowserVersion =
        t.getBrowserName =
        t.timeToDigital =
        t.prettyTimestamp =
        t.secsToDigital =
        t.timestamp =
        t.currency =
        t.jsonStorage =
        t.BL =
          void 0));
    const o = r(n(87636));
    t.BL = o.default;
    const a = n(64294);
    Object.defineProperty(t, "jsonStorage", {
      enumerable: !0,
      get: function () {
        return a.jsonStorage;
      },
    });
    const i = n(45803);
    (Object.defineProperty(t, "currency", {
      enumerable: !0,
      get: function () {
        return i.currency;
      },
    }),
      Object.defineProperty(t, "timestamp", {
        enumerable: !0,
        get: function () {
          return i.timestamp;
        },
      }),
      Object.defineProperty(t, "prettyTimestamp", {
        enumerable: !0,
        get: function () {
          return i.prettyTimestamp;
        },
      }),
      Object.defineProperty(t, "secsToDigital", {
        enumerable: !0,
        get: function () {
          return i.secsToDigital;
        },
      }),
      Object.defineProperty(t, "timeToDigital", {
        enumerable: !0,
        get: function () {
          return i.timeToDigital;
        },
      }));
    const s = n(10100);
    (Object.defineProperty(t, "getBrowserName", {
      enumerable: !0,
      get: function () {
        return s.getBrowserName;
      },
    }),
      Object.defineProperty(t, "getBrowserVersion", {
        enumerable: !0,
        get: function () {
          return s.getBrowserVersion;
        },
      }),
      Object.defineProperty(t, "getOS", {
        enumerable: !0,
        get: function () {
          return s.getOS;
        },
      }));
    const l = n(18928);
    (Object.defineProperty(t, "camelToUnderscore", {
      enumerable: !0,
      get: function () {
        return l.camelToUnderscore;
      },
    }),
      Object.defineProperty(t, "popupCenter", {
        enumerable: !0,
        get: function () {
          return l.popupCenter;
        },
      }));
    const u = n(34869);
    Object.defineProperty(t, "RunAsType", {
      enumerable: !0,
      get: function () {
        return u.RunAsType;
      },
    });
    const c = n(44568);
    Object.defineProperty(t, "useCookies", {
      enumerable: !0,
      get: function () {
        return c.useCookies;
      },
    });
  },
};
