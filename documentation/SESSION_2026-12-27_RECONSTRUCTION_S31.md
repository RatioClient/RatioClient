# Java source reconstruction — session 31 report (2026-12-27)

## Headline

375 → **361 failing files**, 600 → **565 errors** (−14 files, −35 errors), clean
5,990 → **6,003**. Sandbox was **fully recycled** between S30 and S31
(`/home/z/work` wiped): workspace re-cloned from `origin/integration`
(`16d5b24d2`), JDK + libraries re-provisioned, baseline re-calibrated. **No push
token in the sandbox this session: all work is committed locally and exported as
a git bundle; a fresh PAT is needed to resume pushing.**

## Environment recovery recipe (validated this session)

1. `git clone --branch integration https://github.com/ZaminMC/WingClient.git /home/z/work/extract/WingClient`
2. JDK: Temurin 21 tarball (api.adoptium.net) extracted to `/home/z/work/jdk21x`,
   symlinked to the path `build_full.py` expects
   (`/home/z/work/jdk-debs/extracted/usr/lib/jvm/java-21-openjdk-amd64`).
   `apt` is unusable in the sandbox (no dpkg lock; Debian 13 userspace).
3. Libraries: `scripts/fetch_libs.sh` (Maven Central, 9 jars) **plus**
   `cp third-party/libs/*.jar /home/z/work/libs/` — the committed third-party
   set is REQUIRED: first build without it was **800 failing / 4,903 errors**
   (`org.joml` ×657, caffeine ×60, asm ×45, joml `c(Vector3dc)`, etc.).
4. Baseline: `python3 /home/z/my-project/scripts/build_full.py` →
   `reconstructed/java-client/target-linux/javac.log` + `build-report-linux.json`.

## Families cured

1. **aQb parked errors (S30 leftover)** — `pkHelper.a(bpo,UUID)` was
   package-private; made `public` (s06291). −2 errors.
2. **MP.a(ML) restored (again)** — the S30 restore was **lost pre-commit**
   (sandbox recycle). Re-translated from `net/badlion/a/MP` in the decrypted
   dat zip: `isLoaded()` guard → `Px()` MR reuse → `release()` + size capture →
   `MR(MR)` copy → re-register via `db.customFontManager.aqi`/`Na.aq` +
   `KN.aql` flag (or `KN.a(int,MR)` when it is the shared atlas) →
   `ML.setEmpty`/`ML.dk`. Cured the 5 `a(ML)` sites (KN ×2, MP, Na, MU).
3. **bcy accessor de-collapsed (again, also lost pre-commit)** — jar truth:
   `static ek a(bcy)` returns `var0.c` (field `c` is `ek`); Vineflower had
   collapsed it into the `ave` getter over `f`. Restored; `bcy$1..$3$1$1`
   `new iu(String, iu$a)` sites bind again (mc.iu implements mc.ff). −8 errors.
4. **Vineflower generic-parameter-drop** — `class AL implements Function<T,String>`
   / `class AF implements Function<K,String>` (s00029/s00023): the type
   parameter was dropped by the decompiler and the files still compiled *by
   accident* through `import mc.*` (mc.T / mc.K exist), which silently broke
   constructor inference at AE:32 / AK:17. Restored `AL<T>` / `AF<K>`. −2 files.
5. **Ii.b / Ik.b missing 3-arg ctors** — jar: `b(gN,int,Ij)` / `b(gN,int,Il)`,
   bodies delegate to `(gN,int)`; call sites pass `null` as 3rd arg. Added both.
   −2 files.
6. **Ms.iterator()** — `public Ms iterator()` → `public Iterator<T> iterator()`
   (Iterable<T> contract).
7. **NC / ND: Xg<NB> bridge-name collapse** — jar has real `i(NB)`/`j(NB)` +
   synthetic bridges `o(Object)`/`n(Object)`; staged had renamed the interface
   impls to i/j plus a stale `n`-wrapper. Renamed to `o`/`n` (per interface
   Xg: o(T), a(int,Xu,T), n(T)), wrapper removed. −2 files.
8. **OK.b() argument collapse** — Vineflower rewrote the 7-arg
   `a(var0..var6)` call as `a(var1, var2, var3)`; restored full args.
9. **J: override qualification** — `a(cq)` bound to same-package
   net.badlion.a.cq (s03799) shadowing `mc.cq` required by `mc.boq`; qualified
   `a(mc.cq var1)`.
10. **Cross-package qualifications** — aQG `mc.cy var15 = bec.getParticle(...)`,
    aQm/aQr `mc.jy` locals (mc-side `getResourceLocation()`/`aQp.cXf`),
    aLL casts to `net.badlion.clientcommon.util.U`, aLE/aLH `co<T>` impls:
    `get()` → `ge()` with correct return types (`aLD.a` /
    `net.badlion.clientcommon.util.U`). −9 errors total.

## Remaining for S32 (evidence in target-linux/javac.log)

- **"does not override abstract method X" family (~15 files)**: aJO (`ge`),
  aM (`channelRead0` on SimpleChannelInboundHandler), aNC (`se`), aPT (`af`),
  aOH$a (`get(int)` — staged has `jv(int)`), aPj (bnp.a — needs `mc.jy` param),
  aQq, aLP (aLS.a cast). Each needs one javap of the interface (mostly
  default-pkg jar interfaces, `mc.boq` pattern).
- **Dual-package conversion sites (~15 files)**: bH/bT/bU ctor chain
  (`mc.adm`/`mc.cj` qualification through `super(...)`), bI (`mc.alz` return),
  bda (`new aQ/new bew` with mc.nb), ay (`mc.eh`), ch/cv (`mc.cj`/`mc.alz`),
  MouseStrokes (`net.badlion.clientcommon.mods.render.mousestrokes.f`),
  aHa (`bF` clientcommon), abq (`az`), bL/bn/cr/cC singles.
- **cannot-find-symbol long tail (~200 sites)** — largest subfamilies:
  `method a()` ×15, `variable a` ×6, `variable o` ×4, `class List` ×4,
  `class LinkedList` ×3, `method c(Vector3dc)` ×3 (JOML API), `getDeviceName()`
  ×3, `method d(c)` ×3.
- **Relocated jar**: 16 packaged entries still carry bare default-pkg refs
  (ASM verbatim fallback path); iterate `remapSafe` one more round when
  convenient.
- AE/AK: confirm no residual ctor errors after the AL/AF generic restore.

## Cumulative

S23 → S31: **1,408 → 361 failing** (−1,047 files), errors 2,564 → 565,
clean 4,725 → 6,003 of 6,364 staged sources.
