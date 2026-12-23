// Fork entry for the native-core host child. The launcher main process
// forks this file (reconstructed/launcher/src/native-client.ts currently
// forks its own src/child-process.js; wiring this module in means pointing
// that fork at this package's dist/src/child.js).

import { runChildHost } from './host';

runChildHost();
