/**
 * Renderer-direction broker events: minecraft_start / minecraft_stop /
 * restart_machine, recovered from the 4.5.12 bundle
 * (app/static/js/main.a563641a.js).
 *
 * Delivery: the messageBroker forward is the only path (background.js:155
 * forwards every broker message as webContents.send(obj.event, data)); the
 * preload whitelists all three channels (preload.js:83/87/88). All handlers
 * take no payload (the recovered callbacks ignore their argument).
 *
 * Evidence:
 * - Primary state pair (module 41362, offsets 1671451/1671778; guard
 *   window.electronMode && "undefined" !== typeof launcherApp):
 *   minecraft_start -> set running true, dispatch the M.RC(!1) redux action,
 *   logger.silly("Handling event minecraft_start"), dispatch M.hu(), then
 *   jsonStorage.get("client_minimize_mc_running") &&
 *   (logger.silly("Sending window hide since the user opted in"),
 *   ipcBridge.invoke("main-window-hide")).
 *   minecraft_stop -> set running false, dispatch M.RC(!1),
 *   logger.silly("Handling event minecraft_stop"), dispatch M.Vw(), then
 *   client_minimize_mc_running && (logger.silly("Sending window show since
 *   the user opted in"), ipcBridge.invoke("main-window-show")) and
 *   client_close_mc_quit && (logger.silly("Closing client since MC is done
 *   now and user doesn't like our launcher"),
 *   ipcBridge.invoke("kill-application")). The M.* dispatches are recovered
 *   as of round 2 via module 81839: M.hu() = MINECRAFT_START
 *   {processStatus: RUNNING}, M.Vw() = MINECRAFT_STOP {processStatus: IDLE}
 *   and M.RC(e) = LAUNCH_CANCELLED {stopLaunch: e}; the controller forwards
 *   these recovered action objects through the injectable dispatch.
 * - Second registration pair (module 10194, the launcher banner component,
 *   offset 1828289; guard window.electronMode): minecraft_start ->
 *   G() (pause the current banner <video> element), minecraft_stop ->
 *   I && X() where I is jsonStorage.get("launcher_play_animation") and X()
 *   plays it. The video elements are constructed by the 10194 banner
 *   component itself (offsets 1831105 fallback pair, 1833205 carousel map;
 *   recovered as of round 3 in src/banner.js) — ui-kit 82998 is only the
 *   kit re-export barrel — so the hook here keeps the play/pause target
 *   injectable and defaults to a call recorder.
 * - restart_machine (module 98285, offsets 1998919/2000349):
 *   launcherApp.ipcBridge.receive("restart_machine", () =>
 *   dispatch(showModal("restart-machine-modal-update"))); the modal family
 *   (previously stubbed in src/updater-modals.js with unrecovered strings,
 *   now recovered) has two variants sharing the confirm action
 *   n = () => { hideModal(name), launcherApp &&
 *   invokeLaunchAppMethod("restartMachine", (() => {})) }:
 *   "restart-machine-modal-update": title t("Computer Restart Required"),
 *   alert t("Badlion Client Anticheat just received an update that requires
 *   you to restart your computer to play on BAC enabled servers."),
 *   body t("Would you like to restart now or later?"), buttons gray
 *   t("Later") (hide) and yellow t("Restart Now") (confirm).
 *   "restart-machine-modal-uninstall": same title/body, alert t("Badlion
 *   Client Anticheat has been uninstalled from your computer, but it
 *   requires a restart to complete the process."); its Later button also
 *   persists jsonStorage.set("bac-uninstall-initiated", !0).
 *   The t("Restart Required") title used by the previous stub belongs to
 *   error-modal-restart (module 15041, offset 1750774), not this family.
 *
 * Chat window: none of these handlers exist in the chat bundle
 * (main.ce9e20dd.js contains zero registrations for the three events), so
 * this module is included in the app bundle only.
 */
import { createBridge } from './bridge.js';

/** Verbatim launcherApp.logger.silly messages of the 41362 handlers. */
export const MINECRAFT_EVENT_LOG_MESSAGES = {
  start: 'Handling event minecraft_start',
  stop: 'Handling event minecraft_stop',
  hide: 'Sending window hide since the user opted in',
  show: 'Sending window show since the user opted in',
  quit: "Closing client since MC is done now and user doesn't like our launcher",
};

/** jsonStorage keys the 41362 handlers read. */
export const MINIMIZE_MC_RUNNING_KEY = 'client_minimize_mc_running';
export const CLOSE_MC_QUIT_KEY = 'client_close_mc_quit';
export const PLAY_ANIMATION_KEY = 'launcher_play_animation';

/**
 * Presence/status state (module 81839): the recovered $4 enum, action types
 * and the creators used by the 41362 handlers (RC/hu/Vw) and the
 * quick-launch launch flow (nV). Reducer default:
 * {processStatus: IDLE, stopLaunch: false, ...}.
 */
export const LAUNCHER_STATUS = { IDLE: 'IDLE', PATCHING: 'PATCHING', LAUNCHING: 'LAUNCHING', RUNNING: 'RUNNING' };

