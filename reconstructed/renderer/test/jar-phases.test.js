/**
 * Jar-patcher phase-table parity: the extracted tables must match the
 * recovered module 34205 exactly (54 states, 9 phases, slice arithmetic
 * 2+3+6+24+4+5+2+7+1, patchFiles repeated 3).
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { stateToPhase, patcherPhases } from '../src/jar-phases.js';
import { readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';

const here = dirname(fileURLToPath(import.meta.url));
const repoRoot = join(here, '..', '..', '..');
const recoveredSource = readFileSync(
  join(repoRoot, 'recovered', 'renderer', 'modules', '34205-jar-patcher-phases.js'),
  'utf8',
);

test('54 patcher states', () => {
  assert.equal(Object.keys(stateToPhase).length, 54);
});

test('9 UI phases with the recovered labels', () => {
  const phases = Object.keys(patcherPhases);
  assert.deepEqual(phases, [
    'baseCheck', 'checkingVersion', 'prepareForUpdate', 'badlionAssets',
    'downloadMcDependencies', 'downloadGameAssets', 'downloadPatch', 'patchFiles', 'completed',
  ]);
  const labels = phases.map((key) => patcherPhases[key].label);
  assert.deepEqual(labels, [
    'Base Check', 'Version Check', 'Prepare Update', 'Badlion Assets',
    'Download Deps', 'Download Assets', 'Download Patch', 'Update Files', 'Update Done',
  ]);
});

test('phase types slices reproduce 2+3+6+24+4+5+2+7+1', () => {
  const sizes = Object.keys(patcherPhases).map((key) => patcherPhases[key].types.length);
  assert.deepEqual(sizes, [2, 3, 6, 24, 4, 5, 2, 7, 1]);
  assert.equal(sizes.reduce((a, b) => a + b, 0), 54);
});

test('every state key of patcherPhases exists in stateToPhase', () => {
  for (const key of Object.keys(patcherPhases)) {
    for (const type of patcherPhases[key].types) {
      assert.ok(type in stateToPhase, `state ${type} missing from stateToPhase`);
    }
  }
});

test('patchFiles repeats 3 times', () => {
  assert.equal(patcherPhases.patchFiles.repeated, 3);
});

test('every extracted state string appears verbatim in the recovered module', () => {
  for (const [state, phase] of Object.entries(stateToPhase)) {
    assert.ok(recoveredSource.includes(state), `state ${state} not in recovered module`);
    assert.ok(recoveredSource.includes(phase), `phase ${phase} not in recovered module`);
  }
});
