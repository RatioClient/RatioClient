# Java source reconstruction — session 37 report (2026-12-27, part 2)

## Headline

209 → **~204 failing**. The S36-discovered gate classes now ALL compile:
**YC.java (100 errors → 0), Yl.java (14 → 0), auX.java (2 → 0)**. Ninth long-tail
wave cleared 9 more files (cm, v/g, PlayerConfigurations family, RenderEnv,
cqAxisHelper, y, B/A, aax/aas).

## Gate-class fixes (wave 1-2)

YC.java 100→0 (13 CFR mangle families):
1. Nested class YC$a restored (CFR split it out but never staged): 3×List<File>
   (aRV/Dv/aRW) + File aRX + String aRY + volatile Yl aRZ + volatile boolean aSa
   + synthetic bridge ctor.
2. 11 gson registerTypeAdapter lambdas cast to (InstanceCreator) — jar
   invokedynamic proves InstanceCreator targets; javac21 rejects lambda→Object.
3. inputStream slot-reuse → dE dE2 (jar bytecode: same slot holds db.fu()).
4. o(File) pair slot: BufferedReader (x.w) THEN Pair reuse → split pair2.
5. Reflection loops: Field aBX3 (was annotation type), ZU/aBX-vs-Iterator splits,
   object2 Map<String,String>, objectArr Object[].
6. string3 String→YB slot confusion; Pair.of raw casts → type witnesses;
   yq2 for-shadow + MutableBoolean (dE.is() returns MutableBoolean per jar).
7. toJsonTree JsonElement slot; anY wildcard ArrayList; aRJ typed entry loops;
   aRI.put asSubclass cast.

Yl.java 14→0: var4_8 'void declaration'→int; bF.mz() (Yq) cast; YK.values() loop;
passEvent List<UI> entities vs eV split — **UI.XG() returns MC (own invalidate())**;
aFL.a((aFJ)null) per jar.
auX.java 2→0: biP() List<auW>; a(auW)→compareTo.

## Long-tail wave 3 (9 files)

- cm: synthetic 3rd-arg ctor calls (CFR kept jar bridge params) → 2-arg; next() covariant T[].
- v/g: g.c.f→e (jar accessor name); c(g) typed List<g.d>.
- PlayerConfigurations family: never-decompiled OptiFine classes — updated stubs to
  real call surface (HttpUtils.getPlayerItemsUrl() no-arg; PlayerConfiguration.
  renderPlayerItems(bbj,bet,float,float); new PlayerConfigurationReceiver stub;
  FileDownloadThread 2-arg bridge).
- RenderEnv: arrayQuadsCtmMultipass bgg[][]→List per jar.
- cqAxisHelper: bare static-import of enum constants invalid → qualified mc.cq.a.X.
- y.java: guava builder explicit type witnesses ×4.
- B/A: A.B(Map<String,WY>) setter restored from jar bytecode (cDA=map; return map).
- aax/aas: eC/eD boolean setters from jar putstatic bodies; b(String,aat) bridge;
  aax call → 2-arg per jar invokespecial.

## Numbers

Committed: 209 → 206 (Yl/auX commit) → ~204 (wave 3 commit bdc8a536f).
Clean files: 6,165 → 6,168+. Cumulative S23→S37: 1,408 → ~204.

## Playbook additions

1. **Synthetic 3rd-arg ctor**: CFR keeps jar bridge ctor params (Class, Iterable[],
   OuterClass) at NEW sites — drop the trailing synthetic arg to match the real ctor.
2. **Enum static-import**: never static-import enum constants as methods; qualify.
3. **Stubs must track real call surface**: when updating javac-trial stubs, re-read all
   staged call sites first (arity + types), don't copy the old stub's shape.
4. **UI.XG() family**: XG() returns MC in this codebase (not eV) — check receiver
   before typing invalidate() calls.

## S38 plan

1. Re-census (the last build's full log wasn't read before the session ended —
   verify the ~204 number, get exact error families).
2. Continue the long tail (bpx$1, vX/vP, PP/Qh-Qd inference, aax last errors, AioEnumNames...).
3. When failing < ~50: start packaging the jar (MANIFEST, resource merge, target-linux
   layout) and runtime verification against the original.
