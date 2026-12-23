/**
 * Jar-update controller for the reconstructed renderer.
 *
 * Evidence: recovered module 65094 - jar-update controller (recovered/
 * renderer/modules/65094-jar-update-controller.js). Signatures and data
 * shapes below are the recovered ones:
 * - checkForJarUpdates(uuid, mcVersion, betaJar, testJar, blcVersionNumber,
 *   optifine, dataCallback, doneCallback) -> invokeLaunchAppMethod(
 *   "checkForJarUpdates", uuid || "", mcVersion, betaJar, testJar,
 *   blcVersionNumber, optifine, dataCallback, doneCallback).
 * - The data callback receives JSON event strings {type, extra_data, ...};
 *   type IS the patcher state (module 34205 tables); extra_data.fileName
 *   carries the patched file name (default "BLClient.jar"). Each event is
 *   translated through the modal message table extracted from the same
 *   module (jar-progress-messages.js) and emitted to the subscribers as
 *   (message, patcherState, fileName) - the contract the jar-patcher modal
 *   (62186) registers via the progress/reset listener setters.
 * - The done callback routes integer result codes: 0 = success (emits
 *   "Update done." at the updateDone state first); -23/-29 -> Qg modal,
 *   -25/-33/-34 -> ui modal, -9/-13/-26 -> Xk modal, -27 -> mcUpdaterSlice
 *   countdown, -31 -> beta-access modal, -32 -> offline-mode modal, -36 ->
 *   silent; default -> Qg error. The Qg/ui/Xk modal families and the
 *   errorCodes.Dn/u6/rh/k7/g2/VK/si message constants come from unrecovered
 *   modules (59063/50188) and stay unresolved here; the controller reports
 *   the code to the error subscriber instead of inventing their texts.
 * - checkForBackgroundJarUpdates(uuid, versions[]) filters versions
 *   launched within the last 30 days (2592e6 ms) from jsonStorage key
 *   recently_used_versions (skipped when
 *   client_background_patching_behaviour is "off" or "pauseWhilePlaying").
 * - cancelBackgroundPatching comes from recovered module 75097.
 */
import { createBridge } from './bridge.js';
import { jarProgressMessages } from './jar-progress-messages.js';

export const DEFAULT_PATCHED_FILE = 'BLClient.jar';
export const BACKGROUND_WINDOW_MS = 2592e6;
export const RECENTLY_USED_VERSIONS_KEY = 'recently_used_versions';
export const BACKGROUND_PATCHING_BEHAVIOUR_KEY = 'client_background_patching_behaviour';

/** Result codes routed by the recovered done callback. */
export const JAR_UPDATE_RESULT = {
  SUCCESS: 0,
  SILENT: -36,
};

/** Substitute the {token} placeholders exactly like the i18n provider. */
export const formatProgressMessage = (template, event, fileName) =>
  template
    .replace(/\{percent\}\{\/percent\}/g, String(event.percent ?? ''))
    .replace(/\{name\}\{\/name\}/g, String(event.name ?? ''))
    .replace(/\{bytesPerSecond\}\{\/bytesPerSecond\}/g, String(event.bytesPerSecond ?? ''))
    .replace(/\{fileName\}\{\/fileName\}/g, String(fileName ?? ''));

export const createJarUpdateController = (bridge = createBridge(), storage = null) => {
  const progressSubscribers = new Set();
  const resetSubscribers = new Set();
  const errorSubscribers = new Set();
  let active = false;

  const fileNameOf = (event) => (event.extra_data && event.extra_data.fileName) || DEFAULT_PATCHED_FILE;

  /** Translate one JSON event string into the modal listener call. */
  const handleDataEvent = (jsonString) => {
    let event;
    try {
      event = JSON.parse(jsonString);
    } catch (error) {
      window.launcherApp.logger.error('error with jar progress callback', error);
      return;
    }
    const patcherState = event.type;
    const fileName = fileNameOf(event);
    const template = jarProgressMessages[patcherState];
    if (template) {
      const message = formatProgressMessage(template, event, fileName);
      for (const subscriber of progressSubscribers) subscriber(message, patcherState, fileName);
    }
  };

  /** Route the integer result code per the recovered done callback. */
  const handleDone = (onSuccess) => (result) => {
    for (const subscriber of progressSubscribers) {
      subscriber('Update done.', 'updateDone', DEFAULT_PATCHED_FILE);
    }
    if (result === JAR_UPDATE_RESULT.SUCCESS) {
      if (onSuccess) onSuccess();
      return;
    }
    if (result === JAR_UPDATE_RESULT.SILENT) return;
    // Unresolved modal families (Qg/ui/Xk/beta-access/offline-mode); the
    // codes match the recovered switch, the texts stay unrecovered.
    for (const subscriber of errorSubscribers) subscriber(result);
  };

  const recentVersions = () => {
    if (!storage) return [];
    const used = storage.get(RECENTLY_USED_VERSIONS_KEY) || {};
    return Object.keys(used).filter(
      (version) => Date.now() - used[version] <= BACKGROUND_WINDOW_MS && version !== 'snapshots',
    );
  };

  return {
    subscribeProgress(handler) {
      progressSubscribers.add(handler);
      return () => progressSubscribers.delete(handler);
    },
    subscribeReset(handler) {
      resetSubscribers.add(handler);
      return () => resetSubscribers.delete(handler);
    },
    subscribeError(handler) {
      errorSubscribers.add(handler);
      return () => errorSubscribers.delete(handler);
    },

    isActive: () => active,

    /** Recovered signature (65094 export Ay). */
    async checkForJarUpdates({ uuid, mcVersion, betaJar, testJar, blcVersionNumber, optifine }, onSuccess) {
      active = true;
      try {
        await bridge.invokeLaunchAppMethod(
          'checkForJarUpdates',
          uuid || '',
          mcVersion,
          betaJar,
          testJar,
          blcVersionNumber,
          optifine,
          handleDataEvent,
          handleDone(onSuccess),
        );
      } finally {
        active = false;
      }
    },

    /** Recovered signature (65094 export Hm): background variant. */
    async checkForBackgroundJarUpdates(uuid) {
      const behaviour = storage && storage.get(BACKGROUND_PATCHING_BEHAVIOUR_KEY);
      if (behaviour === 'off' || behaviour === 'pauseWhilePlaying') return;
      const versions = recentVersions();
      if (!versions.length) return;
      active = true;
      try {
        await bridge.invokeLaunchAppMethod('checkForBackgroundJarUpdates', uuid, versions, 4, handleDataEvent);
      } finally {
        active = false;
      }
    },

    /** Recovered module 75097: cancel background patching. */
    async cancelBackgroundPatching() {
      await bridge.invokeLaunchAppMethod('cancelBackgroundPatching');
    },
  };
};
