// Self-contained NBT reader for the launcher's server-list and
// single-player discovery surfaces. It replaces the bundle's
// prismarine-nbt 2.5.0 dependency (background.js:15
// `require('prismarine-nbt')`; reference/asar/package.json
// "prismarine-nbt": "2.5.0") with the same parse contract, derived from
// the shipped copy in the reference workspace so no new npm dependency
// enters the reconstruction.
//
// Parse contract mirrored from the shipped 2.5.0 (evidence: the shipped
// nbt.js + protodef output captured on synthetic fixtures):
//
// - parse(data, callback) / parse(data, format, callback) is asynchronous
//   and never throws for malformed data: every outcome is delivered
//   through the callback. With no format, the reader deduces big-endian
//   Java NBT first, then little-endian, then the little-varint (Bedrock
//   new-format) encoding, reporting the FIRST (big-endian) error when all
//   three fail.
// - Gzip detection by magic 0x1f 0x8b (hasGzipHeader); the payload is
//   decompressed with zlib before parsing, and the trailing-bytes EOF
//   check (verifyEOF) runs against the DECOMPRESSED buffer: trailing
//   data fails unless the next byte is 0x0A.
// - Bedrock header (data[1..3] === 0) skips an 8-byte header and parses
//   little-endian.
// - A format argument ('big' | 'little' | 'littleVarint') skips deduction
//   and the EOF check, matching the shipped parse().
// - Output shapes (captured by running the shipped parser on synthetic
//   fixtures — see test/server-list.test.js differential cases): the root
//   is {type, name, value}; compound children are {type, value} objects
//   keyed by tag name; list values are {type: elemType, value: [...]};
//   list items are BARE for compound elements (the children map) and for
//   scalars/strings/arrays, TAGGED ({type, value}) for nested lists;
//   longs are [hi, lo] signed 32-bit pairs.
// - Error wording: the two consumers (server-list.ts) ignore the error
//   argument entirely — only !nbtData / the type check is read — so error
//   strings are log-only. The observed shipped wording is reproduced
//   where the mechanism is known: the verifyEOF message verbatim, zlib
//   gunzip errors verbatim, the compound reader's `Invalid tag: N > 20`
//   (shipped compiler-compound.js), and the protodef-style
//   `Read error for undefined : <reason>` wrapper for malformed payloads
//   (observed verbatim for truncation: reason 'undefined'). Tag ids 13-20
//   inside compounds are rejected immediately with the same wording; the
//   shipped parser reaches them through a mapper miss and fails
//   downstream with a format-specific message — both paths are error
//   callbacks in every consumer path.

import { gunzip } from 'zlib';

export type NbtFormat = 'big' | 'little' | 'littleVarint';

// A parsed NBT node: {type, value} for tagged nodes; the root additionally
// carries its recovered name. Values are plain JS structures (see the
// shape table in the header comment).
export interface NbtTag {
  type: string;
  name?: string;
  value: unknown;
}

export interface NbtMetadata {
  buffer: Buffer;
  size: number;
}

export interface NbtParseOutcome {
  parsed?: NbtTag;
  type: NbtFormat;
  metadata: NbtMetadata;
}

export type NbtParseCallback = (
  error: Error | null,
  parsed?: NbtTag,
  type?: NbtFormat,
  metadata?: NbtMetadata,
) => void;

const TAG_NAMES: Record<number, string> = {
  0: 'end',
  1: 'byte',
  2: 'short',
  3: 'int',
  4: 'long',
  5: 'float',
  6: 'double',
  7: 'byteArray',
  8: 'string',
  9: 'list',
  10: 'compound',
  11: 'intArray',
  12: 'longArray',
};

function hasGzipHeader(data: Buffer): boolean {
  return data[0] === 0x1f && data[1] === 0x8b;
}

function hasBedrockLevelHeader(data: Buffer): boolean {
  return data[1] === 0 && data[2] === 0 && data[3] === 0;
}

// protodef surfaces parse failures as "Read error for <field> : <reason>";
// the field is undefined in every observed NBT failure (captured verbatim
// in the probe, including the bare-EOF 'undefined' reason).
class NbtReadError extends Error {}

function readError(reason?: string): NbtReadError {
  return new NbtReadError(`Read error for undefined : ${reason === undefined ? 'undefined' : reason}`);
}

class NbtReader {
  private buf: Buffer;
  private off = 0;
  private readonly format: NbtFormat;

  constructor(buf: Buffer, format: NbtFormat, startOffset = 0) {
    this.buf = buf;
    this.format = format;
    this.off = startOffset;
  }

  // All fixed-width reads fail with the observed bare-EOF wording when the
  // buffer is exhausted (protodef's truncated-read behavior).
  private need(bytes: number): void {
    if (this.off + bytes > this.buf.length) {
      throw readError();
    }
  }

  private u8(): number {
    this.need(1);
    return this.buf.readUInt8(this.off++);
  }

  private i8(): number {
    this.need(1);
    return this.buf.readInt8(this.off++);
  }

