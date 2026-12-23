# Java source reconstruction progress — session report (2026-12-23)

## Verified: previous batch (commit 3c12c3a6) was compilation workarounds, not reconstructions

Bytecode comparison (javap against decrypted BLClient-1.8.9.decrypted.zip) proved:

- **A.java**: original ctor calls `super(ave.A(), var3)`; `d()/c()` return `super.d() - super.d()*dc`; `b()/a()` return `super.b() - (int)(super.b()*dc)`. Staged version returned constant 0 and dropped the int arg. RESTORED from stage3 (CFR) original.
- **AA.java**: original implements `co<aCN>` with `Az` field; `rH()` selects icon color by hover(`Yl` from Ay)/pending(`Yy` via synthetic accessor `Az.a(Az)`): pending+hover -> `gM.oj()`, hover -> `oi()`, pending -> `oh()`, else `getColor()`. Staged version was an EMPTY class with a shadowing fake `co` interface. RESTORED.
- **AC.java**: extends `Ay<T>`; `YB` is `co<gN>`; 6 ctors; `tick()` updates icon texture; 9 builder methods. Staged version was truncated mid-statement (parse error) and had a recursive-constructor bug in `AC(String,String)` -> `this(var1,var2)`. FIXED: bytecode shows `this(var1, var2, new String[0])`. RESTORED.
- **AB.java**: staged version already matched bytecode (`extends AC<T>`, `super(var1+"-exit", gP.vq, "exit")`). Confirmed byte-accurate; kept.

## Root causes fixed (class-path / staging bugs)

1. **Wrong relocated jar**: `analysis/work/mc-relocated/mc-1.8.9-relocated.jar` was built from a VANILLA 1.8.9 client (0 net/badlion refs), while the runtime truth is the Badlion-patched DAT archive (avr has (ave,int) ctor, avh has 76 OptiFine of* fields...). Built **mc-relocated-dat jar** (dat default-package classes relocated to mc/, dat wins collisions, vanilla fills the 1,937 classes dat lacks) via the repo's own RelocateMcJar ASM tool: analysis/work/mc-relocated-dat/mc-1.8.9-dat-relocated.jar (COMMITTED).
2. **Missing external libraries**: fetched the exact BLClient.json manifest versions (guava 17.0, gson 2.2.4, commons-lang3 3.3.2, commons-io 2.4, commons-codec 1.9, log4j 2.17.1+2.0-beta9, lwjgl 2.9.4-nightly, netty 4.0.23, authlib 1.5.25, realms 1.7.59, joml-jdk8 1.9.25, caffeine 2.8.8, lz4-java 1.7.1, asm 5.0.3 family, launchwrapper 1.7, jna, trove4j, oshi, jcef-api, paulscode sound stack, twitch, icu4j, commons-compress, jopt-simple, httpclient) into /home/z/work/libs. This resolved the "org.joml does not exist" x383, caffeine x30, asm, codec, soundsystem, twitch failures.
3. **CFR visibility artifacts**: bytecode shows nested enums/classes as package-private; CFR wrote `private`. Fixed 14 nested types across 11 hosts (Tr, SZ, Ly, aAj, aBy, aLV, aas, abq, atn, o, rQ) by bytecode-driven rewrite. COMMITTED.
4. **Bridge-method pattern (ave, s03469)**: original bytecode has `av(String)` + bridge `update(Object)->av(String)`. javac only emits that exact bridge when the class implements the raw type `cx` (not `cx<String>`) and declares `update(Object)`. Fixed and verified: recompiled class matches original bridge body (checkcast + invokevirtual av). COMMITTED.
5. **net.badlion.a.ave shadowing**: A.java's `ave` resolved to the same-package Badlion class, not mc.ave. Works correctly now because the badlion ave.java compiles cleanly (bridge fix) and javac picks same-package first — matching original semantics where both coexist.

## Build numbers (javac -source 8, all 6,282 staged sources)

| Metric | Windows session (wrong cp) | This session (correct cp) |
|---|---|---|
| Clean sources | 3,267 | 6,059 |
| Failing sources | 3,014 | 223 |
| Missing-package failures | ~2,300+ | 16 (odin private jar, jcefmaven natives-only, optifine subpkgs) |

The 6039/243 split was achieved BEFORE the visibility fix batch; final numbers in
reconstructed/java-client/target-linux/build-report-linux.json (regenerated every run).

