/**
 * Recovery of module 83315 (main.a563641a.js) - MC update thunks (CommonJS style).
 * Exports triggerMcUpdate / setMcUpdateCheckInProgress; duplicate of the logic in
 * module 69448 (both were kept by the bundler). The countdown thunk decrements
 * MC_DECREMENT_SECONDS once per second and calls launcherApp.restart() at zero.
 * Evidence: export assignments t.triggerMcUpdate/t.setMcUpdateCheckInProgress and
 * the action-type constants imported from module 40500.
 */
var webpackModule83315 = {
    83315: function (e, t, n) {
    "use strict";
    var importDefault =
      (this && this.__importDefault) ||
      function (e) {
        return e && e.__esModule ? e : { default: e };
      };
    (Object.defineProperty(t, "__esModule", { value: !0 }),
      (t.triggerMcUpdate = t.setMcUpdateCheckInProgress = void 0));
    const actionTypes = importDefault(n(40500)),
      mcUpdaterSelectors = n(85862),
      modalActions = n(38497),
      startMcUpdateCountdown = () => (dispatch, getState) => {
        "minecraft-update-available" !== (0, modalActions.getCurrentModal)(getState()) &&
          dispatch((0, modalActions.showModal)("minecraft-update-available"));
        const n = setInterval(() => {
          (dispatch({ type: actionTypes.default.MC_DECREMENT_SECONDS, payload: {} }),
            0 === (0, mcUpdaterSelectors.getMcSecondsRemaining)(getState()) &&
              (clearInterval(n), launcherApp && launcherApp.restart()));
        }, 1e3);
      };
    t.setMcUpdateCheckInProgress = (mcInProgress) => (dispatch) => {
      dispatch({ type: actionTypes.default.MC_UPDATE_CHECK_IN_PROGRESS, payload: { mcInProgress: e } });
    };
    t.triggerMcUpdate = () => (dispatch, getState) => {
      (0, mcUpdaterSelectors.getMcUpdateCheckInProgress)(getState()) || (dispatch((0, t.setMcUpdateCheckInProgress)(!0)), dispatch(startMcUpdateCountdown()));
    };
  },
};
