// Unit tests for src/version-manifest.ts. Fixture values are copied from the
// 4.5.12 renderer bundle (app/static/js/main.a563641a.js): the version entry
// shape and build types from module 34380, the default version from module
// 56492, the BLC enum from module 10194, the 30-day window from module 65094.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const {
  parseAvailableVersionsResponse,
  selectVisibleVersions,
  pruneRecentlyUsedVersions,
  touchRecentlyUsedVersion,
  selectBackgroundPatchTargets,
  isSnapshotVersion,
  DEFAULT_MINECRAFT_VERSION,
  DEFAULT_BLC_VERSION_NUMBER,
  BLC_VERSION_NUMBER,
  LEGACY_VERSION_PATTERN,
  SNAPSHOT_KEY,
  RECENT_USE_WINDOW_MS,
} = require('../dist/version-manifest.js');

// Shape from module 34380: {version, buildType, latest, displayName}.
const FIXTURE_VERSIONS = JSON.stringify({
  versions: [
    { version: '1.8.9', buildType: 'PRODUCTION4', displayName: '1.8.9' },
    { version: '1.21.9', buildType: 'PRODUCTION', latest: true },
    { version: '1.21.10-rc1', buildType: 'TEST' },
    { version: '25w46a', buildType: 'INSIDER3' },
  ],
});

const NOW = 1_700_000_000_000;

test('default version and BLC enum match the bundle constants', () => {
  // module 56492: "1.8.9"; module 10194: {BLC2:2, BLC3:3, BLC4:4}.
  assert.equal(DEFAULT_MINECRAFT_VERSION, '1.8.9');
  assert.deepEqual(BLC_VERSION_NUMBER, { BLC2: 2, BLC3: 3, BLC4: 4 });
  assert.equal(DEFAULT_BLC_VERSION_NUMBER, 4);
  assert.equal(RECENT_USE_WINDOW_MS, 2592e6);
});

test('legacy version pattern covers the bundle list', () => {
  for (const version of ['1.7.10', '1.14.4', '1.15.2', '1.16.4', '1.20.2', '1.20.6', '1.19.2', '1.20']) {
    assert.match(version, LEGACY_VERSION_PATTERN);
  }
  assert.doesNotMatch('1.8.9', LEGACY_VERSION_PATTERN);
});

test('snapshot detection matches the bundle letter rule', () => {
  // module 65094: /[a-zA-Z]/.test(version).
  assert.equal(isSnapshotVersion('1.8.9'), false);
  assert.equal(isSnapshotVersion('25w46a'), true);
  assert.equal(isSnapshotVersion('1.21.10-rc1'), true);
});

test('parseAvailableVersionsResponse reads .versions from JSON strings', () => {
  const entries = parseAvailableVersionsResponse(FIXTURE_VERSIONS);
  assert.equal(entries.length, 4);
  assert.deepEqual(entries[0], { version: '1.8.9', buildType: 'PRODUCTION4', displayName: '1.8.9' });
  assert.throws(() => parseAvailableVersionsResponse('not json'), SyntaxError);
  assert.deepEqual(parseAvailableVersionsResponse('{}'), []);
});

test('selectVisibleVersions filters by build type and access, dedupes, last latest wins', () => {
  const entries = parseAvailableVersionsResponse(FIXTURE_VERSIONS);
  // Production only for a non-tester/non-insider.
  assert.deepEqual(selectVisibleVersions(entries, { isTester: false, isInsider: false }), {
    versions: ['1.8.9', '1.21.9'],
    latest: '1.21.9',
  });
  // TEST/TEST3 need isTester; INSIDER/INSIDER3 need isInsider.
  assert.deepEqual(selectVisibleVersions(entries, { isTester: true, isInsider: false }), {
    versions: ['1.8.9', '1.21.9', '1.21.10-rc1'],
    latest: '1.21.9',
  });
  assert.deepEqual(selectVisibleVersions(entries, { isTester: true, isInsider: true }), {
    versions: ['1.8.9', '1.21.9', '1.21.10-rc1', '25w46a'],
    latest: '1.21.9',
  });
  // Deduplication keeps the first occurrence (module 34380).
  const dupes = [{ version: '1.8.9', buildType: 'PRODUCTION4' }, { version: '1.8.9', buildType: 'PRODUCTION' }];
  assert.deepEqual(selectVisibleVersions(dupes, { isTester: false, isInsider: false }).versions, ['1.8.9']);
});

