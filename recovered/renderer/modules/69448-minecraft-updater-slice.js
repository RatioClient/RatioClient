/**
 * Recovery of module 69448 (main.a563641a.js) - minecraft updater Redux slice.
 * Role: selectors, action creators and reducer for the MC-update/jar-patch state
 * (mcSeconds countdown, mcInProgress, mcUpdatingJar, blUpdatingAssets,
 * OPUpdatingAssets, BLUpdatingAfterJar). Consumed by 65094, 63016, 83245, 49051,
 * 55928 (Play button) via the minified export keys preserved below
 * (S2/gi/hy/b7/WK = selectors, Qg/Oe/Hf/uP/N9 = actions, Tk = reducer).
 * triggerMcUpdate shows the "minecraft-update-available" modal and restarts the
 * app through launcherApp.restart() once the countdown hits zero.
 * Evidence: action-type strings, state field names and the modal name string.
 * Factory params kept as (e, t, n) = (module, exports, __webpack_require__).
 */
var webpackModule69448 = {
    69448: (e, t, n) => {
    "use strict";
    n.d(t, {
      b7: () => selectBlUpdatingAssets,
      hy: () => selectMcUpdatingJar,
      S2: () => selectMcSeconds,
      gi: () => selectMcInProgress,
      WK: () => selectOPUpdatingAssets,
      Tk: () => mcUpdaterReducer,
      Qg: () => triggerMcUpdate,
      N9: () => setBLUpdatingAfterJar,
      Hf: () => setBlUpdatingAssets,
      Oe: () => setMcUpdatingJar,
      uP: () => setOPUpdatingAssets,
    });
    var storeModules = n(35908);
    const ACTION_MC_UPDATE_CHECK_IN_PROGRESS = "MC_UPDATE_CHECK_IN_PROGRESS",
      ACTION_MC_DECREMENT_SECONDS = "MC_DECREMENT_SECONDS",
      ACTION_MC_UPDATING_JAR = "MC_UPDATING_JAR",
      ACTION_BL_UPDATING_ASSETS = "BL_UPDATING_ASSETS",
      ACTION_OPTIFINE_UPDATING = "OPTIFINE_UPDATING",
      ACTION_UPDATE_BL_AFTER_JAR = "UPDATE_BL_AFTER_JAR",
      selectMcSeconds = (state) => state.minecraftUpdater.mcSeconds,
      selectMcInProgress = (state) => state.minecraftUpdater.mcInProgress,
      selectMcUpdatingJar = (state) => state.minecraftUpdater.mcUpdatingJar,
      selectBlUpdatingAssets = (state) => state.minecraftUpdater.blUpdatingAssets,
      selectOPUpdatingAssets = (state) => state.minecraftUpdater.OPUpdatingAssets,
      { showModal: showModal, hideModal: hideModal, getCurrentModal: getCurrentModal } = storeModules.modalModule,
      startMcUpdateCountdown = () => (dispatch, getState) => {
        "minecraft-update-available" !== getCurrentModal(getState()) && dispatch(showModal("minecraft-update-available"));
        const n = setInterval(() => {
          (dispatch({ type: ACTION_MC_DECREMENT_SECONDS, payload: {} }),
            0 === selectMcSeconds(getState()) && (clearInterval(n), launcherApp && launcherApp.restart()));
        }, 1e3);
      },
      triggerMcUpdate = () => (dispatch, getState) => {
        var n;
        selectMcInProgress(getState()) ||
          (dispatch(
            ((n = !0),
            (setStateAction) => {
              setStateAction({ type: ACTION_MC_UPDATE_CHECK_IN_PROGRESS, payload: { mcInProgress: n } });
            }),
          ),
          dispatch(startMcUpdateCountdown()));
      },
      setMcUpdatingJar = (value) => (dispatch) => {
        dispatch({ type: ACTION_MC_UPDATING_JAR, payload: { mcUpdatingJar: value } });
      },
      setBlUpdatingAssets = (value) => (dispatch) => {
        dispatch({ type: ACTION_BL_UPDATING_ASSETS, payload: { blUpdatingAssets: value } });
      },
      setOPUpdatingAssets = (value) => (dispatch) => {
        dispatch({ type: ACTION_OPTIFINE_UPDATING, payload: { OPUpdatingAssets: value } });
      },
      setBLUpdatingAfterJar = (value) => (dispatch) => {
        dispatch({ type: ACTION_UPDATE_BL_AFTER_JAR, payload: { BLUpdatingAfterJar: value } });
      },
      initialState = {
        mcInProgress: !1,
        mcSeconds: 10,
        mcUpdatingJar: !1,
        blUpdatingAssets: !1,
        OPUpdatingAssets: !1,
      },
      mcUpdaterReducer = function () {
        let state = arguments.length > 0 && void 0 !== arguments[0] ? arguments[0] : initialState,
          action = arguments.length > 1 ? arguments[1] : void 0;
        switch (action.type) {
          case ACTION_MC_DECREMENT_SECONDS:
            return { ...state, mcSeconds: e.mcSeconds - 1 };
          case ACTION_MC_UPDATE_CHECK_IN_PROGRESS:
            return { ...state, mcInProgress: action.payload.mcInProgress };
          case ACTION_MC_UPDATING_JAR:
            return { ...state, mcUpdatingJar: action.payload.mcUpdatingJar };
          case ACTION_BL_UPDATING_ASSETS:
            return { ...state, blUpdatingAssets: action.payload.blUpdatingAssets };
          case ACTION_OPTIFINE_UPDATING:
            return { ...state, OPUpdatingAssets: action.payload.OPUpdatingAssets };
          case ACTION_UPDATE_BL_AFTER_JAR:
            return { ...state, BLUpdatingAfterJar: action.payload.BLUpdatingAfterJar };
          default:
            return state;
        }
      };
  },
};
