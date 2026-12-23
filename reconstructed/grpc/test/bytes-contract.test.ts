// Bytes-field runtime contract.
//
// The codec documents that bytes fields decode to plain Uint8Array values
// (never Buffer) so consumers can rely on the runtime shape across Node and
// browser contexts. These tests pin that contract on a recovered message
// instead of a synthetic one.

import test from 'node:test';
import assert from 'node:assert/strict';
import { loadProtoRegistry } from '../src/loader';
import { makeCodec } from '../src/codec';

const registry = loadProtoRegistry();

test('decoded bytes fields are plain Uint8Array, never Buffer', () => {
  // auth.AuthByteMessage { optional bytes message = 1 }
  const codec = makeCodec<{ message?: Uint8Array | null }>(registry, 'auth.AuthByteMessage');
  const payload = [0x01, 0x02, 0xfe, 0x00, 0xff];
  const encoded = codec.encode({ message: new Uint8Array(payload) });
  const decoded = codec.decode(encoded);

  assert.ok(decoded.message instanceof Uint8Array);
  assert.equal(Buffer.isBuffer(decoded.message), false);
  assert.deepEqual(Array.from(decoded.message ?? []), payload);
});

test('encode accepts Buffer values interchangeably with Uint8Array', () => {
  const codec = makeCodec<{ message?: Uint8Array | null }>(registry, 'auth.AuthByteMessage');
  const bytes = [0xde, 0xad, 0xbe, 0xef];

  const fromBuffer = codec.encode({ message: Buffer.from(bytes) });
  const fromBytes = codec.encode({ message: new Uint8Array(bytes) });

  assert.deepEqual(Array.from(fromBuffer), [0x0a, bytes.length, ...bytes]);
  assert.deepEqual(Array.from(fromBuffer), Array.from(fromBytes));
});

test('bytes normalization does not mangle string, int32, or repeated fields', () => {
  // store.ProductsGetReq { optional string uuid = 1; repeated int32 store_id = 2 }
  // The normalizer walks decoded values recursively, so this pins the exact
  // runtime type of every field kind the recovered corpus contains: string
  // stays string, repeated int32 stays number[], bytes stays plain Uint8Array.
  const type = registry.lookupType('store.ProductsGetReq');
  const codec = makeCodec<{ uuid?: string | null; store_id?: number[] }>(
    registry,
    'store.ProductsGetReq',
  );
  const decoded = codec.decode(
    codec.encode({ uuid: '550e8400-e29b', store_id: [1, 2, 3] }),
  );

  assert.equal(typeof decoded.uuid, 'string');
  assert.equal(decoded.uuid, '550e8400-e29b');
  assert.ok(Array.isArray(decoded.store_id));
  assert.deepEqual(decoded.store_id, [1, 2, 3]);
  assert.ok(decoded.store_id?.every((n) => typeof n === 'number'));
  // Cross-check the recovered field inventory the contract is pinned on.
  const kinds = type.fieldsArray.map((field) => `${field.name}:${field.type}:${field.repeated}`);
  assert.deepEqual(kinds, ['uuid:string:false', 'store_id:int32:true']);
});
