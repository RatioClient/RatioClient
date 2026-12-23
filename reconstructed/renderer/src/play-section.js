/**
 * Main-screen play section for the reconstructed renderer - launch flow.
 *
 * Evidence: recovered module 63016 (launch orchestrator, export A = the
 * Play-button entry; recovered/renderer/modules/63016-launch-orchestrator.js).
 * Flow, signatures and strings below are the recovered ones:
 * - launchClient(uuid, mcVersion, setProgressMessage, quickLaunchServer):
 *   refuses to run when invokeLaunchAppMethod("isClientOpen") resolves
 *   truthy (error constant og = "Client is already open.").
 * - betaJar / testJar / optifine come from jsonStorage keys "betaJar",
 *   "testJar", "optifine"; blcVersionNumber = clientVersions.Q.BLC4.
 * - invokeLaunchAppMethod("hasOptifineInstalled", mcVersion, betaJar,
 *   testJar, blcVersionNumber, callback): result 0 = already installed.
 * - invokeLaunchAppMethod("installOptifine", mcVersion, betaJar, testJar,
 *   blcVersionNumber, progressCallback, doneCallback): the progress callback
 *   receives JSON strings with a type field (optifineDownloadPercentComplete,
 *   optifineDownloadReceiveRate, mojangJarDownload*, mojangJSONDownload*,
 *   checkingOptifineUrl, parsingOptifineWebsite, checkingVanillaVersion,
 *   installingOptifine); the done callback result 0 = installed. The i18n
 *   strings are preserved verbatim from the recovered switch.
 * - Then the jar update runs through the jar-update controller (65094) and
 *   the handover object goes to the launchClient call site (recovered
 *   module 73952 invokes launchApp.launchClient):
 *   {version, optifine, betaJar, testJar, blcVersionNumber, progress,
 *   callback, quickLaunchServer}, where progress receives JSON strings and
 *   reacts to "assetsUpdateFound" by showing the launch-message modal once.
 */
import { createBridge } from './bridge.js';
import { createJarUpdateController } from './jar-update-controller.js';

export const CLIENT_ALREADY_OPEN_ERROR = 'Client is already open.';
export const BLC_VERSION_NUMBER = 'BLC4';

export const OPTIFINE_PROGRESS_STRINGS = {
  optifineDownloadPercentComplete:
    'Downloading Optifine: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...',
  optifineDownloadReceiveRate:
    'Downloading Optifine: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...',
  mojangJarDownloadPercentComplete:
    'Downloading vanilla jar: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...',
  mojangJarDownloadReceiveRate:
    'Downloading vanilla jar: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...',
  mojangJSONDownloadPercentComplete:
    'Downloading vanilla json: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...',
  mojangJSONDownloadReceiveRate:
    'Downloading vanilla json: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...',
  checkingOptifineUrl: 'Checking the Optifine website to find the latest Badlion Client compatible Optifine version...',
  parsingOptifineWebsite: 'Parsing the Optifine website information we received...',
  checkingVanillaVersion: 'Checking if vanilla Minecraft is installed...',
  installingOptifine: 'Running Optifine installer...this may take a few minutes. Please be patient.',
};

export const OPTIFINE_INSTALLING_MESSAGE =
  'Downloading and installing optifine... this may take a few minutes. Please be patient.';

export const formatOptifineMessage = (template, event) =>
  template
    .replace(/\{percent\}\{\/percent\}/g, String(event.percent ?? 0))
    .replace(/\{bytesPerSecond\}\{\/bytesPerSecond\}/g, String(event.bytesPerSecond ?? 0));

/**
 * Pure launch orchestration (no DOM) so tests drive it with a fake bridge.
 * jsonFlags = { betaJar, testJar, optifine } read from jsonStorage; uuid is
 * the core uuid (storeModules.coreModule.getUuid call sites).
 */
