/**
 * Progress math test for applyJarProgress: drive a real event sequence and
 * check the algorithm against the recovered module 62186 behaviour.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { applyJarProgress, initialJarProgressState } from '../src/jar-progress.js';
import { stateToPhase, patcherPhases } from '../src/jar-phases.js';

test('initial state mirrors the recovered resetState', () => {
  const state = initialJarProgressState();
  assert.equal(state.progressStep, 'baseCheck');
  assert.equal(state.progressBar, 0);
  assert.deepEqual(state.completedFiles, ['BLClient.jar']);
  assert.deepEqual(state.completedParentSteps, []);
  assert.deepEqual(state.completedSubSteps, []);
});

test('first event lands in baseCheck with zero progress', () => {
  const state = applyJarProgress(initialJarProgressState(), 'Reading cache', 'baseCheck', null);
  assert.equal(state.progressStep, 'baseCheck');
  assert.equal(state.progressBar, 0);
  assert.deepEqual(state.completedParentSteps, ['baseCheck']);
  assert.deepEqual(state.completedSubSteps, ['baseCheck']);
});

test('phase index divides progress (9 phases, 8 shares)', () => {
  // prepareForUpdate is phase index 2 of 8 shares: 100 * (2/8 + 0/6 * 1/8) = 25.
  const state = applyJarProgress(initialJarProgressState(), 'Contacting patching server', 'contactingPatchingServer', null);
  assert.equal(state.progressStep, 'prepareForUpdate');
  assert.ok(Math.abs(state.progressBar - 25) < 1e-9, `got ${state.progressBar}`);
});

test('repeat event on same state keeps progress but records substep once', () => {
  let state = applyJarProgress(initialJarProgressState(), 'Hashing jar', 'jarHashProgress', null);
  const first = state.progressBar;
  state = applyJarProgress(state, 'Hashing jar', 'jarHashProgress', null);
  assert.equal(state.progressBar, first);
  assert.equal(state.completedSubSteps.filter((s) => s === 'jarHashProgress').length, 1);
});

test('new file resets substeps of the phase and applies file offset', () => {
  let state = applyJarProgress(initialJarProgressState(), 'Patching', 'patchDataProgress', null);
  const base = state.progressBar;
  assert.ok(base > 0);
  // A new file name pushes into completedFiles and clears the phase substeps
  // before the progress math, but the recovered comma-operator if
  // (62186) re-adds the state afterwards - mirror that behaviour.
  state = applyJarProgress(state, 'Patching file 2', 'patchDataProgress', 'BLClient-dev.jar');
  assert.deepEqual(state.completedFiles, ['BLClient.jar', 'BLClient-dev.jar']);
  assert.ok(state.completedSubSteps.includes('patchDataProgress'));
  // fileOffset = (files.length - 1) * types.length = 7 of 21 total steps,
  // so progress advances by 100 * (7/21) * (1/8).
  const expected = 100 * (7 / 8 + (7 / 21) * (1 / 8));
  assert.ok(Math.abs(state.progressBar - expected) < 1e-9, `got ${state.progressBar} want ${expected}`);
  assert.ok(state.progressBar > base);
});

test('final updateDone event reaches the completed phase', () => {
  let state = initialJarProgressState();
  for (const step of Object.keys(stateToPhase)) {
    state = applyJarProgress(state, step, step, null);
  }
  assert.equal(state.progressStep, 'completed');
  assert.equal(state.completedParentSteps.length, Object.keys(patcherPhases).length);
});
