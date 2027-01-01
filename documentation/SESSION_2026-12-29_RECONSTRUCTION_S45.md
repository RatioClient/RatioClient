# Session 45 — S44 tail drained: 10 → 1 failing

Rebased onto the authoritative remote lineage (S44 batch 2, 10 failing) after
discovering the local tree was a stale S37-era snapshot of a parallel sandbox
lineage. The redundant work produced on the stale base (gson/waypoint throws
sweeps, cqAxisHelper/cc/aD/bjl fixes, stub resync) is preserved under tag
`s45-local-backup` and was re-derived here only where it still applied.

## Fixed (census 10 → 1 failing, 13 → 2 error lines)

1. **adV masked-chain** (S44's planned entry): throws IOException restored
   across adV.b/adV.write, aes.a/aes.d, aeb.a/aeb.a(DIS,int), adZ.a/adZ.c/
   aeb-array helpers; both catch floors (adW.a(int,aeG) catch-IOException →
   null, adW.a(adZ,aeG) try-with-resources → RuntimeException) verified.
2. **aQD namesake-import cluster**: mc.adm/mc.alz/mc.amy/mc.aku/mc.arm/mc.cj/
   mc.yo/mc.zw/mc.zx single-type imports (all 8 names have both a same-package
   net.badlion.a namesake and an mc jar class; the flat CP names in the
   bytecode are the MC classes). Ripple: aOI ctor param needed import mc.zw.
   Notable: mc.bdb (screen) extends mc.adm (World) in this jar — the
   screen-as-World merge artifact makes `ave.A().f` a legal World receiver.
3. **bma/bme cape-texture flow**: phantom `bma(File,String,jy,CapeImageBuffer)`
   ctor removed (not in dat/bin javap, zero callers, unassigned finals);
   bme.a(bni) + bma override declare throws IOException (readImageData +
   StreamCorruptedException re-throw); CapeImageBuffer stub now implements
   mc.bfm per the CapeUtils bytecode (arg passes a CapeImageBuffer into
   bma's bfm parameter; bin has no CapeImageBuffer class at all).
4. **aw audio slider**: static b(float, FloatControl) delegate restored
   (bytecode: invokes aw.a(float,FloatControl); staged had only b(aw)).
5. **aBr/aPH/aQG/avl/pa typing**: typed Entry<UA,Set<Vector2i>> loop;
   (List<blb>) cast for the raw bln layer list; raw Function cast dropped
   then double-cast (List)(List<UP>) per the jar's checkcast-free areturn;
   ava.d typed LinkedList<avo>; Arrays.<zu<?>>asList witness.
6. **xe (skin-changer submenu)**: bytecode-truth restore — field and ctor
   param are `xa` (not the nested xa.a enum), and oX() calls the static
   converter `xa.a(RV) == xa.a.ALL` per `invokestatic xa.a:(Lxa;)Lxa$a;`.
7. **rh (profile side menu)**: `Ew` is generic (Ew<T extends Ew<?>>); the raw
   local `Ew var1 = new Ew()` erased sk()'s EN return to raw EN, which erased
   B's cx<String> parameter to raw cx and broke the `BX::aK` method ref
   ("found: Object"). Fixed with `Ew<Ew<?>> var1 = new Ew<>()`.
8. **ff packet contracts**: gz.a(em)/gz.b(em), fn.a, fp.a declare throws
   IOException (mc.ff's own contract declares it); pz.b(em) + the fp/fn
   readers follow (em.i() and em.c(32767) are the throwing readers).
9. **bot/bni model contracts**: bni.getAllBlockDefinitions throws IOException
   (bot's decompiled catch proves it) + bnb/bnn overrides; bot.c(jy) throws
   FileNotFoundException; bot.a(jy)'s catch now legal.
10. **bfr/blr shader-post chain**: blr ctor + blr.a(bmj,jy) declare throws
    IOException (json shader config IO); bfr.b()'s catch becomes legal.
11. **Resource contracts (vanilla-1.8.9 semantics)**: bnk.a(jy) /
    getInputStreamIfExists / BufferedImage a() / <T>a(bny,String) declare
    FileNotFoundException / IOException; bna/bmx/cW overrides synced;
    bni.a(jy) throws FileNotFoundException, getAllStreams throws IOException,
    bnh.b() throws IOException; bnb/bnn/bno synced; bns metadata catch
    legal; bnm nested a.a() (dead code, zero callers) declares throws.
12. **bnt locale loader**: loadLocales/a(List<bnh>)/a(InputStream) declare
    throws IOException; a(bni,List)'s existing catch is now legal.

## Current state

- **1 failing file / 2 error lines**: cm.java:38/:62 — try-with-resources
  `BufferedReader var5 = b(var4)` (implicit close() throws IOException) in
  `cm.b(Object)` and `cm.c(Object)`.
- **S46 entry — the cm resource-family chain (pre-mapped)**: cm.b/c/d(Object)
  call cn.e (bna.getInputStreamIfExists — now throws) and cn.b/c(Reader)
  (bgm.a/bgl.a — reader parsing); cm's methods need throws IOException, which
  cascades through bna's componentCache overrides (getBlockDefinitionIfExists/
  getModelBlockIfExists/getImageDataIfExists — bnk contract) → bmx/cW
  overrides → bnb's pack loops → bot's cy.registerDefinition and bme's
  getResourceImage/a("texture")/readImageData chain (bnh-family contracts).
  Expect ~5-8 more contract edits; all catch floors were already verified
  during this session's drain.
- Census suppression reminder: after an early "exception never thrown in
  try" error, later unreported-exception diagnostics for the same type are
  silenced — fix the visible canary, re-census, repeat.

## Playbook additions

1. **Raw-generic receiver erasure**: a raw-typed variable of a generic class
   erases ALL its members' signatures — method refs through raw receivers
   fail with "found: Object". Type the receiver (Ew<Ew<?>>), not the ref.
2. **Dead-code throws**: a no-caller method that trips the checked-exception
   check takes the clause directly with zero cascade (bnm.a.a precedent).
3. **bin-only member divergence**: when the archives disagree on a member
   (bin bjl.a public vs dat protected), the archive the CALLER was compiled
   against is the truth for that call surface.
4. **Missing-class stubs implement jar-required interfaces**: if bytecode
   passes a stub into a typed parameter, the stub must implement that
   interface (CapeImageBuffer implements bfm) — checked via the call site's
   descriptor, not the stub's own convenience.

## Numbers

10 → 1 failing, 13 → 2 error lines, 6,371 → 6,380 clean of 6,381 staged.
Committed on `integration`; CI gates the push.