test('pruneRecentlyUsedVersions drops unknown keys, keeps snapshots, null when clean', () => {
  const entries = parseAvailableVersionsResponse(FIXTURE_VERSIONS);
  const recent = {
    '1.8.9': { lastTimeLaunched: NOW, totalTimePlayed: 10 },
    '9.9.9': { lastTimeLaunched: NOW, totalTimePlayed: 0 },
    snapshots: { lastTimeLaunched: NOW, totalTimePlayed: 5 },
  };
  const pruned = pruneRecentlyUsedVersions(recent, entries);
  assert.deepEqual(Object.keys(pruned), ['1.8.9', 'snapshots']);
  assert.equal(pruneRecentlyUsedVersions({ '1.8.9': recent['1.8.9'] }, entries), null);
  assert.equal(pruneRecentlyUsedVersions({}, entries), null);
});

test('touchRecentlyUsedVersion groups letter versions under the snapshots key', () => {
  let recent = {};
  recent = touchRecentlyUsedVersion(recent, '1.8.9', true, NOW);
  assert.deepEqual(recent, { '1.8.9': { lastTimeLaunched: NOW, totalTimePlayed: 0 } });
  recent = touchRecentlyUsedVersion(recent, '25w46a', true, NOW);
  assert.deepEqual(recent.snapshots, { lastTimeLaunched: NOW, totalTimePlayed: 0 });
  // Relaunching preserves totalTimePlayed (module ~1669774).
  recent = touchRecentlyUsedVersion(recent, '1.8.9', true, NOW + 1000);
  assert.equal(recent['1.8.9'].totalTimePlayed, 0);
  assert.equal(recent['1.8.9'].lastTimeLaunched, NOW + 1000);
  // Stop accumulates elapsed seconds at 2-decimal precision.
  recent = touchRecentlyUsedVersion(recent, '1.8.9', false, NOW + 1500);
  assert.equal(recent['1.8.9'].totalTimePlayed, 0.5);
  // Stopping an unknown version is a no-op.
  recent = touchRecentlyUsedVersion(recent, '1.12.2', false, NOW);
  assert.equal(recent['1.12.2'], undefined);
});

test('selectBackgroundPatchTargets applies the 30-day window and snapshot bulk rule', () => {
  const entries = parseAvailableVersionsResponse(FIXTURE_VERSIONS);
  const builds = { insiderBuild: true, testBuild: false, optifine: false };
  const withinWindow = NOW - 1000;
  const outsideWindow = NOW - 2592e6 - 1000; // older than 30 days
  const recent = {
    '1.8.9': { lastTimeLaunched: withinWindow, totalTimePlayed: 0 },
    '1.12.2': { lastTimeLaunched: outsideWindow, totalTimePlayed: 0 },
  };
  const builds2 = { insiderBuild: false, testBuild: false, optifine: true };
  assert.deepEqual(selectBackgroundPatchTargets(recent, entries, builds2, NOW), [
    { mcVersion: '1.8.9', insiderBuild: false, testBuild: false, optifine: true },
  ]);
  // Letter versions are patched in bulk only when "snapshots" was used.
  const withSnapshots = { ...recent, snapshots: { lastTimeLaunched: withinWindow, totalTimePlayed: 0 } };
  assert.deepEqual(selectBackgroundPatchTargets(withSnapshots, entries, builds, NOW), [
    { mcVersion: '1.8.9', insiderBuild: true, testBuild: false, optifine: false },
    { mcVersion: '1.21.10-rc1', insiderBuild: true, testBuild: false, optifine: false },
    { mcVersion: '25w46a', insiderBuild: true, testBuild: false, optifine: false },
  ]);
});
