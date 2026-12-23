// Server-list and single-player discovery tests (round 4) for src/nbt.ts
// and src/server-list.ts. The reader is pinned against the parse semantics
// of the bundle's prismarine-nbt 2.5.0 (background.js:15); when the
// reference workspace is bootstrapped (scripts/bootstrap_reference.sh), the
// differential cases additionally deep-equal the reader's output against
// the SHIPPED parser from reference/asar/node_modules (read-only, never
// committed) and skip gracefully when the corpus is absent. Handler tests
// run against real temp directories with the recovered error strings
// (background.js 1409-1457, 1483-1516, 1518-1589, 1591-1621).
const { test } = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const os = require('node:os');
const path = require('node:path');
const zlib = require('node:zlib');
const { parseNbt } = require('../dist/nbt.js');
const {
  handleGetServerListFile,
  handleGetSinglePlayerListFile,
  readLevelFile,
} = require('../dist/server-list.js');

// -- Minimal NBT writer for fixtures (test-local; mirrors the wire format
// -- the shipped parser and the reconstruction read). --

function nbtStr(value) {
  const bytes = Buffer.from(value, 'utf8');
  const len = Buffer.alloc(2);
  len.writeUInt16BE(bytes.length);
  return Buffer.concat([len, bytes]);
}

function tag(type, name, payload) {
  return Buffer.concat([Buffer.from([type]), nbtStr(name), payload]);
}

function int32(value) {
  const b = Buffer.alloc(4);
  b.writeInt32BE(value);
  return b;
}

function stringTag(name, value) {
  return tag(8, name, nbtStr(value));
}

function byteTag(name, value) {
  return tag(1, name, Buffer.from([value & 0xff]));
}

function compoundTag(name, children) {
  return tag(10, name, Buffer.concat(children.concat([Buffer.from([0])])));
}

// List items are anonymous: no name length prefix, just payloads.
function anonymousCompound(children) {
  return Buffer.concat(children.concat([Buffer.from([0])]));
}

function listTag(name, elemType, items) {
  const count = Buffer.alloc(4);
  count.writeUInt32BE(items.length);
  return Buffer.concat([Buffer.from([9]), nbtStr(name), Buffer.from([elemType]), count, ...items]);
}

function gz(data) {
  return zlib.gzipSync(data);
}

function serversDatFixture() {
  const item1 = anonymousCompound([stringTag('name', 'Server One'), stringTag('ip', 'mc.example.com:25565')]);
  const item2 = anonymousCompound([stringTag('name', 'Server Two'), stringTag('ip', '10.0.0.1')]);
  return gz(compoundTag('', [listTag('servers', 10, [item1, item2])]));
}

function levelDatFixture(name) {
  return gz(compoundTag('', [
    compoundTag('Data', [
      stringTag('LevelName', name),
      tag(3, 'GameType', int32(0)),
      tag(4, 'RandomSeed', Buffer.concat([int32(1), int32(2)])),
    ]),
  ]));
}

const ALL_TAGS_EXPECTED = {
  b: { type: 'byte', value: -2 },
  s: { type: 'short', value: -2 },
  i: { type: 'int', value: -3 },
  l: { type: 'long', value: [305419896, -1698898192] },
  f: { type: 'float', value: 1.5 },
  d: { type: 'double', value: 2.5 },
  ba: { type: 'byteArray', value: [1, 2, 3] },
  st: { type: 'string', value: 'hello' },
  ia: { type: 'intArray', value: [1, -2, 3] },
  la: { type: 'longArray', value: [[1, 2], [-1, -2]] },
  el: { type: 'list', value: { type: 'end', value: [] } },
  ls: { type: 'list', value: { type: 'string', value: ['a', 'b'] } },
  lol: { type: 'list', value: { type: 'list', value: [{ type: 'string', value: ['x'] }] } },
};

