package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.spi.FileSystemProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.clientcommon.main.Launch;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class db {
   public static final String iO = "4.4";
   public static final String iP = "4.4.4";
   public static final Gson iQ;
   public static final Gson iR;
   private static final Logger LOGGER = LogManager.getLogger(db.class);
   public static final aKv iS = new aKv();
   public static final boolean iT;
   public static long startTime;
   private static db iU;
   private static boolean blcLite;
   @aBP
   public static Us minecraft;
   public static aim<Ut> iV;
   public static VY iW;
   @Nullable
   public static We iX;
   public static Wl iY;
   public static Yd iZ;
   public static Wf ja;
   public static VZ jb;
   public static Wc jc;
   public static Vs jd;
   public static VW je;
   public static VK jf;
   public static Vr jg;
   public static VX jh;
   public static aFZ ji;
   public static aBq jj;
   public static Thread jk;
   @aBP
   public static net.badlion.clientcommon.util.h badlionFontRenderer;
   public static net.badlion.clientcommon.util.j jl;
   public static Ng jm;
   public static net.badlion.clientcommon.util.bk jn;
   public static Ni jo;
   public static final Ly jp;
   public static Mc jq;
   public static LY jr;
   public static zh js;
   public static aFi jt;
   public static Lw ju;
   public static Lk jv;
   public static OU jw;
   public static OV jx;
   public static Pf jy;
   public static Pe jz;
   @Nullable
   public static Pa jA;
   private OO jB;
   private afR jC;
   public static net.badlion.clientcommon.util.bm jD;
   public static net.badlion.clientcommon.util.ae jE;
   public static LJ jF;
   public static Xv jG;
   public static Lp jH;
   public static gj jI;
   public static PF jJ;
   public static LB jK;
   @aBP
   public static net.badlion.a.ei vanillaSettings;
   public static aIv jL;
   public static LD jM;
   @aBP
   public static KN customFontManager;
   public static PN jN;
   public static Uz jO;
   public static aqg jP;
   public static final net.badlion.clientcommon.util.n jQ;
   public static final aLS jR;
   public static final aLA jS;
   public static final aME jT;
   public static final aLL jU;
   public static final aMJ jV;
   public static final aLX jW;
   public static final aKQ jX;
   public static final aKY jY;
   public static String jZ;
   private final dh ka;
   private final Lo kb;
   private net.badlion.clientcommon.util.o kc;
   private aCX kd;
   private net.badlion.a.ek ke;
   private net.badlion.clientcommon.util.b kf;
   private net.badlion.a.dn kg;
   private aAj kh;
   private aAo ki;
   private aAv kj;
   private aeZ kk;
   private aNz kl;
   private net.badlion.clientcommon.util.aw km;
   private aaj kn;
   private KV ko;
   private aBD kp;
   private OG kq;
   private aHh kr;
   private MF ks;
   private net.badlion.clientcommon.manager.survey.c kt;
   private Lt ku;
   private aHc kv;
   private aHd kw;
   private aJf kx;
   private net.badlion.clientcommon.util.X ky;
   private final yQ kz;
   private final NG kA;
   private final azY kB;
   private final aBS mcVersion;
   private boolean kC;
   private Lx kD;
   private gv kE;
   private dE badlionSettings;
   private gG kF;
   public static Ny kG;
   public static LE kH;
   private boolean kI = false;
   public static net.badlion.clientcommon.util.co<Integer> kJ;
   public static volatile boolean kK;
   private long kL = System.currentTimeMillis();
   private aFX kM;
   private aBv kN;
   private aBG kO;
   private aHv kP;
   private YC kQ;
   private azX kR = new azV();
   private azX kS = new azV();
   private dj kT;

   public db(aBS var1) {
      iU = this;
      this.kz = new yQ();
      this.kA = new NG();
      this.kB = new azY();
      this.mcVersion = var1;
      this.kb = new Lo();
      this.ka = null;
      this.badlionSettings = new dE();
   }

   public db(dh var1, aBS var2, boolean var3) {
      iU = this;
      this.ff().init();
      this.fA();
      this.kz = new yQ();
      this.kA = new NG();
      this.kB = new azY();
      this.mcVersion = var2;
      this.kb = new Lo();
      this.ka = var1;
      this.kC = var3;
      this.kg = new net.badlion.a.dn();
      this.km = new net.badlion.clientcommon.util.aw();
      this.kc = new net.badlion.clientcommon.util.o();
      this.kD = new Lx();
      this.ky = new net.badlion.clientcommon.util.X(3000, 1500, 2, 5000);
      this.kE = new gv();
      this.kF = new gF();
      this.jB = new OO();
      this.kz.zX().cE(this.badlionSettings.hk());
      this.kp = new aBD();
      if (minecraft.lT() != null && this.mcVersion.is1_19AndUp()) {
         jp.l(new dc(this));
      }

      if (SystemUtils.IS_OS_WINDOWS) {
         jp.l(new de(this));
      }
   }

   public void a(di var1) {
      this.kP = new aHv();
      this.kQ = new YC(var1.cy());
      this.kQ.anW();
   }

   public void b(di var1) {
      this.init();
      aBh.lt("blc-init");
      jl = var1.ct();
      jl.init();
      aBh.lt("bl-texturemanager");
      this.jC = var1.cx();
      aBh.lt("replay-manager");
      if (this.fr().is1_12()) {
         this.kP = new aHv();
         this.kQ = new YC(var1.cy());
         this.kQ.anW();
         aBh.lt("load-mod-profiles");
      }

      this.kQ.anY();
      aBh.lt("preset-mod-profiles");
      this.eY().load();
      aBh.lt("cosmetic-manager-begin");
      badlionFontRenderer = var1.cu();
      aBh.lt("bl-font");
      jy = var1.cv();
      aBh.lt("sky-hooks");
      gP.init();
      aBh.lt("textures-init");
      jl.id(25);
      jl.bAa();
      jl.id(4);
      this.kd.bsE().a(var1.cw());
      aBh.lt("spray-render");
      this.kz.init();
      aBh.lt("menu-manager");
      iY.afo().init();
      aBh.lt("panorama");
      this.kN = new aBv();
      this.kO = new aBG();
      new Thread(this.kN).start();
      new Thread(this.kO).start();
      aBh.lt("packet-threads");
      this.eV();
      net.badlion.clientcommon.util.bF.bCD().bCB();
      this.ff().bxZ();
      jp.l(this.fg()::Pq);
      jp.l(this.fm()::SK);
      new net.badlion.clientcommon.util.w(() -> {
         String var1x = this.ka.getBACServers();
         JsonObject var2 = new JsonParser().parse(var1x).getAsJsonObject();
         if (!var2.has("error") && var2.has("bacServers")) {
            JsonArray var3 = var2.getAsJsonArray("bacServers");
            ArrayList var4 = new ArrayList(var3.size());

            for (JsonElement var6 : var3) {
               JsonObject var7 = var6.getAsJsonObject();
               var4.add(iQ.fromJson(var7.toString(), aBK.class));
            }

            this.ka.setBacServers(var4);
            return true;
         } else {
            return false;
         }
      }).start();
      this.kf.f(minecraft.lT());
      this.fw();
   }

   public void init() {
      net.badlion.clientcommon.util.av.bBp();
      net.badlion.clientcommon.util.bK.init();
      aHr.buN();
      this.ke = new net.badlion.a.ek();
      this.ke.load();
      jM = new LD();
      jM.init();
      jn = new net.badlion.clientcommon.util.bk();
      jF = new LJ();
      customFontManager = new KN();
      jp.a(() -> customFontManager.Lo(), "Font Loading");
      jN = new PN(8, 8);
      jJ = new PF();
      jo = new Ni();
      jq = new Mc();
      js = new zh();
      jt = new aFi();
      ju = new Lw();
      jv = new Lk(2.0F);
      jz = new Pe();
      jp.Mb();
      jk = Thread.currentThread();
      if (this.mcVersion.is1_18AndUp()) {
         jw = new OU();
         jA = new Pa(jx, 3, 2048, 100.0);
      }

      if (this.mcVersion.is1_19AndUp()) {
         File var1 = new File(minecraft.UE(), "optionsof.txt");
         this.kR = new azW(var1, false).gY(aKC.bEy());
         this.kR.load();
         LOGGER.info("Loaded {} of options", this.kR.boH());
      }

      File var8 = new File(minecraft.UE(), "optionsshaders.txt");
      this.kS = new azW(var8, true).gY(aKC.bEy());
      this.kS.load();
      LOGGER.info("Loaded {} of shader options", this.kS.boH());
      if (aKC.bEy()) {
         aKC.init();
      }

      this.kM = new aFX();
      this.kj = new aAv();
      JsonObject var2 = new JsonObject();
      var2.addProperty("client_version", this.mcVersion.toFormattedString());
      var2.addProperty("optifine", this.kC);
      this.fn().a(No.CLIENT_SESSION, var2);
      this.badlionSettings.postInit();

      try {
         for (GarbageCollectorMXBean var5 : ManagementFactory.getGarbageCollectorMXBeans()) {
            LOGGER.info("GC Name: " + var5.getName());
            LOGGER.info("GC Object Name: " + var5.getObjectName());
         }
      } catch (RuntimeException var6) {
         throw var6;
      } catch (Exception var7) {
         throw new RuntimeException(var7);
      }

      Runtime.getRuntime().addShutdownHook(new Thread(() -> {
         kK = true;
         YC var1x = this.kQ;
         if (var1x != null) {
            var1x.shutdown();
            var1x.a(aBu.bpQ());
         }

         jp.shutdown();
      }, "Badlion Shutdown Thread"));
   }

   public void eV() {
      this.fl().load();
      this.eZ().LH();
      jF.MH();
   }

   public net.badlion.clientcommon.util.o eW() {
      return this.kc;
   }

   @aBP
   public static db getInstance() {
      return iU;
   }

   public static boolean eX() {
      return true;
   }

   @aBP
   public dh getWrapper() {
      return this.ka;
   }

   public aCX eY() {
      if (this.kd == null) {
         this.kd = new aCX();
      }

      return this.kd;
   }

   public KV eZ() {
      if (this.ko == null) {
         this.ko = new KV();
      }

      return this.ko;
   }

   public aAj fa() {
      if (this.kh == null) {
         this.kh = new aAj();
      }

      return this.kh;
   }

   public aAo fb() {
      if (this.ki == null) {
         this.ki = new aAo();
      }

      return this.ki;
   }

   public aAv fc() {
      return this.kj;
   }

   public aeZ fd() {
      if (this.kk == null) {
         this.kk = new aeZ();
      }

      return this.kk;
   }

   public aNz fe() {
      if (this.kl == null) {
         this.kl = new aNz();
      }

      return this.kl;
   }

   public aHh ff() {
      if (this.kr == null) {
         this.kr = new aHh();
      }

      return this.kr;
   }

   public MF fg() {
      if (this.ks == null) {
         this.ks = new MF();
      }

      return this.ks;
   }

   public aHc fh() {
      if (this.kv == null) {
         this.kv = new aHc();
      }

      return this.kv;
   }

   public aHd fi() {
      if (this.kw == null) {
         this.kw = new aHd();
      }

      return this.kw;
   }

   public aJf fj() {
      if (this.kx == null) {
         this.kx = new aJf();
      }

      return this.kx;
   }

   public net.badlion.a.ek fk() {
      return this.ke;
   }

   public OG fl() {
      if (this.kq == null) {
         this.kq = new OG();
      }

      return this.kq;
   }

   public net.badlion.clientcommon.manager.survey.c fm() {
      if (this.kt == null) {
         this.kt = new net.badlion.clientcommon.manager.survey.c();
      }

      return this.kt;
   }

   public Lt fn() {
      if (this.ku == null) {
         this.ku = new Lt();
      }

      return this.ku;
   }

   public void a(net.badlion.clientcommon.util.b var1) {
      this.kf = var1;
   }

   public net.badlion.clientcommon.util.b fo() {
      return this.kf;
   }

   public net.badlion.a.dn fp() {
      return this.kg;
   }

   public net.badlion.clientcommon.util.aw fq() {
      return this.km;
   }

   public aBS fr() {
      return this.mcVersion;
   }

   public net.badlion.clientcommon.util.X fs() {
      return this.ky;
   }

   public boolean ft() {
      return this.kC;
   }

   public dE fu() {
      return this.badlionSettings;
   }

   public aBD fv() {
      return this.kp;
   }

   public static void u(String var0) {
      boolean var1 = true;
      if (getInstance() != null) {
         dE var2 = getInstance().fu();
         if (var2 != null) {
            var1 = var2.hM().booleanValue();
         }
      }

      if (var1) {
         LOGGER.info("-- Start Memory Debug --" + var0);
         long var8 = Runtime.getRuntime().maxMemory();
         long var4 = Runtime.getRuntime().totalMemory();
         long var6 = Runtime.getRuntime().freeMemory();
         LOGGER.info("Max: " + var8 + " (" + var8 / 1000000.0 + "MB)");
         LOGGER.info("Total: " + var4 + " (" + var4 / 1000000.0 + "MB)");
         LOGGER.info("Free: " + var6 + " (" + var6 / 1000000.0 + "MB)");
         LOGGER.info("-- End Memory Debug --" + var0);
      }
   }

   @aBP
   public Lx getPlayerVisManager() {
      return this.kD;
   }

   public void fw() {
      aBh.bpM();
      this.ke.fw();
      aBh.lt("finish-model-loading");
      this.kd.fw();
      aBh.lt("finish-cosmetic-loading");
      jp.cU("Font Loading");
      aBh.lt("finish-font-loading");
      this.kQ.fw();
      aBh.lt("mod-profile-finish-initial-task");
      this.kb.LO();
      aBh.lt("threads-started");
      this.kf.l(Launch.BADLION_UUID, Launch.BADLION_USERNAME);
      getInstance().eY().R(() -> {
         this.kb.LP().addPlayer(minecraft.lT().getPlayerUUID());
         getInstance().eY().brW();
      });
      aBh.lt("loading-finalization");
   }

   public void fx() {
      jp.Ma();
   }

   public void fy() {
      net.badlion.clientcommon.util.z.tick();
      this.kj.update();
      df.gf().kY.reset();
      net.badlion.clientcommon.hooks.m.apd = false;
      this.kb.LR().bpT();
      this.jC.aym();
      net.badlion.clientcommon.hooks.f.KR();
      jl.bAa();
      if (!this.kz.q(xU.class)) {
         this.kz.zX().HX().Hv();
      }
   }

   public void fz() {
      this.kj.update();
      WV.aja();
      df.gf().kY.reset();
      dt.w("blc-game-tick");
      this.kd.brX();
      net.badlion.clientcommon.util.E.bAB();
      dt.w("item-texture-manager");
      dt.y("particle-renderer");
      jt.tick();
      dt.y("menu-manager");
      this.fI().tick();
      dt.y("memory-debug");
      long var1 = System.currentTimeMillis();
      if (var1 - 60000L > this.kL) {
         this.kL = var1;
         u("Interval: " + var1);
      }

      dt.y("main-thread-heartbeat");
      jp.Mb();
      net.badlion.clientcommon.hooks.f.KO();
      dt.x("main-thread-heartbeat");
      this.getActiveModProfile().passEvent(fT.rJ);
      getInstance().fl().tick();
      dt.x("blc-game-tick");
   }

   public void postTick() {
      Yl var1 = this.getActiveModProfile();
      if (var1 != null) {
         dt.w("blc-game-post-tick");
         var1.passEvent(fA.rn);
         var1.postTick();
         dt.x("blc-game-post-tick");
      }

      net.badlion.clientcommon.hooks.f.KP();
   }

   private void fA() {
      File var1 = new File(minecraft.UE(), "badlion_settings.json");
      if (!var1.isFile()) {
         this.badlionSettings = new dE();
         this.badlionSettings.D("none");
         File var2 = new File(minecraft.UE(), "optionsbadlion.txt");
         if (var2.exists()) {
            LOGGER.info("Found old Badlion Settings file, reading.");
            this.badlionSettings.d(var2);
            LOGGER.info("Deleting old Badlion Settings file.");

            try {
               Files.delete(var2.toPath());
            } catch (IOException var15) {
            }
         }

         this.fB();
      } else {
         try (BufferedReader var18 = net.badlion.clientcommon.util.x.w(var1)) {
            this.badlionSettings = (dE)iQ.fromJson(var18, dE.class);
         } catch (Exception var17) {
            LOGGER.error("Failed to load Badlion Settings : " + var1.getName());
            LOGGER.catching(var17);
         }

         if (this.badlionSettings == null) {
            this.badlionSettings = new dE();
            this.badlionSettings.D("none");
            this.badlionSettings.O("Default");
         }
      }

      this.badlionSettings.init();
      blcLite = this.badlionSettings.ib().booleanValue();
      this.badlionSettings.gY();
   }

   public void fB() {
      jp.l(() -> {
         File var1 = new File(minecraft.UE(), "badlion_settings.json");

         try (BufferedWriter var2 = net.badlion.clientcommon.util.x.v(var1)) {
            iQ.toJson(this.badlionSettings, var2);
         } catch (Exception var15) {
            LOGGER.error("Failed to save Badlion Settings : " + var1.getName());
            LOGGER.catching(var15);
         }
      });
   }

   public afR fC() {
      return this.jC;
   }

   public void a(afR var1) {
      this.jC = var1;
   }

   public gv fD() {
      return this.kE;
   }

   public gG fE() {
      return this.kF;
   }

   public void a(aaj var1) {
      this.kn = var1;
   }

   public aaj fF() {
      return this.kn;
   }

   public LD fG() {
      return jM;
   }

   public void a(LD var1) {
      jM = var1;
   }

   public Lo fH() {
      return this.kb;
   }

   public yQ fI() {
      return this.kz;
   }

   public NG fJ() {
      return this.kA;
   }

   public azX fK() {
      return this.kR;
   }

   public boolean fL() {
      return this.kR != null;
   }

   public azX fM() {
      return this.kS;
   }

   public boolean fN() {
      return this.kS != null;
   }

   public void fO() {
      if (this.fL()) {
         this.kR.load();
      }
   }

   public void fP() {
      if (this.fN()) {
         this.kS.load();
      }
   }

   public void fQ() {
      vanillaSettings.save();
      if (!iV.isPresent()) {
         if (this.fL()) {
            this.kR.save();
         }

         if (this.fN()) {
            this.kS.save();
         }
      }
   }

   public boolean fR() {
      return this.kI;
   }

   public static void v(String var0) {
      try {
         if (iU != null) {
            aGC var1 = new aGC(
               var0, aGD.CRASH, getInstance().getWrapper().getBlcVersion(), minecraft.getVersionName(), Launch.OPTIFINE_LOADED, Launch.OPTIFINE_VERSION, jZ
            );
            String var2 = iR.toJson(var1);
            LOGGER.info(var2);
            getInstance().getWrapper().crashData(var2);
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public static void c(Runnable var0) {
      if (getInstance().fr().is1_19AndUp() && net.badlion.clientcommon.redirect.b.lF && net.badlion.clientcommon.redirect.e.cpU != null) {
         net.badlion.clientcommon.redirect.e.cpU.P(var0);
      } else {
         minecraft.q(var0);
      }
   }

   public OO fS() {
      return this.jB;
   }

   public aFX fT() {
      return this.kM;
   }

   public aHv fU() {
      return this.kP;
   }

   public YC getModProfileManager() {
      return this.kQ;
   }

   @Nullable
   public Yl getActiveModProfile() {
      YC var1 = this.getModProfileManager();
      return var1 == null ? null : var1.getActiveModProfile();
   }

   public aBG fV() {
      return this.kO;
   }

   public aBv fW() {
      return this.kN;
   }

   public azY fX() {
      return this.kB;
   }

   public dj fY() {
      if (this.kT == null) {
         this.kT = new dj();
      }

      return this.kT;
   }

   public void destroy() {
      if (net.badlion.clientcommon.cef.b.enabled()) {
         net.badlion.clientcommon.cef.b.gB().destroy();
      }

      this.ke.oP.delete();
      this.ke.oQ.delete();
      net.badlion.clientcommon.util.z.doStop();
      ais.bhq.aFd();
      this.fB();
   }

   public static List<Path> b(File var0) {
      File var1 = new File(var0, "blclient");
      if (!var1.exists()) {
         return Collections.emptyList();
      } else {
         File var2 = new File(var1, "objects");
         if (!var2.exists()) {
            return Collections.emptyList();
         } else {
            ArrayList var3 = new ArrayList();
            File[] var4 = var2.listFiles();
            if (var4 == null) {
               return Collections.emptyList();
            } else {
               for (File var8 : var4) {
                  if (var8.isFile()) {
                     try {
                        Path var9 = Paths.get(var8.toURI());

                        for (FileSystemProvider var11 : FileSystemProvider.installedProviders()) {
                           try {
                              FileSystem var12 = var11.newFileSystem(var9, Collections.emptyMap());
                              LOGGER.info("Adding path {}", var9);
                              var3.add(var12.getPath("assets"));
                           } catch (Throwable var13) {
                           }
                        }
                     } catch (Throwable var14) {
                        LOGGER.error("Failed to get path", var14);
                     }
                  }
               }

               return var3;
            }
         }
      }
   }

   static {
      GsonBuilder var0 = net.badlion.clientcommon.util.aO.bBC();
      iR = var0.create();
      iQ = var0.setPrettyPrinting().create();

      boolean var1;
      try {
         Runtime.class.getDeclaredMethod("version").invoke(null);
         var1 = false;
      } catch (Exception var3) {
         var1 = true;
      }

      iT = var1;
      blcLite = Boolean.getBoolean("blcLite");
      iV = aim.aCm();
      jc = new VP();
      jm = new Ng();
      jp = new Ly();
      jr = () -> {};
      jD = new net.badlion.clientcommon.util.bm();
      jE = new net.badlion.clientcommon.util.ae();
      jG = new XD();
      jH = new Lp();
      jK = new LB();
      vanillaSettings = new net.badlion.a.ei();
      jL = new aIv();
      jO = new Uz();
      jP = new aqg();
      jQ = net.badlion.clientcommon.util.n.aE(1000L);
      jR = new aLS();
      jS = new aLA();
      jT = new aME();
      jU = new aLL();
      jV = new aMJ();
      jW = new aLX();
      jX = new aKQ();
      jY = new aKY();
      jZ = "";
   }
}