  private fixed(read: (off: number) => number, bytes: number): number {
    this.need(bytes);
    const value = read(this.off);
    this.off += bytes;
    return value;
  }

  private i16(): number {
    const le = this.format !== 'big';
    return this.fixed((o) => (le ? this.buf.readInt16LE(o) : this.buf.readInt16BE(o)), 2);
  }

  private i32(): number {
    const le = this.format !== 'big';
    return this.fixed((o) => (le ? this.buf.readInt32LE(o) : this.buf.readInt32BE(o)), 4);
  }

  private f32(): number {
    const le = this.format !== 'big';
    return this.fixed((o) => (le ? this.buf.readFloatLE(o) : this.buf.readFloatBE(o)), 4);
  }

  private f64(): number {
    const le = this.format !== 'big';
    return this.fixed((o) => (le ? this.buf.readDoubleLE(o) : this.buf.readDoubleBE(o)), 8);
  }

  // littleVarint lengths/counts are zigzag32 varints (shipped zigzag.js
  // readSignedVarInt).
  private zigzag32(): number {
    let result = 0;
    let shift = 0;
    for (;;) {
      if (this.off + 1 > this.buf.length) throw readError('unexpected buffer end');
      const b = this.buf.readUInt8(this.off++);
      result |= (b & 0x7f) << shift;
      if (!(b & 0x80)) break;
      shift += 7;
      if (shift > 63) throw readError(`varint is too big: ${shift}`);
    }
    // Zigzag decode (shipped readSignedVarInt decode expression).
    return ((((result << 63) >> 63) ^ result) >> 1) ^ (result & (1 << 63));
  }

  // littleVarint longs are zigzag64 varints (shipped readSignedVarLong);
  // normalized to the [hi, lo] signed pair shape the fixed-width longs use.
  private zigzag64(): [number, number] {
    let result = 0n;
    let shift = 0n;
    for (;;) {
      if (this.off + 1 > this.buf.length) throw readError('unexpected buffer end');
      const b = this.buf.readUInt8(this.off++);
      result |= (BigInt(b) & 0x7fn) << shift;
      if (!(b & 0x80)) break;
      shift += 7n;
      if (shift > 63n) throw readError(`varint is too big: ${shift}`);
    }
    const zigzag = (result >> 1n) ^ -(result & 1n);
    const unsigned = BigInt.asUintN(64, zigzag);
    const hi = Number(BigInt.asIntN(32, unsigned >> 32n));
    const lo = Number(BigInt.asIntN(32, unsigned & 0xffffffffn));
    return [hi, lo];
  }

  // Tag names and string values: u16-prefixed UTF-8 for big/little,
  // zigzag32-prefixed for littleVarint (nbt.json shortString countType).
  private string(): string {
    const len = this.format === 'littleVarint' ? this.zigzag32() : this.i16();
    if (len < 0 || this.off + len > this.buf.length) {
      // Mirrors the shipped pstring failure when the declared length
      // exceeds the remaining buffer (observed verbatim).
      throw readError(`Missing characters in string, found size is ${Math.max(this.buf.length - this.off, 0)} expected size was ${len}`);
    }
    const str = this.buf.toString('utf8', this.off, this.off + len);
    this.off += len;
    return str;
  }

  private tagType(): string {
    const id = this.i8();
    const name = TAG_NAMES[id];
    if (name === undefined) {
      if (id > 20) {
        // Shipped compiler-compound.js wording, kept verbatim.
        throw new NbtReadError(`Invalid tag: ${id} > 20`);
      }
      // Tag ids 13-20 have no proto mapping; reject with the same wording
      // pattern (see header comment: the shipped parser fails downstream).
      throw new NbtReadError(`Invalid tag: ${id} > 12`);
    }
    return name;
  }

  private payload(type: string): unknown {
    switch (type) {
      case 'end':
        return undefined;
      case 'byte':
        return this.i8();
      case 'short':
        return this.i16();
      case 'int':
        return this.i32();
      case 'long': {
        if (this.format === 'littleVarint') return this.zigzag64();
        const hi = this.i32();
        const lo = this.i32();
        return [hi, lo];
      }
      case 'float':
        return this.f32();
      case 'double':
        return this.f64();
      case 'byteArray': {
        const count = this.format === 'littleVarint' ? this.zigzag32() : this.i32();
        const items: number[] = [];
        for (let i = 0; i < count; i++) items.push(this.i8());
        return items;
      }
      case 'string':
        return this.string();
      case 'list': {
        const elemType = this.tagType();
        const count = this.format === 'littleVarint' ? this.zigzag32() : this.i32();
        const items: unknown[] = [];
        for (let i = 0; i < count; i++) {
          // List items are anonymous: the element type governs every item.
          // payload('compound') returns the bare children map (captured
          // shipped shape), payload('list') returns the tagged inner list,
          // scalars/strings/arrays return bare values.
          items.push(this.payload(elemType));
        }
        return { type: elemType, value: items };
      }
      case 'compound':
        return this.compoundValue();
      case 'intArray': {
        const count = this.format === 'littleVarint' ? this.zigzag32() : this.i32();
        const items: number[] = [];
        for (let i = 0; i < count; i++) items.push(this.i32());
        return items;
      }
      case 'longArray': {
        const count = this.format === 'littleVarint' ? this.zigzag32() : this.i32();
        const items: Array<[number, number]> = [];
        for (let i = 0; i < count; i++) {
          if (this.format === 'littleVarint') {
            items.push(this.zigzag64());
          } else {
            const hi = this.i32();
            const lo = this.i32();
            items.push([hi, lo]);
          }
        }
        return items;
      }
      default:
        throw readError(`Unsupported tag type: ${type}`);
    }
  }

