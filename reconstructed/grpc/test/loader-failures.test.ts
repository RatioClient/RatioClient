// Loader failure-path coverage.
//
// The loader must record a broken .proto file with its verbatim error and
// still produce a working registry for the remaining files. Uses a synthetic
// proto directory; the real recovered files are read-only artifacts and stay
// untouched.

import test from 'node:test';
import assert from 'node:assert/strict';
import * as fs from 'fs';
import * as os from 'os';
import * as path from 'path';
import { loadProtoRegistry, resolveProtoDir } from '../src/loader';
import { makeCodec } from '../src/codec';

const VALID_PROTO = [
  'syntax = "proto3";',
  'package loaderfailuretest;',
  'message Sample {',
  '  optional bytes blob = 1;',
  '  repeated int32 nums = 2;',
  '}',
  '',
].join('\n');

const BROKEN_PROTO = [
  'syntax = "proto3";',
  'package loaderfailuretest;',
  'message Broken {',
  '  optional bytes = 1',
  '}',
  '',
].join('\n');

test('a broken proto file is reported verbatim without blocking the others', () => {
  const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-grpc-loader-'));
  try {
    // Sorted order matters: the valid file sorts before the broken one.
    fs.writeFileSync(path.join(dir, 'aaa_valid.proto'), VALID_PROTO);
    fs.writeFileSync(path.join(dir, 'zzz_broken.proto'), BROKEN_PROTO);

    const registry = loadProtoRegistry(dir);

    assert.equal(registry.results.length, 2);
    assert.equal(registry.parsedCount, 1);
    assert.equal(registry.failures.length, 1);

    const [valid, broken] = registry.results;
    assert.deepEqual(
      { file: valid.file, parsed: valid.parsed, package: valid.package },
      { file: 'aaa_valid.proto', parsed: true, package: 'loaderfailuretest' },
    );
    assert.equal(broken.file, 'zzz_broken.proto');
    assert.equal(broken.parsed, false);
    assert.equal(typeof broken.error, 'string');
    assert.ok((broken.error ?? '').length > 0, 'failure must carry a verbatim error message');
    assert.equal(valid.error, undefined);
  } finally {
    fs.rmSync(dir, { recursive: true, force: true });
  }
});

test('the surviving registry is fully usable including packed encoding', () => {
  const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-grpc-loader-'));
  try {
    fs.writeFileSync(path.join(dir, 'aaa_valid.proto'), VALID_PROTO);
    fs.writeFileSync(path.join(dir, 'zzz_broken.proto'), BROKEN_PROTO);

    const registry = loadProtoRegistry(dir);

    // Types from the parsed file resolve normally.
    const type = registry.lookupType('loaderfailuretest.Sample');
    const names = type.fieldsArray.map((field) => `${field.name}:${field.id}:${field.type}`);
    assert.deepEqual(names, ['blob:1:bytes', 'nums:2:int32']);
    assert.equal(type.fieldsArray[1].repeated, true);

    // The proto3 packed normalization (applied after the merge) reaches the
    // synthetic package too: canonical packed bytes, not one tag per element.
    const codec = makeCodec<{ blob?: Uint8Array | null; nums?: number[] }>(
      registry,
      'loaderfailuretest.Sample',
    );
    const encoded = codec.encode({ nums: [1, 2, 3] });
    assert.deepEqual(Array.from(encoded), [0x12, 0x03, 0x01, 0x02, 0x03]);
  } finally {
    fs.rmSync(dir, { recursive: true, force: true });
  }
});

test('resolveProtoDir throws a clear error when no recovered/proto exists above', () => {
  const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'wing-grpc-nowhere-'));
  try {
    assert.throws(() => resolveProtoDir(dir), /could not locate recovered\/proto above/);
  } finally {
    fs.rmSync(dir, { recursive: true, force: true });
  }
});
