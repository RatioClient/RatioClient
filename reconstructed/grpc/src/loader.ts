// Loader for the recovered protobuf definitions.
//
// recovered/proto/*.proto are read-only recovered artifacts: serialized
// FileDescriptorProto blobs extracted from the 4.5.12 native modules by
// scripts/recover_protos.py. This module parses every file with protobufjs
// and records per-file results so a failing file is reported verbatim
// instead of aborting the remaining definitions.

import * as fs from 'fs';
import * as path from 'path';
import * as protobuf from 'protobufjs';

export interface ProtoFileResult {
  /** File name relative to the proto directory, e.g. "auth.proto". */
  file: string;
  /** Protobuf package declared in the file, when parsed. */
  package?: string;
  /** True when protobufjs parsed the file without error. */
  parsed: boolean;
  /** Verbatim protobufjs error message when parsed is false. */
  error?: string;
}

export interface ProtoRegistry {
  /** One result per .proto file found in the proto directory, sorted by name. */
  results: ProtoFileResult[];
  /** Subset of results with parsed === false. */
  failures: ProtoFileResult[];
  parsedCount: number;
  /** Combined root with every parsed file's definitions. */
  root: protobuf.Root;
  /** Resolves a fully qualified message or enum name, e.g. "mcauth.AuthRequest". */
  lookupType(fullName: string): protobuf.Type;
  /** Resolves a fully qualified service name, e.g. "mcauth.MinecraftAuth". */
  lookupService(fullName: string): protobuf.Service;
}

// Field names are kept as recovered (snake_case) instead of protobufjs'
// default camelCase conversion, so wrapper interfaces match the .proto files.
const PARSE_OPTIONS: protobuf.IParseOptions = { keepCase: true };

// Field types that pack for repeated fields under proto3 defaults. Mirrors
// protobufjs' types.packed table; repeated enum fields would need a
// resolved-type check but no recovered file declares one.
const PACKABLE_FIELD_TYPES = new Set([
  'double',
  'float',
  'int32',
  'uint32',
  'sint32',
  'fixed32',
  'sfixed32',
  'int64',
  'uint64',
  'sint64',
  'fixed64',
  'sfixed64',
  'bool',
]);

/** Protobufjs derives packing from _features.repeated_field_encoding, which
 * is not part of the public type surface. */
interface FieldFeatures {
  repeated_field_encoding?: string;
}

function fieldFeatures(field: protobuf.Field): FieldFeatures {
  return (field as unknown as { _features: FieldFeatures })._features;
}

/**
 * Applies the proto3 implicit packed encoding to repeated numeric fields.
 *
 * The recovered files carry no packed option, and proto3 packs repeated
 * numerics by default. protobufjs derives that default from each file's
 * syntax, which the per-file JSON merge drops, so merged fields would
 * otherwise resolve with expanded (unpacked) encoding and the encoder would
 * emit one tag per element instead of the canonical packed form.
 *
 * Field#resolve replaces the _features object, so the flag is written into
 * each field's live features only after resolving its type: PACKED unless the
 * field declares [packed = false] explicitly. Decoders accept both wire forms
 * either way, so reading legacy unpacked data stays interoperable.
 */
function normalizeProto3PackedEncoding(root: protobuf.Root, proto3Packages: Set<string>): void {
  const visit = (namespace: protobuf.NamespaceBase): void => {
    for (const nested of namespace.nestedArray) {
      if (nested instanceof protobuf.Type) {
        nested.resolve();
        // Package-level proto3 semantics apply to nested types too. The
        // merged root contributes an empty path segment to fullName (".pkg.
        // Type"), so the leading dot is stripped before deriving the package.
        const fullName = nested.fullName.replace(/^\./, '');
        const firstDot = fullName.indexOf('.');
        const pkg = firstDot === -1 ? '' : fullName.slice(0, firstDot);
        if (proto3Packages.has(pkg)) {
          for (const field of nested.fieldsArray) {
            if (!field.repeated || !PACKABLE_FIELD_TYPES.has(field.type)) {
              continue;
            }
            const explicit = field.options ? (field.options.packed as boolean | undefined) : undefined;
            fieldFeatures(field).repeated_field_encoding =
              explicit === false ? 'EXPANDED' : 'PACKED';
          }
        }
      }
      if (nested instanceof protobuf.Namespace) {
        visit(nested);
      }
    }
  };
  visit(root);
}

/** Marker used to locate the repository's recovered/proto directory. */
const MARKER_FILE = 'versionservice.proto';

/**
 * Walks up from startDir until a directory containing recovered/proto is
 * found. Works for both the TS sources and the compiled dist/ layout.
 */
export function resolveProtoDir(startDir: string = __dirname): string {
  let dir = path.resolve(startDir);
  for (;;) {
    const candidate = path.join(dir, 'recovered', 'proto');
    if (fs.existsSync(path.join(candidate, MARKER_FILE))) {
      return candidate;
    }
    const parent = path.dirname(dir);
    if (parent === dir) {
      throw new Error(`could not locate recovered/proto above ${startDir}`);
    }
    dir = parent;
  }
}

/**
 * Parses every *.proto file in protoDir into one registry. A file that fails
 * to parse is recorded with its verbatim error and does not block the others.
 */
export function loadProtoRegistry(protoDir: string = resolveProtoDir()): ProtoRegistry {
  const root = new protobuf.Root();
  const results: ProtoFileResult[] = [];
  // Packages declared by files with "syntax = "proto3"; drives the packed
  // encoding normalization after the merge.
  const proto3Packages = new Set<string>();

  const files = fs
    .readdirSync(protoDir)
    .filter((name) => name.endsWith('.proto'))
    .sort();

  for (const file of files) {
    try {
      const source = fs.readFileSync(path.join(protoDir, file), 'utf8');
      const parsed = protobuf.parse(source, PARSE_OPTIONS);
      const json = parsed.root.toJSON();
      root.addJSON(json.nested ?? {});
      if (/^\s*syntax\s*=\s*"proto3"\s*;/m.test(source)) {
        proto3Packages.add(parsed.package ?? '');
      }
      results.push({ file, package: parsed.package, parsed: true });
    } catch (err) {
      results.push({
        file,
        parsed: false,
        error: err instanceof Error ? err.message : String(err),
      });
    }
  }

  normalizeProto3PackedEncoding(root, proto3Packages);

  const failures = results.filter((result) => !result.parsed);

  return {
    results,
    failures,
    parsedCount: results.length - failures.length,
    root,
    lookupType: (fullName: string) => root.lookupType(fullName),
    lookupService: (fullName: string) => root.lookupService(fullName),
  };
}