function allTagsBuffer() {
  const i16 = (v) => { const b = Buffer.alloc(2); b.writeInt16BE(v); return b; };
  const f32 = (v) => { const b = Buffer.alloc(4); b.writeFloatBE(v); return b; };
  const f64 = (v) => { const b = Buffer.alloc(8); b.writeDoubleBE(v); return b; };
  return compoundTag('root', [
    tag(1, 'b', Buffer.from([0xfe])),
    tag(2, 's', i16(-2)),
    tag(3, 'i', int32(-3)),
    tag(4, 'l', Buffer.concat([int32(0x12345678), int32(0x9abcdef0 | 0)])),
    tag(5, 'f', f32(1.5)),
    tag(6, 'd', f64(2.5)),
    tag(7, 'ba', Buffer.concat([int32(3), Buffer.from([1, 2, 3])])),
    stringTag('st', 'hello'),
    tag(11, 'ia', Buffer.concat([int32(3), int32(1), int32(-2), int32(3)])),
    tag(12, 'la', Buffer.concat([int32(2), Buffer.concat([int32(1), int32(2)]), Buffer.concat([int32(-1), int32(-2)])])),
    tag(9, 'el', Buffer.concat([Buffer.from([0]), int32(0)])),
    listTag('ls', 8, [nbtStr('a'), nbtStr('b')]),
    listTag('lol', 9, [Buffer.concat([Buffer.from([8]), int32(1), nbtStr('x')])]),
  ]);
}

function parseAsync(data) {
  return new Promise((resolve) => parseNbt(data, (error, parsed, type, metadata) => resolve({ error, parsed, type, metadata })));
}

// -- NBT reader (src/nbt.ts) --

test('nbt reader parses every tag kind into the shipped prismarine-nbt shape', async () => {
  const { error, parsed } = await parseAsync(allTagsBuffer());
  assert.equal(error, null);
  assert.equal(parsed.type, 'compound');
  assert.equal(parsed.name, 'root');
  assert.deepEqual(parsed.value, ALL_TAGS_EXPECTED);
});

test('nbt reader parses the servers.dat wire shape the renderer consumes', async () => {
  const { error, parsed } = await parseAsync(serversDatFixture());
  assert.equal(error, null);
  assert.equal(parsed.type, 'compound');
  const servers = parsed.value.servers.value.value;
  assert.equal(servers[0].ip.value, 'mc.example.com:25565');
  assert.equal(servers[0].name.value, 'Server One');
  assert.equal(servers[1].ip.value, '10.0.0.1');
});

test('nbt reader deduces gzip payloads and applies the trailing-bytes EOF rules', async () => {
  const raw = allTagsBuffer();
  const good = await parseAsync(gz(raw));
  assert.equal(good.error, null);
  assert.deepEqual(good.parsed.value, ALL_TAGS_EXPECTED);

  // Trailing 0x0A is accepted (verifyEOF quirk, shipped nbt.js).
  const withSentinel = await parseAsync(Buffer.concat([raw, Buffer.from([0x0a])]));
  assert.equal(withSentinel.error, null);
  assert.deepEqual(withSentinel.parsed.value, ALL_TAGS_EXPECTED);

  // Other trailing data fails with the shipped verifyEOF wording.
  const withGarbage = await parseAsync(Buffer.concat([raw, Buffer.from([0x99, 0x98])]));
  assert.ok(withGarbage.error instanceof Error);
  assert.match(withGarbage.error.message, /^Unexpected EOF at \d+: still have 2 bytes to read !$/);
});

test('nbt reader reports malformed payloads through the callback without throwing', async () => {
  for (const [name, payload] of [
    ['truncated', allTagsBuffer().slice(0, 20)],
    ['empty', Buffer.alloc(0)],
    ['corrupt-gzip', Buffer.concat([Buffer.from([0x1f, 0x8b, 0x00]), Buffer.from([1, 2, 3, 4, 5, 6])])],
    ['bad-tag-id', Buffer.concat([Buffer.from([0x63]), Buffer.from([0x63, 0x63, 0x63, 0x63, 0x63, 0x63])])],
    ['oversized-string', tag(8, '', Buffer.from([0x25, 0x46]))],
  ]) {
    const { error, parsed } = await parseAsync(payload);
    assert.ok(error instanceof Error, `${name} must produce an error`);
    assert.equal(parsed, undefined, `${name} must not produce a payload`);
  }
});

