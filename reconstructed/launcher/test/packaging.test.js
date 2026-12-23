// Packaging configuration assertions against the recovered installer facts.
//
// Evidence:
// - reconnaissance/INVENTORY.md §1/§2: NSIS v3.04 self-extracting installer
//   (electron-builder NSIS layout: $PLUGINSDIR/app-64.7z payload, nsis7z/UAC
//   plugins, $R0/Uninstall <name>.exe), 197 installed files.
// - reference/asar/package.json: name "@badlion/native-desktop", version
//   4.5.12, protocols.schemes ["badlion"].
// - reference/app/resources/app-update.yml: publisherName list and
//   updaterCacheDirName "@badlionnative-desktop-updater" (the sanitized
//   package name plus "-updater", confirming the appId derivation).
// - documentation/PROGRESS.md: Electron 30.0.6 / Chrome 124.0.6367 pin;
//   app.asar carries 4,108 files.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const pkg = require('../package.json');

test('runtime pins match the recovered versions', () => {
  // Original runtime: Electron 30.0.6 (documentation/PROGRESS.md).
  assert.equal(pkg.devDependencies.electron, '30.0.6');
  assert.equal(pkg.version, '4.5.12');
  // Same major versions as the original package.json dependencies
  // (reconnaissance/INVENTORY.md §4).
  assert.equal(pkg.dependencies['electron-updater'], '6.3.0');
  assert.equal(pkg.dependencies['electron-store'], '8.0.1');
  assert.equal(pkg.dependencies['electron-log'], '4.4.8');
});

test('appId is the recovered package identifier', () => {
  // reference/asar/package.json name; corroborated by app-update.yml
  // updaterCacheDirName "@badlionnative-desktop-updater" (sanitized appId).
  assert.equal(pkg.build.appId, '@badlion/native-desktop');
});

test('product name is the reconstruction product name', () => {
  // The original PE ProductName was "Badlion Client" (INVENTORY.md §1); the
  // reconstruction ships as Wing per the launcher package identity.
  assert.equal(pkg.productName, 'Wing');
  assert.equal(pkg.build.productName, 'Wing');
});

test('packaging keeps the asar archive like the original payload', () => {
  // Original: resources/app.asar, 72,524,774 bytes, 4,108 files (INVENTORY §3/§4).
  assert.equal(pkg.build.asar, true);
});

test('installer target is NSIS', () => {
  // Original installer format: NSIS v3.04 (INVENTORY §1).
  assert.deepEqual(pkg.build.win.target, ['nsis']);
});

test('protocol scheme matches the recovered badlion:// declaration', () => {
  // reference/asar/package.json protocols: { name: "badlion", schemes: ["badlion"] }.
  assert.equal(pkg.build.protocols.length, 1);
  assert.equal(pkg.build.protocols[0].name, 'badlion');
  assert.deepEqual(pkg.build.protocols[0].schemes, ['badlion']);
});

test('publisher allow-list matches the shipped app-update.yml', () => {
  // reference/app/resources/app-update.yml publisherName, verbatim.
  assert.deepEqual(pkg.build.publisherName, [
    'ESL Gaming Online, Inc.',
    'ESL Gaming GmbH',
    'Moonsworth, LLC',
  ]);
});

test('files pattern covers the reconstructed app layout', () => {
  // Skeleton layout: compiled main/preload (dist/) and the window shells +
  // renderer bundles (resources/). The original asar layout (app/background.js,
  // static/js bundles) is documented in INVENTORY §4; the payload contents
  // differ until the renderer build output is packaged.
  assert.deepEqual(pkg.build.files, ['dist/**/*', 'resources/**/*']);
});

test('packaging scripts are declared', () => {
  // Not executed here: the sandbox has no Wine/NSIS (README "Packaging").
  assert.equal(pkg.scripts.pack, 'electron-builder --dir');
  assert.equal(pkg.scripts.dist, 'electron-builder --win nsis');
});
