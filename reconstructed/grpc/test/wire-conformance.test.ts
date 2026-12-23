// Wire conformance tests: canonical proto3 golden bytes computed by hand from
// the recovered field numbers, wire types and varint rules.
//
// These are NOT captured traffic (none exists in the repository). They pin the
// encoder to spec-canonical proto3 bytes so that any standard proto3 peer,
// including the original 4.5.12 native runtime, reads our output unchanged,
// and they prove our decoder accepts both the canonical packed form and the
// legacy expanded (unpacked) form for repeated fields.

import test from 'node:test';
import assert from 'node:assert/strict';
import { loadProtoRegistry } from '../src/loader';
import { makeCodec } from '../src/codec';

const registry = loadProtoRegistry();

interface StreamsByteMessageShape {
  message?: Uint8Array | null;
}
interface VersionsRequestShape {
  version?: number | null;
  message?: Uint8Array | null;
}
interface ProductsGetReqShape {
  uuid?: string | null;
  store_id?: number[] | null;
}
interface ProductsGetClientResShape {
  json?: string | null;
}

const hex = (bytes: Uint8Array): string[] =>
  Array.from(bytes).map((b) => b.toString(16).padStart(2, '0'));

test('StreamsByteMessage bytes field 1 emits tag 0x0A with length prefix', () => {
  const codec = makeCodec<StreamsByteMessageShape>(registry, 'streams.StreamsByteMessage');
  const encoded = codec.encode({ message: new Uint8Array([0xde, 0xad]) });
  assert.deepEqual(hex(encoded), ['0a', '02', 'de', 'ad']);
  const decoded = codec.decode(encoded);
  assert.ok(decoded.message instanceof Uint8Array);
  assert.deepEqual(Array.from(decoded.message), [0xde, 0xad]);
});

test('StreamsByteMessage without the optional field encodes empty', () => {
  const codec = makeCodec<StreamsByteMessageShape>(registry, 'streams.StreamsByteMessage');
  assert.deepEqual(hex(codec.encode({})), []);
  // Proto3 optional presence: unset decodes to undefined, not a default 0.
  const decoded = codec.decode(new Uint8Array([]));
  assert.strictEqual(decoded.message, undefined);
});

test('int32 golden decode: positive and 10-byte negative varints', () => {
  const codec = makeCodec<VersionsRequestShape>(
    registry,
    'versionservice.GetMinecraftClientVersionsRequest',
  );
  assert.strictEqual(codec.decode(new Uint8Array([0x08, 0x07])).version, 7);
  assert.strictEqual(
    codec.decode(
      new Uint8Array([0x08, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0x01]),
    ).version,
    -1,
  );
});

test('ProductsGetReq emits the canonical packed multi-field byte sequence', () => {
  // uuid = "abc" (field 1, length-delimited) + store_id = [1, 300] packed
  // (field 2, wire type 2, payload 0x01 0xac 0x02 where 300 = 0b101101100).
  const codec = makeCodec<ProductsGetReqShape>(registry, 'store.ProductsGetReq');
  const encoded = codec.encode({ uuid: 'abc', store_id: [1, 300] });
  assert.deepEqual(hex(encoded), [
    '0a',
    '03',
    '61',
    '62',
    '63',
    '12',
    '03',
    '01',
    'ac',
    '02',
  ]);
});

test('ProductsGetReq still decodes the legacy expanded (unpacked) wire form', () => {
  // Same logical values as above, one 0x10-tagged varint per element. Standard
  // proto3 parsers accept both encodings; interoperability requires exactly
  // that on the decode side.
  const codec = makeCodec<ProductsGetReqShape>(registry, 'store.ProductsGetReq');
  const decoded = codec.decode(
    new Uint8Array([0x0a, 0x03, 0x61, 0x62, 0x63, 0x10, 0x01, 0x10, 0xac, 0x02]),
  );
  assert.strictEqual(decoded.uuid, 'abc');
  assert.deepEqual(decoded.store_id, [1, 300]);
});

test('repeated element order is preserved, not reordered or deduplicated', () => {
  const codec = makeCodec<ProductsGetReqShape>(registry, 'store.ProductsGetReq');
  const encoded = codec.encode({ store_id: [300, 1] });
  assert.deepEqual(hex(encoded), ['12', '03', 'ac', '02', '01']);
});

test('absent repeated field decodes to an empty array (defaults + arrays)', () => {
  const codec = makeCodec<ProductsGetReqShape>(registry, 'store.ProductsGetReq');
  const decoded = codec.decode(new Uint8Array([]));
  assert.strictEqual(decoded.uuid, undefined);
  assert.deepEqual(decoded.store_id, []);
});

test('string fields length-prefix utf-8 byte counts, not character counts', () => {
  // "版本" is two code points but six UTF-8 bytes.
  const codec = makeCodec<ProductsGetClientResShape>(registry, 'store.ProductsGetClientRes');
  const encoded = codec.encode({ json: '版本' });
  assert.deepEqual(hex(encoded), ['0a', '06', 'e7', '89', '88', 'e6', '9c', 'ac']);
});
