/**
 * Jar-update state -> modal progress message table, extracted from the
 * recovered module 65094 (modal-path data callback) by
 * scripts/renderer_extract_messages.py; do not edit by hand. String
 * literals (including the interpolation tokens) are verbatim from the
 * recovered module; the i18n wrapper and the name/percent/bytesPerSecond
 * interpolation providers are resolved at runtime from the JSON event
 * payload by jar-update-controller.js, matching the original jed-style
 * message arguments ({percent: () => event.percent, ...}).
 *
 * 55 of 54 patcher states carry modal messages; the remaining
 * states either reuse another state's message or are
 * background-indicator-only (assetsUpdateFound dispatches only).
 */
export const jarProgressMessages = {
    "addFilesProgress": "Building {fileName}{/fileName} {percent}{/percent}%...",
    "assetsDownloadPercentComplete": "Downloading {name}{/name}: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "assetsDownloadReceiveRate": "Downloading {name}{/name}: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "buildCache": "Building assets cache for faster startup time {percent}{/percent}%...",
    "buildingCache": "Building assets cache for faster startup time...",
    "cancellingBackgroundPatching": "Waiting for background patching to stop...",
    "checkAssets": "Processing Minecraft assets {percent}{/percent}%...",
    "checkBLJarHashProgress": "Hashing jar {percent}{/percent}%...",
    "checkNativeDependency": "Installing native dependencies for {name}{/name}...",
    "checkTargetJarHashProgress": "Hashing jar {percent}{/percent}%...",
    "checkingCache": "Loading Badlion assets cache {percent}{/percent}%...",
    "checkingJSON": "Loading json...",
    "cleanupOldFiles": "Cleaning assets directory...",
    "contactingPatchingServer": "Contacting patch servers...",
    "copyJarProgress": "Loading {fileName}{/fileName} files to be copied {percent}{/percent}%...",
    "creatingDirectory": "Creating output directory...",
    "creatingPatchingDirectory": "Creating output directory...",
    "deletingBadlionAssetsZipFile": "Cleaning up temporary Badlion assets files...",
    "dependencyDownloadPercentComplete": "Downloading {name}{/name}: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "dependencyDownloadReceiveRate": "Downloading {name}{/name}: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadAssets": "Downloading Minecraft assets {percent}{/percent}%...",
    "downloadBadlionAssetPatch": "Downloading Badlion asset patch: {name}{/name} {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadBadlionAssetPatchDownloadPercentComplete": "Downloading Badlion asset patch: {name}{/name} {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadBadlionAssetPatchDownloadReceiveRate": "Downloading Badlion asset patch: {name}{/name} {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadBadlionAssets": "Downloading Badlion asset file: {name}{/name} {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadBadlionAssetsDownloadPercentComplete": "Downloading Badlion asset file: {name}{/name} {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadBadlionAssetsDownloadReceiveRate": "Downloading Badlion asset file: {name}{/name} {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadBadlionAssetsJson": "Downloading Badlion assets json file: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadBadlionAssetsJsonDownloadPercentComplete": "Downloading Badlion assets json file: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadBadlionAssetsJsonDownloadReceiveRate": "Downloading Badlion assets json file: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadBadlionAssetsZipDownloadPercentComplete": "Downloading Badlion assets zip file: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadBadlionAssetsZipDownloadReceiveRate": "Downloading Badlion assets zip file: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "downloadIndividualBadlionAssets": "Downloading Badlion assets {percent}{/percent}%...",
    "hashMojangJarHashProgress": "Hashing jar {percent}{/percent}%...",
    "jarHashProgress": "Checking jar {percent}{/percent}%...",
    "loadOriginalJarProgress": "Loading {fileName}{/fileName} files to be patched {percent}{/percent}%...",
    "loadingCache": "Loading Badlion assets cache...",
    "parsingAssets": "Starting Mojang asset workers for downloading...",
    "parsingDependencies": "Parsing dependencies needed to launch Minecraft...",
    "patchBadlionAssetFile": "Patching Badlion Asset {name}{/name}",
    "patchDataProgress": "Reading {fileName}{/fileName} patch data {percent}{/percent}%...",
    "patchDownloadDownloadPercentComplete": "Downloading patch files: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "patchDownloadDownloadReceiveRate": "Downloading patch files: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
    "patchFilesProgress": "Patching {fileName}{/fileName} files {percent}{/percent}%...",
    "readingBadlionAssetsJson": "Reading Badlion assets data...",
    "readingCache": "Reading Badlion assets cache...",
    "readingPatchData": "Checking patch data...",
    "scanningBadlionAssets": "Checking Badlion assets...",
    "unzipBadlionAssetsPercentComplete": "Unzipping Badlion assets {percent}{/percent}%...",
    "unzipBadlionAssetsReceiveRate": "Unzipping Badlion assets {percent}{/percent}%...",
    "updateFound": "Applying new jar patch... this may take a few minutes. Please be patient.",
    "verifyJar": "Verifying {fileName}{/fileName}...",
    "writeJarPercentComplete": "Writing {fileName}{/fileName} {percent}{/percent}%...",
    "writingCache": "Writing Badlion assets cache to disk...",
    "writingJsonFile": "Writing json file...",
};
