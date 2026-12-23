// Pinning tests for the recovered callback payload schemas
// (src/protocol.ts CALLBACK_PAYLOAD_SCHEMAS + REJECTED_CALLBACK_PAYLOADS).
//
// Each schema is pinned two ways:
// 1. A decoded example: the JSON round trip must yield EXACTLY the declared
//    field names (nested containers included) - no invented fields.
// 2. Evidence offsets: every entry carries bundle evidence (file + byte
//    offset / line range); assertion messages quote it so a failure names the
//    source location.
//
// The catalog documents consumers only; the wire messages are unchanged
// (launcher skeleton + e2e suite pin them), asserted by the round-trip test.

import assert from 'node:assert/strict';
import { test } from 'node:test';
import {
  CALLBACK_PAYLOAD_SCHEMAS,
  AltResultPayload,
  AvailableVersionsPayload,
  BackgroundJarUpdateProgressPayload,
  CustomJarVersionResultPayload,
  GetAltsPayload,
  JAR_UPDATE_STATES,
  JavaVersionProgressPayload,
  LaunchClientProgressPayload,
  MessageBrokerEventData,
  OptifineProgressPayload,
  REJECTED_CALLBACK_PAYLOADS,
  STATE_PAYLOAD_SHAPES,
  StreamsCallbackPayload,
  JarUpdateProgressPayload,
  createRegistry,
} from '../src';
import { CapturingClient } from './capturing-client';

const EVIDENCE_PATTERN =
  /(background\.js|child-process\.js|preload\.js|main\.a563641a\.js|main\.ce9e20dd\.js):\d/;

// Decoded examples carrying exactly the declared fields (placeholder values
// from the recovered payloads).
const DECODED_EXAMPLES: {
  MessageBrokerEventData: MessageBrokerEventData;
  StreamsCallbackPayload: StreamsCallbackPayload;
  JarUpdateProgressPayload: JarUpdateProgressPayload;
  BackgroundJarUpdateProgressPayload: BackgroundJarUpdateProgressPayload;
  LaunchClientProgressPayload: LaunchClientProgressPayload;
  OptifineProgressPayload: OptifineProgressPayload;
  JavaVersionProgressPayload: JavaVersionProgressPayload;
  CustomJarVersionResultPayload: CustomJarVersionResultPayload;
  AvailableVersionsPayload: AvailableVersionsPayload;
  GetAltsPayload: GetAltsPayload;
  AltResultPayload: AltResultPayload;
} = {
  MessageBrokerEventData: { event: 'copy-image' },
  StreamsCallbackPayload: { streamsMessageId: '0b8d0e8e-1c64-4b52-9d73-2d9d1c9a4b7f' },
  JarUpdateProgressPayload: {
    type: 'patchDataProgress',
    extra_data: { fileName: 'BLClient.jar' },
    percent: 41,
    bytesPerSec: 1024,
    name: 'n/a',
  },
  BackgroundJarUpdateProgressPayload: {
    type: 'patchDataProgress',
    mcVersion: '1.12.2',
    extra_data: { fileName: 'BLClient.jar' },
    percent: 41,
    bytesPerSec: 1024,
    name: 'n/a',
  },
  LaunchClientProgressPayload: {
    type: 'downloadBadlionAssets',
    percent: 10,
    name: 'assets',
    bytesPerSec: 2048,
  },
  OptifineProgressPayload: { type: 'optifineDownloadPercentComplete', percent: 55, bytesPerSec: 512 },
  JavaVersionProgressPayload: { type: 'creatingPath', percent: 100, extra_data: { java: 'alpha' } },
  CustomJarVersionResultPayload: { err: 0 },
  AvailableVersionsPayload: {
    versions: [{ version: '1.12.2', buildType: 'PRODUCTION', latest: true, displayName: '1.12.2' }],
  },
  // Round 4: success-shape example for getAlts (the -3 failure variant
  // carries only {error} - see the schema evidence). The profile field set is
  // the one the saveActiveAlt consumer rebuilds (main.a563641a.js:1757039).
  GetAltsPayload: {
    profiles: [
      {
        uuid: 'eef55197-0000-0000-0000-000000000000',
        userID: '1',
        displayName: 'Badlion',
        email: 'player@example.com',
        accessToken: 'ExampleToken',
      },
    ],
    activeProfile: {
      uuid: 'eef55197-0000-0000-0000-000000000000',
      userID: '1',
      displayName: 'Badlion',
    },
  },
  AltResultPayload: { success: false, error: 'not-found' },
};