export const MINECRAFT_ACTION_TYPES = {
  patchingStart: 'MINECRAFT_PATCHING_START',
  patchingFailed: 'MINECRAFT_PATCHING_FAILED',
  launching: 'MINECRAFT_LAUNCHING',
  start: 'MINECRAFT_START',
  stop: 'MINECRAFT_STOP',
  launchCancelled: 'LAUNCH_CANCELLED',
  backgroundPatchingStart: 'MINECRAFT_BG_PATCHING_START',
  backgroundPatchingEnd: 'MINECRAFT_BG_PATCHING_END',
  backgroundPatchingError: 'MINECRAFT_BG_PATCHING_ERROR',
  backgroundPatchingSuccess: 'MINECRAFT_BG_PATCHING_SUCCESS',
  versionBeingPatched: 'MINECRAFT_VERSION_BEING_PATCHED',
};

export const presenceActions = {
  // M.RC(e): LAUNCH_CANCELLED {stopLaunch: e}
  launchCancelled: (stopLaunch) => ({ type: MINECRAFT_ACTION_TYPES.launchCancelled, payload: { stopLaunch } }),
  // M.hu(): MINECRAFT_START {processStatus: RUNNING}
  minecraftStart: () => ({ type: MINECRAFT_ACTION_TYPES.start, payload: { processStatus: LAUNCHER_STATUS.RUNNING } }),
  // M.Vw(): MINECRAFT_STOP {processStatus: IDLE}
  minecraftStop: () => ({ type: MINECRAFT_ACTION_TYPES.stop, payload: { processStatus: LAUNCHER_STATUS.IDLE } }),
  // M.nV(): MINECRAFT_LAUNCHING {processStatus: LAUNCHING}
  launching: () => ({ type: MINECRAFT_ACTION_TYPES.launching, payload: { processStatus: LAUNCHER_STATUS.LAUNCHING } }),
};

/**
 * Primary minecraft_start/minecraft_stop handler (module 41362). storage is
 * the jsonStorage client (get); logger carries the verbatim silly messages;
 * dispatch receives the recovered 81839 action objects; onStateChange
 * receives {running} (the recovered He(!0)/He(!1) swap).
 */
export const createMinecraftStateController = ({ bridge, storage, logger = { silly: () => {} }, dispatch = () => {}, onStateChange = () => {} }) => {
  let running = false;
  const setRunning = (value) => {
    running = value;
    onStateChange({ running });
  };

  const handleStart = () => {
    setRunning(true);
    dispatch(presenceActions.launchCancelled(false));
    logger.silly(MINECRAFT_EVENT_LOG_MESSAGES.start);
    dispatch(presenceActions.minecraftStart());
    if (storage.get(MINIMIZE_MC_RUNNING_KEY)) {
      logger.silly(MINECRAFT_EVENT_LOG_MESSAGES.hide);
      bridge.invoke('main-window-hide');
    }
  };

  const handleStop = () => {
    setRunning(false);
    dispatch(presenceActions.launchCancelled(false));
    logger.silly(MINECRAFT_EVENT_LOG_MESSAGES.stop);
    dispatch(presenceActions.minecraftStop());
    if (storage.get(MINIMIZE_MC_RUNNING_KEY)) {
      logger.silly(MINECRAFT_EVENT_LOG_MESSAGES.show);
      bridge.invoke('main-window-show');
    }
    if (storage.get(CLOSE_MC_QUIT_KEY)) {
      logger.silly(MINECRAFT_EVENT_LOG_MESSAGES.quit);
      bridge.invoke('kill-application');
    }
  };

  return {
    handleStart,
    handleStop,
    isRunning: () => running,
  };
};

/**
 * Second registration pair (module 10194 banner component): the animation
 * target mirrors the recovered banner <video> pause/play calls. The
 * presence-state side effect (V === RUNNING disables and persists
 * launcher_play_animation) belongs to the unrecovered presence module and is
 * not modeled here.
 */
export const createPlayAnimationHook = ({ bridge, storage, animation = { play: () => {}, pause: () => {} } }) => {
  const handleStart = () => animation.pause();
  const handleStop = () => {
    if (storage.get(PLAY_ANIMATION_KEY)) animation.play();
  };
  return { handleStart, handleStop };
};

/** Recovered 98285 modal strings, verbatim. */
export const RESTART_MACHINE_STRINGS = {
  title: 'Computer Restart Required',
  question: 'Would you like to restart now or later?',
  updateAlert:
    'Badlion Client Anticheat just received an update that requires you to restart your computer to play on BAC enabled servers.',
  uninstallAlert:
    'Badlion Client Anticheat has been uninstalled from your computer, but it requires a restart to complete the process.',
  later: 'Later',
  restartNow: 'Restart Now',
  updateModalName: 'restart-machine-modal-update',
  uninstallModalName: 'restart-machine-modal-uninstall',
};

export const BAC_UNINSTALL_INITIATED_KEY = 'bac-uninstall-initiated';

