// Native bridge surface, recovered from the 4.5.12 app/background.js.
//
// The main process does not require launcher.node directly: it forks a child
// process running app/child-process.js, which loads native-modules/launcher.node
// and answers RPC messages. The main side wraps the native module in a Proxy so
// every launchApp.<name>(...args) call becomes a child-process message:
//   { functionName, args, callbackId, functionsToSend }
// where functionsToSend lists arg indexes that are callback functions (marshalled
// through the child's callback mechanism). Promise resolution/rejection is tied
// to callbackId.
//
// Call sites observed in background.js (counts are occurrences in the bundle):
//
//   suicide()                x2  - native teardown used before updater install
//   sendScreenshot()         x2
//   launchBLCOnBoot()        x2  - "start on system boot" integration
//   cancelMicrosoftOAuth()   x2
//   sendStreamsMessage()     x1
//   sendAnalyticStats()      x1
//   newMicrosoftOAuth()      x1
//   microsoftOAuth()         x1  - Microsoft OAuth (login.live.com) flow driver
//   messageBroker()          x1
//
// The child process reports its load result to the main process with
// { type: 'node_child_process_load', status: 'loaded' | 'error', error }.
//
// Known launcher.node internals (from embedded type names): LaunchMinecraftWorker,
// CheckJavaWorker, SetJavaWorker, CloseMinecraftWorker, versionservice gRPC stubs
// (GetMinecraftClientVersionsRequest), mcauth (MinecraftAuth) stubs, and
// MinecraftPatcherService stubs. The JS-facing names for the launch/version paths
// are driven through messageBroker-style RPC and were not visible as static
// strings; they need runtime observation to enumerate.

export type NativeFunctionName =
  | 'suicide'
  | 'sendScreenshot'
  | 'launchBLCOnBoot'
  | 'cancelMicrosoftOAuth'
  | 'sendStreamsMessage'
  | 'sendAnalyticStats'
  | 'newMicrosoftOAuth'
  | 'microsoftOAuth'
  | 'messageBroker';

export interface NativeRpcRequest {
  functionName: string;
  args: unknown[];
  callbackId: number;
  functionsToSend: number[];
}

export interface NodeChildProcessLoadMessage {
  type: 'node_child_process_load';
  status: 'loaded' | 'error';
  error?: unknown;
}
