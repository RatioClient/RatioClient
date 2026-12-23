// End-to-end test over the recovered skeleton code path.
//
// Compiles the reconstruction skeleton's own main-side client
// (reconstructed/launcher/src/native-client.ts) and child-side host
// (reconstructed/launcher/src/child-process.ts) with this package's
// TypeScript into dist/test/e2e-skeleton-build/ (gitignored), then drives
// the real NativeClient -> real recovered child host -> this package's
// launchApp module (dist/src/launchapp.js via WING_NATIVE_MODULE_PATH)
// over real Node IPC. This is the exact loading topology of the original
// 4.5.12 (background.js forks app/child-process.js, which requires
// native-modules/launcher.node); no replica client is involved.
//
// Skips when the sibling reconstructed/launcher sources are not present.

import assert from 'node:assert/strict';
import { execFileSync } from 'node:child_process';
import { EventEmitter } from 'node:events';
import { existsSync } from 'node:fs';
import { once } from 'node:events';
import * as path from 'node:path';
import { test } from 'node:test';
import { JAR_UPDATE_STATES } from '../src';

const LAUNCHER_SRC = path.join(__dirname, '..', '..', '..', 'launcher', 'src');
const SKELETON_AVAILABLE =
  existsSync(path.join(LAUNCHER_SRC, 'child-process.ts')) &&
  existsSync(path.join(LAUNCHER_SRC, 'native-client.ts'));

const BUILD_DIR = path.join(__dirname, 'e2e-skeleton-build');
const NATIVE_CLIENT_JS = path.join(BUILD_DIR, 'native-client.js');
const LAUNCHAPP_JS = path.join(__dirname, '..', 'src', 'launchapp.js');

interface SkeletonLoadResult {
  status: 'loaded' | 'error';
  error?: string;
}

// The skeleton's NativeClient extends EventEmitter; the required untyped JS
// instance satisfies this structural shape.
interface SkeletonClient extends EventEmitter {
  start(): void;
  call(name: string, ...args: unknown[]): Promise<unknown>;
  stop(): void;
}

function compileSkeleton(): void {
  const tsc = require.resolve('typescript/bin/tsc') as string;
  execFileSync(
    process.execPath,
    [
      tsc,
      path.join(LAUNCHER_SRC, 'child-process.ts'),
      path.join(LAUNCHER_SRC, 'native-client.ts'),
      '--outDir',
      BUILD_DIR,
      '--module',
      'commonjs',
      '--moduleResolution',
      'node',
      '--target',
      'ES2021',
      '--esModuleInterop',
      '--skipLibCheck',
      '--strict',
    ],
    { stdio: 'pipe' },
  );
}

// NativeClient forks path.join(__dirname, 'child-process.js') from its own
// compiled directory, so both skeleton files must sit side by side in
// BUILD_DIR. The env var is read by start() and by the forked child; it is
// cleaned up with the client.
function startSkeletonClient(after: (teardown: () => void) => void): SkeletonClient {
  const { NativeClient } = require(NATIVE_CLIENT_JS) as {
    NativeClient: new () => SkeletonClient;
  };
  process.env.WING_NATIVE_MODULE_PATH = LAUNCHAPP_JS;
  const client = new NativeClient();
  client.start();
  after(() => {
    client.stop();
    delete process.env.WING_NATIVE_MODULE_PATH;
  });
  return client;
}

test('recovered skeleton end-to-end: real NativeClient forks the recovered child host against the launchApp module', { skip: SKELETON_AVAILABLE ? false : 'reconstructed/launcher sources not present' }, async (t) => {
  compileSkeleton();
  const client = startSkeletonClient((teardown) => t.after(teardown));

  const [load] = (await once(client, 'load')) as SkeletonLoadResult[];
  // The skeleton client always sets the error field (undefined on success).
  assert.equal(load.status, 'loaded');
  assert.equal(load.error, undefined);

  // Full checkForJarUpdates walk through the recovered wire: function args
  // become null placeholders + functionsToSend in the skeleton client, the
  // recovered child host rebuilds the callback shims, the launchApp module
  // streams the 54 states, and the done callback returns over real IPC.
  const payloads: string[] = [];
  let resolveDone: (code: number) => void = () => {};
  const doneCode = new Promise<number>((resolve) => {
    resolveDone = resolve;
  });
  await client.call(
    'checkForJarUpdates',
    'account-uuid',
    3,
    'value',
    null,
    true,
    { nested: 'value' },
    (payload: string) => payloads.push(payload),
    (code: number) => resolveDone(code),
  );
  assert.equal(await doneCode, 0);

  const events = payloads.map((payload) => JSON.parse(payload) as { type: string });
  assert.equal(events[0].type, 'updateFound');
  const walked = events.slice(1).map((event) => event.type);
  assert.deepEqual(walked, JAR_UPDATE_STATES.map((state) => state.name));

  // Renderer-invoked stubs reject with the honest reconstruction message.
  await assert.rejects(client.call('getMinecraftDir'), { message: 'not reconstructed: getMinecraftDir' });

  // Unknown names still take the recovered skeleton's not-available path.
  await assert.rejects(client.call('definitelyNotARecoveredFunction'), {
    message: 'native function not available: definitelyNotARecoveredFunction',
  });
});
