# Java source reconstruction — session 41 report (2026-12-28)

## Headline

130 → **105 failing files** (−25, zero regressions), clean 6,245 → **6,272** of 6,377.

Session start: sandbox was recycled again (`/home/z/work/` wiped). Recovery took minutes this
time: everything needed lives in the git repo (`analysis/` is committed — relocated jar, pruned
dat zip, stubs, extra-classes all survive) plus the 1.2GB PC dump and all scripts under
`/home/z/my-project/`. Re-cloned `integration` @ S40 head `22058c7e4`, restored 52 lib jars
from the dump's `downloads/libraries`, installed Temurin 21 (system has JRE only),
`build_full.py` now auto-picks the javac path. **130/6,245 reproduced exactly** on first try.

## Main work: hoisted accessors + shadow channels, dat-truth driven

All fixes below were driven by the PC-dump javap truth (bytecode bodies → exact semantics).

### Hoisted statics restored (S39/S40 pattern, now mechanical)

- `RC.Uc()` → returns `aIq` Float[] (antialiasing levels)
- `dI.a(dI)` / `ed.a(ed)` → `runtimeEmotes` / `runtimeSprays` getters
- `render.M`: `bdM/bdN/bdO/bdP` → `caG/caH/caI/caJ` FastDateFormats (clock widget)
- `cef.b`: `gH()` = `nc++`, `gI()` = `nc--` (CEF init counter)
- `abF.b.access$100` / `abF.a.access$300` → `niceName` getters
- `render.aw.ber()` → `bep()` relay
- `x.bAy()` → `bAt()` relay (SSL factory)
- `Po.a(int,Integer)` restored (mirror of S40's Pm: dat has BOTH `a(int,T)` real body and
  synthetic `d(int,Object)` bridge; decompiler kept only the bridge)
- `render.g`: `static List c(g)` → `bZq`; nested `d` accessors `a(d)`, `a(d,String)` →
  `command` getter + `matches()` relay (unblocks v.java's whole update lambda)

### Shadow discoveries & channels (playbook extensions)

1. **`mc.io` shadow**: package mc contains class `io` (relocated) — `io.netty.channel.X` in
   type positions breaks from inside mc. Fix: single-type import of the leaf
   (`import io.netty.channel.ServerChannel;` + simple name).
2. **Static-field-shadows-class (auo's static sibling)**: `ll` has
   `public static final no<EpollEventLoopGroup> b` — the crash-report class `mc.b` becomes
   unnameable in expressions (`b.a(...)`, `c.a(...)`, `new e(...)` all shadowed, plus field
   `e` = Logger). Fix: **CrashRef channel** (new helper in
   `net.badlion.clientcommon.mods.misc` — a package with no single-letter members):
   `make/category/put/asThrow` statics hold the shadowed types; ll calls them with plain
   `Object` locals. Verified `mc.c.a` overload `(String,Callable)` is the most-specific for
   ll$6.
3. **Inherited nested vs import** (S40's aul case, confirmed again): `azo`'s
   `import static mc.g.a;` imports the METHOD only; type `a` stays unresolved → Logger field
   shadow + `g.a()` needs explicit qualifier. Fixed as `import mc.g.a;` (single-type import of
   nested enum) + `g.a() == a.d/c` qualified calls.
4. **Package-used-as-class (Vineflower)**: `ar.java` referenced `crosshair.values()` where
   `crosshair` is a SUB-PACKAGE of render (truth: `crosshair.b.values()`). All simple-form
   refs rewritten fully-qualified.
5. **Raw-cast family** (S40 disease, more cases): Dw `((Ah)new Ah(...))` → diamond;
   ll bootstrap `Class<Epoll>` var → `Class<? extends ServerChannel>`; bgv `Object var1` →
   typed `Map<alz,bov>`.
6. **Cq fluent chain**: not a raw-cast case at all — javac 8 capture propagation dies on the
   5-link chain `Ce().P(true).a(Jm).aa(F).nx()`. Fixed by splitting into
   `Ah<?> var22 = Ce().P(true).a(var21).aa(...); var22.nx();` — 4 links + separate final call.
   (All members exist; hierarchy Ah→zu→gH→gM verified against dat.)

### Mis-stages corrected against truth

- `nw`: phantom `compareTo` override removed (dat nw inherits ns.compareTo; staged version
  called a nonexistent `a(nt)`).
- `c` (importer): `visitFileFailed` wrongly called `a(Path, BasicFileAttributes)` — truth:
  `a(Path, IOException)`.
- `auq:199`: staged `(T)aun.b.UHCDEATHMATCH` — truth bytecode has NO cast and stores into
  `auv.lastGameMode: Enum`; fixed via raw `((auv)this.chB)` channel.
- `bqs.glCopyBufferSubData`: LWJGL2 GL15 has no such overload; classpath's GL31 (in
  lwjgl-2.9.4-nightly-20230316, which wins resolution) has the `(int,int,long,long,long)`
   form — routed both wrappers via GL31 with long casts.
- **Staged missing classes**: `nba.aux` (Hystats response DTO: 2 final fields + ctor) staged
  fresh from javap truth; `CapeImageBuffer` stub gained `cleanup()`.
- `nu:9`: `this.d(var1)` where param is `var0` — decompiler artifact, renamed.
- `aBr:152-155`: raw `Map`/`EnumMap` typed (`Map<UA,List<Vector2i>>`,
  `EnumMap<UA,Set<Vector2i>>`), lambda `addAll` now type-checks.

## Numbers

- Baseline (recovery, = S40 final): 130 failing / 6,245 clean.
- Final (this session): **105 failing / 6,272 clean** (−25, zero regressions).
- Cumulative S23→S41: 1,408 → 105 (−92.5%).

## S42 entry points (not finished this session)

- ~31 remaining cannot-find singles: `apQ.fU(boolean)` (not in dat — bin-only?),
  `avh.saveOfOptions()` (MC class, relocated jar truth), `ayu:246 toLowerCase() on String[]`
  (decompiler artifact family), `Pp a(int,Integer)` sibling checks for other Pk subclasses.
- Object→X incompatible families: auQ, avl, aPH, adz, lU, azo-adjacent; `Object→CAP#1` ×2;
  `bad conditional` ×2; `unexpected type` ×2; aat/abs private-ctor artifacts;
  PlayerConfigurations stub signature mismatch; bho$1/2 `a(bho)` accessors.
- New tooling saved: `scripts/s41_probe.py` (closure compiler for probes — but note: closure
  explodes to ~6k files for multi-dep classes, so full build remains the only honest judge).

## Recovery recipe (v3, validated this session)

1. Re-clone `integration` (analysis/ IS in the repo — no rebuild of relocated/pruned/stubs).
2. Copy libs from `pcrun/dump/downloads/libraries` + canonicalize `jcef-api.jar` name.
3. Temurin 21 via adoptium API tarball if `/usr/lib/jdk-debs` missing (system JRE lacks javac).
4. `python3 scripts/build_full.py` — expect exact baseline reproduction.
