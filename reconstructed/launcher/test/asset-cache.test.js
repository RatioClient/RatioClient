// Asset cache webserver tests (src/asset-cache.ts, background.js 1731-1754).
//
// The express app and the LRU file-cache middleware are the real shipped
// dependencies (express 4.20.0, express-asset-file-cache-middleware 1.3.0 —
// the exact versions in the 4.5.12 asar). Everything runs offline: the
// middleware's internal `require('node-fetch')` is redirected to a local
// fixture server by swapping the require-cache entry BEFORE the built
// module loads. Shipped code is never modified.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const net = require('node:net');
const os = require('node:os');
const path = require('node:path');
const http = require('node:http');

// --- node-fetch interception (must precede the dist require) -------------
const nodeFetchPath = require.resolve('node-fetch');
const realFetch = require(nodeFetchPath);
let fetchCalls = [];
let localOrigin = '';
require.cache[nodeFetchPath].exports = (url, opts) => {
  fetchCalls.push(String(url));
  const target = String(url).replace(
    'https://assets.badlion.net/client/launcher_cache/',
    `${localOrigin}/`,
  );
  return realFetch(target, opts);
};

const { createAssetCacheApp, startAssetCacheServer, ASSET_CACHE_PORT } = require('../dist/asset-cache.js');
const middleware = require('express-asset-file-cache-middleware');
const { makeAssetCachePath, encodeAssetCacheName } = middleware;

const CONTENT_TYPE = 'image/png';
const FIXTURE_BYTES = Buffer.from([0x89, 0x50, 0x4e, 0x47, 0x0d, 0x0a, 0x1a, 0x0a, 1, 2, 3, 4, 5]);

let fixtureServer;
let fixtureCalls = 0;

test.before(async () => {
  fixtureServer = http.createServer((req, res) => {
    fixtureCalls += 1;
    res.writeHead(200, { 'Content-Type': CONTENT_TYPE });
    res.end(FIXTURE_BYTES);
  });
  fixtureServer.listen(0, '127.0.0.1');
  await new Promise((resolve) => fixtureServer.once('listening', resolve));
  localOrigin = `http://127.0.0.1:${fixtureServer.address().port}`;
});

test.after(() => {
  fixtureServer?.close();
});

const listenOnEphemeral = async (app) => {
  const server = app.listen(0, '127.0.0.1');
  await new Promise((resolve) => server.once('listening', resolve));
  return server;
};

const get = (port, urlPath) =>
  new Promise((resolve, reject) => {
    const req = http.get({ host: '127.0.0.1', port, path: urlPath }, (res) => {
      const chunks = [];
      res.on('data', (c) => chunks.push(c));
      res.on('end', () => resolve({ status: res.statusCode, headers: res.headers, body: Buffer.concat(chunks) }));
    });
    req.on('error', reject);
  });

const makeLogger = () => {
  const logs = { info: [], error: [], silly: [], warn: [], verbose: [], debug: [] };
  for (const level of Object.keys(logs)) {
    logs[level] = (...args) => logs.entries.push([level, ...args]);
  }
  logs.entries = [];
  return logs;
};

test('the recovered port is PORT + 1 = 6466 (background.js:840 + 1747)', () => {
  assert.equal(ASSET_CACHE_PORT, 6466);
});

test('a cache miss fetches the recovered URL, writes the bucketed file and answers verbatim', async () => {
  const tmp = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-acache-'));
  // Runtime precondition: `<appData>/Badlion Client` already exists on a
  // real install (created outside this surface), while the shipped
  // middleware's makeDirIfNotExists uses a NON-recursive mkdirSync for the
  // deeper levels — see the fresh-root quirk test below.
  fs.mkdirSync(path.join(tmp, 'Badlion Client'));
  fetchCalls = [];
  const app = createAssetCacheApp({ appDataPath: tmp });
  const server = await listenOnEphemeral(app);
  try {
    const assetId = 'test-asset-1';
    const res = await get(server.address().port, `/assets/${assetId}`);

    // The middleware fetched exactly the recovered URL shape (1733-1735).
    assert.deepEqual(fetchCalls, [`https://assets.badlion.net/client/launcher_cache/${assetId}`]);

    // Final handler (1742-1749): Content-Type/Content-Length from
    // res.locals, body is the buffered bytes.
    assert.equal(res.status, 200);
    assert.equal(res.headers['content-type'], CONTENT_TYPE);
    assert.equal(Number(res.headers['content-length']), FIXTURE_BYTES.length);
    assert.deepEqual(res.body, FIXTURE_BYTES);

    // Shipped cache layout: cacheDir/<bucket1>/<bucket2>/<sha256>/
    // <base64("contentType:contentLength")>. The cache dir is
    // `<appData>/Badlion Client/tmp` (1738).
    const cacheDir = path.join(tmp, 'Badlion Client', 'tmp');
    const fetchUrl = `https://assets.badlion.net/client/launcher_cache/${assetId}`;
    const { dir1, dir2, dir3, path: assetCachePath } = makeAssetCachePath(cacheDir, fetchUrl);
    assert.equal(dir1, path.basename(path.dirname(path.dirname(assetCachePath))));
    const fileName = encodeAssetCacheName(CONTENT_TYPE, FIXTURE_BYTES.length);
    const filePath = path.join(assetCachePath, fileName);
    assert.ok(fs.existsSync(filePath), `expected cached file at ${filePath}`);
    assert.deepEqual(fs.readFileSync(filePath), FIXTURE_BYTES);
    assert.ok(fs.existsSync(path.join(cacheDir, dir1, dir2, dir3)));
  } finally {
    server.close();
  }
});