  // Compound children: {type, value} keyed by tag name, terminated by the
  // End tag (shipped compiler-compound.js read loop, tag check included).
  private compoundValue(): Record<string, { type: string; value: unknown }> {
    const children: Record<string, { type: string; value: unknown }> = {};
    for (;;) {
      const id = this.i8();
      if (id === 0) break;
      if (id > 20) throw new NbtReadError(`Invalid tag: ${id} > 20`);
      const type = TAG_NAMES[id];
      if (type === undefined) throw new NbtReadError(`Invalid tag: ${id} > 12`);
      const name = this.string();
      children[name] = { type, value: this.payload(type) };
    }
    return children;
  }

  readRoot(): { tag: NbtTag; size: number } {
    const start = this.off;
    const type = this.tagType();
    const name = this.string();
    const tag: NbtTag = { type, name, value: this.payload(type) };
    return { tag, size: this.off - start };
  }
}

// verifyEOF, verbatim semantics from the shipped parse(): the parsed size
// must consume the buffer (relative to startOffset) unless the next byte is
// another compound tag (0x0A), which the shipped parser accepts.
function verifyEOF(buffer: Buffer, startOffset: number, size: number): void {
  const bufferLen = buffer.length - startOffset;
  const lastByte = buffer[size + startOffset];
  const nextNbtTag = lastByte === 0x0a;
  if (size < bufferLen && !nextNbtTag) {
    throw new Error(`Unexpected EOF at ${size}: still have ${bufferLen - size} bytes to read !`);
  }
}

function gunzipBuffer(data: Buffer): Promise<Buffer> {
  return new Promise((resolve, reject) => {
    gunzip(data, (error, uncompressed) => {
      if (error) reject(error);
      else resolve(uncompressed);
    });
  });
}

// The shipped parseAs: gzip detection + inflate + parse. Returns the parsed
// tag with the consumed buffer and size in the metadata.
async function parseAs(data: Buffer, type: NbtFormat, startOffset: number): Promise<NbtParseOutcome> {
  let payload = data;
  if (hasGzipHeader(payload)) {
    payload = await gunzipBuffer(payload);
  }
  const reader = new NbtReader(payload, type, startOffset);
  const { tag, size } = reader.readRoot();
  return { parsed: tag, type, metadata: { buffer: payload, size } };
}

// Deduction chain: big -> little -> littleVarint, each verified for
// trailing bytes; the FIRST (big-endian) error is reported when all fail.
async function parseDeducing(data: Buffer, startOffset: number): Promise<NbtParseOutcome> {
  let firstError: unknown = null;
  for (const format of ['big', 'little', 'littleVarint'] as NbtFormat[]) {
    try {
      const outcome = await parseAs(data, format, startOffset);
      verifyEOF(outcome.metadata.buffer, startOffset, outcome.metadata.size);
      return outcome;
    } catch (error) {
      if (firstError === null) firstError = error;
    }
  }
  throw firstError;
}

export function parseNbt(data: Buffer, callback: NbtParseCallback): void;
export function parseNbt(data: Buffer, format: NbtFormat | true, callback: NbtParseCallback): void;
export function parseNbt(
  data: Buffer,
  formatOrCallback: NbtFormat | true | NbtParseCallback,
  maybeCallback?: NbtParseCallback,
): void {
  let format: NbtFormat | null = null;
  let callback: NbtParseCallback;
  if (typeof formatOrCallback === 'function') {
    callback = formatOrCallback;
  } else {
    callback = maybeCallback as NbtParseCallback;
    if (formatOrCallback === true || formatOrCallback === 'little') format = 'little';
    else if (formatOrCallback === 'big') format = 'big';
    else if (formatOrCallback === 'littleVarint') format = 'littleVarint';
    else throw new Error('Unrecognized format: ' + formatOrCallback);
  }

  // The shipped parse() mutates data.startOffset; the Bedrock 8-byte skip is
  // folded into the offset here (the launcher's callers never pre-set it).
  let startOffset = 0;
  if (!format && hasBedrockLevelHeader(data)) {
    startOffset = 8;
    format = 'little';
  }

  void (async () => {
    try {
      const outcome = format
        ? await parseAs(data, format, startOffset)
        : await parseDeducing(data, startOffset);
      callback(null, outcome.parsed, outcome.type, outcome.metadata);
    } catch (error) {
      callback(error instanceof Error ? error : new Error(String(error)));
    }
  })();
}
