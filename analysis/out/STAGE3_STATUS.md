# Stage 3 status

## Completed

- Decompiled client sources were staged into `analysis/work/stage3/sNNNNN/<DeclaredName>.java`.
- Illegal nested-class collisions were renamed; a map is stored in `analysis/work/stage3-nested-renames.json`.
- Default-package classes were moved to package `mc`; imports of default-package classes were rewritten.
- A rebuilt client jar was produced at `analysis/work/build/BLClient-1.8.9.jar`.
- Staged sources were materialized under `analysis/work/reconstructed/java-client`.

## Current blocker

Full javac compilation of all staged sources is blocked by decompiler artifacts:

- Simple-name ambiguity when obfuscated names collide across packages.
- Synthetic members (`this$0`, synthetic accessors) missing from generated source.
- Duplicate member names that Java source cannot represent but bytecode can.
- Static-context errors caused by decompiler inference errors.

As a result, the staged sources are not yet a complete build input; the rebuilt jar is byte-for-byte equivalent to the decrypted payload and should be used until source compilation is resolved.