export const runLaunchFlow = async ({
  bridge,
  jarUpdateController,
  jsonFlags,
  uuid,
  mcVersion,
  onProgress,
  onPhase,
  quickLaunchServer,
}) => {
  const setProgressMessage = onProgress || (() => {});

  if (await bridge.invokeLaunchAppMethod('isClientOpen')) {
    throw new Error(CLIENT_ALREADY_OPEN_ERROR);
  }

  const betaJar = Boolean(jsonFlags.betaJar);
  const testJar = Boolean(jsonFlags.testJar);
  const blcVersionNumber = BLC_VERSION_NUMBER;

  const hasOptifine = await bridge.invokeLaunchAppMethod(
    'hasOptifineInstalled',
    mcVersion,
    betaJar,
    testJar,
    blcVersionNumber,
    (result) => result,
  );
  let optifine;
  if (hasOptifine === 0) {
    optifine = jsonFlags.optifine;
  } else {
    setProgressMessage(OPTIFINE_INSTALLING_MESSAGE);
    onPhase && onPhase('installOptifine', 'start');
    optifine = await bridge.invokeLaunchAppMethod(
      'installOptifine',
      mcVersion,
      betaJar,
      testJar,
      blcVersionNumber,
      (jsonString) => {
        const event = JSON.parse(jsonString);
        const template = OPTIFINE_PROGRESS_STRINGS[event.type];
        if (template) setProgressMessage(formatOptifineMessage(template, event));
      },
      (result) => result,
    ) === 0;
  }

  // runJarUpdateAndLaunch: jar update through the 65094 controller, then the
  // launchClient handover (73952 call site).
  onPhase && onPhase('jarUpdate', 'start');
  await new Promise((resolve, reject) => {
    const unsubError = jarUpdateController.subscribeError(reject);
    jarUpdateController
      .checkForJarUpdates(
        { uuid, mcVersion, betaJar, testJar, blcVersionNumber, optifine },
        () => {
          unsubError();
          resolve();
        },
      )
      .catch((error) => {
        unsubError();
        reject(error);
      });
  });

  let assetsUpdateShown = false;
  const handover = {
    version: mcVersion,
    optifine,
    betaJar,
    testJar,
    blcVersionNumber,
    progress: (jsonString) => {
      const event = JSON.parse(jsonString);
      if (event.type === 'assetsUpdateFound' && !assetsUpdateShown) {
        assetsUpdateShown = true;
        onPhase && onPhase('assetsUpdateFound', 'launch-message');
      }
      return event;
    },
    callback: () => {},
    quickLaunchServer: quickLaunchServer || null,
  };
  onPhase && onPhase('launching', mcVersion);
  await bridge.invokeLaunchAppMethod('launchClient', handover);
  return handover;
};

/** DOM rendering of the main-screen play section. */
export const mountPlaySection = (root, { bridge, jarUpdateController, store }) => {
  const container = document.createElement('section');
  container.className = 'play-section';

  const versionSelect = document.createElement('select');
  versionSelect.className = 'version-select';
  versionSelect.id = 'versionSelect';

  const playButton = document.createElement('button');
  playButton.textContent = 'PLAY';
  playButton.className = 'btn btn-play';
  playButton.id = 'playButton';

  const statusLine = document.createElement('p');
  statusLine.className = 'play-status';

  const refreshVersions = async () => {
    const versions = await bridge.invokeLaunchAppMethod('getAvailableVersions');
    for (const entry of [].concat(versions || [])) {
      const option = document.createElement('option');
      option.value = typeof entry === 'string' ? entry : entry.version;
      option.textContent = typeof entry === 'string' ? entry : entry.version;
      versionSelect.appendChild(option);
    }
  };

  playButton.addEventListener('click', () => {
    playButton.disabled = true;
    const state = store.getState();
    runLaunchFlow({
      bridge,
      jarUpdateController,
      jsonFlags: { betaJar: state.betaJar, testJar: state.testJar, optifine: state.optifine },
      uuid: state.uuid,
      mcVersion: versionSelect.value,
      onProgress: (message) => {
        statusLine.textContent = message;
      },
      onPhase: (phase, detail) => {
        if (phase !== 'installOptifine' && phase !== 'jarUpdate') return;
        statusLine.textContent = `${phase} ${detail || ''}`.trim();
      },
      quickLaunchServer: state.quickLaunchServer,
    }).catch((error) => {
      statusLine.textContent = error.message;
      playButton.disabled = false;
    });
  });

  container.append(versionSelect, playButton, statusLine);
  root.appendChild(container);

  return { refreshVersions, playButton };
};