test('nbt reader rejects compound children with out-of-range tag ids', async () => {
  // Shipped compiler-compound.js: throw `Invalid tag: ${id} > 20`.
  const bad = compoundTag('', [Buffer.from([0x15]), nbtStr('junk')]);
  const { error, parsed } = await parseAsync(bad);
  assert.ok(error instanceof Error);
  assert.match(error.message, /Invalid tag: 21 > 20/);
  assert.equal(parsed, undefined);
});

test('nbt reader skips the bedrock level.dat header and parses little-endian', async () => {
  // data[1..3] === 0 -> 8-byte header skip + little-endian (shipped
  // hasBedrockLevelHeader path).
  const name = Buffer.from('k', 'utf8');
  const value = Buffer.from('v', 'utf8');
  // Root compound (name ''), then one little-endian string child:
  // type 8, name len u16LE = [1,0], 'k', value len u16LE = [1,0], 'v', end.
  const body = Buffer.concat([
    Buffer.from([8, 1, 0]), name, Buffer.from([1, 0]), value, Buffer.from([0]),
  ]);
  const bedrock = Buffer.concat([Buffer.alloc(8, 0), Buffer.from([0x0a, 0, 0]), body]);
  const { error, parsed } = await parseAsync(bedrock);
  assert.equal(error, null);
  assert.equal(parsed.type, 'compound');
  assert.equal(parsed.name, '');
  assert.equal(parsed.value.k.value, 'v');
});

const referenceNbtPath = path.join(__dirname, '..', '..', '..', 'reference', 'asar', 'node_modules', 'prismarine-nbt');

// The shipped protodef ("protodef": in reference/asar/package.json) returns
// longs as SignedBigInt64 (a BigInt subclass whose JSON form is the [hi, lo]
// pair). The reader materializes that JSON shape directly, so the
// differential comparison runs over JSON-normalized trees.
const canon = (tree) => JSON.parse(JSON.stringify(tree));

test('nbt reader output deep-equals the shipped prismarine-nbt 2.5.0 parser', { skip: !fs.existsSync(referenceNbtPath) && 'reference workspace not bootstrapped' }, async () => {
  const shipped = require(referenceNbtPath);
  const parseShipped = (data) => new Promise((resolve) => shipped.parse(data, (error, parsed) => resolve({ error, parsed })));

  const cases = [
    ['all-tags', allTagsBuffer()],
    ['all-tags-gzip', gz(allTagsBuffer())],
    ['servers.dat', serversDatFixture()],
    ['level.dat', levelDatFixture('World One')],
    ['trailing-sentinel', Buffer.concat([allTagsBuffer(), Buffer.from([0x0a])])],
    ['bedrock-style', Buffer.concat([Buffer.alloc(8, 0), Buffer.from([0x0a, 0, 0]), Buffer.from([0])])],
  ];
  for (const [name, payload] of cases) {
    const [mine, theirs] = await Promise.all([parseAsync(payload), parseShipped(payload)]);
    assert.equal(mine.error === null, theirs.error === null, `${name}: error agreement`);
    assert.deepEqual(canon(mine.parsed), canon(theirs.parsed), `${name}: parsed tree agreement`);
  }

  // Malformed inputs: both report an error and no payload (the log-only
  // error wording may differ for mapper-miss tag ids — documented in
  // src/nbt.ts).
  for (const [name, payload] of [
    ['truncated', allTagsBuffer().slice(0, 20)],
    ['empty', Buffer.alloc(0)],
    ['corrupt-gzip', Buffer.concat([Buffer.from([0x1f, 0x8b, 0x00]), Buffer.from([1, 2, 3, 4, 5, 6])])],
    ['garbage', Buffer.from([0x63, 0x63, 0x63, 0x63, 0x63, 0x63])],
  ]) {
    const [mine, theirs] = await Promise.all([parseAsync(payload), parseShipped(payload)]);
    assert.ok(mine.error instanceof Error, `${name}: mine errors`);
    assert.ok(theirs.error instanceof Error, `${name}: shipped errors`);
    assert.equal(mine.parsed, undefined, `${name}: no payload from mine`);
    assert.equal(theirs.parsed, undefined, `${name}: no payload from shipped`);
  }
});

