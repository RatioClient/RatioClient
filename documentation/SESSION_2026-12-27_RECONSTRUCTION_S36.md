# Java source reconstruction — session 36 report (2026-12-27)

## Headline

229 → **214 failing** at wave-2 checkpoint; S36 finished at **209 failing / 6,165 clean**.
**The pivotal discovery: YC/Yl/auX were never staged.** Staging them briefly dropped the
build to 2 failing files (6,372 clean) — 160 downstream files compile once YC compiles —
but YC itself still has ~45 errors (CFR decompiler artifacts: raw-gson lambda targets,
block-label remnants). Those 2→209 regressions are temporary: the YC fixes were committed
partially applied; next session finishes YC and re-captures the ~160-file drop.

## Session flow

1. **Recovery (6th recycle)**: fetch + reset to `09a3f52fe`, JDK 21 re-download, symlink.
   Baseline reproduced exactly (229/328/6,137).
2. **Wave 1 — does-not-override ×23 → 0** (229→214):
   - Covariant returns: cY `computeNext(): cj.a`, acZ `serialize(Date)`, ek$1-3/ll$1-3
     `b(): T` (Nio/Epoll/LocalEventLoopGroup).
   - Bridge restorations per jar bytecode: f.a `next()`, aPT `afZ()`, eo `encode()`,
     y `run()`, cm.b.a `next()`, bdg$2$1 `channelRead0`, bpz$2 `g()`, bmf.a
     `compareTo(Object)`, _do `a(dm.a)+update(Object)` (CFR had dropped the whole body).
   - Hierarchy: bjl `extends biv<T>` parameterized + `a(T)Z`→`d(T)Z` (same-erasure/return
     clash with biv's `a(T)Ljy` after parameterization; javac8 kept them erasure-distinct,
     javac21 refuses; d() frees the name for bis's `a(vo)jy` override). cN.a
     channelRead0 param gg→ff. un `wP(): aib`. aRv `Wg()` delegate. as.write restored.
3. **Wave 2 — HttpPipeline family** (214→212): net.optifine.http classes were never
   decompiled (not staged, not in dat zip). Four minimal stubs written from the
   Receiver/Sender call surface: HttpRequest, HttpResponse, HttpPipelineRequest,
   HttpPipelineConnection (host/port/proxy/socket + two LinkedBlockingQueues +
   onRequestSent handoff + onException hooks).
4. **Wave 3 — no-suitable tail + the missing-class chain**:
   - akw: field `c` (cj) shadows class mc.c → cDebugHelper (cqAxisHelper pattern).
   - bmf: `compareTo()` was a MIS-DECOMPILED getter → restored to `a()` (jar: `int a()`).
   - ad.java: wrong namesake param `net.badlion.a.jy` → `mc.jy` per jar signature.
   - bgl: `a(Map<jy,bgl>)` restored from jar bytecode.
   - Xl: `b(Xl,Xl,boolean)` package-private bridge restored (Xm/Xs iterators).
   - **YC/Yl/auX staged** (YC = 1644-line preset mod-profile manager, jar has 136 members;
     Yl = 2025 lines; auX = 254 lines from a caret-named `au^X.java` decompile).
     Sources: cfr-fallback-combined/c21, cfr-fallback-single/out/19, decompiled/dat-src.
     Fixed 2 CFR try-with-resources mangles in YC + Yl `void var4_8` → Object.

## Numbers

- Committed checkpoints: 229 → 214 (wave 1) → 212 (wave 2) → 209 (wave 3, YC partial).
- **Peak preview: 2 failing / 6,372 clean when YC/Yl/auX first landed** — YC alone gates
  ~160 files. Finishing YC's ~45 remaining errors is the single highest-leverage S37 task.
- Cumulative S23→S36: 1,408 → 209 (committed); ~2 achievable next session.

## S37 plan

1. Finish YC.java (~45 errors: gson `registerTypeAdapter(X.class, type -> ...)` raw
   lambda targets → need explicit `(Object)` cast or Object-typed param per S32 recipe;
   block22-25 label remnants from CFR; `throwable` definite-assignment). Then re-run —
   expect the 160-file drop to land (~50 → ~2 range).
2. Whatever remains after that: tail census and fix.
3. Then: packaging the jar, runtime verification against the original, Wing phase.

## Playbook additions

1. **Missing-class check**: when a symbol cannot be found across MULTIPLE files, grep the
   decompile outputs (cfr-fallback-combined/, cfr-fallback-single/, decompiled/) for the
   class before writing stubs — the class may exist, just never staged.
2. **Caret-named files**: decompiled/dat-src contains files like `au^X.java` — the
   filesystem mangled `auX`; find them by globbing the 3-letter prefix.
3. **Center-class cascade**: staging a central class (YC) can swing the build ±160 files;
   always preview with a build before fixing its errors, and commit BEFORE touching it.