test('a warm cache hit answers from disk without fetching and touches the file (LRU)', async () => {
  const tmp = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-acache-'));
  fs.mkdirSync(path.join(tmp, 'Badlion Client'));
  fetchCalls = [];
  const app = createAssetCacheApp({ appDataPath: tmp });
  const server = await listenOnEphemeral(app);
  try {
    const assetId = 'hit-asset';
    assert.ok((await get(server.address().port, `/assets/${assetId}`)).status === 200);
    assert.equal(fetchCalls.length, 1, 'the miss fetches once');

    // Age the cached file, then request it again: the middleware touches
    // it for LRU eviction (index.js touch -> utimesSync) and answers from
    // disk without a second fetch.
    const cacheDir = path.join(tmp, 'Badlion Client', 'tmp');
    const { path: assetCachePath } = makeAssetCachePath(
      cacheDir,
      `https://assets.badlion.net/client/launcher_cache/${assetId}`,
    );
    const cachedFile = path.join(assetCachePath, fs.readdirSync(assetCachePath)[0]);
    const oldTime = new Date(Date.now() - 60_000);
    fs.utimesSync(cachedFile, oldTime, oldTime);

    const res = await get(server.address().port, `/assets/${assetId}`);
    assert.equal(res.status, 200);
    assert.equal(res.headers['content-type'], CONTENT_TYPE);
    assert.deepEqual(res.body, FIXTURE_BYTES);
    assert.equal(fetchCalls.length, 1, 'the hit must not fetch');
    assert.ok(fs.statSync(cachedFile).mtimeMs > oldTime.getTime(), 'the cached file was touched');
  } finally {
    server.close();
  }
});

test('distinct asset ids map onto the recovered fetchUrl prefix', async () => {
  const tmp = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-acache-'));
  fs.mkdirSync(path.join(tmp, 'Badlion Client'));
  fetchCalls = [];
  const app = createAssetCacheApp({ appDataPath: tmp });
  const server = await listenOnEphemeral(app);
  try {
    await get(server.address().port, '/assets/asset.alpha');
    await get(server.address().port, '/assets/asset.beta');
    assert.ok(fetchCalls.includes('https://assets.badlion.net/client/launcher_cache/asset.alpha'));
    assert.ok(fetchCalls.includes('https://assets.badlion.net/client/launcher_cache/asset.beta'));
  } finally {
    server.close();
  }
});

test('a fresh appData root without the Badlion Client parent answers 500 (shipped non-recursive mkdir quirk)', async () => {
  // makeDirIfNotExists (index.js 9-13) calls fs.mkdirSync(dir) without
  // recursive:true, and the bundle creates `<appData>/Badlion Client`
  // nowhere (background.js references it only at 1738). On a fresh machine
  // the first asset request therefore lands in the middleware catch with
  // ENOENT — recovered behavior, pinned here, not fixed.
  const tmp = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-acache-'));
  fetchCalls = [];
  const app = createAssetCacheApp({ appDataPath: tmp });
  const server = await listenOnEphemeral(app);
  try {
    const res = await get(server.address().port, '/assets/fresh-root');
    assert.equal(res.status, 500);
    assert.ok(res.body.includes('ENOENT'));
    assert.equal(fetchCalls.length, 0);
  } finally {
    server.close();
  }
});


