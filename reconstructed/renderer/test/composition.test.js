/**
 * Bundle composition tests: the app bundle must carry the broker-event,
 * server-list and accounts surfaces; the chat bundle must gain none of
 * them. Checks the build.js window lists and the generated dist bundles
 * (skipped when dist/ has not been generated yet - run npm run build).
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { existsSync, readFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';

const here = dirname(fileURLToPath(import.meta.url));
const buildScript = readFileSync(join(here, '..', 'build.js'), 'utf8');
const appBundlePath = join(here, '..', 'dist', 'renderer-app.js');
const chatBundlePath = join(here, '..', 'dist', 'chat-app.js');
const bundlesBuilt = existsSync(appBundlePath) && existsSync(chatBundlePath);

const APP_ONLY_MARKERS = [
  'createMinecraftStateController',
  'createPlayAnimationHook',
  'createRestartMachineController',
  'mountRestartMachineModals',
  'createServerListController',
  'mountServerListSection',
  'createAltsController',
  'createRegisterController',
  'createLogoutController',
  'createBannerController',
  'mountBanner',
];

const CHAT_ONLY_MARKER = 'bootstrapChatWindow';

test('build.js includes the new surfaces in the app bundle list only', () => {
  const chatListMatch = buildScript.match(/chatBundle = header\('Wing renderer - chat window bundle'\) \+ \[([^\]]*)\]/);
  assert.ok(chatListMatch, 'chat bundle list not found in build.js');
  for (const marker of ['broker-events.js', 'server-list.js', 'accounts.js', 'banner.js']) {
    assert.ok(buildScript.includes(`'${marker}'`), `app bundle list must include ${marker}`);
    assert.ok(!chatListMatch[1].includes(marker), `chat bundle list must not include ${marker}`);
  }
});

test('the built app bundle carries the new surfaces; the chat bundle gains none of them', { skip: bundlesBuilt ? false : 'dist bundles not generated yet (npm run build)' }, () => {
  const appBundle = readFileSync(appBundlePath, 'utf8');
  const chatBundle = readFileSync(chatBundlePath, 'utf8');
  for (const marker of APP_ONLY_MARKERS) {
    assert.ok(appBundle.includes(marker), `app bundle must carry ${marker}`);
    assert.ok(!chatBundle.includes(marker), `chat bundle must not carry ${marker}`);
  }
  assert.ok(chatBundle.includes(CHAT_ONLY_MARKER));
  assert.ok(appBundle.includes('bootstrapMainWindow'));
});
