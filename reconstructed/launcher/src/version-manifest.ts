// Version manifest parsing and available-version selection, recovered from
// the 4.5.12 renderer bundle (app/static/js/main.a563641a.js).
//
// The manifest request itself never leaves launcher.node: no JS bundle fetches
// or caches the raw manifest. The renderer receives the finished list through
// getAvailableVersions (a versionservice gRPC GetMinecraftClientVersionsRequest
// on the native side, see src/native-bridge.ts) and caches only user-derived
// state (recently used versions, selected version). This module reconstructs
// the renderer-visible parse/selection/cache logic with the exact literal
// constants.
//
// Evidence (module + offset in main.a563641a.js):
// - module 34380 (offset 1994630): getAvailableVersions callback parses
//   JSON and reads `.versions`; each entry carries {version, buildType,
//   latest, displayName}; build types TEST/TEST3 need isTester, INSIDER/
//   INSIDER3 need isInsider, PRODUCTION/PRODUCTION3/PRODUCTION4 are public;
//   list is deduplicated by version string; the last entry with latest=true
//   wins; legacy versions render with an "(legacy)" label
// - module 56492 (offset 2036515): default Minecraft version "1.8.9"
// - module 10194 (offset 1826985): blcVersionNumber enum {BLC2:2, BLC3:3,
//   BLC4:4}; the standard launch path hardcodes BLC4
// - module 65094 S (offset 12571): background patch selection — versions
//   launched within the last 30 days (2592e6 ms) excluding the "snapshots"
//   pseudo-key, plus every letter version when "snapshots" was recently used
// - module ~1669774 (offset 1669774): recently-used touch — letter versions
//   are grouped under the single "snapshots" key; totalTimePlayed accumulates
//   in seconds at 2-decimal precision
// - module 34380 prune loop: recently-used keys missing from the response
//   (except "snapshots") are deleted; the storage write only happens when
//   something was actually removed

export interface MinecraftVersionEntry {
  version: string;
  buildType: string;
  latest?: boolean;
  displayName?: string;
}

export const DEFAULT_MINECRAFT_VERSION = '1.8.9';

export const BLC_VERSION_NUMBER = {
  BLC2: 2,
  BLC3: 3,
  BLC4: 4,
} as const;

export type BlcVersionNumber = (typeof BLC_VERSION_NUMBER)[keyof typeof BLC_VERSION_NUMBER];

// Standard launch path: launcherApp blcVersionNumber defaults to BLC4
// (module 34380 launch wrapper `l=f.Q.BLC4`, offset ~1652755; module 73952
// falls back to a.Q.BLC4 when the launch payload omits it).
export const DEFAULT_BLC_VERSION_NUMBER: BlcVersionNumber = BLC_VERSION_NUMBER.BLC4;

// Versions rendered as "{version} (legacy)" in the version dropdown
// (module 34380).
export const LEGACY_VERSION_PATTERN = /^(1.7.10|1.14.4|1.15.2|1.16.4|1.20.2|1.20.6|1.19.2|1.20)$/;

// Pseudo-key under which letter (snapshot) versions are grouped in
// recently_used_versions (modules 65094 and ~1669774).
export const SNAPSHOT_KEY = 'snapshots';

// Background patching window: versions launched within the last 30 days are
// kept up to date (module 65094 S: `Date.now()-t<=2592e6`).
export const RECENT_USE_WINDOW_MS = 2592e6;

export interface RecentlyUsedVersionEntry {
  lastTimeLaunched: number;
  totalTimePlayed: number;
}

export type RecentlyUsedVersions = Record<string, RecentlyUsedVersionEntry>;

// Mirrors `JSON.parse(e).versions` in the getAvailableVersions callback.
// Invalid JSON throws exactly like JSON.parse; a response without a versions
// array yields [] (the original dispatched undefined into the store).
export function parseAvailableVersionsResponse(raw: string): MinecraftVersionEntry[] {
  const parsed = JSON.parse(raw) as { versions?: MinecraftVersionEntry[] };
  return parsed.versions ?? [];
}

// Letter versions are treated as snapshots throughout the bundle
// (`/[a-zA-Z]/.test(version)`, modules 65094 and ~1669774).
export function isSnapshotVersion(version: string): boolean {
  return /[a-zA-Z]/.test(version);
}

