# wing-e2e

Cross-package contract tests for the reconstructed Wing launcher stack.
This package ships no product code: it imports the built surfaces of the
other packages and asserts the seams the parallel lanes built against each
other actually hold.

## What is proven

`test/broker-renderer-contract.test.js` — native-core -> renderer:

- every renderer-direction event in `BROKER_EVENT_CATALOG`
  (`check-auth`, `sanity-error`, `launcher-error`) is whitelisted in the
  renderer receive catalog, and every main-direction event
  (`copy-image`, `open-microsoft-prompt`, `close-microsoft-prompt`) is not;
- broker JSON emitted by the native core parses into the recovered renderer
  handler results (`sanity-error` -4 with and without the `server` field,
  `launcher-error` nonzero gate);
- `check-auth` emission drives the renderer `getAuthStatus` re-poll with an
  unconsumed payload and the recovered 0/-11 healthy-code set;
- the `messageBroker` two-callback registration contract and the
  pre-registration buffering behavior (documented reconstruction decision,
  `native-core/src/broker.ts`).

`test/launch-rpc-contract.test.js` — launcher -> gRPC:

- every recovered launch method shape (`LAUNCH_METHOD_SHAPES`) accepts a
  well-formed call and rejects arity/type violations;
- representative RPCs round-trip through a full client -> channel ->
  handler loop with `InMemoryChannel`: `auth.Auth` bytes (plain
  `Uint8Array`, never `Buffer`), `store.Products` repeated int32
  `store_id` (the only repeated field in the corpus), and a negative int32
  version on `versionservice.MinecraftPatcherService`;
- unregistered channel paths fail explicitly (no silent endpoints).

## Layout

- The gRPC, native-core and launcher surfaces are CommonJS build outputs;
  they are imported with `createRequire` against their `dist/` trees.
- The renderer surfaces are plain ESM sources (the renderer ships no build
  for its modules) and are imported directly.
- No package dependencies: `npm run setup` builds the three sibling
  packages (`grpc` first: native-core typechecks against the wing-grpc
  build), then `npm test` runs the suites.

## Run

```
npm test
```

Offline; no reference workspace required (the verbatim string assertions
live in the per-package suites).
