# Wing gRPC protocol layer

Typed TypeScript protobuf/gRPC layer over the recovered Badlion Client 4.5.12
protocol definitions in `recovered/proto/*.proto`. The recovered `.proto`
files are read-only artifacts; everything in this directory is reconstructed
source over them.

## Load

`src/loader.ts` parses every `recovered/proto/*.proto` file with protobufjs
(`protobuf.parse`, `keepCase: true`, so field names stay as recovered) and
records per-file results. A file that fails to parse is reported with its
verbatim error and does not block the remaining files.

Parse results for the current 18 recovered files:

- **All 18 files parse successfully. 0 failures.**

The recovered packages are preserved per file; note `modprofiles.proto`
declares package `modprofileservice` and `register.proto` declares package
`registering`. `store.proto` defines two services (`store.Products`,
`store.Ranks`), so 18 files cover 19 services.

The loader also applies the proto3 implicit packed encoding to repeated
numeric fields. The recovered files carry no packed option and proto3 packs
repeated numerics by default, but protobufjs derives that default from each
file's syntax, which the per-file JSON merge drops. The loader therefore
resolves each type and sets `repeated_field_encoding` on the merged root:
PACKED unless a field declares `[packed = false]` explicitly, so encoders
emit the canonical packed wire form and decoders still accept the legacy
expanded form.

## Recovered field-type inventory

Machine scan of all 18 recovered files (so no consumer has to re-audit the
surface): the entire recovered message corpus uses exactly three field
types — `bytes` (29 fields), `string` (9), `int32` (6) — plus one repeated
field (`store.ProductsGetReq.store_id`, repeated int32) and explicit
`optional` presence on most fields. There are no maps, oneofs, enums,
nested/repeated message references, streaming RPCs, or well-known-type
imports anywhere in the corpus. Two consequences:

- `test/registry-coverage.test.ts` builds representative values for exactly
  these kinds and fails loudly on any unknown field type, so a future
  recovered file with a new scalar automatically breaks the suite instead
  of silently skipping coverage.
- `test/bytes-contract.test.ts` pins the runtime shape of each kind: bytes
  decode to plain `Uint8Array` (never `Buffer`), `Buffer` is accepted on
  encode, and string/int32/repeated fields keep their native JS types.

## Service wrappers

`src/services/` contains typed wrappers for all 19 recovered services.
Each module exports the message types, codec objects (`encode` / `decode`)
built on protobufjs runtime types, the fully qualified service name, and a
typed client bound to a `Channel` through `RpcCaller`.

| Service | Module | RPCs |
| --- | --- | --- |
| `versionservice.MinecraftPatcherService` | `services/versionservice.ts` | CheckForUpdate, CheckForJarAssetsUpdate, CheckForBundleUpdate, CheckForBundleUpdateV4, CheckForBulkBundleUpdateV4, CheckForLauncherUpdate, FileHashUpdate, GetMinecraftClientVersions, GetUpdates, Analytics |
| `mcauth.MinecraftAuth` | `services/mcauth.ts` | Start, Auth |
| `servermapping.ServerMappingService` | `services/servermapping.ts` | GetServerInfo |
| `clientservice.ClientService` | `services/clientservice.ts` | ClientPlayerStat, GetPermsForUser, GetBacServerList, VerifyEncrypted |
| `clientcommunicatorstream.CommunicatorService` | `services/clientcommunicatorstream.ts` | Communicate, SingleCall |
| `auth.Auth` | `services/auth.ts` | VerifyEncryptedJWT, GetEncryptedPermissions |
| `menuservice.MenuService` | `services/menuservice.ts` | FetchMenuOptions |
| `cosmetics.CosmeticsService` | `services/cosmetics.ts` | DisableCosmeticPlain, EnableCosmeticPlain, AvailableCosmeticsPlain, UpdateCosmeticDataPlain, HasCosmeticBulk, PlayCosmetic, GetPendingImageUploads, EnableCosmeticBulkPlain, DisableCosmeticBulkPlain |
| `crashreporter.CrashService` | `services/crashreporter.ts` | ClientCrashData |
| `datapackservice.DataPackService` | `services/datapackservice.ts` | SearchDataPacks, IncrementPackStat |
| `gberrytest.GberryTestService` | `services/gberrytest.ts` | GberryTest |
| `hypixel.HypixelService` | `services/hypixel.ts` | GetLevelHeadPlain, GetHypixelData |
| `modprofileservice.ModProfilesService` | `services/modprofiles.ts` | CreateOrUpdateModProfile, GetModProfiles, BrowseModProfiles, TrackModProfileDownload |
| `playertracker.PlayerTracker` | `services/playertracker.ts` | Track |
| `registering.Register` | `services/register.ts` | Register |
| `resourcepacks.ResourcePacksService` | `services/resourcepacks.ts` | ResourcePacks |
| `store.Products` | `services/store.ts` | GetClient |
| `store.Ranks` | `services/store.ts` | GetClient |
| `streams.StreamService` | `services/streams.ts` | ClientStream |

Wrapper conventions:

- Message field names match the recovered definitions verbatim (snake_case,
  e.g. `server_id`, `server_icon_url`) because the loader keeps case.
