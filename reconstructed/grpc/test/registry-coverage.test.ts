// Registry-wide coverage tests.
//
// Complement the hand-written per-service tests with total coverage: every
// message type in the recovered definitions is dynamically round-tripped,
// and every RPC's request/response types must resolve. The recovered field
// inventory (bytes, string, int32, repeated int32) is fully handled by the
// representative builder; an unknown field type fails loudly instead of
// being skipped.

import test from 'node:test';
import assert from 'node:assert/strict';
import * as protobuf from 'protobufjs';
import { loadProtoRegistry } from '../src/loader';
import { makeCodec } from '../src/codec';

const registry = loadProtoRegistry();

function collectTypes(ns: protobuf.Namespace): protobuf.Type[] {
  const types: protobuf.Type[] = [];
  for (const nested of ns.nestedArray) {
    if (nested instanceof protobuf.Type) {
      types.push(nested);
    } else if (nested instanceof protobuf.Namespace) {
      types.push(...collectTypes(nested));
    }
  }
  return types;
}

function collectServices(ns: protobuf.Namespace): protobuf.Service[] {
  const services: protobuf.Service[] = [];
  for (const nested of ns.nestedArray) {
    if (nested instanceof protobuf.Service) {
      services.push(nested);
    } else if (nested instanceof protobuf.Namespace) {
      services.push(...collectServices(nested));
    }
  }
  return services;
}

function representativeValue(type: protobuf.Type): Record<string, unknown> {
  const value: Record<string, unknown> = {};
  for (const field of type.fieldsArray) {
    if (field.repeated) {
      value[field.name] = [42, -7];
    } else if (field.type === 'bytes') {
      value[field.name] = new Uint8Array([0x13, 0x37]);
    } else if (field.type === 'string') {
      value[field.name] = `sample-${field.name}`;
    } else if (field.type === 'int32') {
      value[field.name] = 42;
    } else {
      throw new Error(
        `unhandled field type in coverage builder: ${type.fullName}.${field.name}: ${field.type}`,
      );
    }
  }
  return value;
}

test('every message type in the recovered registry round-trips', () => {
  const types = collectTypes(registry.root);
  assert.equal(types.length, 40);
  const failures: string[] = [];
  for (const type of types) {
    try {
      const codec = makeCodec<Record<string, unknown>>(registry, type.fullName);
      const value = representativeValue(type);
      assert.deepEqual(codec.decode(codec.encode(value)), value, type.fullName);
    } catch (err) {
      failures.push(`${type.fullName}: ${err instanceof Error ? err.message : String(err)}`);
    }
  }
  assert.deepEqual(failures, []);
});

test('every RPC method resolves its request and response types', () => {
  const services = collectServices(registry.root);
  assert.equal(services.length, 19);
  const failures: string[] = [];
  let methods = 0;
  for (const service of services) {
    for (const methodName of Object.keys(service.methods)) {
      methods += 1;
      const method = service.methods[methodName];
      try {
        assert.ok(registry.root.lookupType(method.requestType) instanceof protobuf.Type);
        assert.ok(registry.root.lookupType(method.responseType) instanceof protobuf.Type);
      } catch (err) {
        failures.push(
          `${service.fullName}.${methodName}: ${err instanceof Error ? err.message : String(err)}`,
        );
      }
    }
  }
  assert.equal(methods, 47);
  assert.deepEqual(failures, []);
});
