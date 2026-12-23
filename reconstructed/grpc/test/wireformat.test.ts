// Wire-format structural assertions.
//
// These check that encoding produces the protobuf wire bytes implied by the
// recovered field numbers and wire types (tag = (field_number << 3) | wire_type).
// They are NOT captured traffic: no wire bytes exist anywhere in the
// repository, so there are no captured-byte fixture tests. See README.md.

import test from 'node:test';
import assert from 'node:assert/strict';
import { loadProtoRegistry } from '../src/loader';
import { makeCodec } from '../src/codec';

const registry = loadProtoRegistry();

test('bytes field 1 encodes as tag 0x0A with length prefix', () => {
  // auth.AuthByteMessage { optional bytes message = 1 }
  const codec = makeCodec<{ message?: Uint8Array | null }>(registry, 'auth.AuthByteMessage');
  const encoded = codec.encode({ message: new Uint8Array([0xaa, 0xbb]) });
  assert.deepEqual(Array.from(encoded), [0x0a, 0x02, 0xaa, 0xbb]);
});

test('explicitly set empty bytes are written with zero length (presence)', () => {
  const codec = makeCodec<{ message?: Uint8Array | null }>(registry, 'mcauth.AuthRequest');
  const encoded = codec.encode({ message: new Uint8Array(0) });
  assert.deepEqual(Array.from(encoded), [0x0a, 0x00]);
});

test('int32 field 1 encodes as tag 0x08 followed by a varint', () => {
  // versionservice.GetMinecraftClientVersionsRequest { optional int32 version = 1 }
  const codec = makeCodec<{ version?: number | null; message?: Uint8Array | null }>(
    registry,
    'versionservice.GetMinecraftClientVersionsRequest',
  );
  const encoded = codec.encode({ version: 7 });
  assert.deepEqual(Array.from(encoded), [0x08, 0x07]);
  // Proto3 optional with explicit presence: zero is still written.
  const zero = codec.encode({ version: 0 });
  assert.deepEqual(Array.from(zero), [0x08, 0x00]);
});

test('negative int32 encodes as a 10-byte two-complement varint', () => {
  const codec = makeCodec<{ version?: number | null; message?: Uint8Array | null }>(
    registry,
    'versionservice.GetMinecraftClientVersionsRequest',
  );
  const encoded = codec.encode({ version: -1 });
  assert.deepEqual(
    Array.from(encoded),
    [0x08, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0x01],
  );
});

test('string field 1 encodes as tag 0x0A with utf-8 length prefix', () => {
  // servermapping.GetServerInfoRequest { optional string ip = 1 }
  const codec = makeCodec<{ ip?: string | null }>(registry, 'servermapping.GetServerInfoRequest');
  const encoded = codec.encode({ ip: '1.2.3.4' });
  const ascii = '1.2.3.4'.split('').map((c) => c.charCodeAt(0));
  assert.deepEqual(Array.from(encoded), [0x0a, 0x07, ...ascii]);
});

test('encoding is stable across a decode/encode cycle', () => {
  const codec = makeCodec<{ message?: Uint8Array | null }>(registry, 'clientservice.ClientServiceByteMessage');
  const payload = new Uint8Array([0x01, 0x02, 0x03, 0xff]);
  const first = codec.encode({ message: payload });
  const second = codec.encode(codec.decode(first));
  assert.deepEqual(Array.from(second), Array.from(first));
});

test('repeated int32 field 2 encodes packed per proto3 defaults', () => {
  // store.ProductsGetReq { optional string uuid = 1; repeated int32 store_id = 2 }
  // proto3 packs repeated numerics: one 0x12-tagged length-prefixed run of
  // varints. The loader normalizes this explicitly; see wire-conformance tests.
  const codec = makeCodec<{ uuid?: string | null; store_id?: number[] | null }>(
    registry,
    'store.ProductsGetReq',
  );
  const encoded = codec.encode({ uuid: 'u', store_id: [1, 2] });
  assert.deepEqual(Array.from(encoded), [0x0a, 0x01, 0x75, 0x12, 0x02, 0x01, 0x02]);
});