test('an uncreatable cache dir answers 500 from the middleware error path without fetching', async () => {
  // The shipped catch (index.js 201-213) unlinks the failed cache path and
  // responds res.status(500).send(e.message). A FILE where the cache root
  // must be created makes the first mkdirSync throw.
  const tmp = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-acache-'));
  fs.writeFileSync(path.join(tmp, 'blocker'), 'not a directory');
  fetchCalls = [];
  const app = createAssetCacheApp({ appDataPath: path.join(tmp, 'blocker') });
  const server = await listenOnEphemeral(app);
  try {
    const res = await get(server.address().port, '/assets/blocked-asset');
    assert.equal(res.status, 500);
    assert.ok(res.body.length > 0);
    assert.equal(fetchCalls.length, 0, 'the failure happens before any fetch');
  } finally {
    server.close();
  }
});

test('LRU eviction removes entries in atime order and errors on the emptied tree (shipped quirks)', async () => {
  // Pins the shipped eviction the wiring depends on
  // (evictLeastRecentlyUsed -> findLeastRecentlyUsed -> unlink + rmdir,
  // recursing while getFolderSize(cacheDir) >= maxSize). get-folder-size
  // counts directory blocks as well as file bytes, so a byte-precise
  // threshold is filesystem-dependent; maxSize = 0 drives the recursion to
  // full eviction, which pins the LRU ORDER deterministically. When the
  // tree is empty, findLeastRecentlyUsed returns { path: '' },
  // fs.unlinkSync('') throws, and the catch logs the error — shipped
  // quirk, recovered behavior, not fixed.
  const tmp = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-acache-'));
  const cacheDir = path.join(tmp, 'cache');
  const keys = ['evict-a', 'evict-b', 'evict-c'];
  const files = keys.map((key, i) => {
    const { path: assetCachePath } = makeAssetCachePath(cacheDir, `https://example.test/${key}`);
    fs.mkdirSync(assetCachePath, { recursive: true });
    const file = path.join(assetCachePath, encodeAssetCacheName(CONTENT_TYPE, FIXTURE_BYTES.length));
    fs.writeFileSync(file, FIXTURE_BYTES);
    // a: oldest, c: newest — 'a' must be evicted first.
    const t = new Date(Date.now() - (10_000 - i * 1000));
    fs.utimesSync(file, t, t);
    return { key, file, dir: assetCachePath };
  });

  const logs = makeLogger();
  middleware.evictLeastRecentlyUsed(cacheDir, 0, logs);

  const deadline = Date.now() + 4000;
  const evicted = () => logs.entries.filter(([level, msg]) => level === 'info' && String(msg).startsWith('Evicted '));
  while (Date.now() < deadline && evicted().length < 3) {
    await new Promise((r) => setTimeout(r, 25));
  }

  const order = evicted().map(([, msg]) => String(msg));
  assert.ok(order[0].includes(files[0].file), 'the oldest entry is evicted first');
  assert.ok(order[1].includes(files[1].file), 'then the middle entry');
  assert.ok(order[2].includes(files[2].file), 'then the newest entry');
  for (const f of files) {
    assert.ok(!fs.existsSync(f.file), `${f.key} removed`);
    assert.ok(!fs.existsSync(f.dir), `${f.key} bucket dir removed`);
  }
  assert.ok(
    logs.entries.some(([level]) => level === 'error'),
    'the emptied-tree unlink("") error is logged by the shipped catch',
  );
});

test('startAssetCacheServer logs the recovered setup message and closes cleanly', async () => {
  const tmp = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-acache-'));
  fs.mkdirSync(path.join(tmp, 'Badlion Client'));
  const logs = makeLogger();
  const server = startAssetCacheServer({ appDataPath: tmp }, logs);
  try {
    assert.ok(logs.entries.some(([level, msg]) => level === 'info' && msg === 'local express server setup'));
    // The real server binds the recovered port; a request against it runs
    // the full recovered chain.
    const res = await get(ASSET_CACHE_PORT, '/assets/probe');
    assert.equal(res.status, 200);
    assert.equal(res.headers['content-type'], CONTENT_TYPE);
  } finally {
    server.close();
  }
});

test('a listen failure logs the recovered startup error (1750-1752)', async () => {
  const blocker = net.createServer();
  await new Promise((resolve) => blocker.listen(ASSET_CACHE_PORT, '0.0.0.0', resolve));
  const tmp = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-acache-'));
  const logs = makeLogger();
  const server = startAssetCacheServer({ appDataPath: tmp }, logs);
  try {
    const deadline = Date.now() + 4000;
    while (Date.now() < deadline && !logs.entries.some(([level, msg]) => level === 'error' && msg === 'local express server failed to startup')) {
      await new Promise((r) => setTimeout(r, 25));
    }
    assert.ok(
      logs.entries.some(([level, msg]) => level === 'error' && msg === 'local express server failed to startup'),
      'expected the recovered startup error log',
    );
  } finally {
    server.close();
    blocker.close();
  }
});
