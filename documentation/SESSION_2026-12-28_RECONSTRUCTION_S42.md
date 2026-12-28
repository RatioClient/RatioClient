# Java source reconstruction — session 42 report (2026-12-28)

## Headline

105 → **52 failing files** (−53, zero regressions at every checkpoint), clean 6,272 → **6,325** of 6,377.

Session interrupted twice by sandbox recycles. First recycle hit BEFORE any push: the three batch
commits (batches 1–3, 105→81) plus uncommitted batch-4 work were lost with `/home/z/work`. Full redo
from the documented edit log: re-clone @ S41 head `c1f26cdc`, libs (52), Temurin 21, **baseline
reproduced exactly (105/6,272/130)** before re-editing. All redo edits applied mechanically; the
checkpoint after batches 1–3 redo reproduced the historical state (26 fixed incl. the two batch-4
import-channel fixes verified earlier).

**Process lesson (recovery recipe v4):** push after EVERY verified batch. The pcrun dump lost
2 jars (`joml-jdk8-1.9.25`, `caffeine-2.8.8`) in the recycle snapshot — fetched from Maven Central;
`scripts/s42_recover.sh` + the redo scripts (`s42_redo_b123.py`, `s42_redo_b4.py`) now encode the
full session edit log as executable anchors.

## Fixes this session (all PC-dump javap-truth driven)

### Batch 1 (7 files)
- bho hoisted `static BlockingQueue a(bho)->d`; aul `l()` String-channel + hr chFromName;
  azo OSRef channel (mc.g Util vs field shadows g/a); avh saveOfOptions brace placement (bin truth);
  stale stub-classes recompiled from tracked stubs-src (FileDownloadThread `(String,Object)`,
  HttpUtils.getPlayerItemsUrl(), PlayerConfiguration.renderPlayerItems(bbj,bet,float,float)) +
  6 annotation classes restored from git.

### Batch 2 (9 files)
- importer.b `a(b)->aSL`; render.g$c `b(c,String)->command`; apQ `fU(boolean)->Nd`;
  cc gM rows use imported cq.a constants (getstatic truth, not calls); aas/abq ctor de-synthetic
  (jar has synthetic bridges → single original compilation unit); bgv `Map<alz,bov>` local;
  ayu `ANames.sa` channel; `_do` (class `do`) `update(dm.a)` override.

### Batch 3 (26 files incl. masked chain)
- Generic Um/Ui helpers: PQ/PR/PU/PV/SW/SX/TC restored `<V>` per dat Signatures; PP `Qh<V>/Qd<V>`
  + dropped `(Um<Object>)` casts; ST/Tr witnesses; AE raw accessor + 5-arg ctor → 6-arg
  `new String[0]` (was self-recursive); aLK<K,V> typed; zw$7/aPs single-type import channels
  (mc.agi.b, mc.bde.a); Pv `a(int,Vector4f)` / Pr `b(int,Matrix4f)` + `d(int,T)` delegators
  (obfuscator renames, stale bridges in jar).
- **Masked flow-error chain #1** (javac aborts flow at first error per compilation):
  AE → gH → gM → Kj → Yl. Root cause: obfuscator stripped `throws CloneNotSupportedException`
  from the whole copy-helper family. Restored per jar catch-table evidence: Jj.IR, Jm.Jm, Kj.KC,
  JX.Km, JY.Kr, Kn.KI (every caller verified inside shipped catch handlers).

### Batch 4 (25 files)
- nk interface bridges (b(nc)→nm, b(mR)→Fo); aah typed `List<aah.a>`; Ly `<V>cT` witness + raw
  accessors; adz `V var5`; bs `LinkedList<gp>`; **aO lock() anonymous predicate** (aP was the
  obfuscated anon `aO$a<bF>`; aP.java deleted) + `lock(aO.a<T>)` + loop var `T`; dj/aKz primitive
  unbox loops; xw/Dz raw-cast family; aZ<T> generic; acm 3-arg synthetic ctor; bjl/bkm raw-extends
  (obfuscator return-type-distinct overloads javac cannot express); bis `a(pk):jy` bridge;
  bmf compareTo delegator; ayw stale @Override; bw `(pr)` upcast; aD static-import; ag diamond;
  auG typed `LinkedList<auV>`; zx `Multimap<String,qd>`; **ama e() restored** (eager list per
  PRODUCTION truth; staged `cG.c` call was decompiler invention); cG `import mc.amo` (truth
  `Function<Lamo;...>`); AvhNames.ciM float; af `import mc.jy`; bgd CrashRef.blockDetails channel.