export interface VersionVisibility {
  isTester: boolean;
  isInsider: boolean;
}

function buildTypeVisible(buildType: string, access: VersionVisibility): boolean {
  if (buildType === 'TEST' || buildType === 'TEST3') return access.isTester;
  if (buildType === 'INSIDER' || buildType === 'INSIDER3') return access.isInsider;
  return buildType === 'PRODUCTION' || buildType === 'PRODUCTION3' || buildType === 'PRODUCTION4';
}

// Dropdown selection (module 34380): entries are filtered by build type and
// access, entries without a version string are dropped, the list is
// deduplicated by version string keeping the first occurrence, and the last
// entry with latest=true determines the "latest ({version})" entry.
export interface VisibleVersionList {
  versions: string[];
  latest: string;
}

export function selectVisibleVersions(
  entries: MinecraftVersionEntry[],
  access: VersionVisibility,
): VisibleVersionList {
  const versions: string[] = [];
  let latest = '';
  for (const entry of entries) {
    if (!entry.version || !buildTypeVisible(entry.buildType, access)) continue;
    if (!versions.includes(entry.version)) versions.push(entry.version);
    if (entry.latest === true) latest = entry.version;
  }
  return { versions, latest };
}

// Prune loop (module 34380): keys that are not in the response and are not
// "snapshots" are removed. Returns null when nothing changed (the original
// only writes back after at least one deletion).
export function pruneRecentlyUsedVersions(
  recent: RecentlyUsedVersions,
  entries: MinecraftVersionEntry[],
): RecentlyUsedVersions | null {
  const available = entries.map((entry) => entry.version);
  const keys = Object.keys(recent);
  if (keys.length === 0) return null;
  const pruned: RecentlyUsedVersions = {};
  let changed = false;
  for (const key of keys) {
    if (available.includes(key) || key === SNAPSHOT_KEY) {
      pruned[key] = recent[key];
    } else {
      changed = true;
    }
  }
  return changed ? pruned : null;
}

// Recently-used touch (module ~1669774): launching updates lastTimeLaunched
// (creating the entry with totalTimePlayed 0 when absent); stopping adds the
// elapsed seconds (2-decimal precision) to totalTimePlayed.
export function touchRecentlyUsedVersion(
  recent: RecentlyUsedVersions,
  version: string,
  launching: boolean,
  now: number,
): RecentlyUsedVersions {
  const key = isSnapshotVersion(version) ? SNAPSHOT_KEY : version;
  const next: RecentlyUsedVersions = { ...recent };
  const existing = next[key];
  if (launching) {
    if (existing) {
      next[key] = { ...existing, lastTimeLaunched: now };
    } else {
      next[key] = { lastTimeLaunched: now, totalTimePlayed: 0 };
    }
  } else if (existing) {
    const elapsedSeconds = parseFloat(((now - existing.lastTimeLaunched) / 1000).toFixed(2));
    next[key] = { ...existing, totalTimePlayed: existing.totalTimePlayed + elapsedSeconds };
  }
  return next;
}

export interface BackgroundPatchTarget {
  mcVersion: string;
  insiderBuild: boolean;
  testBuild: boolean;
  optifine: boolean;
}

// Background patch selection (module 65094 S): every recently used version
// launched within the last 30 days (excluding "snapshots"), plus every letter
// version from the response when "snapshots" is in the recently used record.
export function selectBackgroundPatchTargets(
  recent: RecentlyUsedVersions,
  entries: MinecraftVersionEntry[],
  builds: { insiderBuild: boolean; testBuild: boolean; optifine: boolean },
  now: number,
): BackgroundPatchTarget[] {
  const letterVersions = entries
    .map((entry) => entry.version)
    .filter((version) => isSnapshotVersion(version));
  const targets: BackgroundPatchTarget[] = Object.keys(recent)
    .filter(
      (key) => now - recent[key].lastTimeLaunched <= RECENT_USE_WINDOW_MS && key !== SNAPSHOT_KEY,
    )
    .map((key) => ({ mcVersion: key, ...builds }));
  if (letterVersions.length > 0 && SNAPSHOT_KEY in recent) {
    for (const version of letterVersions) {
      targets.push({ mcVersion: version, ...builds });
    }
  }
  return targets;
}