- Client method names are camelCase; the gRPC method paths they call carry
  the recovered names (`/versionservice.MinecraftPatcherService/CheckForUpdate`).
- Decoded bytes fields are plain `Uint8Array`. Unset proto3 optional fields
  are omitted in decode output (protobufjs represents their presence via
  synthetic oneofs); `null` is accepted as unset on encode.
- `encode` validates against the recovered schema first and throws on
  mismatch. `decode` failures surface the recovered type name
  (`cannot decode <type>: <reason>`) instead of a bare protobufjs range
  error from deep call stacks.

## Per-service status

| Service | Parsed | Round-trip tested | Wire-verified |
| --- | --- | --- | --- |
| versionservice.MinecraftPatcherService | Yes | Yes | Not run |
| mcauth.MinecraftAuth | Yes | Yes | Not run |
| servermapping.ServerMappingService | Yes | Yes | Not run |
| clientservice.ClientService | Yes | Yes | Not run |
| clientcommunicatorstream.CommunicatorService | Yes | Yes | Not run |
| auth.Auth | Yes | Yes | Not run |
| menuservice.MenuService | Yes | Yes | Not run |
| cosmetics.CosmeticsService | Yes | Yes | Not run |
| crashreporter.CrashService | Yes | Yes | Not run |
| datapackservice.DataPackService | Yes | Yes | Not run |
| gberrytest.GberryTestService | Yes | Yes | Not run |
| hypixel.HypixelService | Yes | Yes | Not run |
| modprofileservice.ModProfilesService | Yes | Yes | Not run |
| playertracker.PlayerTracker | Yes | Yes | Not run |
| registering.Register | Yes | Yes | Not run |
| resourcepacks.ResourcePacksService | Yes | Yes | Not run |
| store.Products | Yes | Yes | Not run |
| store.Ranks | Yes | Yes | Not run |
| streams.StreamService | Yes | Yes | Not run |

"Parsed": the file's descriptors load and all its types resolve through the
registry (asserted for every file in `test/loader.test.ts`). "Round-trip
tested": encode/decode deep-equality on representative messages
(`test/roundtrip.test.ts`, `test/roundtrip-remaining.test.ts`).
"Wire-verified": decoded captured wire bytes; not run for any service (see
below).

## Wire-byte fixtures

No captured wire bytes exist. The repository contains no fixture files, the
reference artifacts hold no captured traffic, and runtime traffic capture is
blocked in the current environment (Linux without Wine, per
`documentation/LIMITATIONS.md`). No wire-byte fixture tests are included and
none were fabricated.

`test/wireformat.test.ts` contains structural assertions instead: encoded
output is checked against the protobuf wire format implied by the recovered
field numbers and wire types (tag bytes, varint encodings, length prefixes,
presence semantics). These expectations derive from the recovered
definitions, not from captured traffic.

`test/wire-conformance.test.ts` goes one step further and pins canonical
proto3 golden bytes computed by hand (packed repeated encoding, 10-byte
negative varints, UTF-8 byte-length prefixes, unset-optional presence) and
proves the decoder accepts both the packed canonical form and the legacy
expanded form for repeated fields. These are spec conformance goldens, not
captured traffic.

## Transport

`src/transport/channel.ts` defines `Channel` (`connect` / `send` / `close`)
modeling only the message boundary: a fully qualified method path plus
encoded request and response payloads. `src/transport/memory.ts` provides
`InMemoryChannel`, an in-process implementation with per-path handlers for
tests. No real network calls, hosts, or endpoints are implemented here;
endpoint reconnaissance belongs to a separate lane.

`src/clients.ts` provides `createAllClients(channel, registry)`, which binds
all 19 recovered service clients (store contributes `products` and `ranks`)
to one shared `RpcCaller` for consuming lanes:

```ts
import { loadProtoRegistry, createAllClients } from './src';

const clients = createAllClients(channel, loadProtoRegistry());
const response = await clients.streams.clientStream({ message: payload });
```

## Usage

```ts
import {
  loadProtoRegistry,
  createRpcCaller,
  InMemoryChannel,
  mcauth,
} from './src';

const registry = loadProtoRegistry();
const codecs = mcauth.makeMcauthCodecs(registry);

const channel = new InMemoryChannel({
  '/mcauth.MinecraftAuth/Auth': (request) => ({ payload: request.payload }),
});
await channel.connect();

const client = mcauth.createMinecraftAuthClient(createRpcCaller(channel), codecs);
const response = await client.auth({ message: new Uint8Array([1, 2, 3]) });
await channel.close();
```

## Build and test

- `npm run typecheck` — `tsc --noEmit` (clean).
- `npm test` — compiles and runs the suite with the Node test runner
  (61 tests, all passing; includes registry-wide coverage that dynamically
  round-trips all 40 recovered message types, resolves all 47 RPC
  request/response types, pins canonical proto3 wire goldens, exercises the
  loader's failure path, and pins the bytes runtime contract). Requires
  Node >= 18.

## Limitations

- Most recovered messages carry the ByteMessage pattern (`bytes message = 1`):
  the inner payload is encrypted at the application layer by the native
  modules, so the layer works with opaque payloads only.
- The real transport (TLS, hosts, endpoints) is not part of this lane; the
  native modules own the network stack in the original application.