### Batch 5 (masked chain #2, 7 deep — still counting at session end)
g$b accessors un-shifted (a→key:String, b→useRegex — staged had both shifted one field);
vo `(pk)` upcast (probe-verified resolution trap: `pk.b(pr):void` beats `vo.b(pk):Z` for pr args);
yv/aQ nested-enum qualifiers restored (auh$a.b / auh$a.c; CFR dropped them → collided with
yv's own field); bpx hoisted accessors ×4 + bpx$1 inner-creation; dj Entry typed.
Chain: dm (CFR ternary artifact) → afx (audio throws) → asQ → ED (Xs switch-table init) → **auh**.
Truth discoveries: the obfuscator stripped **ALL** `throws` clauses (0 IOException /
CloneNotSupportedException Exceptions-attributes survive in the whole dat javap) — every
dead-catch error = a throws to restore on the callee; audio-block checked exceptions were
declared-throws in the original (dispatcher swallows) — behavior-equivalent handler added.

## Numbers

- Baseline (recovery, = S41 final): 105 failing / 6,272 clean.
- Batches 1–3 redo checkpoint: 79 (26 fixed incl. 2 batch-4 previews).
- Batch 4: 54 (−25, zero regressions).
- Batch 5: 52 net (chain of 7 masked errors surfaced serially; −2 net, −9 gross).
- **Cumulative S23→S42: 1,408 → 52 (−96.3%).**

## S43 entry points (in priority order)

1. **s03419/auh.java full rewrite** — the staged file is mc.auh's body placed in
   net.badlion.a (wrong-package mis-stage). The REAL nba.auh: single ctor `auh(bF)`,
   fields che=15/chf=false/FQ(bF)/azF float[78]/x/y/width/height/color/chc/chd/backgroundColor,
   ~30 methods (b/a render pair, aF(List<auh>), private vertex builder
   `a(aCN,int,float[],int,int,int,aCN$b)`, bij/bik/jt/bil/bim/getters). Full javap at
   `pcrun/dump/javap/BLClient-dat-decrypted.javap.zip::net.badlion.a.auh` (63 KB).
   Callers: abo/V/D/cr `new auh(this)`.
2. Remaining singles (each has the error family listed in the build report):
   eu (deserialize self-call), bU (bht.d protected — needs package-mc channel helper),
   xa (IH.s chain), by/bn (ahu/amm static-vs-instance resolution), awv, cK/ar/as (Function/
   TypeAdapter impls), aPH, m, anC/anA, cm, lU, avl/ava.d, aQG (raw-Function cast), bgx, CE,
   aC/aE, afS, bdg$1, bcx$1, aln$2, dn$1, ave$5/14, ne$1, aMi/aMs/aLP/aMh/aMr ctors, aBr, aPY,
   aOu/aOI/aOv, Dg/Dj, PlayerItemsLayer, tY, K? (fixed), bgs?
3. The masked chain may continue surfacing after auh is rewritten — expect 1-2 more.

## Playbook additions

1. **Push after every verified batch** — a recycle between commits cost this session ~2 hours of redo.
2. **Dead-catch = stripped throws**: the obfuscator removed ALL throws clauses;
   `catch X never thrown` errors are restored by finding the callee whose bytecode body can
   throw X (Files.createDirectories, FileInputStream, AudioSystem, Object.clone) and restoring
   `throws` there — verifying every caller first.
3. **Nested-enum qualifier drops** (CFR): bare `a.b`/`a.c` comparisons that fail with
   "incomparable" or "private access" are usually `auh$a.b`-style constants — check the constant
   pool for getstatic targets.
4. **Resolution-trap upcasts**: when a more-specific inherited void method shadows the intended
   boolean overload (`pk.b(pr):void` vs `vo.b(pk):Z`), the original had an explicit upcast;
   probe-compile against the jar to confirm before adding it.
5. **Accessor-shift disease** (g$b): decompiler/proguard can shift getter letters by one field
   (a→useRegex instead of a→key). When an accessor's return type mismatches a caller, javap the
   accessor BODIES (getfield targets), not just the signatures.
