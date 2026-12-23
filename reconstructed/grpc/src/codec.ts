// Typed codec helpers over protobufjs runtime types.
//
// Each priority service module declares plain interfaces for its recovered
// messages and builds a Codec per message from the shared ProtoRegistry.
// Decoded values are plain objects: bytes fields are normalized to plain
// Uint8Array and unset proto3 optional fields decode to null (explicit
// presence semantics from the recovered definitions).

import * as protobuf from 'protobufjs';
import { ProtoRegistry } from './loader';

export interface Codec<T> {
  /** Fully qualified protobuf type name, e.g. "mcauth.AuthRequest". */
  readonly typeName: string;
  /** Encodes a typed message into protobuf wire bytes. */
  encode(value: T): Uint8Array;
  /**
   * Decodes protobuf wire bytes into a plain typed object. Unset optional
   * fields are omitted (undefined; protobufjs represents proto3 optional
   * presence via synthetic oneofs); bytes fields decode to plain Uint8Array.
   */
  decode(bytes: Uint8Array): T;
}

/** Converts protobufjs runtime values (Buffer) to plain Uint8Array recursively. */
function normalizeBytes(value: unknown): unknown {
  // Must run before the generic object branch: protobufjs returns plain
  // Uint8Array (not Buffer) for bytes fields decoded from the wire.
  if (value instanceof Uint8Array) {
    return Buffer.isBuffer(value) ? new Uint8Array(value) : value;
  }
  if (Array.isArray(value)) {
    return value.map(normalizeBytes);
  }
  if (value !== null && typeof value === 'object') {
    const out: Record<string, unknown> = {};
    for (const [key, item] of Object.entries(value)) {
      out[key] = normalizeBytes(item);
    }
    return out;
  }
  return value;
}

export function makeCodec<T>(registry: ProtoRegistry, typeName: string): Codec<T> {
  const type = registry.lookupType(typeName);
  return {
    typeName,
    encode(value: T): Uint8Array {
      const error = type.verify(value as { [k: string]: any });
      if (error !== null) {
        throw new Error(`cannot encode ${typeName}: ${error}`);
      }
      const writer = new protobuf.Writer();
      type.encode(value as { [k: string]: any }, writer);
      return writer.finish();
    },
    decode(bytes: Uint8Array): T {
      let object: Record<string, unknown>;
      try {
        const message = type.decode(bytes);
        object = type.toObject(message, { defaults: true, arrays: true }) as Record<
          string,
          unknown
        >;
      } catch (err) {
        // Surface the recovered type name with the failure instead of a bare
        // protobufjs RangeError ("index out of range") from deep call stacks.
        const reason = err instanceof Error ? err.message : String(err);
        throw new Error(`cannot decode ${typeName}: ${reason}`);
      }
      return normalizeBytes(object) as T;
    },
  };
}
