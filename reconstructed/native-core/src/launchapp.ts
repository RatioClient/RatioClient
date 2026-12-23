// launcher.node substitute module.
//
// The recovered skeleton dispatches through its own child host
// (reconstructed/launcher/src/child-process.ts), which requires
// WING_NATIVE_MODULE_PATH and indexes the exports by function name - the
// role native-modules/launcher.node filled in the original 4.5.12
// (app/child-process.js). This entry exports the JS registry as that plain
// function map: pointing WING_NATIVE_MODULE_PATH at dist/src/launchapp.js
// drives the reconstructed core through the unmodified recovered skeleton
// code path. This package's own dispatching fork entry (dist/src/child.js)
// does not depend on this file.
//
// CommonJS `export =` compiles to module.exports, which is what the
// skeleton's require() + launchApp[functionName] access expects. A Map is
// deliberately avoided: the recovered host indexes exports with [].

import { createRegistry, LaunchAppFunction } from './registry';

const registry = createRegistry();
const launchApp: Record<string, LaunchAppFunction> = Object.fromEntries(registry);

export = launchApp;
