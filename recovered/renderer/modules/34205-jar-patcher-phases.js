/**
 * Recovered module 34205 — jar-patcher phase definitions.
 * Source: app/static/js/main.a563641a.js (Badlion Client 4.5.12), webpack module 34205.
 *
 * Evidence:
 * - Export map `n.d(t,{C:...})` / `n.d(t,{S:...})` preserved; `C` is the UI phase
 *   table and `S` the raw patcher state table (consumed by module 62186, the
 *   jar-patcher progress modal, as `34205.S[state]` / `34205.C[phase].types`).
 * - The raw state list (54 keys) matches the state machine documented in
 *   reconnaissance/RENDERER.md ("Jar-update state machine"); the slice bounds
 *   reproduce the documented arithmetic 2+3+6+24+4+5+2+7+1 = 54.
 * - Phase labels recovered here that RENDERER.md had marked unresolved:
 *   "Download Deps", "Download Assets", "Download Patch", "Update Files",
 *   "Update Done". The `patchFiles` phase carries `repeated: 3`, a multiplier
 *   applied by the progress modal once per already-processed file.
 *
 * Provenance: manually de-minified. String literals, the slice boundaries and
 * control flow are unchanged; identifier names are evidence-based, `m_` marks
 * names that could not be verified.
 */
var webpackModule34205 = {
  34205: (e, t, n) => {
    "use strict";
    n.d(t, { C: () => patcherPhases, S: () => stateToPhase });
    var i18n = n(38516); // i18n provider: `.t()` translates (jed-style message domain)
    const stateToPhase = {
      baseCheck: "baseCheck",
      cancellingBackgroundPatching: "baseCheck",
      hashMojangJarHashProgress: "checkingVersion",
      jarHashProgress: "checkingVersion",
      checkTargetJarHashProgress: "checkingVersion",
      contactingPatchingServer: "prepareForUpdate",
      readingPatchData: "prepareForUpdate",
      checkingJSON: "prepareForUpdate",
      creatingDirectory: "prepareForUpdate",
      creatingPatchingDirectory: "prepareForUpdate",
      writingJsonFile: "prepareForUpdate",
      scanningBadlionAssets: "badlionAssets",
      readingBadlionAssetsJson: "badlionAssets",
      downloadBadlionAssetsJson: "badlionAssets",
      downloadBadlionAssetsJsonDownloadReceiveRate: "badlionAssets",
      downloadBadlionAssetsJsonDownloadPercentComplete: "badlionAssets",
      readingCache: "badlionAssets",
      loadingCache: "badlionAssets",
      cleanupOldFiles: "badlionAssets",
      checkingCache: "badlionAssets",
      downloadBadlionAssets: "badlionAssets",
      downloadBadlionAssetsDownloadReceiveRate: "badlionAssets",
      downloadBadlionAssetsDownloadPercentComplete: "badlionAssets",
      downloadBadlionAssetsZipDownloadReceiveRate: "badlionAssets",
      downloadBadlionAssetsZipDownloadPercentComplete: "badlionAssets",
      downloadBadlionAssetPatch: "badlionAssets",
      downloadBadlionAssetPatchDownloadReceiveRate: "badlionAssets",
      downloadBadlionAssetPatchDownloadPercentComplete: "badlionAssets",
      patchBadlionAssetFile: "badlionAssets",
      unzipBadlionAssetsPercentComplete: "badlionAssets",
      deletingBadlionAssetsZipFile: "badlionAssets",
      downloadIndividualBadlionAssets: "badlionAssets",
      buildingCache: "badlionAssets",
      buildCache: "badlionAssets",
      writingCache: "badlionAssets",
      parsingDependencies: "downloadMcDependencies",
      dependencyDownloadReceiveRate: "downloadMcDependencies",
      dependencyDownloadPercentComplete: "downloadMcDependencies",
      checkNativeDependency: "downloadMcDependencies",
      assetsDownloadReceiveRate: "downloadGameAssets",
      assetsDownloadPercentComplete: "downloadGameAssets",
      parsingAssets: "downloadGameAssets",
      checkAssets: "downloadGameAssets",
      downloadAssets: "downloadGameAssets",
      patchDownloadDownloadReceiveRate: "downloadPatch",
      patchDownloadDownloadPercentComplete: "downloadPatch",
      patchDataProgress: "patchFiles",
      loadOriginalJarProgress: "patchFiles",
      patchFilesProgress: "patchFiles",
      copyJarProgress: "patchFiles",
      addFilesProgress: "patchFiles",
      verifyJar: "patchFiles",
      writeJarPercentComplete: "patchFiles",
      updateDone: "completed",
    };
    const stateKeys = Object.keys(stateToPhase);
    const patcherPhases = {
      baseCheck: { label: i18n.A.t("Base Check"), types: stateKeys.slice(0, 2) },
      checkingVersion: { label: i18n.A.t("Version Check"), types: stateKeys.slice(2, 5) },
      prepareForUpdate: { label: i18n.A.t("Prepare Update"), types: stateKeys.slice(5, 11) },
      badlionAssets: { label: i18n.A.t("Badlion Assets"), types: stateKeys.slice(11, 35) },
      downloadMcDependencies: { label: i18n.A.t("Download Deps"), types: stateKeys.slice(35, 39) },
      downloadGameAssets: { label: i18n.A.t("Download Assets"), types: stateKeys.slice(39, 44) },
      downloadPatch: { label: i18n.A.t("Download Patch"), types: stateKeys.slice(44, 46) },
      patchFiles: { label: i18n.A.t("Update Files"), types: stateKeys.slice(46, 53), repeated: 3 },
      completed: { label: i18n.A.t("Update Done"), types: stateKeys.slice(53, 54) },
    };
  },
};
