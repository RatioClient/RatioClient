"use strict";
// Fork entry for the native-core host child. The launcher main process
// forks this file (reconstructed/launcher/src/native-client.ts currently
// forks its own src/child-process.js; wiring this module in means pointing
// that fork at this package's dist/src/child.js).
Object.defineProperty(exports, "__esModule", { value: true });
const host_1 = require("./host");
(0, host_1.runChildHost)();
//# sourceMappingURL=child.js.map