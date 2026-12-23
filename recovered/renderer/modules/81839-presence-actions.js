/**
 * Recovery of module 81839 (main.a563641a.js) - formatted copy.
 * Presence/status slice: $4 enum {IDLE, PATCHING, LAUNCHING, RUNNING}, the
 * MINECRAFT_* action types and creators (RC launchCancelled, hu minecraft-
 * Start, Vw minecraftStop, nV launching, Ts/Bj patching, background-patch
 * set), the e.minecraft selectors and the reducer default. Reconstructed in
 * src/broker-events.js.
 */
var webpackModule81839 = {
  81839: (e, t, n) => {
    "use strict";
    n.d(t, {
      $4: () => m,
      j9: () => B,
      A$: () => j,
      h4: () => P,
      l3: () => O,
      tU: () => T,
      XW: () => E,
      RC: () => w,
      nV: () => v,
      Bj: () => g,
      o_: () => k,
      _L: () => C,
      Ts: () => f,
      yI: () => I,
      hu: () => y,
      Vw: () => b,
      M6: () => x,
      DI: () => A,
      mE: () => S,
    });
    const r = "MINECRAFT_START",
      o = "MINECRAFT_STOP",
      a = "MINECRAFT_PATCHING_START",
      i = "MINECRAFT_PATCHING_FAILED",
      s = "MINECRAFT_LAUNCHING",
      l = "LAUNCH_CANCELLED",
      u = "MINECRAFT_BG_PATCHING_START",
      c = "MINECRAFT_BG_PATCHING_END",
      d = "MINECRAFT_BG_PATCHING_ERROR",
      p = "MINECRAFT_BG_PATCHING_SUCCESS",
      h = "MINECRAFT_VERSION_BEING_PATCHED",
      m = { IDLE: "IDLE", PATCHING: "PATCHING", LAUNCHING: "LAUNCHING", RUNNING: "RUNNING" },
      f = () => ({ type: a, payload: { processStatus: m.PATCHING } }),
      g = () => ({ type: i, payload: { processStatus: m.IDLE } }),
      v = () => ({ type: s, payload: { processStatus: m.LAUNCHING } }),
      y = () => ({ type: r, payload: { processStatus: m.RUNNING } }),
      b = () => ({ type: o, payload: { processStatus: m.IDLE } }),
      w = (e) => ({ type: l, payload: { stopLaunch: e } }),
      k = () => ({ type: u, payload: { backgroundPatchInProgress: !0 } }),
      C = () => ({ type: c, payload: { backgroundPatchInProgress: !1 } }),
      x = (e) => ({ type: d, payload: { backgroundPatchingError: e } }),
      A = (e) => ({ type: p, payload: { backgroundPatchingSuccess: e } }),
      S = (e) => ({ type: h, payload: { versionBeingBackgroundPatched: e } }),
      P = (e) => e.minecraft.processStatus,
      E = (e) => e.minecraft.stopLaunch,
      T = (e) => e.minecraft.backgroundPatchInProgress,
      B = (e) => e.minecraft.backgroundPatchingError,
      j = (e) => e.minecraft.backgroundPatchingSuccess,
      O = (e) => e.minecraft.versionBeingBackgroundPatched,
      M = {
        processStatus: m.IDLE,
        stopLaunch: !1,
        backgroundPatchInProgress: !1,
        backgroundPatchingError: "",
        backgroundPatchingSuccess: "",
        versionBeingBackgroundPatched: "",
      },
      I = function () {
        var e, t, n, m, f, g;
        let v = arguments.length > 0 && void 0 !== arguments[0] ? arguments[0] : M,
          y = arguments.length > 1 ? arguments[1] : void 0;
        switch (y.type) {
          case r:
          case o:
          case s:
          case i:
          case a:
            return {
              ...v,
              processStatus:
                (null === (e = y.payload) || void 0 === e ? void 0 : e.processStatus) || "IDLE",
            };
          case l:
            return {
              ...v,
              stopLaunch: (null === (t = y.payload) || void 0 === t ? void 0 : t.stopLaunch) || !1,
            };
          case u:
          case c:
            return {
              ...v,
              backgroundPatchInProgress:
                (null === (n = y.payload) || void 0 === n ? void 0 : n.backgroundPatchInProgress) ||
                !1,
            };
          case d:
            return {
              ...v,
              backgroundPatchingError:
                (null === (m = y.payload) || void 0 === m ? void 0 : m.backgroundPatchingError) ||
                "",
            };
          case p:
            return {
              ...v,
              backgroundPatchingSuccess:
                (null === (f = y.payload) || void 0 === f ? void 0 : f.backgroundPatchingSuccess) ||
                "",
            };
          case h:
            return {
              ...v,
              versionBeingBackgroundPatched:
                (null === (g = y.payload) || void 0 === g
                  ? void 0
                  : g.versionBeingBackgroundPatched) || "",
            };
          default:
            return v;
        }
      };
  },
};
