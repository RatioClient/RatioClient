/**
 * Main-window composition for the reconstructed renderer (app entry).
 *
 * Mirrors the original single-script dual-window pattern: the window role
 * comes from the URL (app.html = main window). Composition order follows the
 * recovered evidence: title bar (17685), login flow (35943) until
 * authenticated, then the main screen with the play section (63016) and the
 * jar-patcher progress modal (62186); updater (49051), minecraft-update
 * (83245) and restart-machine (98285) modals mount hidden; the error modal
 * family (15041) listens on the whitelisted error surfaces; the boot gate
 * reports appLoaded through the 41362 call site once mounted. The
 * broker-fed error surfaces mount their own recovered handlers: the launch
 * error modal (94692), the sanity-error modal (49682) and the check-auth
 * re-poll with the legacy mc-auth-modal (13716); all three are app-window
 * only (the chat bundle contains none of these handlers).
 */
import { createBridge } from './bridge.js';
import { createStore, createJsonStorage } from './store.js';
import { installAdditionalArgsHook, reportAppLoaded } from './boot-gate.js';
import { mountTitleBar } from './titlebar.js';
import { createLoginController, mountLoginScreen } from './login-screen.js';
import { mountPlaySection, runLaunchFlow } from './play-section.js';
import { createJarUpdateController } from './jar-update-controller.js';
import { mountJarProgressModal } from './jar-progress.js';
import { createUpdaterPoller, mountUpdaterModal } from './updater-modals.js';
import { connectErrorHandler } from './error-handler.js';
import { connectLaunchErrors } from './launch-errors.js';
import { connectSanityErrors } from './sanity-errors.js';
import { connectAuthStatusWatcher } from './auth-status.js';
import { connectBrokerEvents, createRestartMachineController, mountRestartMachineModals } from './broker-events.js';
import { connectBanner } from './banner.js';
import { connectServerList } from './server-list.js';
import { connectAccounts } from './accounts.js';

/** Launch flags read from jsonStorage (63016 call sites: betaJar, testJar, optifine). */
const readLaunchFlags = (storage) => ({
  betaJar: storage.get('betaJar'),
  testJar: storage.get('testJar'),
  optifine: storage.get('optifine'),
});

export const bootstrapMainWindow = async (root, options = {}) => {
  const bridge = options.bridge || createBridge();
  const storage = options.storage || createJsonStorage(bridge);
  await storage.load();
  const store = options.store || createStore(storage.get ? { ...readLaunchFlags(storage) } : {});
  const jarUpdateController =
    options.jarUpdateController || createJarUpdateController(bridge, storage);

  installAdditionalArgsHook(bridge);
  mountTitleBar(root, bridge);
  connectErrorHandler(root, bridge);
  // Broker-fed error surfaces (94692 launcher-error, 49682 sanity-error,
  // 13716 check-auth re-poll + legacy mc-auth-modal), each wired by its own
  // recovered module. App-window only: the chat bundle contains none of
  // these handlers (main.ce9e20dd.js).
  connectLaunchErrors(root, bridge);
  connectSanityErrors(root, bridge);
  connectAuthStatusWatcher(root, bridge);

  const loginDone = options.loginDone
    ? Promise.resolve(options.loginDone)
    : new Promise((resolve) => {
        const controller = createLoginController({
          bridge,
          onAuthenticated: () => {
            screen.unmount();
            resolve(true);
          },
          onError: (message) => screen.showError(message),
        });
        const screen = mountLoginScreen(root, controller);
        controller.start();
      });

  await loginDone;

  const main = document.createElement('main');
  main.className = 'main-screen';
  root.appendChild(main);

  // Launcher banner (10194): the recovered banner component with the
  // img/video pairs, the play/pause toggle and the bundle's second
  // minecraft_start/stop receive pair. The RUNNING gates read the broker
  // controller's running flag (the 81839 processStatus equivalent).
  let minecraftRunning = false;
  const banner = connectBanner(main, {
    bridge,
    storage,
    processStatus: () => (minecraftRunning ? 'RUNNING' : 'IDLE'),
  });

  const play = mountPlaySection(main, { bridge, jarUpdateController, store });
  // Quick-launch multiplayer slots + servers.dat import (53813). Slot clicks
  // route through the same 63016 orchestrator the play button uses: the
  // recovered 40703 slot item calls c.A directly with quickLaunchServer =
  // multiplayer:<ip> / singleplayer:<folder|name>. The load gate needs the
  // core jwt selectors, which are not reconstructed yet, so the controller
  // mounts and subscribes without calling load() (the recovered
  // (t || n) && (G(), E(!1)) mount effect).
  connectServerList(main, {
    bridge,
    storage,
    uuid: store.getState().uuid,
    launcher: {
      launch: ({ uuid: launchUuid, mcVersion, quickLaunchServer }) => {
        const state = store.getState();
        return runLaunchFlow({
          bridge,
          jarUpdateController,
          jsonFlags: { betaJar: state.betaJar, testJar: state.testJar, optifine: state.optifine },
          uuid: launchUuid || state.uuid,
          mcVersion,
          quickLaunchServer,
        });
      },
    },
  });
  // Accounts surface: alt-manager dropdown (69672 getAlts on mount) and the
  // register modal (63293 profile list on mount); logout controller stays
  // unwired (its trigger lives in the unrecovered React presentation).
  connectAccounts(main, { bridge });
  mountJarProgressModal(main, jarUpdateController);
  await play.refreshVersions();

  const poller = createUpdaterPoller({ bridge, onState: render });
  const renderUpdater = mountUpdaterModal(main, poller);
  function render(state) {
    renderUpdater(state);
  }
  poller.start();

  // Broker-fed minecraft/restart-machine events (41362 primary pair, 10194
  // banner pair, 98285 restart-machine modal family). The two modal
  // variants mount hidden and render through the controller state.
  const restartMachine = createRestartMachineController({
    bridge,
    storage,
    onStateChange: (state) => renderRestartMachine(state),
  });
  const renderRestartMachine = mountRestartMachineModals(root, restartMachine);
  connectBrokerEvents(bridge, {
    storage,
    restartMachine,
    onMinecraftState: (state) => {
      minecraftRunning = state.running;
    },
  });

  reportAppLoaded(bridge);
  return { bridge, store, jarUpdateController, play, poller };
};
