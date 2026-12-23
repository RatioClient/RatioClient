// Unit tests for src/jvm-args.ts. The default 12-tuple is copied from the
// bundle: with empty jsonStorage, module 80434 (window.launcherLoadAdditionalArgs)
// pushes setAdditionalArgs('', 854, 480, true, false, true, 'forever',
// 'forever', false, true, true, 102400). Customized values mirror the
// jsonStorage keys read at the same call sites.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const {
  buildSetAdditionalArgsArgs,
  clampMemory,
  isValidMemorySetting,
  recommendedMemoryMB,
  formatBytesPerSec,
  resolveLauncherDirs,
  SET_JAVA_DIR_RESULTS,
  DEFAULT_RESOLUTION,
  FALLBACK_MAX_DIMENSIONS,
  FALLBACK_MAX_MEMORY,
  FALLBACK_DEFAULT_MEMORY,
  MIN_MEMORY,
  MEMORY_SLIDER_STEP,
} = require('../dist/jvm-args.js');

test('default resolution and bounds match the bundle constants', () => {
  assert.deepEqual(DEFAULT_RESOLUTION, { width: 854, height: 480 });
  assert.deepEqual(FALLBACK_MAX_DIMENSIONS, { width: 1200, height: 1000 });
  assert.equal(FALLBACK_MAX_MEMORY, 9999);
  assert.equal(FALLBACK_DEFAULT_MEMORY, 1024);
  assert.equal(MIN_MEMORY, 1024);
  assert.equal(MEMORY_SLIDER_STEP, 128);
});

test('setAdditionalArgs defaults reproduce the empty-jsonStorage push', () => {
  // module 80434 with every jsonStorage key unset (nullish defaults).
  assert.deepEqual(buildSetAdditionalArgsArgs({}), [
    '', // client_memory unset -> no heap override
    854, // client_resolution_width unset -> minDimensions width
    480, // client_resolution_height unset -> minDimensions height
    true, // client_show_servers null -> true
    false, // client_debug_mode null -> false
    true, // client_offline_mode null -> true
    'forever', // client_blc_log_retention null -> "forever"
    'forever', // client_mc_log_retention null -> "forever"
    false, // client_backup_java null -> false
    true, // client_show_blc_in_discord null -> true
    true, // client_enable_garbage_collector null -> true
    102400, // client_background_download_speed null -> 100 KB/s * 1024
  ]);
});

test('setAdditionalArgs customized configuration mirrors the launch-click push', () => {
  // Values as stored under the client_* jsonStorage keys (module ~1936841).
  assert.deepEqual(
    buildSetAdditionalArgsArgs({
      memory: 4096,
      resolutionWidth: 1920,
      resolutionHeight: 1080,
      showServers: false,
      debugMode: true,
      offlineMode: false,
      blcLogRetention: '7days',
      mcLogRetention: '30days',
      backupJava: true,
      showBlcInDiscord: false,
      enableGarbageCollector: false,
      backgroundDownloadSpeedKb: 50,
    }),
    [
      '-Xmx4096M',
      1920,
      1080,
      false,
      true,
      false,
      '7days',
      '30days',
      true,
      false,
      false,
      51200,
    ],
  );
  // Truthy heap check: memory 0 sends "" like the bundle (`h ? \`-Xmx${h}M\` : ''`).
  assert.equal(buildSetAdditionalArgsArgs({ memory: 0 })[0], '');
  // Null booleans fall back to the same defaults as unset (?? semantics).
  const nullish = buildSetAdditionalArgsArgs({
    showServers: null,
    debugMode: null,
    offlineMode: null,
    backupJava: null,
    showBlcInDiscord: null,
    enableGarbageCollector: null,
  });
  assert.deepEqual([nullish[3], nullish[4], nullish[5], nullish[8], nullish[9], nullish[10]], [
    true,
    false,
    true,
    false,
    true,
    true,
  ]);
});

test('memory clamp, validation and recommendation ladder match the settings screen', () => {
  assert.equal(clampMemory(512), 1024); // K=K<1024?1024:K
  assert.equal(clampMemory(4096), 4096);
  assert.equal(isValidMemorySetting(4096, 9999), true);
  assert.equal(isValidMemorySetting(4095.5, 9999), false); // non-integer
  assert.equal(isValidMemorySetting(10240, 9999), false); // above maxMemory
  assert.equal(isValidMemorySetting(512, 9999), false); // below minMemory
  // module ~1688207: 1024 / >=4000: 2048 / >=8000: 3072 / >=12000: 4096.
  assert.equal(recommendedMemoryMB(1024), 1024);
  assert.equal(recommendedMemoryMB(4096), 2048);
  assert.equal(recommendedMemoryMB(8192), 3072);
  assert.equal(recommendedMemoryMB(16384), 4096);
});

test('formatBytesPerSec reproduces module 15166', () => {
  assert.equal(formatBytesPerSec(512.4), '512.4B/s');
  assert.equal(formatBytesPerSec(2048), '2.0KB/s');
  assert.equal(formatBytesPerSec(1048576), '1.0MB/s');
  assert.equal(formatBytesPerSec(1572864), '1.5MB/s');
});

test('setJavaDir result codes match the settings screen table', () => {
  assert.deepEqual(SET_JAVA_DIR_RESULTS, { OK: 0, NO_PATH: -1, PATH_NOT_FOUND: -2, INVALID_JAVA_DIR: -3, UNDOCUMENTED: -4 });
});

test('resolveLauncherDirs applies the module 44743 fallback order', () => {
  assert.deepEqual(
    resolveLauncherDirs({
      nativeMinecraftDir: 'C:\\Users\\x\\AppData\\Roaming\\.minecraft',
      nativeJavaDir: '',
      defaultMinecraftDir: 'C:\\Users\\x\\AppData\\Roaming\\.minecraft',
      defaultJavaDir: '',
      storedMinecraftDir: 'D:\\games\\.minecraft',
      storedJavaDir: 'C:\\Program Files\\Java\\bin',
    }),
    {
      minecraftDir: 'C:\\Users\\x\\AppData\\Roaming\\.minecraft',
      javaDir: 'C:\\Program Files\\Java\\bin',
      defaultMinecraftDir: 'C:\\Users\\x\\AppData\\Roaming\\.minecraft',
      defaultJavaDir: '',
    },
  );
  // Everything empty -> empty strings (|| "" tail of each fallback chain).
  assert.deepEqual(resolveLauncherDirs({}), { minecraftDir: '', javaDir: '', defaultMinecraftDir: '', defaultJavaDir: '' });
});