// -- get-server-list-file handler (src/server-list.ts, background.js
// -- 1409-1457) --

function makeServerListDeps(overrides = {}) {
  const sent = [];
  const logs = [];
  const win = {
    destroyed: false,
    isDestroyed() { return this.destroyed; },
    webContents: {
      send(channel, data) { sent.push([channel, data]); },
    },
  };
  const deps = {
    fs,
    logger: {
      error: (...args) => logs.push(['error', ...args]),
      silly: (...args) => logs.push(['silly', ...args]),
    },
    getMainWindow: () => win,
    parseNbt,
    sent,
    logs,
    win,
  };
  return { ...deps, ...overrides };
}

const waitFor = async (cond) => {
  for (let i = 0; i < 200; i++) {
    if (cond()) return;
    await new Promise((resolve) => setTimeout(resolve, 5));
  }
  assert.ok(cond(), 'condition never met');
};

test('get-server-list-file sends the parsed NBT tree for a valid servers.dat', async () => {
  const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-sl-'));
  try {
    fs.writeFileSync(path.join(dir, 'servers.dat'), serversDatFixture());
    const deps = makeServerListDeps();
    handleGetServerListFile(deps, dir);
    await waitFor(() => deps.sent.length > 0);
    assert.equal(deps.sent.length, 1);
    assert.equal(deps.sent[0][0], 'server-list-received');
    // The renderer consumes value.servers.value.value[i].{ip,name}.value.
    const tree = deps.sent[0][1];
    assert.equal(tree.type, 'compound');
    const servers = tree.value.servers.value.value;
    assert.equal(servers.length, 2);
    assert.equal(servers[0].ip.value, 'mc.example.com:25565');
    assert.equal(servers[1].name.value, 'Server Two');
  } finally {
    fs.rmSync(dir, { recursive: true, force: true });
  }
});

test('get-server-list-file sends the recovered error strings on every failure branch', async () => {
  const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-sl-'));
  try {
    // Undefined path (1455-1457 region; renderer sends '' which passes the
    // undefined check -> treated as a path).
    let deps = makeServerListDeps();
    handleGetServerListFile(deps, undefined);
    assert.deepEqual(deps.sent, [['server-list-error', `Your minecraft path isn't set correctly or missing.`]]);

    // Missing servers.dat (1452-1455).
    deps = makeServerListDeps();
    handleGetServerListFile(deps, dir);
    assert.deepEqual(deps.sent, [['server-list-error', `Your servers.dat file isn't set correctly or missing.`]]);

    // Empty file (1424-1427).
    fs.writeFileSync(path.join(dir, 'servers.dat'), '');
    deps = makeServerListDeps();
    handleGetServerListFile(deps, dir);
    await waitFor(() => deps.sent.length > 0);
    assert.deepEqual(deps.sent, [['server-list-error', 'servers.dat file is empty']]);

    // Unreadable file (read failure -> 'Error parsing servers.dat' + err).
    fs.writeFileSync(path.join(dir, 'servers.dat'), 'junk');
    deps = makeServerListDeps({ fs: { ...fs, readFile: (p, cb) => cb(new Error('EACCES-ish'), undefined) } });
    handleGetServerListFile(deps, dir);
    assert.equal(deps.sent[0][0], 'server-list-error');
    assert.equal(deps.sent[0][1], 'Error parsing servers.datError: EACCES-ish');

    // Corrupt NBT content (1431-1436): valid gzip, non-compound root.
    fs.writeFileSync(path.join(dir, 'servers.dat'), gz(stringTag('', 'not a compound')));
    deps = makeServerListDeps();
    handleGetServerListFile(deps, dir);
    await waitFor(() => deps.sent.length > 0);
    assert.deepEqual(deps.sent, [['server-list-error', 'servers.dat file is corrupt or empty']]);

    // Valid compound but no servers key (1429-1436).
    fs.writeFileSync(path.join(dir, 'servers.dat'), gz(compoundTag('', [stringTag('other', 'x')])));
    deps = makeServerListDeps();
    handleGetServerListFile(deps, dir);
    await waitFor(() => deps.sent.length > 0);
    assert.deepEqual(deps.sent, [['server-list-error', 'servers.dat file is corrupt or empty']]);

    // Synchronous parse throw (1443-1451): kept reachable via injected
    // parser; the shipped lib makes it near-unreachable.
    const throwingParse = () => { throw new Error('boom'); };
    fs.writeFileSync(path.join(dir, 'servers.dat'), 'junk');
    deps = makeServerListDeps({ parseNbt: throwingParse });
    handleGetServerListFile(deps, dir);
    await waitFor(() => deps.sent.length > 0);
    assert.deepEqual(deps.sent, [['server-list-error', 'Error getting servers.dat to import default servers.']]);
  } finally {
    fs.rmSync(dir, { recursive: true, force: true });
  }
});

