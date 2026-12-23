// JVM additional-args assembly, memory bounds and launcher directory
// inputs, recovered from the 4.5.12 renderer bundle
// (app/static/js/main.a563641a.js).
//
// The launcher main process does not build the JVM command line itself. The
// renderer pushes the user's settings into the native core once at startup
// and again immediately before every launch, and launcher.node
// (LaunchMinecraftWorker) assembles the final JVM arguments. Reconstructed
// here: the exact 12-argument wire shape of that push with its literal
// defaults, the memory bounds/validation the settings screen enforces, and
// the directory bootstrap fallbacks.
//
// Evidence (module + offset in main.a563641a.js):
// - module 80434 (offset 6155): window.launcherLoadAdditionalArgs startup
//   push — invokeLaunchAppMethod("setAdditionalArgs", 12 args) — followed by
//   setMinecraftDir(client_mc_path || "") and setJavaDir(client_java_path ||
//   "", () => {}). The identical 12-argument push is repeated on the settings
//   screen (module 89219 oe, offset 1692703) and before every launch
//   (modules ~1936841 and ~1972737).
// - module 44743 (offset 2058107): settings bootstrap fallbacks —
//   getMaxMemory() || 9999, getDefaultMemory() || 1024, getMinecraftDir() ||
//   client_mc_path || "", getJavaDir() || client_java_path || "",
//   getDesktopDimensions() || {width: 1200, height: 1000}, minDimensions
//   {width: 854, height: 480} (also the default resolution in the
//   setAdditionalArgs push via p.J).
// - module 89219 (offsets 1688207/1693683): memory clamp (<1024 -> 1024),
//   slider step 128, validation (integer within [1024, maxMemory]),
//   recommended-memory ladder (maxMemory >= 4000 -> 2048, >= 8000 -> 3072,
//   >= 12000 -> 4096) and setJavaDir result codes 0/-1/-2/-3/-4.
// - module 15166 (offset ~11238): byte-rate formatter.
//
// Divergence verified in the bundle: the first launch-time push (~1936841)
// forwards client_resolution_width/height raw from jsonStorage without the
// ?? fallback the other three sites apply, so the wire can carry null /
// undefined in the two resolution slots. buildSetAdditionalArgsArgs
// reproduces the sites with fallbacks; the wire-shape validator
// (src/launch-marshalling.ts) accepts both forms.

export interface AdditionalArgsSettings {
  // jsonStorage keys, in call order (module 80434):
  memory?: number | null; // client_memory (MB); truthy check, so 0 sends ""
  resolutionWidth?: number | null; // client_resolution_width
  resolutionHeight?: number | null; // client_resolution_height
  showServers?: boolean | null; // client_show_servers (nullish -> true)
  debugMode?: boolean | null; // client_debug_mode (nullish -> false)
  offlineMode?: boolean | null; // client_offline_mode (nullish -> true)
  blcLogRetention?: string | null; // client_blc_log_retention (nullish -> "forever")
  mcLogRetention?: string | null; // client_mc_log_retention (nullish -> "forever")
  backupJava?: boolean | null; // client_backup_java (nullish -> false)
  showBlcInDiscord?: boolean | null; // client_show_blc_in_discord (nullish -> true)
  enableGarbageCollector?: boolean | null; // client_enable_garbage_collector (nullish -> true)
  backgroundDownloadSpeedKb?: number | null; // client_background_download_speed (KB/s, nullish -> 100)
}

// module 44743 J / default resolution fallbacks in the setAdditionalArgs push.
export const DEFAULT_RESOLUTION = { width: 854, height: 480 } as const;

// module 44743: getDesktopDimensions() || {width: 1200, height: 1000}.
export const FALLBACK_MAX_DIMENSIONS = { width: 1200, height: 1000 } as const;

export const FALLBACK_MAX_MEMORY = 9999; // getMaxMemory() || 9999
export const FALLBACK_DEFAULT_MEMORY = 1024; // getDefaultMemory() || 1024
export const MIN_MEMORY = 1024; // settings state minMemory
export const MEMORY_SLIDER_STEP = 128; // settings slider step

export type SetAdditionalArgsArgs = [
  string, // heap arg: `-Xmx${memory}M` when client_memory is truthy, else ""
  number, // resolution width
  number, // resolution height
  boolean, // showServers
  boolean, // debugMode
  boolean, // offlineMode
  string, // blcLogRetention
  string, // mcLogRetention
  boolean, // backupJava
  boolean, // showBlcInDiscord
  boolean, // enableGarbageCollector
  number, // background download limit in bytes (1024 * KB/s)
];

