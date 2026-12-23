// Transport tests: the Channel interface with the in-memory implementation.
// No network is involved and no endpoints are modeled.

import test from 'node:test';
import assert from 'node:assert/strict';
import { loadProtoRegistry } from '../src/loader';
import { InMemoryChannel } from '../src/transport/memory';
import { createRpcCaller, fullMethod } from '../src/transport/rpc';
import * as mcauth from '../src/services/mcauth';
import * as servermapping from '../src/services/servermapping';
import * as versionservice from '../src/services/versionservice';
import * as streams from '../src/services/streams';
import * as store from '../src/services/store';

const registry = loadProtoRegistry();

function utf8(text: string): Uint8Array {
  return new Uint8Array(Buffer.from(text, 'utf8'));
}

test('InMemoryChannel rejects send before connect, unknown paths, and send after close', async () => {
  const channel = new InMemoryChannel({});
  await assert.rejects(
    () => channel.send({ path: '/mcauth.MinecraftAuth/Auth', payload: new Uint8Array() }),
    /not connected/,
  );
  await channel.connect();
  await assert.rejects(
    () => channel.send({ path: '/unknown.Service/Method', payload: new Uint8Array() }),
    /no in-memory handler registered for \/unknown.Service\/Method/,
  );
  await channel.close();
  await assert.rejects(
    () => channel.send({ path: '/mcauth.MinecraftAuth/Auth', payload: new Uint8Array() }),
    /not connected/,
  );
});

test('MinecraftAuth client round-trips through the in-memory channel', async () => {
  const codecs = mcauth.makeMcauthCodecs(registry);
  const channel = new InMemoryChannel({
    [fullMethod(mcauth.MCAUTH_SERVICE, 'Auth')]: (request) => ({ payload: request.payload }),
  });
  const client = mcauth.createMinecraftAuthClient(createRpcCaller(channel), codecs);
  await channel.connect();
  const response = await client.auth({ message: utf8('session-payload') });
  assert.deepEqual(response, { message: utf8('session-payload') });
  await channel.close();
});

test('ServerMappingService client decodes request and returns a typed response', async () => {
  const codecs = servermapping.makeServermappingCodecs(registry);
  const channel = new InMemoryChannel({
    [fullMethod(servermapping.SERVERMAPPING_SERVICE, 'GetServerInfo')]: (request) => {
      const decoded = codecs.GetServerInfoRequest.decode(request.payload);
      if (decoded.ip !== 'mc.hypixel.net') {
        throw new Error(`unexpected request ip: ${decoded.ip}`);
      }
      return {
        payload: codecs.GetServerInfoResponse.encode({
          server_id: 'server-abc',
          server_name: 'Example Server',
          server_icon_url: 'icon',
        }),
      };
    },
  });
  const client = servermapping.createServerMappingServiceClient(createRpcCaller(channel), codecs);
  await channel.connect();
  const response = await client.getServerInfo({ ip: 'mc.hypixel.net' });
  assert.deepEqual(response, {
    server_id: 'server-abc',
    server_name: 'Example Server',
    server_icon_url: 'icon',
  });
  await channel.close();
});

test('MinecraftPatcherService client routes distinct update RPCs independently', async () => {
  const codecs = versionservice.makeVersionserviceCodecs(registry);
  const channel = new InMemoryChannel({
    [fullMethod(versionservice.VERSIONSERVICE_SERVICE, 'CheckForUpdate')]: (request) => {
      const decoded = codecs.CheckForUpdateRequest.decode(request.payload);
      if (decoded.message === null) {
        throw new Error('unexpected empty request payload');
      }
      return {
        payload: codecs.CheckForUpdateResponse.encode({ message: utf8('update-available') }),
      };
    },
    [fullMethod(versionservice.VERSIONSERVICE_SERVICE, 'CheckForLauncherUpdate')]: () => {
      throw new Error('CheckForLauncherUpdate should not be called');
    },
  });
  const client = versionservice.createMinecraftPatcherServiceClient(
    createRpcCaller(channel),
    codecs,
  );
  await channel.connect();
  const request = { message: utf8('check-for-update-payload') };
  const response = await client.checkForUpdate(request);
  assert.deepEqual(response, { message: utf8('update-available') });
  await channel.close();
});

test('StreamService client round-trips through the in-memory channel', async () => {
  const codecs = streams.makeStreamsCodecs(registry);
  const channel = new InMemoryChannel({
    [fullMethod(streams.STREAMS_SERVICE, 'ClientStream')]: (request) => ({ payload: request.payload }),
  });
  const client = streams.createStreamServiceClient(createRpcCaller(channel), codecs);
  await channel.connect();
  const response = await client.clientStream({ message: utf8('streams-request') });
  assert.deepEqual(response, { message: utf8('streams-request') });
  await channel.close();
});

test('Products client encodes store ids and returns the catalog response', async () => {
  const codecs = store.makeStoreCodecs(registry);
  const channel = new InMemoryChannel({
    [fullMethod(store.STORE_PRODUCTS_SERVICE, 'GetClient')]: (request) => {
      const decoded = codecs.ProductsGetReq.decode(request.payload);
      if (decoded.uuid !== 'player-uuid' || decoded.store_id === undefined) {
        throw new Error(`unexpected request: ${JSON.stringify(decoded)}`);
      }
      return {
        payload: codecs.ProductsGetClientRes.encode({ json: '{"products":[]}' }),
      };
    },
  });
  const client = store.createProductsClient(createRpcCaller(channel), codecs);
  await channel.connect();
  const response = await client.getClient({ uuid: 'player-uuid', store_id: [1, 2] });
  assert.deepEqual(response, { json: '{"products":[]}' });
  await channel.close();
});