test('get-server-list-file logs and stays silent without a main window (1416)', () => {
  const deps = makeServerListDeps();
  deps.win = null;
  deps.getMainWindow = () => null;
  handleGetServerListFile(deps, '/some/path');
  assert.deepEqual(deps.sent, []);
  assert.deepEqual(deps.logs, [['error', 'No main window during get-server-list-file call.']]);
});

// -- readLevelFile / get-single-player-list-file (background.js 1483-1516,
// -- 1518-1589, 1591-1621) --

test('readLevelFile resolves SKIP_FOLDER on ENOENT, rejects on read errors, and mirrors the unsettled-promise quirk', async () => {
  const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-lf-'));
  try {
    const deps = makeServerListDeps();
    const skipped = await readLevelFile(deps, path.join(dir, 'not-a-world'));
    assert.equal(skipped, 'SKIP_FOLDER');

    // Non-ENOENT read failure: the promise rejects with the recovered
    // wording (1490-1492) and the corrupt-payload log still fires (the
    // bundle has no return after the error branch).
    const logsBefore = deps.logs.length;
    const errorDeps = makeServerListDeps({
      fs: { ...fs, readFile: (p, cb) => cb({ code: 'EACCES', message: 'permission denied' }, undefined) },
    });
    await assert.rejects(
      () => readLevelFile(errorDeps, dir),
      (err) => /Error parsing level.dat .*: permission denied/.test(String(err)),
    );
    await waitFor(() => errorDeps.logs.length > 0);
    assert.ok(errorDeps.logs.at(-1)[1].startsWith('One or more level.dat files are corrupt or empty. Path: '));

    // Corrupt CONTENT (parse error -> falsy nbtData, 1503-1509): the
    // recovered flow sends 'File is corrupt or empty' and RETURNS WITHOUT
    // SETTLING the promise — the awaiting caller hangs, mirroring the
    // bundle. Pinned as behavior with a race, never awaited directly.
    fs.writeFileSync(path.join(dir, 'level.dat'), 'junk');
    const pending = readLevelFile(deps, dir);
    await waitFor(() => deps.sent.length > 0);
    assert.deepEqual(deps.sent.at(-1), ['single-player-list-error', 'File is corrupt or empty']);
    const raced = await Promise.race([pending.then(() => 'settled'), new Promise((r) => setTimeout(() => r('pending'), 60))]);
    assert.equal(raced, 'pending', 'the corrupt-content promise must stay unsettled (recovered quirk)');

    // Valid level.dat resolves the whole parsed tree.
    fs.writeFileSync(path.join(dir, 'level.dat'), levelDatFixture('World One'));
    const parsed = await readLevelFile(deps, dir);
    assert.equal(parsed.type, 'compound');
    assert.equal(parsed.value.Data.value.LevelName.value, 'World One');
  } finally {
    fs.rmSync(dir, { recursive: true, force: true });
  }
});

