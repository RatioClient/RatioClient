// Tests for the all-clients factory: every recovered service is bound to one
// Channel and routes through the shared RpcCaller.

import test from 'node:test';
import assert from 'node:assert/strict';
import { loadProtoRegistry } from '../src/loader';
import { InMemoryChannel } from '../src/transport/memory';
import { createAllClients } from '../src/clients';
import { fullMethod } from '../src/transport/rpc';
import * as streams from '../src/services/streams';
import * as menuservice from '../src/services/menuservice';
const registry = loadProtoRegistry();

test('createAllClients binds all 19 recovered service clients', () => {
  const channel = new InMemoryChannel({});
  const clients = createAllClients(channel, registry);
  assert.deepEqual(Object.keys(clients).sort(), [
    'auth',
    'clientcommunicatorstream',
    'clientservice',
    'cosmetics',
    'crashreporter',
    'datapackservice',
    'gberrytest',
    'hypixel',
    'mcauth',
    'menuservice',
    'modprofiles',
    'playertracker',
    'products',
    'ranks',
    'register',
    'resourcepacks',
    'servermapping',
    'streams',
    'versionservice',
  ]);
});

test('clients created by the factory route calls through the shared channel', async () => {
  const codecs = streams.makeStreamsCodecs(registry);
  const menuCodecs = menuservice.makeMenuserviceCodecs(registry);
  const channel = new InMemoryChannel({
    [fullMethod(streams.STREAMS_SERVICE, 'ClientStream')]: (request) => {
      const decoded = codecs.StreamsByteMessage.decode(request.payload);
      if (decoded.message === undefined) {
        throw new Error('unexpected empty streams payload');
      }
      return { payload: request.payload };
    },
    [fullMethod(menuservice.MENUSERVICE_SERVICE, 'FetchMenuOptions')]: () => ({
      payload: menuCodecs.FetchMenuOptionsResponse.encode({ json: '{"menu":[]}' }),
    }),
  });
  const clients = createAllClients(channel, registry);
  await channel.connect();

  const streamsResponse = await clients.streams.clientStream({
    message: new Uint8Array([0xaa, 0xbb]),
  });
  assert.deepEqual(streamsResponse, { message: new Uint8Array([0xaa, 0xbb]) });

  const menuResponse = await clients.menuservice.fetchMenuOptions({});
  assert.deepEqual(menuResponse, { json: '{"menu":[]}' });
  await channel.close();
});
