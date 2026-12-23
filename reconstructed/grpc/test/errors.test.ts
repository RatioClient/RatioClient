// Error-path tests: codec encode/decode failures with type context and
// caller-side propagation of transport failures.

import test from 'node:test';
import assert from 'node:assert/strict';
import { loadProtoRegistry } from '../src/loader';
import { makeCodec } from '../src/codec';
import { InMemoryChannel } from '../src/transport/memory';
import { createRpcCaller, fullMethod } from '../src/transport/rpc';
import * as streams from '../src/services/streams';

const registry = loadProtoRegistry();

test('encode rejects values that fail the recovered field types', () => {
  const codec = makeCodec<{ message?: Uint8Array | null }>(registry, 'auth.AuthByteMessage');
  assert.throws(
    () => codec.encode({ message: 42 as unknown as Uint8Array }),
    /cannot encode auth.AuthByteMessage/,
  );
});

test('decode of a truncated buffer fails with the recovered type name', () => {
  // Length prefix promises 5 payload bytes; only 1 follows.
  const codec = makeCodec<{ message?: Uint8Array | null }>(registry, 'auth.AuthByteMessage');
  assert.throws(
    () => codec.decode(new Uint8Array([0x0a, 0x05, 0x61])),
    /cannot decode auth.AuthByteMessage/,
  );
});

test('decode of invalid wire bytes fails with type context, not a raw range error', () => {
  const codec = makeCodec<{ message?: Uint8Array | null }>(registry, 'streams.StreamsByteMessage');
  assert.throws(
    () => codec.decode(new Uint8Array([0xff, 0xff, 0xff])),
    /cannot decode streams.StreamsByteMessage/,
  );
});

test('rpc caller propagates in-memory handler failures to the client call', async () => {
  const codecs = streams.makeStreamsCodecs(registry);
  const channel = new InMemoryChannel({
    [fullMethod(streams.STREAMS_SERVICE, 'ClientStream')]: () => {
      throw new Error('handler boom');
    },
  });
  const client = streams.createStreamServiceClient(createRpcCaller(channel), codecs);
  await channel.connect();
  await assert.rejects(
    () => client.clientStream({ message: new Uint8Array([0x01]) }),
    /handler boom/,
  );
  await channel.close();
});
