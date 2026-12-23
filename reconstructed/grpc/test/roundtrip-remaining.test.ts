// Round-trip tests for the services wrapped after the initial priority set:
// encode a representative message, decode it back, and assert deep equality.

import test from 'node:test';
import assert from 'node:assert/strict';
import { loadProtoRegistry } from '../src/loader';
import * as cosmetics from '../src/services/cosmetics';
import * as crashreporter from '../src/services/crashreporter';
import * as datapackservice from '../src/services/datapackservice';
import * as gberrytest from '../src/services/gberrytest';
import * as hypixel from '../src/services/hypixel';
import * as modprofiles from '../src/services/modprofiles';
import * as playertracker from '../src/services/playertracker';
import * as register from '../src/services/register';
import * as resourcepacks from '../src/services/resourcepacks';
import * as store from '../src/services/store';
import * as streams from '../src/services/streams';

const registry = loadProtoRegistry();
const co = cosmetics.makeCosmeticsCodecs(registry);
const cr = crashreporter.makeCrashreporterCodecs(registry);
const dp = datapackservice.makeDatapackserviceCodecs(registry);
const gb = gberrytest.makeGberrytestCodecs(registry);
const hp = hypixel.makeHypixelCodecs(registry);
const mp = modprofiles.makeModprofilesCodecs(registry);
const pt = playertracker.makePlayertrackerCodecs(registry);
const rg = register.makeRegisteringCodecs(registry);
const rp = resourcepacks.makeResourcepacksCodecs(registry);
const st = store.makeStoreCodecs(registry);
const sm = streams.makeStreamsCodecs(registry);

function utf8(text: string): Uint8Array {
  return new Uint8Array(Buffer.from(text, 'utf8'));
}

test('cosmetics: ByteMessage and bulk-string messages round-trip', () => {
  const payload = { message: utf8('cosmetic-enable-payload') };
  assert.deepEqual(co.CosmeticsByteMessage.decode(co.CosmeticsByteMessage.encode(payload)), payload);
  const bulk = { requests: 'cape=1,hat=2' };
  assert.deepEqual(
    co.HasCosmeticBulkRequest.decode(co.HasCosmeticBulkRequest.encode(bulk)),
    bulk,
  );
  const bulkResponse = { responses: 'cape=true,hat=false' };
  assert.deepEqual(
    co.HasCosmeticBulkResponse.decode(co.HasCosmeticBulkResponse.encode(bulkResponse)),
    bulkResponse,
  );
});

test('crashreporter: crash payload round-trip and empty response', () => {
  const crash = { message: utf8('crash-blob') };
  assert.deepEqual(cr.CrashMessage.decode(cr.CrashMessage.encode(crash)), crash);
  assert.deepEqual(cr.Empty.decode(cr.Empty.encode({})), {});
  assert.equal(cr.Empty.encode({}).length, 0);
});

test('datapackservice: ByteMessage round-trip', () => {
  const payload = { message: utf8('datapack-search-payload') };
  assert.deepEqual(dp.DataPackByteMessage.decode(dp.DataPackByteMessage.encode(payload)), payload);
});

test('gberrytest: empty request/response round-trip', () => {
  assert.deepEqual(gb.GberryTestMessage.decode(gb.GberryTestMessage.encode({})), {});
  assert.equal(gb.GberryTestMessage.encode({}).length, 0);
});

test('hypixel: message with recovered `bytes` field name round-trip', () => {
  const payload = { bytes: utf8('levelhead-payload') };
  assert.deepEqual(hp.HypixelMessage.decode(hp.HypixelMessage.encode(payload)), payload);
});

test('modprofileservice: request/response round-trip', () => {
  const request = { message: utf8('profile-payload') };
  assert.deepEqual(mp.ModProfileRequest.decode(mp.ModProfileRequest.encode(request)), request);
  const response = { message: utf8('profile-response-payload') };
  assert.deepEqual(mp.ModProfileResponse.decode(mp.ModProfileResponse.encode(response)), response);
});

test('playertracker: ByteMessage round-trip', () => {
  const payload = { message: utf8('tracker-payload') };
  assert.deepEqual(pt.TrackerByteMessage.decode(pt.TrackerByteMessage.encode(payload)), payload);
});

test('registering: ByteMessage round-trip', () => {
  const request = { message: utf8('register-payload') };
  assert.deepEqual(rg.RegisterRequest.decode(rg.RegisterRequest.encode(request)), request);
  const response = { message: utf8('register-response-payload') };
  assert.deepEqual(rg.RegisterResponse.decode(rg.RegisterResponse.encode(response)), response);
});

test('resourcepacks: ByteMessage round-trip', () => {
  const request = { message: utf8('resourcepack-payload') };
  assert.deepEqual(rp.ResourcePackRequest.decode(rp.ResourcePackRequest.encode(request)), request);
  const response = { message: utf8('resourcepack-response-payload') };
  assert.deepEqual(
    rp.ResourcePackResponse.decode(rp.ResourcePackResponse.encode(response)),
    response,
  );
});

test('store: plaintext product request with repeated int32 round-trips', () => {
  const request = { uuid: 'player-uuid', store_id: [1, 2, 3] };
  assert.deepEqual(st.ProductsGetReq.decode(st.ProductsGetReq.encode(request)), request);
  const response = { json: '{"products":[]}' };
  assert.deepEqual(
    st.ProductsGetClientRes.decode(st.ProductsGetClientRes.encode(response)),
    response,
  );
});

test('store: ranks ByteMessage round-trip', () => {
  const payload = { message: utf8('ranks-payload') };
  assert.deepEqual(st.StoreByteMessage.decode(st.StoreByteMessage.encode(payload)), payload);
});

test('streams: ByteMessage round-trip', () => {
  const payload = { message: utf8('streams-payload') };
  assert.deepEqual(sm.StreamsByteMessage.decode(sm.StreamsByteMessage.encode(payload)), payload);
});
