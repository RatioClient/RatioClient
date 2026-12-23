# Discovered network destinations

All entries below are from static analysis of the 4.5.12 binaries and inspection of the Windows runtime artifacts. The local JVM-agent → launcher gRPC channel is identified by strings; external backend traffic has not been captured at runtime.

## Launcher update infrastructure (verified)

`resources/app-update.yml` (electron-updater 6.3.0, generic provider):

- URL: `https://client-updates.badlion.net/moonsworth`
- Channel: `latest` → resolves to `https://client-updates.badlion.net/moonsworth/latest.yml`
- `useMultipleRangeRequest: false`, cache dir name `@badlionnative-desktop-updater`
- `publisherName`: ESL Gaming Online, Inc. / ESL Gaming GmbH / Moonsworth, LLC (signature subject allow-list for the downloaded installer)

### Feed protocol (confirmed by fetching `latest.yml` on 2026-12-15)

The feed returned HTTP 200 with this exact structure (values as served that day):

```yaml
version: 4.5.13
files:
  - url: Badlion Client Setup 4.5.13.exe
    sha512: <base64 sha512>
    size: 155026432
path: Badlion Client Setup 4.5.13.exe
sha512: <base64 sha512>
releaseDate: '2026-02-27T15:13:58.159Z'
```

**The live feed serves 4.5.13, one patch release above the 4.5.12 reference.** The developer's warning is confirmed: a stock 4.5.12 installation that performs its startup update check will be offered 4.5.13 and, with user consent through the updater UI, will download and install it. The reference 4.5.12 installer must be kept away from this endpoint (see "Endpoint strategy").

### Update behavior (verified in `app/background.js`, main process)

- `autoUpdater.autoInstallOnAppQuit = false` — installs never happen silently on quit.
- `autoUpdater.autoDownload = false` — downloads are explicitly triggered.
- `checkForUpdates()` runs once at startup.
- All updater events are forwarded to the updater window (`checking-for-update`, `update-available`, `update-not-available`, `download-progress`, `update-downloaded`, `error`).
- On `update-downloaded`, only if the updater window is the active window: native teardown via `launcher.node`'s `suicide()` callback, then `quitAndInstall(true, true)`.
- Download errors are classified (`net::ERR_*` list) and surfaced to the UI as `error`; the application continues running the installed version.

### Endpoint strategy for the 4.5.12 baseline

- Pointing the provider URL at `https://example.com/` makes the startup check fetch `https://example.com/latest.yml` and fail (404 → `error` event). The application keeps running 4.5.12; the UI shows an update error. Functionally safe, visually noisy.
- The reconstruction should use a controlled metadata endpoint (or disable the updater) so the 4.5.12 baseline is reproducible. The original endpoint stays documented here and in the reconstruction notes.
- Never let the reconstructed launcher point at the live `client-updates.badlion.net/moonsworth` feed during testing.

## Loopback services

