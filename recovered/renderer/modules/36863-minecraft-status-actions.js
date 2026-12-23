/**
 * Recovery of module 36863 (main.a563641a.js) - formatted copy.
 * Parallel minecraft status action creators (minecraftPatchingStarted/Failed
 * /Launching/Started/Stopped) mapping to ClientLauncherState values
 * (module 91633) and the 96176 action-type table; complements 81839.
 */
var webpackModule36863 = {
  36863: function (e, t, n) {
    "use strict";
    var r =
      (this && this.__importDefault) ||
      function (e) {
        return e && e.__esModule ? e : { default: e };
      };
    (Object.defineProperty(t, "__esModule", { value: !0 }),
      (t.minecraftStopped =
        t.minecraftStarted =
        t.minecraftLaunching =
        t.minecraftPatchingFailed =
        t.minecraftPatchingStarted =
          void 0));
    const o = r(n(96176)),
      a = n(91633);
    t.minecraftPatchingStarted = () => ({
      type: o.default.MINECRAFT_PATCHING_START,
      payload: { processStatus: a.ClientLauncherState.PATCHING },
    });
    t.minecraftPatchingFailed = () => ({
      type: o.default.MINECRAFT_PATCHING_FAILED,
      payload: { processStatus: a.ClientLauncherState.IDLE },
    });
    t.minecraftLaunching = () => ({
      type: o.default.MINECRAFT_LAUNCHING,
      payload: { processStatus: a.ClientLauncherState.LAUNCHING },
    });
    t.minecraftStarted = () => ({
      type: o.default.MINECRAFT_START,
      payload: { processStatus: a.ClientLauncherState.RUNNING },
    });
    t.minecraftStopped = () => ({
      type: o.default.MINECRAFT_STOP,
      payload: { processStatus: a.ClientLauncherState.IDLE },
    });
  },
};
