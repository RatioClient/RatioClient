# Recovered gRPC service definitions

Recovered from the 4.5.12 native modules (`launcher.node`, `native-modules/badlion_electron.dll`, `badlion_js.dll`) by extracting the serialized `FileDescriptorProto` blobs embedded in the binaries (gRPC C++ embeds each service's descriptor as a string literal). Field names, numbers, types, and RPC signatures are as recovered; formatting and file headers are reconstructed.

Reproduction: `scripts/recover_protos.py <binary> <output-dir>` (see scripts/README.md).

## Recovered services (17 files)

| File | Service | Key methods |
| --- | --- | --- |
| `auth.proto` | Auth | VerifyEncryptedJWT, GetEncryptedPermissions |
| `clientcommunicatorstream.proto` | CommunicatorService | Communicate, SingleCall |
| `clientservice.proto` | ClientService | ClientPlayerStat, GetPermsForUser, GetBacServerList, VerifyEncrypted |
| `cosmetics.proto` | CosmeticsService | Enable/Disable/Play/Available cosmetics (plain + bulk) |
| `crashreporter.proto` | CrashService | ClientCrashData |
| `datapackservice.proto` | DataPackService | SearchDataPacks, IncrementPackStat |
| `gberrytest.proto` | GberryTestService | GberryTest (test service) |
| `hypixel.proto` | HypixelService | GetLevelHeadPlain, GetHypixelData |
| `mcauth.proto` | MinecraftAuth | Start, Auth |
| `menuservice.proto` | MenuService | FetchMenuOptions |
| `modprofiles.proto` | ModProfilesService | CreateOrUpdate/Get/Browse mod profiles, TrackModProfileDownload |
| `playertracker.proto` | PlayerTracker | Track |
| `register.proto` | Register | Register |
| `resourcepacks.proto` | ResourcePacksService | ResourcePacks |
| `servermapping.proto` | ServerMappingService | GetServerInfo |
| `store.proto` | Products, Ranks | GetClient |
| `streams.proto` | StreamService | ClientStream |
| `versionservice.proto` | MinecraftPatcherService | CheckForUpdate (jar assets, bundle, bundle V4, bulk bundle V4, launcher), FileHashUpdate, GetMinecraftClientVersions, GetUpdates, Analytics |

## Observations

- Most request/response payloads are opaque `bytes message = 1` ("ByteMessage" pattern): the inner payload is encrypted at the application layer, consistent with the Chilkat crypt linkage in the native modules. The service surface is recoverable; inner message bodies require runtime analysis.
- `versionservice.MinecraftPatcherService` is the launcher↔backend **client update protocol**: versioned requests (`int32 version`) plus `FileHashUpdate` for integrity data. This is the in-app counterpart to the electron-updater feed documented in reconnaissance/NETWORK.md.
- `servermapping.GetServerInfoResponse` carries `server_icon_url`, `server_id`, `server_name` (per-IP server lookup).
- Third-party transitive descriptors (envoy, google, udpa, validate, xds) were also present in the binaries but are stock upstream schemas and are not committed here.