// Recovered call shapes: total argument count + callback positions, with the
// evidence for each. Covers every catalog method and every rejected method.
const CALL_SHAPES: {
  method: string;
  args: number;
  callbackIndexes: number[];
  evidence: string;
}[] = [
  { method: 'launchClient', args: 8, callbackIndexes: [5, 6], evidence: 'main.a563641a.js:1644672 (module 73952)' },
  { method: 'checkForJarUpdates', args: 8, callbackIndexes: [6, 7], evidence: 'main.a563641a.js:21061 (module 65094 P invoke)' },
  { method: 'checkForBackgroundJarUpdates', args: 5, callbackIndexes: [3, 4], evidence: 'main.a563641a.js:14059 (module 65094 S invoke)' },
  { method: 'installOptifine', args: 6, callbackIndexes: [4, 5], evidence: 'main.a563641a.js:1652732 (module 63016)' },
  { method: 'hasOptifineInstalled', args: 5, callbackIndexes: [4], evidence: 'main.a563641a.js:1652230' },
  { method: 'checkForJavaVersion', args: 2, callbackIndexes: [0, 1], evidence: 'main.ce9e20dd.js:1947359' },
  { method: 'closeClient', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:11215 (module 7643)' },
  { method: 'customJarVersion', args: 2, callbackIndexes: [1], evidence: 'main.a563641a.js:1824492 (module 7968)' },
  { method: 'getAvailableVersions', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1994595 (module 34380)' },
  { method: 'getAuthStatus', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1945607 (module 13716)' },
  { method: 'validateSession', args: 2, callbackIndexes: [1], evidence: 'main.a563641a.js:2095062 (module 63293)' },
  { method: 'registerAccount', args: 3, callbackIndexes: [2], evidence: 'main.a563641a.js:2095187' },
  { method: 'submitLogs', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1655683' },
  { method: 'setJavaDir', args: 2, callbackIndexes: [1], evidence: 'main.a563641a.js:7060 (module 80434)' },
  // Round 4 additions.
  { method: 'getAlts', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1812919 (module 69672)' },
  { method: 'saveActiveAlt', args: 3, callbackIndexes: [2], evidence: 'main.a563641a.js:1757039 (module 41612: uuid, userID, callback)' },
  { method: 'removeAlt', args: 2, callbackIndexes: [1], evidence: 'main.a563641a.js:1759577 (module 41612: uuid, callback)' },
  { method: 'isAnticheatInstalled', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1732837 (module 7742)' },
  { method: 'uninstallAnticheat', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1734107 (module 7742)' },
  { method: 'restartMachine', args: 1, callbackIndexes: [0], evidence: 'main.a563641a.js:1999098 (module 98285)' },
  { method: 'setJWT', args: 2, callbackIndexes: [1], evidence: 'preload.js:317' },
  { method: 'messageBroker', args: 2, callbackIndexes: [0, 1], evidence: 'background.js:148-167' },
  { method: 'setStreamsCallback', args: 1, callbackIndexes: [0], evidence: 'background.js:198-199' },
  { method: 'sendScreenshot', args: 2, callbackIndexes: [1], evidence: 'background.js:1896-1898/1904-1906' },
  { method: 'suicide', args: 1, callbackIndexes: [0], evidence: 'background.js:1199-1204/1803-1807' },
  { method: 'cancelMicrosoftOAuth', args: 1, callbackIndexes: [0], evidence: 'background.js:2105-2107/2214-2216' },
  { method: 'launchBLCOnBoot', args: 2, callbackIndexes: [1], evidence: 'background.js:1372-1374/1700-1703' },
  { method: 'sendAnalyticStats', args: 2, callbackIndexes: [1], evidence: 'background.js:1070-1072' },
  { method: 'microsoftOAuth', args: 2, callbackIndexes: [1], evidence: 'background.js:1966-1971' },
  { method: 'newMicrosoftOAuth', args: 2, callbackIndexes: [1], evidence: 'background.js:1994-2000' },
  { method: 'sendStreamsMessage', args: 1, callbackIndexes: [], evidence: 'background.js:264 (promise resolution, no callback arguments)' },
];

const ARG_SKETCH = /^(json:[A-Za-z]+|integer|string\?|string|object:Record<string,number>)$/;

test('every callback schema entry carries bundle evidence with file + offset', () => {
  for (const entry of CALLBACK_PAYLOAD_SCHEMAS) {
    assert.ok(
      entry.evidence.length >= 1,
      `${entry.method}[${entry.callbackIndex}] missing evidence`,
    );
    for (const line of entry.evidence) {
      assert.match(line, EVIDENCE_PATTERN, `${entry.method}[${entry.callbackIndex}] evidence without file+offset`);
    }
  }
});

test('callback arg sketches use the recovered vocabulary', () => {
  for (const entry of CALLBACK_PAYLOAD_SCHEMAS) {
    assert.ok(entry.args.length >= 1, `${entry.method}[${entry.callbackIndex}] missing arg sketch`);
    for (const arg of entry.args) {
      assert.match(
        arg,
        ARG_SKETCH,
        `${entry.method}[${entry.callbackIndex}] unknown arg sketch "${arg}"`,
      );
    }
  }
});

test('each recovered JSON payload schema decodes to exactly its declared field names', () => {
  for (const entry of CALLBACK_PAYLOAD_SCHEMAS) {
    const sketch = entry.args[0] ?? '';
    if (!sketch.startsWith('json:')) continue;
    const name = sketch.slice('json:'.length);
    const example = DECODED_EXAMPLES[name as keyof typeof DECODED_EXAMPLES];
    assert.ok(example, `no decoded example prepared for ${name}`);
    const round = JSON.parse(JSON.stringify(example)) as Record<string, unknown>;
    assert.deepEqual(
      Object.keys(round).sort(),
      [...(entry.fields ?? [])].sort(),
      `${entry.method}[${entry.callbackIndex}] decoded field names (evidence: ${entry.evidence.join('; ')})`,
    );
    for (const [container, nested] of Object.entries(entry.nestedFields ?? {})) {
      if (container.endsWith('[]')) {
        const list = round[container.slice(0, -2)] as Record<string, unknown>[];
        assert.ok(Array.isArray(list) && list.length >= 1, `${name}: ${container} must decode to a non-empty array`);
        assert.deepEqual(
          Object.keys(list[0]).sort(),
          [...nested].sort(),
          `${entry.method}[${entry.callbackIndex}] ${container} entry fields (evidence: ${entry.evidence.join('; ')})`,
        );
      } else {
        const inner = round[container] as Record<string, unknown> | undefined;
        assert.ok(inner && typeof inner === 'object', `${name}: container ${container} missing from the decoded example`);
        assert.deepEqual(
          Object.keys(inner).sort(),
          [...nested].sort(),
          `${entry.method}[${entry.callbackIndex}] ${container} fields (evidence: ${entry.evidence.join('; ')})`,
        );
      }
    }
  }
});

test('recovered call shapes: argument counts and callback indexes', () => {
  for (const shape of CALL_SHAPES) {
    const schemas = CALLBACK_PAYLOAD_SCHEMAS.filter((entry) => entry.method === shape.method);
    const rejected = REJECTED_CALLBACK_PAYLOADS
      .filter((entry) => entry.method === shape.method)
      .map((entry) => entry.callbackIndex);
    for (const entry of schemas) {
      assert.ok(
        entry.callbackIndex < shape.args,
        `${shape.method}[${entry.callbackIndex}] outside recovered arity ${shape.args} (${shape.evidence})`,
      );
      assert.ok(
        shape.callbackIndexes.includes(entry.callbackIndex),
        `${shape.method}[${entry.callbackIndex}] is not a recovered callback position (${shape.evidence})`,
      );
    }
    for (const index of shape.callbackIndexes) {
      assert.ok(
        schemas.some((entry) => entry.callbackIndex === index) || rejected.includes(index),
        `${shape.method}[${index}] has neither a recovered schema nor a recorded rejection (${shape.evidence})`,
      );
    }
  }
});

test('the jar-update walk emits payloads inside the recovered checkForJarUpdates schema', async () => {
  const client = new CapturingClient(createRegistry());
  const payloads: string[] = [];
  await new Promise<void>((resolve, reject) => {
    client
      .call(
        'checkForJarUpdates',
        'uuid',
        1,
        2,
        3,
        4,
        5,
        (payload: string) => payloads.push(payload),
        () => resolve(),
      )
      .catch(reject);
  });
  const schema = CALLBACK_PAYLOAD_SCHEMAS.find(
    (entry) => entry.method === 'checkForJarUpdates' && entry.callbackIndex === 6,
  );
  assert.ok(schema, 'checkForJarUpdates progress schema missing from the catalog');
  const union = new Set(schema.fields ?? []);
  const emittedTypes = new Set<string>();
  for (const raw of payloads) {
    const decoded = JSON.parse(raw) as Record<string, unknown>;
    emittedTypes.add(String(decoded.type));
    for (const key of Object.keys(decoded)) {
      assert.ok(
        union.has(key),
        `event ${decoded.type} carries field "${key}" outside the recovered schema (${schema.evidence.join('; ')})`,
      );
    }
  }
  assert.equal(emittedTypes.size, JAR_UPDATE_STATES.length + 1, 'updateFound + the 54 machine states must all be emitted');
  // Per-state: emitted keys match the machine's payload shapes exactly.
  for (const raw of payloads) {
    const decoded = JSON.parse(raw) as Record<string, unknown>;
    const shape = STATE_PAYLOAD_SHAPES[String(decoded.type)] ?? {};
    const expected = new Set<string>(['type']);
    if (shape.percent) expected.add('percent');
    if (shape.bytesPerSec) expected.add('bytesPerSec');
    if (shape.name) expected.add('name');
    if (shape.fileName) expected.add('extra_data');
    assert.deepEqual(
      Object.keys(decoded).sort(),
      [...expected].sort(),
      `state ${decoded.type} emitted ${JSON.stringify(Object.keys(decoded).sort())}, machine shape says ${JSON.stringify([...expected].sort())}`,
    );
  }
});

test('the background jar-update walk carries top-level mcVersion inside the recovered schema', async () => {
  const client = new CapturingClient(createRegistry());
  const payloads: string[] = [];
  await new Promise<void>((resolve, reject) => {
    client
      .call(
        'checkForBackgroundJarUpdates',
        'uuid',
        [{ mcVersion: '1.12.2', insiderBuild: false, testBuild: false, optifine: false }],
        4,
        (payload: string) => payloads.push(payload),
        () => resolve(),
      )
      .catch(reject);
  });
  const schema = CALLBACK_PAYLOAD_SCHEMAS.find(
    (entry) => entry.method === 'checkForBackgroundJarUpdates' && entry.callbackIndex === 3,
  );
  assert.ok(schema, 'checkForBackgroundJarUpdates progress schema missing from the catalog');
  const union = new Set(schema.fields ?? []);
  assert.ok(payloads.length >= JAR_UPDATE_STATES.length + 1, 'the walk must emit updateFound + the machine states');
  for (const raw of payloads) {
    const decoded = JSON.parse(raw) as Record<string, unknown>;
    assert.equal(
      decoded.mcVersion,
      '1.12.2',
      'every background event carries top-level mcVersion (evidence: main.a563641a.js:14151)',
    );
    for (const key of Object.keys(decoded)) {
      assert.ok(
        union.has(key),
        `background event ${decoded.type} carries field "${key}" outside the recovered schema (${schema.evidence.join('; ')})`,
      );
    }
  }
});

test('opaque callback payloads are recorded with explicit rejection reasons', () => {
  const expected = [
    'sendAnalyticStats',
    'suicide',
    'sendScreenshot',
    'cancelMicrosoftOAuth',
    'launchBLCOnBoot',
    'microsoftOAuth',
    'newMicrosoftOAuth',
    'messageBroker',
    'setMinecraftDir',
    'restartMachine',
    'setJWT',
  ].sort();
  assert.deepEqual(
    REJECTED_CALLBACK_PAYLOADS.map((entry) => entry.method).sort(),
    expected,
    'the rejection list must record exactly the opaque callback surfaces',
  );
  for (const entry of REJECTED_CALLBACK_PAYLOADS) {
    assert.ok(
      ['no-consumption', 'forwarded-verbatim', 'logging-only', 'no-recovered-call-site'].includes(entry.reason),
      `${entry.method} rejection reason "${entry.reason}" is outside the recovered vocabulary`,
    );
    for (const line of entry.evidence) {
      assert.match(line, EVIDENCE_PATTERN, `${entry.method} rejection evidence without file+offset`);
    }
  }
});

test('schemas are additive: the native_callback wire message is unchanged', async () => {
  const registry = createRegistry();
  const payload = JSON.stringify({ type: 'patchDataProgress', percent: 1 });
  registry.set('test.schema', (...args: unknown[]) => {
    (args[0] as (value: string) => void)(payload);
    return 'ok';
  });
  const client = new CapturingClient(registry);
  await client.call('test.schema', () => {});
  assert.deepEqual(client.messages[0], {
    type: 'native_callback',
    callbackId: 1,
    index: 0,
    args: [payload],
  });
});
