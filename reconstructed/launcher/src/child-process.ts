// Child process entry: hosts the native launcher core.
//
// The original 4.5.12 launcher forks a child process that requires
// native-modules/launcher.node and answers RPC messages from the main process
// (recovered from app/child-process.js). When the native module is not
// available, the child reports the load failure and exits, matching the
// original error path that leads the boot window to open the main window.

interface RpcRequest {
  functionName: string;
  args: unknown[];
  callbackId: number;
  functionsToSend: number[];
}

type NativeModule = Record<string, (...args: unknown[]) => unknown>;

const nativeModulePath = process.env.WING_NATIVE_MODULE_PATH;
let launchApp: NativeModule | null = null;

function report(message: Record<string, unknown>): void {
  if (typeof process.send === 'function') {
    process.send(message);
  }
}

try {
  if (!nativeModulePath) {
    throw new Error('WING_NATIVE_MODULE_PATH is not set');
  }
  // eslint-disable-next-line @typescript-eslint/no-var-requires
  launchApp = require(nativeModulePath) as NativeModule;
  report({ type: 'node_child_process_load', status: 'loaded' });
} catch (error) {
  report({
    type: 'node_child_process_load',
    status: 'error',
    error: error instanceof Error ? error.message : String(error),
  });
  process.exit(1);
}

process.on('message', (msg: RpcRequest) => {
  const { functionName, args, callbackId, functionsToSend } = msg;
  try {
    const func = launchApp?.[functionName];
    if (func && typeof func === 'function') {
      const callArgs = args.map((value, index) => {
        if (functionsToSend.includes(index)) {
          // Callback arguments are marshalled back to the main process.
          return (...cbArgs: unknown[]) => {
            report({ type: 'native_callback', callbackId, index, args: cbArgs });
          };
        }
        return value;
      });
      const result = func(...callArgs);
      report({ type: 'native_result', callbackId, result });
    } else {
      report({
        type: 'native_error',
        callbackId,
        error: `native function not available: ${functionName}`,
      });
    }
  } catch (error) {
    report({
      type: 'native_error',
      callbackId,
      error: error instanceof Error ? error.message : String(error),
    });
  }
});
