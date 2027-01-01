# Session 46 — Canary stack fully drained: 0 failing, 6381/6381 clean on javac 21

Spanned three sandbox generations (2026-12-31 → 2027-01-01). Started from the S45
tail (1 failing: cm.java), drained the entire masked canary stack in 7 batches,
and closed with the first fully clean full-tree compile of the reconstructed
Java client: **6,381/6,381 sources, 0 error lines, javac exit 0** (Temurin 21,
`-source 8 -target 8`, 57-entry classpath).

## Recovery (recipe v5)

The 2027-01-01 recycle wiped `/home/z/work` again (libs, extract tree, jdk-debs).
Restored from the surviving artifacts without re-deriving anything: repo re-clone
from `integration` @ `44c4baf82` (the pushed S46 batch-5 head), 52-jar libs
rebuilt from `pcrun/dump/downloads/libraries` + `third-party/libs` (caffeine
2.8.8/921,827 B and joml-jdk8 1.9.25/727,228 B verified against the inventory;
Maven Central was rate-limiting, the repo's own copies matched byte-for-byte),
Temurin 21 from the sandbox snapshot, javap truth zips re-synced into
`pcrun/dump/javap`. The baseline reproduced at 6,380/6,381 — but with a different
canary than the committed census.

## Discovery: canary order is clone order

The committed batch-5 census named `Launch.java:60` as the 1 failing file; the
fresh clone built `bnb.java` instead (4 error lines), with Launch.java clean.
Both are real: javac's flow phase reports the first failing unit **in argfile
order**, and the argfile order is `os.walk` readdir order, which differs per
clone. The "1 failing" census therefore under-counts the remaining stack at any
point; every masked file surfaces one build at a time. The full drain required
21 more fix/build cycles after batch 5, not 1.

## Fixed this session (batches 6–7, 34 files)

1. **bnb resource-loop tail**: `a(jy,bnk)` throws FileNotFoundException (bnk.a(jy)
   interface contract; helper is not in bni, zero staged callers); `bnb$a` stream
   wrapper `close()/read()` throws IOException + `finalize()` throws Throwable
   (straight-line delegation; jar class extends java.io.InputStream).
2. **eo PacketEncoder**: `encode` + `a(ChannelHandlerContext,ff,ByteBuf)` throws
   IOException,UnknownHostException — the athrow (102–111) and InetAddress.getByName
   (261) both sit OUTSIDE the two truth ET ranges (132–140, 155–200).
3. **AWTUtils.bzS()** throws MalformedURLException (new URL per truth 12–20;
   both callers under catch Exception).
4. **le WorldServer**: saveLevelData `a()` + saveAllChunks `a(boolean,nu)` throws
   adn (inherited World.I() contract; le truth has only 2 ETs, both unrelated;
   classpath MinecraftServer.a(boolean) has no catch — binary stripped).
5. **ei/en Netty decoders**: ei.decode throws DataFormatException (Inflater.inflate,
   whole-class ET count 0); en.decode throws IOException, UnknownHostException,
   IllegalAccessException, InstantiationException — **the relocated-jar
   `mc.el.a(fg,int)` Exceptions attribute SURVIVED** (`throws IllegalAccessException,
   InstantiationException`), a reminder that not every classpath binary is stripped;
   each callee must be javap'd, not assumed.
6. **OptiFine HTTP pipeline**: HttpPipelineReceiver readResponse/readContentChunked/
   readFull/readLine and HttpPipelineSender connect/writeRequest/write declare
   throws IOException (bin truth: each class's only ET is under run(), whose
   catch Exception floors the whole family).
7. **bdg$2$1.channelActive** throws Exception (super call; truth ET is try/finally
   any-rethrow; Netty ChannelInboundHandler declares throws Exception).
   **bpx$2$1.getInputStream** throws IOException (bni.a(jy)+bnh.b(); URLConnection
   parent contract).
8. **OptiFine Config IO family**: getResourceStream ×2 / getResource / readLines ×2 /
   readFile / readInputStream ×2 / readAll / readIconImage / writeFile — throws
   (IOException, FileNotFoundException) per upstream style; none appear in Config's
   16 truth ETs; RandomEntities/CustomItems callers verified double-catch floors.
9. **x clientcommon IOUtils**: File-based readers/writers throws FileNotFoundException;
   stream-copy and URL-image helpers throws IOException. 18 staged call sites
   audited in one pass (IS/aDu/db/auq/ajI/PersistentValuesManager/aAq/aDn/C/ei/aAo/
   auu/x-s05304), all under catch Exception/IOException/Throwable floors.
10. **dx CompressedStreamTools**: all 10 read/write helpers throws IOException
    (vanilla semantics). Ripple: VM.l(File) + aPw.l(File) widened to throws
    IOException; awY.t(File) throws IOException (caller awW.s catch Exception).
11. **Launch.main** throws ClassNotFoundException (dat truth: the offset-5 forName
    is outside both main ET ranges; the only escaping checked exception).
12. **azk$1 truth restore**: the decompiler had written `azh.b()` for what the
    bytecode actually calls — `azh.g().a(azk.a(azk))`, i.e.
    GuiMultiplayer.getServerPinger().ping(serverData); both catch bodies also lost
    their `EnumChatFormatting.DARK_RED` (`a.e`) prefixes (truth getstatic mc/a.e).
    The dead catch (UnknownHostException) is now live via bdg.a(bde)'s contract.
13. **bC PNG reader**: 15 members (ctor, decode loop, pixel filters, chunk readers,
    inflate helpers, readFully, aN) throws IOException; caller cv.c(bni) already
    declares throws IOException.
14. **Resource-contract widening (root cause)**: JDK `ZipFile(File)` declares
    `throws ZipException, IOException`, and truth bmx.getInputStreamIfExists is a
    straight-line delegation with NO catch — so the S45 FileNotFoundException-only
    contracts were an under-restoration. Widened across the chain:
    bnk/bmx/bnb/bni/bnn getInputStreamIfExists/getResourceIfExists/getResourceImage/
    openStreamIfExists/b(jy) → throws IOException. **a(jy) keeps BOTH clauses**
    (`throws FileNotFoundException, IOException`) on bni/bnk/bmx/bnb/bnn: the bpz
    truth ET proves the original carried a catch(FileNotFoundException) +
    catch(IOException) pair over `bni.a(jy).b()`. bmx abstracts
    getInputStreamByNameIfExists(String)/a(String) + throws IOException; bnc
    d()/getInputStreamByNameIfExists/a(String)/close() throws IOException +
    finalize() throws Throwable; cW/bna/bnd stay narrow (legal narrowing).
    bnh.readImageData + bno.readImageData dual clauses (bno's own athrow
    FileNotFoundException + bme's truth FNFE handler over the readImageData range).
    cn.e(Object) → IOException; Config.getResource dual clause.
15. **avj screenshot reflection**: getOptifineGuiScale/setOptifineGuiScale throw
    the reflection set (screenshot method catch Exception floor). Note: this
    toolchain's JDK 21 image carries NoSuchMethodException/NoSuchFieldException/
    IllegalAccessException in **java.lang**, not java.lang.reflect — the same
    shape batch 5 hit in n.java; unqualified references are the working form.
16. **axv.f()** throws atq — the classpath `mc.atr.b()` Exceptions attribute is
    intact (`throws mc.atq`), which activates the two staged catch(atq) floors.
17. **ef NettyEncryptionTranslator**: both cipher update wrappers throws
    ShortBufferException (whole-class ET 0; subclasses are classpath binaries).
18. **bO sneaky-throw**: javac 21 rejects the javac-8-legal uncast form; restored
    `throw (T)var0` (the decompiler had dropped the T cast — same javac-8→21
    adaptation family as batch 5's Id).

## Earlier S46 batches (previous sandbox, same session arc)

- **Batches 1–2** (~90 files): cm entry (cm.b/c IOException, cm.d/cn.e
  FileNotFoundException), bnk/bni contract setters, replay IO chain (agW/aha/agZ,
  gson TypeAdapter family), Waypoint codec (ayn/ayo/ayr/ayq/axS..axX/axT/axU),
  shader config (kc/blq family, aMo.parse family, aMM/aMQ), expression compiler
  chain (aKg/aKa/aJX/aJN/aKd/aJO/aJV), plus ~30 assorted contract restorations.
- **Batch 3** (10 files): WI/aQk.getInputStream IOException, Utils.loadFileToByteArray,
  F.b(BufferedImage) LWJGLException, Id javac-8 lambda restructure, QX/Qm
  access$000/200 collision family.
- **Batch 4** (31 files): R.doItemStitching locals, gson TypeAdapter completion,
  aMo interface family, shader preprocessor aMX family.
- **Batch 5** (36 files): VN/aPx/ZL NBT write contracts, WK/aQm pack contracts,
  bdg.a(bde) UnknownHostException, reflection/DB/util singletons, replay IO,
  Waypoint/UI javac-8 adaptations, hooks.o image-cache widening.

## Numbers

- S45 exit: 1 failing (cm.java, 2 error lines).
- S46 batches 1–5: 1 → 1 (canary walked cm → aLB → R → aPx → Launch; ~170 files
  fixed while the canary name moved).
- S46 batches 6–7 (this sandbox): 1 → **0** across 21 canary cycles (34 files).
- **Cumulative S23→S46: 1,408 → 0 failing sources. 6,381/6,381 clean.**

## Commits and mirrors

- `839dbeb1d` S46 batch 6 (bnb→HttpPipelineReceiver, 6 files)
- `52d7fe830` S46 batch 7 (full drain to zero, 28 files)
- RatioClient/RatioClient mirror synced by merge (`12c440e37..c0ab3884e`),
  AGENTS.md stays excluded per the standing request; history preserved, no
  force-push.

## Next

1. **Packaging (Phase 3)**: assemble the compiled classes + resources into the
   client jar shape and compare against the original archives (entry sets,
   manifests, signed-vs-unsigned parity).
2. **Runtime comparison (Phase 4)**: startup/launcher flows against the original,
   with the update endpoint pinned per AGENTS.md §8.
3. Any later contract disputes get settled the same way: jar exception tables and
   Exceptions attributes first, callers' catch floors second, minimal clauses.