/**
 * restart_machine modal controller (module 98285). show() mirrors
 * showModal("restart-machine-modal-update") driven by the broker event; the
 * uninstall variant is shown by the recovered anticheat uninstall flow, so
 * it is exposed for that consumer rather than wired to a broker event.
 * confirm() is the recovered n(): hideModal + invokeLaunchAppMethod(
 * "restartMachine", () => {}).
 */
export const createRestartMachineController = ({ bridge, storage, onStateChange = () => {} }) => {
  let shownModal = null;
  const setShown = (name) => {
    shownModal = name;
    onStateChange({ shownModal });
  };

  const show = (name = RESTART_MACHINE_STRINGS.updateModalName) => {
    if (name !== RESTART_MACHINE_STRINGS.updateModalName && name !== RESTART_MACHINE_STRINGS.uninstallModalName) {
      throw new Error(`restart-machine modal not in recovered module 98285: ${name}`);
    }
    setShown(name);
  };

  const hide = (name = shownModal) => {
    if (name === shownModal) setShown(null);
  };

  const confirm = () => {
    const name = shownModal;
    setShown(null);
    return bridge.invokeLaunchAppMethod('restartMachine', () => {}).then(() => name);
  };

  /** Uninstall variant's Later: hide + persist bac-uninstall-initiated. */
  const later = () => {
    if (shownModal === RESTART_MACHINE_STRINGS.uninstallModalName) {
      storage.set(BAC_UNINSTALL_INITIATED_KEY, true);
    }
    setShown(null);
  };

  return {
    show,
    hide,
    confirm,
    later,
    isShown: () => shownModal,
  };
};

/**
 * Plain-DOM rendering of the 98285 modal family. variant 'update' (default)
 * or 'uninstall'; confirm buttons carry the recovered themes
 * (gray Later, yellow Restart Now).
 */
export const mountRestartMachineModals = (root, controller) => {
  const containers = {};
  for (const variant of ['update', 'uninstall']) {
    const container = document.createElement('div');
    container.className = 'modal-overlay hidden';
    container.id = `restartMachineModal-${variant}`;

    const panel = document.createElement('div');
    panel.className = 'modal-panel';

    const title = document.createElement('h2');
    title.textContent = RESTART_MACHINE_STRINGS.title;

    const alert = document.createElement('p');
    alert.className = 'modal-alert';
    alert.textContent = variant === 'update' ? RESTART_MACHINE_STRINGS.updateAlert : RESTART_MACHINE_STRINGS.uninstallAlert;

    const question = document.createElement('p');
    question.textContent = RESTART_MACHINE_STRINGS.question;

    const laterButton = document.createElement('button');
    laterButton.textContent = RESTART_MACHINE_STRINGS.later;
    laterButton.className = 'btn btn-secondary';
    laterButton.addEventListener('click', () => {
      controller.later();
      controller.hide();
    });

    const confirmButton = document.createElement('button');
    confirmButton.textContent = RESTART_MACHINE_STRINGS.restartNow;
    confirmButton.className = 'btn btn-danger';
    confirmButton.addEventListener('click', () => {
      controller.confirm();
    });

    panel.append(title, alert, question, laterButton, confirmButton);
    container.appendChild(panel);
    root.appendChild(container);
    containers[variant] = container;
  }

  return (state) => {
    const { shownModal } = state;
    for (const [variant, container] of Object.entries(containers)) {
      const name = variant === 'update' ? RESTART_MACHINE_STRINGS.updateModalName : RESTART_MACHINE_STRINGS.uninstallModalName;
      container.classList.toggle('hidden', shownModal !== name);
    }
  };
};

/**
 * Wire the recovered mount effects into the app window: the 41362 pair
 * (guard window.electronMode && launcherApp), the 10194 pair and the 98285
 * restart_machine receive. Returns the unsubscribe function. App-window
 * only: the chat bundle registers none of these events.
 */
export const connectBrokerEvents = (bridge = createBridge(), options = {}) => {
  if (!bridge.available()) return () => {};
  const { storage, logger, animation, onRestartMachineState } = options;
  if (!storage) throw new Error('connectBrokerEvents requires the jsonStorage client');

  const minecraft = options.minecraft || createMinecraftStateController({ bridge, storage, logger, dispatch: options.dispatch, onStateChange: options.onMinecraftState });
  const animationHook = createPlayAnimationHook({ bridge, storage, animation });
  const restart = options.restartMachine || createRestartMachineController({ bridge, storage, onStateChange: onRestartMachineState });

  const unsubs = [
    // Module 41362 primary pair.
    bridge.receive('minecraft_start', () => minecraft.handleStart()),
    bridge.receive('minecraft_stop', () => minecraft.handleStop()),
    // Module 10194 second pair (two registrations exist in the bundle).
    bridge.receive('minecraft_start', () => animationHook.handleStart()),
    bridge.receive('minecraft_stop', () => animationHook.handleStop()),
    // Module 98285.
    bridge.receive('restart_machine', () => restart.show(RESTART_MACHINE_STRINGS.updateModalName)),
  ];
  return () => unsubs.forEach((unsub) => unsub());
};
