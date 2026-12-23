/**
 * Cross-package contract: launcher launch-method shapes carried through
 * wing-grpc clients over an in-memory channel.
 *
 * The launcher marshalling table (LAUNCH_METHOD_SHAPES, extracted from
 * main.a563641a.js) validates the rebuilt invokeLaunchAppMethod calls, and
 * the wing-grpc typed clients encode/decode the recovered protobuf surface.
 * This suite proves both built surfaces interoperate offline:
 *
 * - every recovered launch method shape accepts a well-formed call and
 *   rejects arity/type violations with the recovered error text;
 * - representative RPCs (bytes, repeated int32, negative int32) round-trip
 *   through a full client -> channel -> handler loop, with the server-side
 *   decode keeping the bytes contract (plain Uint8Array, never Buffer).
 *
 * Three services are exercised because they cover every field type in the
 * recovered corpus: auth.Auth (bytes), store.Products (repeated int32, the
 * only repeated field), versionservice.MinecraftPatcherService (negative
 * int32 version; its response is the shared ByteMessage-shaped
 * CheckForUpdateResponse).
 */
import { test } from 'node:test';
import assert from 'node:assert/strict';
import { createRequire } from 'node:module';
import { fileURLToPath } from 'node:url';
import { dirname, join } from 'node:path';

const here = dirname(fileURLToPath(import.meta.url));
const require = createRequire(import.meta.url);

const grpc = require(join(here, '../../grpc/dist/src/index.js'));
const marshalling = require(join(here, '../../launcher/dist/launch-marshalling.js'));
const versionManifest = require(join(here, '../../launcher/dist/version-manifest.js'));

const { InMemoryChannel, createAllClients, loadProtoRegistry, fullMethod } = grpc;
const { LAUNCH_METHOD_SHAPES, validateLaunchMethodCall } = marshalling;
const { BLC_VERSION_NUMBER } = versionManifest;

const utf8 = (text) => new Uint8Array(Buffer.from(text, 'utf8'));

/** Build one well-formed argument vector from a method shape. */
const validArg = (spec) => {
  switch (spec.type) {
    case 'string':
      return '';
    case 'number':
      return spec.constraint === 'blcVersionNumber'
        ? Number(Object.values(BLC_VERSION_NUMBER)[0])
        : 1;
    case 'numberOrNull':
      return null;
    case 'boolean':
      return false;
    default:
      return () => {};
  }
};

test('every recovered launch method shape accepts a well-formed call', () => {
  const methods = Object.keys(LAUNCH_METHOD_SHAPES);
  assert.ok(methods.length >= 12, `expected the full recovered shape table, got ${methods.length}`);
  for (const method of methods) {
    const args = LAUNCH_METHOD_SHAPES[method].args.map(validArg);
    const result = validateLaunchMethodCall(method, args);
    assert.deepEqual(result, { ok: true }, `${method}: ${result.ok === false ? result.error : ''}`);
  }
});

test('launchClient rejects arity and type violations with recovered-shape errors', () => {
  const shape = LAUNCH_METHOD_SHAPES.launchClient;
  const short = validateLaunchMethodCall('launchClient', shape.args.slice(0, -1).map(validArg));
  assert.equal(short.ok, false);
  assert.match(short.error, /expects exactly 8 argument/);
  const wrongArg = shape.args.map((spec, index) => (index === 1 ? 'not-a-boolean' : validArg(spec)));
  const typed = validateLaunchMethodCall('launchClient', wrongArg);
  assert.equal(typed.ok, false);
  assert.match(typed.error, /optifine/);
  assert.match(typed.error, /expected boolean/);
});

test('auth bytes round-trip through client -> channel -> handler, plain Uint8Array both sides', async () => {
  const registry = loadProtoRegistry();
  const codecs = grpc.auth.makeAuthCodecs(registry);
  let serverSaw;
  const channel = new InMemoryChannel({
    [fullMethod(grpc.auth.AUTH_SERVICE, 'VerifyEncryptedJWT')]: (request) => {
      serverSaw = codecs.AuthByteMessage.decode(request.payload);
      return { payload: codecs.AuthByteMessage.encode(serverSaw) };
    },
  });
  const clients = createAllClients(channel, registry);
  await channel.connect();

  const response = await clients.auth.verifyEncryptedJWT({ message: new Uint8Array([1, 2, 3]) });
  assert.ok(serverSaw.message instanceof Uint8Array, 'server decode yields Uint8Array');
  assert.ok(!(serverSaw.message instanceof Buffer), 'bytes contract: decoded bytes are not Buffer');
  assert.deepEqual(response, { message: new Uint8Array([1, 2, 3]) });
  await channel.close();
});

test('store.Products getClient carries the repeated int32 store_id across the channel', async () => {
  const registry = loadProtoRegistry();
  const codecs = grpc.store.makeStoreCodecs(registry);
  let serverSaw;
  const channel = new InMemoryChannel({
    [fullMethod(grpc.store.STORE_PRODUCTS_SERVICE, 'GetClient')]: (request) => {
      serverSaw = codecs.ProductsGetReq.decode(request.payload);
      return { payload: codecs.ProductsGetClientRes.encode({ json: '{"products":[]}' }) };
    },
  });
  const clients = createAllClients(channel, registry);
  await channel.connect();

  const response = await clients.products.getClient({ uuid: 'client-1', store_id: [1, 2, 3] });
  assert.deepEqual(serverSaw, { uuid: 'client-1', store_id: [1, 2, 3] });
  assert.ok(Array.isArray(serverSaw.store_id), 'repeated int32 decodes as a native array');
  assert.deepEqual(response, { json: '{"products":[]}' });
  await channel.close();
});

test('negative int32 version values survive the client encode/server decode loop', async () => {
  const registry = loadProtoRegistry();
  const codecs = grpc.versionservice.makeVersionserviceCodecs(registry);
  let serverSaw;
  const channel = new InMemoryChannel({
    [fullMethod(grpc.versionservice.VERSIONSERVICE_SERVICE, 'GetMinecraftClientVersions')]: (request) => {
      serverSaw = codecs.GetMinecraftClientVersionsRequest.decode(request.payload);
      return { payload: codecs.CheckForUpdateResponse.encode({ message: serverSaw.message }) };
    },
  });
  const clients = createAllClients(channel, registry);
  await channel.connect();

  const response = await clients.versionservice.getMinecraftClientVersions({
    version: -1,
    message: utf8('mc-versions-probe'),
  });
  assert.equal(serverSaw.version, -1);
  assert.deepEqual(response, { message: utf8('mc-versions-probe') });
  await channel.close();
});

test('an unregistered method path fails the channel explicitly (no silent endpoints)', async () => {
  const channel = new InMemoryChannel({});
  await channel.connect();
  await assert.rejects(
    () => channel.send({ path: '/package.Service/Method', payload: new Uint8Array() }),
    /no in-memory handler registered/,
  );
  await channel.close();
});