test('get-single-player-list-file walks saves and sends one world object per world', async () => {
  const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-sp-list-'));
  try {
    const iconBytes = Buffer.from([0x89, 0x50, 0x4e, 0x47, 0x0d, 0x0a, 0x1a, 0x0a, 1, 2, 3]);
    fs.mkdirSync(path.join(dir, 'saves', 'World One'), { recursive: true });
    fs.writeFileSync(path.join(dir, 'saves', 'World One', 'level.dat'), levelDatFixture('World One'));
    fs.writeFileSync(path.join(dir, 'saves', 'World One', 'icon.png'), iconBytes);
    fs.mkdirSync(path.join(dir, 'saves', 'World Two'), { recursive: true });
    fs.writeFileSync(path.join(dir, 'saves', 'World Two', 'level.dat'), levelDatFixture('World Two'));
    fs.mkdirSync(path.join(dir, 'saves', '.DS_STORE-fixture')); // dotted folders are skipped
    fs.writeFileSync(path.join(dir, 'saves', 'afile.txt'), 'not a folder'); // files are skipped

    const deps = makeServerListDeps();
    handleGetSinglePlayerListFile(deps, dir);
    await waitFor(() => deps.sent.length >= 2);
    assert.equal(deps.sent.length, 2);

    const [channelA, worldA] = deps.sent[0];
    assert.equal(channelA, 'single-player-list-received');
    assert.equal(worldA.index, 0);
    assert.equal(worldA.folderName, 'World One');
    assert.equal(worldA.levelInfo.value.Data.value.LevelName.value, 'World One');
    assert.equal(worldA.image, `data:image/png;base64,${iconBytes.toString('base64')}`);

    const worldB = deps.sent[1][1];
    assert.equal(worldB.index, 1);
    assert.equal(worldB.folderName, 'World Two');
    assert.equal(worldB.image, '');
    assert.equal(worldB.levelInfo.value.Data.value.LevelName.value, 'World Two');
  } finally {
    fs.rmSync(dir, { recursive: true, force: true });
  }
});

test('get-single-player-list-file clears the quick-launch file for empty or missing saves', async () => {
  const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-sp-list2-'));
  try {
    // Empty saves folder (1529-1540).
    fs.mkdirSync(path.join(dir, 'saves'));
    let deps = makeServerListDeps();
    handleGetSinglePlayerListFile(deps, dir);
    await waitFor(() => deps.sent.length > 0);
    assert.deepEqual(deps.sent, [['get-single-player-json-received', '{[]}']]);
    assert.equal(fs.readFileSync(path.join(dir, 'badlion_quick_launch_worlds_v2.json'), 'utf8'), '{[]}');

    // Missing saves folder (1610-1620).
    const dir2 = path.join(dir, 'no-saves-here');
    fs.mkdirSync(dir2);
    deps = makeServerListDeps();
    handleGetSinglePlayerListFile(deps, dir2);
    await waitFor(() => deps.sent.length > 0);
    assert.deepEqual(deps.sent, [['get-single-player-json-received', '{[]}']]);
    assert.equal(fs.readFileSync(path.join(dir2, 'badlion_quick_launch_worlds_v2.json'), 'utf8'), '{[]}');

    // Undefined path (1608-1615).
    deps = makeServerListDeps();
    handleGetSinglePlayerListFile(deps, undefined);
    assert.deepEqual(deps.sent, [['single-player-list-error', `Your minecraft path isn't set correctly or missing.`]]);

    // No main window (1617-1620).
    deps = makeServerListDeps();
    deps.win = null;
    deps.getMainWindow = () => null;
    handleGetSinglePlayerListFile(deps, dir);
    assert.deepEqual(deps.sent, []);
    assert.deepEqual(deps.logs, [['error', 'No main window during get-single-player-list-file call.']]);
  } finally {
    fs.rmSync(dir, { recursive: true, force: true });
  }
});
