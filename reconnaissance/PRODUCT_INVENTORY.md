# Badlion Client 4.5.12 — Complete Product Inventory

Status: verified by static analysis of the release asset, the installed Windows 4.5.12 tree,
and the runtime-downloaded Java client. All component paths are relative to the repository root.

## Workstream Summary

- **Java client**: 7 components
- **Native runtime**: 1 components
- **Launcher**: 2 components
- **Backend integration**: 2 components
- **UI and assets**: 3 components
- **Build and distribution**: 2 components
- **Compatibility and testing**: 2 components

## Missing / Blocked Components

- **custom_jvmti_classloader_badlion_js_dll_runtime**: badlion_js.dll JVMTI agent required to load transformed class bytes; standard JVM loading fails with ClassFormatError on original classes.
  - Blocks: java_client_runtime, end_to_end_launch
- **native_lwjgl_dependencies**: LWJGL native libraries required for rendering initialization.
  - Blocks: java_client_runtime, graphical_initialization
- **microsoft_token_exchange**: OAuth2 token exchange endpoint not statically recoverable from the bundle; injected-exchanger contract is the documented interface.
  - Blocks: authentication, account_features
- **external_grpc_hosts**: External gRPC channel endpoints constructed at runtime; not yet extracted.
  - Blocks: backend_integration, live_network_validation
- **expired_reference_token**: Reference account ms_jwt expired; last login attempt ended INVALID_TOKEN.
  - Blocks: authentication_testing

## Detailed Inventory

### Java client

#### BLClient-1.8.9.decrypted.zip
- Location: analysis/out/client/BLClient-1.8.9.decrypted.zip
- Type: encrypted_java_archive
- size_bytes: 10618743
- sha256: 184b4f536661055b297f002a5e7496ddb18e8fbfa5d85a770f002282a555060c
- class_count: 7227
- resource_count: 42
- recovery_status: recovered_decrypted
- verification_status: verified_crc
- provenance: original_runtime_artifact

#### BLClient-1.8.9-bin.decrypted.zip
- Location: analysis/out/client/BLClient-1.8.9-bin.decrypted.zip
- Type: encrypted_java_archive
- size_bytes: 486913
- sha256: a6e02d88a8ae45fa2671e37a12db792f83f1bc9ce46c6f668761daa5ba4b6d04
- class_count: 168
- resource_count: 0
- recovery_status: recovered_decrypted
- verification_status: verified_crc
- provenance: original_runtime_artifact

#### dat-src
- Location: analysis/out/decompiled/client-1.8.9/dat-src
- Type: decompiled_java_source
- file_count: 6265
- recovery_status: decompiled
- verification_status: parse_checked
- provenance: recovered_original

#### bin-src
- Location: analysis/out/decompiled/client-1.8.9/bin-src
- Type: decompiled_java_source
- file_count: 138
- recovery_status: decompiled
- verification_status: parse_checked
- provenance: recovered_original

#### mc-src
- Location: analysis/out/decompiled/client-1.8.9/mc-src
- Type: decompiled_java_source
- file_count: 1612
- recovery_status: decompiled
- verification_status: parse_checked
- provenance: recovered_original

#### staged_java_sources
- Location: reconstructed/java-client/src/main/java
- Type: staged_java_source
- file_count: 6281
- recovery_status: staged
- verification_status: javac_trial
- provenance: reconstructed_from_decompiled

#### java_client_build
- Location: reconstructed/java-client/
- Type: build_pipeline
- jdk: 1.8.0_202
- recovery_status: implemented
- verification_status: build_run
- provenance: reconstructed

### Native runtime

#### native_core_reconstruction
- Location: reconstructed/native-core/
- Type: native_reconstruction
- source_files: 12
- recovery_status: partially_reconstructed
- verification_status: tested
- provenance: reconstructed

### Launcher

#### app_asar_extracted
- Location: analysis/out/asar/
- Type: electron_app_archive_extracted
- recovery_status: extracted
- verification_status: inspected
- provenance: original_installer_payload

#### launcher_reconstruction
- Location: reconstructed/launcher/
- Type: launcher_reconstruction
- source_files: 23
- runtime: electron_30.0.6
- recovery_status: skeleton_implemented
- verification_status: type_checked_tests
- provenance: reconstructed_from_bundle

### Backend integration

#### proto_service_definitions
- Location: recovered/proto/
- Type: protobuf_schema
- file_count: 18
- recovered_rpcs: 47
- recovery_status: recovered_from_binaries
- verification_status: schema_inspected
- provenance: original_binary_embedded

#### grpc_reconstruction
- Location: reconstructed/grpc/
- Type: grpc_reconstruction
- recovery_status: reconstructed
- verification_status: tested_61_tests
- provenance: reconstructed

### UI and assets

#### recovered_renderer_modules
- Location: recovered/renderer/modules/
- Type: recovered_renderer_source
- module_count: 39
- recovery_status: recovered_from_bundle
- verification_status: inspected
- provenance: original_renderer_bundle

#### renderer_reconstruction
- Location: reconstructed/renderer/
- Type: renderer_reconstruction
- recovery_status: reconstructed
- verification_status: tested
- provenance: reconstructed

#### java_client_assets
- Location: analysis/out/decompiled/client-1.8.9/dat-src/assets + assets.minencraft
- Type: client_assets
- recovery_status: extracted_from_archive
- verification_status: byte_verified
- provenance: original_runtime_artifact

### Build and distribution

#### installer_reference
- Location: GitHub Release asset: Badlion.Client.Setup.4.5.12.exe
- Type: installer
- recovery_status: reference_asset_only
- verification_status: sha256_recorded
- provenance: original_installer
- Note: Not committed to Git (155 MB, GitHub 100 MB/file limit)

#### ci_verify_workflow
- Location: .github/workflows/verify.yml
- Type: ci_pipeline
- recovery_status: implemented
- verification_status: green_on_integration
- provenance: reconstructed

### Compatibility and testing

#### tools/test
- Location: tools/test
- Type: test_suite
- recovery_status: implemented
- verification_status: run_in_ci
- provenance: reconstructed

#### scripts/test
- Location: scripts/test
- Type: test_suite
- recovery_status: implemented
- verification_status: run_in_ci
- provenance: reconstructed

## Machine-readable output

See `analysis/out/product_inventory.json` for the complete structured inventory.
