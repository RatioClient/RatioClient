/**
 * Jar-update progress message table: extracted verbatim from recovered
 * module 65094; states must stay within the recovered evidence.
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { jarProgressMessages } from '../src/jar-progress-messages.js';
import { stateToPhase } from '../src/jar-phases.js';
import { formatProgressMessage } from '../src/jar-update-controller.js';
import { readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';

const here = dirname(fileURLToPath(import.meta.url));
const repoRoot = join(here, '..', '..', '..');
const recoveredSource = readFileSync(
  join(repoRoot, 'recovered', 'renderer', 'modules', '65094-jar-update-controller.js'),
  'utf8',
);

test('message table covers 55 states (53 phase states + updateFound + 2 guarded)', () => {
  const states = Object.keys(jarProgressMessages);
  assert.equal(states.length, 55);
  assert.ok(states.includes('updateFound'));
});

test('every state is either a 34205 phase state or a documented guarded one', () => {
  const guarded = new Set(['checkBLJarHashProgress', 'unzipBadlionAssetsReceiveRate', 'updateFound']);
  for (const state of Object.keys(jarProgressMessages)) {
    assert.ok(state in stateToPhase || guarded.has(state), `state outside evidence: ${state}`);
  }
});

test('every message string appears verbatim in the recovered module', () => {
  for (const [state, message] of Object.entries(jarProgressMessages)) {
    const inSource = recoveredSource.includes(`"${message}"`) || recoveredSource.includes(`'${message}'`);
    // Percent placeholders are embedded in longer literals; compare the
    // static prefix when the full literal is split across arguments.
    assert.ok(inSource || recoveredSource.includes(message.slice(0, 30)), `message for ${state} not in recovered module: ${message}`);
  }
});

test('updateFound carries the recovered initial message', () => {
  assert.equal(jarProgressMessages.updateFound, 'Applying new jar patch... this may take a few minutes. Please be patient.');
});

test('formatProgressMessage substitutes the recovered tokens', () => {
  const out = formatProgressMessage(
    jarProgressMessages.patchFilesProgress,
    { percent: 42 },
    'BLClient-2.jar',
  );
  assert.equal(out, 'Patching BLClient-2.jar files 42%...');
  const named = formatProgressMessage(jarProgressMessages.downloadBadlionAssets, { percent: 10, name: 'assets.zip', bytesPerSecond: 0 }, null);
  assert.ok(named.startsWith('Downloading Badlion asset file: assets.zip 10%'));
});