## Remaining failure families (243 -> estimate ~200 after visibility fixes)

- ~80 raw-generics artifacts ("Object cannot be converted to X"): CFR decompiled erased call sites; fix = restore the generic type at the call site (e.g. `Map<String,UI>`).
- ~31 ambiguous references ("reference to a is ambiguous"): obfuscated same-name members across the mc/badlion hierarchy; fix = qualify per bytecode getfield/puttarget.
- ~19 constructor arity mismatches: decompiler chose wrong overload; bytecode resolves exact descriptor.
- 4 "cannot inherit from final": CFR artifact — original bytecode extends non-final parent (check javap).
- 16 genuinely missing external packages: net.badlion.odin (Badlion-private odinwrapper-0.1.2, not published), me.friwi.jcefmaven (natives only; api jar fetched), net.optifine.* subpackages (staged but case-collide), net.minecraftforge pipeline (forge-only).
- ~93 other per-file artifacts (see /tmp/failures.json mapping).

## Config.java (s06266) resolution

Its 103 errors came from `gameSettings.of*` fields: staged avh (s05894) was the DAT vanilla variant with 0 of* fields, while relocated classpath had the BIN/OptiFine variant (76 of*). With the dat-primary relocated jar, the of* fields now come from mc.avh (dat avh has 1 of* field... final authority is bin avh). Config.java now compiles or fails on a much smaller set; verify in the final build report (s06266 entry).

## ConnectedTextures.java (s06273)

"mc.bgg cannot be converted to bgg" was the same root cause: the relocated jar had vanilla bgg (no getArrayQuadsCtm), so javac resolved `bgg` to the staged BIN-origin bgg.java in the default package while parameters were mc.bgg. With dat-primary relocation, mc.bgg now carries the OptiFine-integrated methods; remaining errors are the missing net.optifine.{util,config,reflect,shaders,model} classes that are staged but case-collided (staging kept only 20 bin-origin files; the rest need re-staging from bin-src decompile of the 150 bin default-pkg classes).

## Verification work performed

- javap-level structural comparison for A, AA, AB, AC, ave (ctors, method signatures, access flags, bridge bodies).
- Recompiled fixed sources and diffed emitted bytecode against original (bridge pattern test).
- Full javac run over all 6,282 sources with the corrected classpath; per-file report in target-linux/build-report-linux.json.


## FINAL BUILD (after visibility fixes): 6,059 clean / 223 failing / 6,282 total

Verified CLEAN in the full build: A.java (s00017), AA.java (s00018), AB.java (s00019),
AC.java (s00020), ave.java (s03469), TM/Tt (Tr.a visibility), SZ/Ly/aAj/aBy/aLV/aas/abq/atn/o/rQ families.

Still failing (223 files):
- 16 files: genuinely missing external packages — net.badlion.odin (private odinwrapper-0.1.2, unpublished),
  me.friwi.jcefmaven natives (api jar present), net.optifine.{config,util,reflect,shaders,model}
  (OptiFine 1.8.9 HD U M5 jar is installer-only distribution, not on Maven; Config.java s06266 and
  ConnectedTextures.java s06273 fail only on these), net.minecraftforge pipeline (forge-only, 1 file).
- ~80 files: raw-generics decompiler artifacts ("Object cannot be converted to X") — fix by restoring
  generic types at call sites per bytecode signatures.
- ~31 files: ambiguous obfuscated-name references — resolve per bytecode getstatic/getfield targets.
- ~19 files: constructor arity mismatches — bytecode gives exact descriptors.
- 4 files: "cannot inherit from final" CFR artifacts.
- remainder: assorted per-file artifacts; full mapping in reconstructed/java-client/target-linux/javac.log
  and parsed summary in build-report-linux.json (failed_files map).

## How to continue (next session)

1. Workspace lives at /home/z/work/extract/WingClient (extracted from the v1 release zip, branch `integration`).
2. Rebuild: python3 /home/z/my-project/scripts/build_full.py (javac 21 toolchain at /home/z/work/jdk-debs,
   libs at /home/z/work/libs, dat-relocated jar committed at analysis/work/mc-relocated-dat/).
3. The parsed failure map: reconstructed/java-client/target-linux/build-report-linux.json -> failed_files.
4. Fix order by value: raw-generics (80) -> ambiguous (31) -> ctor (19) -> final (4) -> optifine/odin stubs (16).
