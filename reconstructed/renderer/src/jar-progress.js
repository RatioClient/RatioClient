/**
 * Jar-patcher progress logic + modal for the reconstructed renderer.
 *
 * Evidence: recovered modules 62186 (progress modal) and 34205 (phase
 * tables, lifted verbatim into jar-phases.js by
 * scripts/renderer_extract_phases.py). onProgress reproduces the recovered
 * algorithm exactly: phase lookup via stateToPhase, per-phase share
 * (1 / (phaseCount - 1)), file offset ((files.length - 1) * types.length),
 * patchFiles repeated multiplier, completed sub/parent step tracking, and
 * the initial completedFiles = ["BLClient.jar"]. resetState fields are the
 * recovered ones: { message, progressBar, step, progressStep }.
 */
import { stateToPhase, patcherPhases } from './jar-phases.js';
import { createJarUpdateController } from './jar-update-controller.js';

export const initialJarProgressState = () => ({
  message: '',
  progressBar: 0,
  step: '',
  progressStep: 'baseCheck',
  completedParentSteps: [],
  completedSubSteps: [],
  completedFiles: ['BLClient.jar'],
});

/**
 * Pure reducer for one progress event; exported so tests can drive the
 * exact event sequences without a DOM.
 */
export const applyJarProgress = (state, message, patcherState, fileName) => {
  const phase = stateToPhase[patcherState];
  const subSteps = [...state.completedSubSteps];
  const parentSteps = [...state.completedParentSteps];
  const files = [...state.completedFiles];

  if (fileName && !files.includes(fileName)) {
    files.push(fileName);
    for (let i = 0; i < patcherPhases[phase].types.length; i += 1) {
      const index = subSteps.indexOf(patcherPhases[phase].types[i]);
      if (index !== -1) subSteps.splice(index, 1);
    }
  }

  let progressBar;
  if (subSteps.includes(patcherState)) {
    progressBar = state.progressBar;
  } else {
    const phaseKeys = Object.keys(patcherPhases);
    const phaseCount = phaseKeys.length - 1;
    const perPhaseShare = 1 / phaseCount;
    const phaseIndex = phaseKeys.indexOf(phase) / phaseCount;
    const repeats = patcherPhases[phase].repeated || 1;
    const types = patcherPhases[phase].types;
    const totalSteps = types.length * repeats;
    const typeIndex = types.indexOf(patcherState);
    let fileOffset = 0;
    if (files.length > 1) fileOffset = (files.length - 1) * types.length;
    progressBar = 100 * (phaseIndex + ((typeIndex + fileOffset) / totalSteps) * perPhaseShare);
  }

  if (subSteps.includes(patcherState) || subSteps.push(patcherState), !parentSteps.includes(phase)) {
    const phaseKeys = Object.keys(patcherPhases);
    for (let i = 0; i < phaseKeys.length && phaseKeys[i] !== phase; i += 1) {
      if (!parentSteps.includes(phaseKeys[i])) parentSteps.push(phaseKeys[i]);
    }
    parentSteps.push(phase);
  }

  return {
    message,
    step: patcherState,
    progressStep: phase,
    progressBar,
    completedSubSteps: subSteps,
    completedParentSteps: parentSteps,
    completedFiles: files,
  };
};

/** DOM rendering of the progress modal (mount/unmount, phase strip, cancel). */
export const mountJarProgressModal = (root, controller, onClose) => {
  const container = document.createElement('div');
  container.className = 'modal-overlay';
  container.id = 'jarPatcherModal';

  const panel = document.createElement('div');
  panel.className = 'modal-panel';

  const title = document.createElement('h2');
  title.textContent = 'Badlion Client Update';

  const message = document.createElement('p');
  message.className = 'jar-progress-message';

  const bar = document.createElement('div');
  bar.className = 'progress-track';
  const barFill = document.createElement('div');
  barFill.className = 'progress-fill';
  bar.appendChild(barFill);

  const phaseStrip = document.createElement('div');
  phaseStrip.className = 'phase-strip';
  const phaseLabels = Object.keys(patcherPhases).map((phaseKey) => {
    const cell = document.createElement('div');
    cell.className = 'phase-cell';
    cell.textContent = patcherPhases[phaseKey].label;
    phaseStrip.appendChild(cell);
    return cell;
  });

  const cancelButton = document.createElement('button');
  cancelButton.textContent = 'Cancel';
  cancelButton.className = 'btn';
  cancelButton.addEventListener('click', () => {
    // Recovered module 75097.
    controller.cancelBackgroundPatching();
  });

  const closeButton = document.createElement('button');
  closeButton.textContent = 'Close';
  closeButton.className = 'btn';
  closeButton.addEventListener('click', () => {
    unmount();
    if (onClose) onClose();
  });

  panel.append(title, message, bar, phaseStrip, cancelButton, closeButton);
  container.appendChild(panel);
  root.appendChild(container);

  let current = initialJarProgressState();

  const unsubProgress = controller.subscribeProgress((msg, patcherState, fileName) => {
    current = applyJarProgress(current, msg, patcherState, fileName);
    message.textContent = current.message;
    barFill.style.width = `${current.progressBar}%`;
    phaseLabels.forEach((cell, index) => {
      const phaseKey = Object.keys(patcherPhases)[index];
      cell.classList.toggle('done', current.completedParentSteps.includes(phaseKey));
      cell.classList.toggle('active', phaseKey === current.progressStep);
    });
  });
  const unsubReset = controller.subscribeReset(() => {
    current = initialJarProgressState();
    message.textContent = '';
    barFill.style.width = '0%';
  });

  function unmount() {
    unsubProgress();
    unsubReset();
    container.remove();
  }
  return unmount;
};
