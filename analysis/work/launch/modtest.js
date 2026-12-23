const fs = require('fs');
const log = (...a) => fs.appendFileSync('D:/Projects/WingClient/analysis/work/launch/modtest.log', a.map(String).join(' ') + '\n');
log('start');
try {
  const m = require('D:/Badlion/Launcher/Badlion Client/native-modules/launcher.node');
  log('keys', JSON.stringify(Object.keys(m)));
  log('proto', JSON.stringify(Object.getOwnPropertyNames(Object.getPrototypeOf(m) || {})));
} catch (e) {
  log('err', e && e.stack || e);
}
log('done');
process.exit(0);