// Reproduces the exact argument list of the three setAdditionalArgs call
// sites, including the three distinct nullish-coalescing patterns used there
// (truthy heap check, ?? on resolution/retention/limit, the inverted
// null->default pattern on the booleans).
export function buildSetAdditionalArgsArgs(settings: AdditionalArgsSettings): SetAdditionalArgsArgs {
  const memory = settings.memory;
  return [
    memory ? `-Xmx${memory}M` : '',
    settings.resolutionWidth ?? DEFAULT_RESOLUTION.width,
    settings.resolutionHeight ?? DEFAULT_RESOLUTION.height,
    settings.showServers ?? true,
    settings.debugMode ?? false,
    settings.offlineMode ?? true,
    settings.blcLogRetention ?? 'forever',
    settings.mcLogRetention ?? 'forever',
    settings.backupJava ?? false,
    settings.showBlcInDiscord ?? true,
    settings.enableGarbageCollector ?? true,
    1024 * (settings.backgroundDownloadSpeedKb ?? 100),
  ];
}

// Settings screen clamp (module 89219: `K=K<1024?1024:K`).
export function clampMemory(value: number): number {
  return value < MIN_MEMORY ? MIN_MEMORY : value;
}

// Settings screen validation (module 89219 ie: NaN, non-integer, above
// maxMemory or below minMemory are rejected with "The memory you entered is
// invalid.").
export function isValidMemorySetting(value: number, maxMemory: number): boolean {
  return !Number.isNaN(value) && Number.isInteger(value) && value <= maxMemory && value >= MIN_MEMORY;
}

// Recommended-memory ladder rendered next to the memory slider
// (module ~1688207: 1024, then 2048 at >=4000, 3072 at >=8000, 4096 at >=12000).
export function recommendedMemoryMB(maxMemory: number): number {
  let recommended = 1024;
  if (maxMemory >= 4e3) recommended = 2048;
  if (maxMemory >= 8e3) recommended = 3072;
  if (maxMemory >= 12e3) recommended = 4096;
  return recommended;
}

// module 15166 z: progress byte-rate formatter used in download messages.
export function formatBytesPerSec(bytesPerSec: number): string {
  if (bytesPerSec >= 1048576) return `${(bytesPerSec / 1048576).toFixed(1)}MB/s`;
  if (bytesPerSec >= 1024) return `${(bytesPerSec / 1024).toFixed(1)}KB/s`;
  return `${bytesPerSec.toFixed(1)}B/s`;
}

// setJavaDir result codes (module 89219 re). 0 clears the error, -1/-2/-3
// map to fixed messages (-3: must be at least Java 8 and point to the "bin"
// directory containing the java executable). -4 skips the error display and
// persists the empty path; its meaning was not recovered.
export const SET_JAVA_DIR_RESULTS = {
  OK: 0,
  NO_PATH: -1,
  PATH_NOT_FOUND: -2,
  INVALID_JAVA_DIR: -3,
  UNDOCUMENTED: -4,
} as const;

export interface LauncherDirInputs {
  // Values returned by the native getters (may be empty/error strings).
  nativeMinecraftDir?: string | null;
  nativeJavaDir?: string | null;
  defaultMinecraftDir?: string | null;
  defaultJavaDir?: string | null;
  // jsonStorage values (client_mc_path / client_java_path).
  storedMinecraftDir?: string | null;
  storedJavaDir?: string | null;
}

export interface LauncherDirSettings {
  minecraftDir: string;
  javaDir: string;
  defaultMinecraftDir: string;
  defaultJavaDir: string;
}

// Settings bootstrap fallback order (module 44743):
//   minecraftDir: getMinecraftDir() || client_mc_path || ""
//   javaDir:      getJavaDir()      || client_java_path || ""
//   defaultMinecraftDir / defaultJavaDir: native value || ""
export function resolveLauncherDirs(inputs: LauncherDirInputs): LauncherDirSettings {
  return {
    minecraftDir: inputs.nativeMinecraftDir || inputs.storedMinecraftDir || '',
    javaDir: inputs.nativeJavaDir || inputs.storedJavaDir || '',
    defaultMinecraftDir: inputs.defaultMinecraftDir || '',
    defaultJavaDir: inputs.defaultJavaDir || '',
  };
}