- `127.0.0.1:<BLC_PORT>` — local gRPC endpoint used by the `badlion_js.dll` JVMTI client (`[GRPCWrapper] Connecting locally to: `, `BLC_PORT` environment variable read at init). The channel implements `clientcommunicatorstream.CommunicatorService` (`Communicate` bidi stream, `SingleCall` unary; schema in `recovered/proto/clientcommunicatorstream.proto`; the only protobuf field is `bytes command = 1`).
  - Payload encryption (verified in `badlion_js.dll`, Chilkat `CkCrypt2`): JSON bodies are encrypted with **AES-256-ECB, PKCS#7 padding, Base64 output** (`aes`, `ecb`, key length 256, `PaddingScheme=0`, `EncodingMode=base64`; `SetEncodedKey`/`SetEncodedIV` receive the key/IV as `"hex"` strings). Client-to-server `SingleCall` requests use key hex `537B6D343E473B2B5F534B3D774A7E342156536A5C223332382766347B325172` (hex decode yields the 32-byte key `S{m4>G;+_SK=wJ~4!VSj"328'f4{2Qr`) and IV hex `63752A5868224E404D455C732C5F3366`; server-to-client `SingleCall` responses and `Communicate` payloads use key hex `332B3547565A3F6E404870404879394C6D23665A404A413F53565A3F6E405F2B` (`3+5GVZ?n@Hp@Hy9Lm#fZ@JA?SVZ?n@_+`) and IV hex `4848776A50233938723266214D6D3565`. Both IVs are configured on the `CkCrypt2` instance, but ECB mode does not use them.
  - Envelope and commands: plaintext JSON objects are built with `CkJsonObject` (`sender` and `command` via `SetIntOf`, `blc_version` via `SetStringOf`) and serialized with `Emit`; clients send `sender=1`. `ReportViolationsToServer` (`0x316f0`) calls `SingleCall` with `command=17` (`0x11`) and `blc_version`; `GetBLCSettings` (`0x32ec0`) calls `SingleCall` with `command=18` (`0x12`), decrypts the response JSON and reads `blc_log_retention_time`. `ProcessCommunication` (`0x31c80`) opens `Communicate`, sends plaintext `command="zing"`, treats plaintext `"zong"` as the handshake marker (`Zing Zong Started.`), and decrypts every other `command` payload as JSON; it requires a non-empty JSON object with integer `sender` (must be nonzero) and `command`, and `command=4` logs `Command: kys` and sets the shutdown flag.
- `local.badlion.net:3000` — alias for the launcher's own express asset server (see table below).

## Hosts referenced by the launcher UI/renderer (verified strings)

| Host | Purpose | Evidence |
| --- | --- | --- |
| `assets.badlion.net` | Static assets; `client/launcher_cache/` path used by launcher code | background.js + renderer bundles |
| `owlmessenger.badlion.net` | Owl chat/messaging service | background.js + chat bundle (54 refs) |
| `www.badlion.net` | Website/account web endpoints | renderer bundle (30 refs) |
| `skins.badlion.net`, `cosmetics.badlion.net`, `store.badlion.net` | Player-facing services | renderer bundle |
| `support.badlion.net`, `status.badlion.net`, `suggestions.badlion.net` | Support/status/suggestions | renderer bundle |
| `local.badlion.net:3000` | Local express asset server inside the launcher (dev/prod alias) | background.js |
| `login.live.com/oauth20_authorize.srf` | Microsoft OAuth (Minecraft account login) | background.js |
| `https://github.com/BadlionClient/premium-client/blob/...` | Dead source-link comment (original source repo reference) | background.js |

## Backend services (identified, hosts not yet extracted)

`launcher.node` embeds gRPC/protobuf service definitions: `versionservice` (`GetMinecraftClientVersionsRequest`), `mcauth` (`MinecraftAuth`), `MinecraftPatcherService`, `servermapping` (`GetServerInfoRequest/Response`). `badlion_electron.dll` embeds `auth.pb`, `cosmetics.pb`, `crashreporter.pb`, `datapackservice.pb`, `hypixel.pb`, `menuservice.pb`, `modprofiles.pb`, `playertracker.pb`, `clientcommunicatorstream.pb`. The external gRPC channel hosts are constructed at runtime (obfuscated string literals in `launcher.node`) and remain unresolved; the local agent channel is documented above.

## Unresolved

- Exact external gRPC backend hosts and TLS/auth scheme for the services above. The only host consumers observed so far are local (`127.0.0.1:<BLC_PORT>`) and the launcher's asset cache.
- Minecraft version/library/asset source hosts used by `launcher.node` (expected: Mojang piston-meta; not yet verified in strings).
- Badlion account authentication endpoints (renderer shows `check-auth`, `backend-auth-state-complete` IPC channels; server-side flow not yet mapped). Live Microsoft token exchange is blocked by an expired account token in the reference workspace; the last login attempt ended in `INVALID_TOKEN`.
