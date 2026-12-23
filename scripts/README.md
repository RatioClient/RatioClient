# Analysis scripts

Scripts used during reconnaissance of the original 4.5.12 application. They are committed so every documented finding can be reproduced from the release asset.

Requirements: Python 3.8+, `pip install pefile protobuf`, and (for installer extraction) a static 7-Zip binary (https://www.7-zip.org/, e.g. `7zz`).

## Pipeline used for the 4.5.12 inventory

1. Extract the NSIS installer payload:
   `7zz x "Badlion Client Setup 4.5.12.exe" -o extracted/` → `$PLUGINSDIR/app-64.7z`
2. Extract the application payload:
   `7zz x "$PLUGINSDIR/app-64.7z" -o app/`
3. Extract the launcher archive:
   `python3 scripts/asar_extract.py app/resources/app.asar asar/`
4. Recover gRPC definitions from native modules:
   `python3 scripts/recover_protos.py app/native-modules/launcher.node recovered/proto/`
   (run for each of `launcher.node`, `badlion_electron.dll`, `badlion_js.dll`; stock third-party descriptors are filtered out of the repository)
5. Inspect PE metadata and exports:
   `python3 scripts/pe_info.py <exe>`, `python3 scripts/pe_exports.py <dll>`

## Script reference

| Script | Purpose |
| --- | --- |
| `asar_extract.py` | Dependency-free Electron asar extractor (header pickle + JSON index + payload copy) |
| `recover_protos.py` | Scans a binary for serialized `FileDescriptorProto` blobs, validates by re-serialization, writes reconstructed `.proto` files |
| `hexctx.py` | Hexdump context around byte-pattern occurrences in a binary (string layout analysis) |
| `pe_info.py` | PE version-info resource, header, and section summary (requires `pefile`) |
| `pe_exports.py` | PE export table dump (requires `pefile`) |
| `verify_integration.py` | Coordinator gate: lane ancestry matrix plus all package suites (tracked by the verify-gate component) |
| `electron_boot_smoke.py` | Real-runtime boot verification: runs the reconstructed launcher under Xvfb with the Electron binary and asserts the recovered boot-sequence markers |

## Real-runtime boot smoke

`python3 scripts/electron_boot_smoke.py` executes the reconstructed Electron main process under Xvfb (no `launcher.node` — the recovered pre-ready load-error path) and asserts the boot markers. It skips cleanly when the Electron binary or Xvfb is absent (the CI shape, where `ELECTRON_SKIP_BINARY_DOWNLOAD=1` keeps the binary out of `node_modules`).

- **Wiring markers** (required): native load-error handling, wiring completion, asset cache startup, main window, cookie cleanup, and the chat window over the real `session.fromPartition` partition.
- **Renderer markers** (reported, not required): dom-ready lines depend on Chromium's network-service utility process spawning inside the container — verified in one full boot, but blocked on sandbox instances where the utility spawn fails. The script reports both tiers and never fakes either.
- The script terminates the whole process group: the app under a blocked event loop survives SIGTERM (its quit handlers need the loop), so SIGKILL on the group is the fallback.

Requires: the Electron binary (`npm ci --prefix reconstructed/launcher` without `ELECTRON_SKIP_BINARY_DOWNLOAD`) and `Xvfb` on PATH.

## Regression tests

The deterministic core of the tooling is pinned by executable regression suites:

```
python3 -m unittest discover -s scripts/test   # requires `pip install protobuf`
python3 -m unittest discover -s tools/test     # no dependencies
```

- `scripts/test/test_recover_protos.py` covers the protobuf wire-format walker, the descriptor candidate scanner, the `.proto` renderer and an extract round-trip through the real protobuf runtime — the code that produced `recovered/proto/`, the contract source for the reconstructed gRPC layer.
- `scripts/test/test_verify_integration.py` covers the lane gate's ancestry matrix and its package pass/fail parsing.
- `tools/test/` (documented in `documentation/PROGRESS.md`) covers the progress generator and the suite runner behind the dashboards and the README badge.

Both suites execute on every push (the `tooling` job of the `Verify` workflow). The corpus-gated renderer extraction scripts stay validated by the recovered artifacts they produced.
