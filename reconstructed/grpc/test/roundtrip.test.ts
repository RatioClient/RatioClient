// Round-trip tests: encode a representative message for each priority
// service, decode it back, and assert deep equality. This proves the
// recovered definitions parse and are usable.
//
// No captured wire bytes exist in the repository (see README), so every
// expected value here is derived from the recovered definitions themselves.

import test from 'node:test';
import assert from 'node:assert/strict';
import { loadProtoRegistry } from '../src/loader';
import * as versionservice from '../src/services/versionservice';
import * as mcauth from '../src/services/mcauth';
import * as servermapping from '../src/services/servermapping';
import * as clientservice from '../src/services/clientservice';
import * as communicator from '../src/services/clientcommunicatorstream';
import * as auth from '../src/services/auth';
import * as menuservice from '../src/services/menuservice';

const registry = loadProtoRegistry();
const vs = versionservice.makeVersionserviceCodecs(registry);
const mc = mcauth.makeMcauthCodecs(registry);
const sm = servermapping.makeServermappingCodecs(registry);
const cs = clientservice.makeClientserviceCodecs(registry);
const cm = communicator.makeClientcommunicatorstreamCodecs(registry);
const au = auth.makeAuthCodecs(registry);
const ms = menuservice.makeMenuserviceCodecs(registry);

function utf8(text: string): Uint8Array {
  return new Uint8Array(Buffer.from(text, 'utf8'));
}

test('versionservice: ByteMessage request/response round-trip', () => {
  const request = { message: utf8('check-for-update-payload') };
  assert.deepEqual(vs.CheckForUpdateRequest.decode(vs.CheckForUpdateRequest.encode(request)), request);
  assert.deepEqual(vs.CheckForUpdateResponse.decode(vs.CheckForUpdateResponse.encode(request)), request);
});

test('versionservice: FileHashInfo request/response round-trip', () => {
  const request = { message: utf8('file-hash-payload') };
  assert.deepEqual(vs.FileHashInfoRequest.decode(vs.FileHashInfoRequest.encode(request)), request);
  assert.deepEqual(vs.FileHashInfoResponse.decode(vs.FileHashInfoResponse.encode(request)), request);
});

test('versionservice: versioned messages round-trip, including negative int32', () => {
  const getVersions = { version: 12, message: utf8('mc-versions-payload') };
  assert.deepEqual(
    vs.GetMinecraftClientVersionsRequest.decode(vs.GetMinecraftClientVersionsRequest.encode(getVersions)),
    getVersions,
  );
  const update = { version: 4, message: utf8('update-payload') };
  assert.deepEqual(vs.UpdateRequest.decode(vs.UpdateRequest.encode(update)), update);
  assert.deepEqual(vs.UpdateResponse.decode(vs.UpdateResponse.encode(update)), update);
  const negative = { version: -1, message: utf8('analytics-payload') };
  assert.deepEqual(vs.AnalyticsRequest.decode(vs.AnalyticsRequest.encode(negative)), negative);
  assert.deepEqual(vs.AnalyticsResponse.decode(vs.AnalyticsResponse.encode(negative)), negative);
});

test('mcauth: Start/Auth ByteMessage round-trip', () => {
  const request = { message: utf8('mcauth-session-payload') };
  assert.deepEqual(mc.AuthRequest.decode(mc.AuthRequest.encode(request)), request);
  const response = { message: utf8('mcauth-token-payload') };
  assert.deepEqual(mc.AuthResponse.decode(mc.AuthResponse.encode(response)), response);
});

test('servermapping: plaintext fields round-trip', () => {
  const request = { ip: 'mc.hypixel.net' };
  assert.deepEqual(
    sm.GetServerInfoRequest.decode(sm.GetServerInfoRequest.encode(request)),
    request,
  );
  const response = {
    server_id: 'server-abc',
    server_name: 'Example Server',
    server_icon_url: 'icon',
  };
  assert.deepEqual(
    sm.GetServerInfoResponse.decode(sm.GetServerInfoResponse.encode(response)),
    response,
  );
});

test('clientservice: status, byte message and Empty round-trip', () => {
  const status = { message: utf8('player-status-payload') };
  assert.deepEqual(cs.ClientPlayerStatus.decode(cs.ClientPlayerStatus.encode(status)), status);
  const byteMessage = { message: utf8('perms-payload') };
  assert.deepEqual(
    cs.ClientServiceByteMessage.decode(cs.ClientServiceByteMessage.encode(byteMessage)),
    byteMessage,
  );
  // Empty messages encode to zero-length wire bytes.
  assert.deepEqual(cs.Empty.decode(cs.Empty.encode({})), {});
  assert.equal(cs.Empty.encode({}).length, 0);
});

test('clientcommunicatorstream: command round-trip', () => {
  const request = { command: utf8('command-payload') };
  assert.deepEqual(
    cm.CommunicationRequest.decode(cm.CommunicationRequest.encode(request)),
    request,
  );
  const response = { command: utf8('response-payload') };
  assert.deepEqual(
    cm.CommunicationResponse.decode(cm.CommunicationResponse.encode(response)),
    response,
  );
});

test('auth: ByteMessage round-trip', () => {
  const payload = { message: utf8('encrypted-jwt-payload') };
  assert.deepEqual(au.AuthByteMessage.decode(au.AuthByteMessage.encode(payload)), payload);
});

test('menuservice: empty request and JSON response round-trip', () => {
  assert.deepEqual(ms.FetchMenuOptionsRequest.decode(ms.FetchMenuOptionsRequest.encode({})), {});
  assert.equal(ms.FetchMenuOptionsRequest.encode({}).length, 0);
  const response = { json: '{"layout":"main_menu"}' };
  assert.deepEqual(
    ms.FetchMenuOptionsResponse.decode(ms.FetchMenuOptionsResponse.encode(response)),
    response,
  );
});

test('unset proto3 optional fields are omitted in decode output (explicit presence)', () => {
  // Encode skips unset optional fields; decode omits them (undefined) because
  // protobufjs represents proto3 optional presence via synthetic oneofs.
  const decoded = vs.GetMinecraftClientVersionsRequest.decode(
    vs.GetMinecraftClientVersionsRequest.encode({ version: 3 }),
  );
  assert.equal(decoded.version, 3);
  assert.equal(decoded.message, undefined);
});

test('encode rejects values that do not match the recovered schema', () => {
  assert.throws(
    () => vs.GetMinecraftClientVersionsRequest.encode({ version: 'not-a-number' } as never),
    /cannot encode versionservice.GetMinecraftClientVersionsRequest/,
  );
});
