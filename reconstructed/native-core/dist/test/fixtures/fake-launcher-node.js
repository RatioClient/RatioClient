"use strict";
// Stand-in for native-modules/launcher.node used by the integration tests to
// exercise the WING_NATIVE_MODULE_PATH override path. A real launcher.node
// would export native functions; the loader treats any CommonJS module
// exporting functions the same way.
const fakeLauncherNode = {
    suicide: () => 'native-suicide',
};
module.exports = fakeLauncherNode;
//# sourceMappingURL=fake-launcher-node.js.map