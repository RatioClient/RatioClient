package mc;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import mc.g.a;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.management.ManagementFactory;
import java.lang.reflect.Constructor;
import java.net.JarURLConnection;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.URL;
import java.net.URLConnection;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.jar.JarFile;
import javax.imageio.ImageIO;
import net.badlion.a.G;
import net.badlion.a.LC;
import net.badlion.a.Q;
import net.badlion.a.R;
import net.badlion.a.Yl;
import net.badlion.a.aBh;
import net.badlion.a.aDY;
import net.badlion.a.aKk;
import net.badlion.a.aO;
import net.badlion.a.aOV;
import net.badlion.a.aOX;
import net.badlion.a.aOl;
import net.badlion.a.aPT;
import net.badlion.a.aPv;
import net.badlion.a.ad;
import net.badlion.a.afR;
import net.badlion.a.aga;
import net.badlion.a.ahU;
import net.badlion.a.ahX;
import net.badlion.a.ais;
import net.badlion.a.asI;
import net.badlion.a.awt;
import net.badlion.a.bF;
import net.badlion.a.cR;
import net.badlion.a.cS;
import net.badlion.a.cV;
import net.badlion.a.cW;
import net.badlion.a.cs;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.dt;
import net.badlion.a.eN;
import net.badlion.a.eS;
import net.badlion.a.fL;
import net.badlion.a.fM;
import net.badlion.a.fw;
import net.badlion.a.hL;
import net.badlion.a.hS;
import net.badlion.a.hm;
import net.badlion.a.im;
import net.badlion.a.mk;
import net.badlion.a.ml;
import net.badlion.a.nX;
import net.badlion.a.ny;
import net.badlion.a.sv;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.f;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.hooks.n;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.E;
import net.badlion.clientcommon.util.bL;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.OpenGLException;
import org.lwjgl.opengl.PixelFormat;
import org.lwjgl.util.glu.GLU;

public class ave implements od, os {
   private static final Logger K = LogManager.getLogger();
   private static final jy L = new jy("textures/gui/title/mojang.png");
   public static final boolean a = GNames.isD();
   public static byte[] b = new byte[10485760];
   private static final List<DisplayMode> M = Lists.newArrayList(new DisplayMode[]{new DisplayMode(2560, 1600), new DisplayMode(2880, 1800)});
   private final File N;
   private final PropertyMap O;
   private final PropertyMap P;
   private bde Q;
   private bmj R;
   private static ave S;
   public bda c;
   private boolean T;
   private boolean U = true;
   private long lastGlError = System.currentTimeMillis();
   private boolean V;
   private b W;
   public int d;
   public int e;
   private boolean X = false;
   private avl Y = new avl(20.0F);
   private avl normalSpeedTimer = new avl(20.0F);
   private or Z = new or("client", this, MinecraftServer.az());
   public bdb f;
   public bfr g;
   private biu aa;
   private bjh ab;
   private bfn ac;
   public bew h;
   private pk ad;
   public pk i;
   public bec j;
   private avm ae;
   public boolean af;
   public avn k;
   public avn l;
   public axu m;
   public avi n;
   public bfk o;
   private int ag;
   private int ah;
   private int ai;
   private bpo aj;
   public ayd p;
   public avo q;
   public boolean r;
   public auh s;
   public avh t;
   public avf u;
   public final File v;
   public final File ak;
   private final String al;
   private final Proxy am;
   private atr an;
   private static int ao;
   private int ap;
   private String aq;
   private int ar;
   public boolean w;
   long x = J();
   private int as;
   public final nh y = new nh();
   long z = System.nanoTime();
   private final boolean at;
   private final boolean au;
   private ek av;
   private boolean aw;
   public final nt A = new nt();
   private long ax = -1L;
   private bng ay;
   private final bny az = new bny();
   private final List<bnk> aA = Lists.newArrayList();
   private final bna aB;
   private bnm aC;
   private bns aD;
   private bqm aE;
   private bfw aF;
   private bmh aG;
   private bpz aH;
   private bpv aI;
   private jy aJ;
   private final MinecraftSessionService aK;
   private bnp aL;
   private final Queue<FutureTask<?>> aM = Queues.newArrayDeque();
   private long aN = 0L;
   private final Thread aO = Thread.currentThread();
   public bou aP;
   private bgd aQ;
   public volatile boolean B = true;
   public String C = "";
   public boolean D = false;
   public boolean E = false;
   public boolean F = false;
   public boolean G = true;
   long H = J();
   int I;
   long J = -1L;
   private String aR = "root";
   public int windowWidth;
   public int windowHeight;
   public boolean customFrameBufferSize = false;
   public AtomicBoolean finishedStarting = new AtomicBoolean(false);
   private final aOX loadingScreenManager = new aOX();
   private boolean simSwinging;
   private boolean legacyUsing;
   private boolean forceRemoveReset;
   public static int SERVER_VIEW_DISTANCE = -1;
   public boolean gameLoadFinished = false;

   public bna getMcDefaultResourcePack() {
      return this.aB;
   }

   public ave(bao var1) {
      aBh.lt("start");
      S = this;
      this.v = var1.c.a;
      this.ak = var1.c.c;
      this.N = var1.c.b;
      this.al = var1.d.b;
      this.O = var1.a.b;
      this.P = var1.a.c;
      JarFile var2 = null;
      URL var3 = this.getClass().getClassLoader().getResource("pack.png");
      if (var3 != null) {
         try {
            URLConnection var4 = var3.openConnection();
            if (var4 instanceof JarURLConnection) {
               var2 = ((JarURLConnection)var4).getJarFile();
            }
         } catch (IOException var5) {
         }
      }

      this.aB = new bna(new bmy(var1.c.c, var1.c.d).a(), var2);
      this.am = var1.a.d == null ? Proxy.NO_PROXY : var1.a.d;
      this.aK = new YggdrasilAuthenticationService(var1.a.d, UUID.randomUUID().toString()).createMinecraftSessionService();
      this.ae = var1.a.a;
      aBh.lt("pre-optifine");
      Launch.recordOptifineVersion();
      K.info("Setting user: " + this.ae.c());
      K.info("---------[ Badlion Client Loading Start ]---------");
      K.info("MC Version: 1.8");
      K.info("BLC Version: " + Wrapper.getVersion());
      K.info("OF: " + Launch.OPTIFINE_LOADED);
      K.info("OF VER: " + Launch.OPTIFINE_VERSION);
      K.info("Width: " + var1.b.a);
      K.info("Height: " + var1.b.b);
      K.info("FullScreen: " + var1.b.c);
      K.info("-------------------------------------------------");
      db.u("WRAPPER_PRE_INIT");
      aBh.lt("blc-debug");
      db.jd = new aOV();
      K.info("PRE WRAPPER INIT");
      new Wrapper(new aOl(this));
      Wrapper.getInstance().loadModProfile();
      aBh.lt("blc-wrapper");
      db.u("WRAPPER_POST_INIT");
      this.au = var1.d.a;
      this.d = var1.b.a > 0 ? var1.b.a : 1;
      this.e = var1.b.b > 0 ? var1.b.b : 1;
      this.ah = var1.b.a;
      this.ai = var1.b.b;
      this.T = var1.b.c;
      this.at = as();
      this.aj = new bpo(this);
      if (var1.e.a != null) {
         this.aq = var1.e.a;
         this.ar = var1.e.b;
      }

      ImageIO.setUseCache(false);
   }

   public void a() {
      this.B = true;
      db.u("PRE_START");

      try {
         this.am();
      } catch (Throwable var11) {
         b var2 = McNames.profStart(var11, "Initializing game");
         var2.a("Initialization");
         this.c(this.b(var2));
         return;
      }

      db.u("POST_START");
      db.getInstance().fx();

      try {
         while (this.B) {
            if (this.V && this.W != null) {
               this.c(this.W);
            } else {
               try {
                  dt.gm();
                  this.av();
                  dt.gn();
               } catch (OutOfMemoryError var10) {
                  this.l();
                  this.a(new axo());
                  System.gc();
               }

               this.finishedStarting.set(true);
            }
         }

         return;
      } catch (avk var12) {
      } catch (e var13) {
         this.b(var13.a());
         this.l();
         K.fatal("Reported exception thrown!", var13);
         this.c(var13.a());
      } catch (Throwable var14) {
         b var16 = this.b(new b("Unexpected error", var14));
         this.l();
         K.fatal("Unreported exception thrown!", var14);
         this.c(var16);
      } finally {
         this.g();
      }
   }

   private void am() throws IOException, LWJGLException {
      aBh.lt("start-game");
      db.vanillaSettings.e(new File(this.v, "options.txt"));
      aBh.lt("vanilla-settings");
      db.jp.cU("bootstrap");
      this.t = new avh(this, this.v);
      this.t.updateOF();
      aBh.lt("game-settings");
      cV.a(this.t);
      this.aA.add(this.aB);
      this.aA.add(new cW());
      if (this.t.C > 0 && this.t.B > 0) {
         this.d = this.t.B;
         this.e = this.t.C;
      }

      aBh.lt("resource-packs");
      Display.setTitle("Badlion Minecraft Client " + Wrapper.getVersion() + " (1.8.9)");
      K.info("LWJGL Version: " + Sys.getVersion());
      this.ar();
      aBh.lt("window-icon");
      this.aq();
      aBh.lt("initial-display-mode");
      this.ap();
      aBh.lt("create-display");
      bqs.a();
      aBh.lt("texture-init");
      this.aF = new bfw(this.d, this.e, true);
      this.aF.a(0.0F, 0.0F, 0.0F, 0.0F);
      this.an();
      aBh.lt("framebuffer");
      this.aC = new bnm(this.N, new File(this.v, "server-resource-packs"), this.aB, this.az, this.t);
      this.ay = new bnn(this.az);
      this.aD = new bns(this.az, this.t.aN);
      aBh.lt("managers");
      this.ay.a(this.aD);
      this.e();
      aBh.lt("resource-reload");
      this.R = new bmj(this.ay);
      this.ay.a(this.R);
      aBh.lt("texture-manager");
      this.a(this.R);
      aBh.lt("splash-screen");
      this.ao();
      aBh.lt("stream-stub");
      this.aL = new bnp(this.R, new File(this.ak, "skins"), this.aK);
      aBh.lt("skin-manager");
      this.an = new atk(new File(this.v, "saves"));
      this.aH = new bpz(this.ay, this.t);
      this.ay.a(this.aH);
      this.aI = new bpv(this);
      this.k = new avn(this.t, new jy("textures/font/ascii.png"), this.R, false);
      if (this.t.aN != null) {
         this.k.a(this.d());
         this.k.b(this.aD.b());
      }

      aBh.lt("font-manager");
      Wrapper.getInstance().init();
      aBh.lt("wrapper-init");
      db.getInstance().fo().f(new aPv(this.ae));
      cS var1 = null;
      PrintStream var2 = System.err;

      try {
         var1 = new cS();
         System.setErr(new PrintStream(var1, true));
      } catch (Exception var8) {
         var8.printStackTrace();
         db.jZ = db.jZ + "DEBUG field override failed! (exception: " + var8.getMessage() + ", err: " + System.err.getClass() + ")\n";
         if (var1 != null) {
            var1.close();
         }
      }

      int var3 = Display.getDisplayMode().getFrequency();
      db.jZ = db.jZ
         + String.format(
            "(PRE) Display dimensions: %sx%s (actual: %sx%s), fullscreen: %s (actual: %s, setting: %s, capability: %s, hz: %s), vsync setting: %s, undecorated: %s, borderless toggled: %s, resizable: %s, currentScreen: %s\n",
            this.d,
            this.e,
            Display.getWidth(),
            Display.getHeight(),
            this.T,
            Display.isFullscreen(),
            this.t.s,
            Display.getDisplayMode().isFullscreenCapable(),
            var3,
            this.t.t,
            System.getProperty("org.lwjgl.opengl.Window.undecorated"),
            db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getBorderlessWindow().isTrue(),
            Display.isResizable(),
            this.m == null ? null : this.m.getClass().getName()
         );
      if (this.t.s && !SystemUtils.IS_OS_MAC_OSX && db.getInstance().getActiveModProfile().getBetterframesConfig().getBorderlessWindow().isTrue()) {
         this.T = true;
         System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");
         Display.setLocation(0, 0);
         Display.setResizable(false);
         this.au();
         if (this.m != null) {
            this.a(this.d, this.e);
         } else {
            this.ay();
            net.badlion.clientcommon.hooks.e.MinecraftHandleDisplayResize(this.d, this.e);
         }

         this.A.a("display_update");
         Display.update();
         this.A.b();
      } else if (this.t.s && !this.T && !SystemUtils.IS_OS_MAC_OSX) {
         this.q();
      }

      aBh.lt("fullscreen");

      try {
         Display.setVSyncEnabled(this.t.t);
      } catch (OpenGLException var7) {
         this.t.t = false;
         this.t.b();
      }

      try {
         System.setErr(var2);
         if (var1 != null) {
            var1.flush();
            var1.close();
         }
      } catch (Exception var6) {
         var6.printStackTrace();
      }

      try {
         Keyboard.next();
      } catch (IllegalStateException var5) {
         findBestDisplayMode();
      }

      this.l = new avn(this.t, new jy("textures/font/ascii_sga.png"), this.R, false);
      this.ay.a(this.k);
      this.ay.a(this.l);
      this.ay.a(new bnf());
      this.ay.a(new bne());
      mr.f.a(new ave$1(this));
      aBh.lt("font");
      this.u = new avf();
      this.b("Pre startup");
      bfl.w();
      bfl.j(7425);
      bfl.a(1.0);
      bfl.j();
      bfl.c(515);
      bfl.d();
      bfl.a(516, 0.1F);
      bfl.e(1029);
      bfl.n(5889);
      bfl.D();
      bfl.n(5888);
      this.b("Startup");
      aBh.lt("gl-setup");
      this.aG = new bmh("textures");
      aBh.lt("texture-map");
      this.aP = new bou(this.aG);
      net.badlion.a.ad.a(this.aP);
      aBh.lt("model-manager");
      this.aG.a(this.t.J);
      this.R.a(bmh.g, (bmn)this.aG);
      this.R.a(bmh.g);
      aBh.lt("startup-texture");
      this.aG.a(false, this.t.J > 0);
      this.ay.a(this.aP);
      aBh.lt("vanilla-model-manager");
      this.ab = new bjh(this.R, this.aP);
      this.aa = new biu(this.R, this.ab);
      this.ac = new bfn(this);
      this.ay.a(this.ab);
      this.o = new bfk(this, this.ay);
      this.ay.a(this.o);
      aBh.lt("entity-renderer");
      this.aQ = new bgd(this.aP.c(), this.t);
      this.ay.a(this.aQ);
      aBh.lt("block-render-dispatcher");
      this.g = new bfr(this);
      this.ay.a(this.g);
      aBh.lt("render-global");
      this.ay.a(new Q());
      this.p = new ayd(this);
      bfl.b(0, 0, this.d, this.e);
      this.j = new bec(this.f, this.R);
      this.b("Post startup");
      this.q = new avo(this);
      this.n = new avi(this);
      mk var4 = new cR().a(LC.b("Loading Badlion Client {0}", "4.4"), this.finishedStarting, ml.GAME_INIT);
      db.getInstance().fI().a(var4, false);
      this.g.b();
      aBh.lt("finish-start-game");
      db.jZ = "";
   }

   private static void findBestDisplayMode() {
      ArrayList<DisplayMode> var0 = new ArrayList<DisplayMode>();
      ave var1 = A();

      try {
         for (DisplayMode var5 : Display.getAvailableDisplayModes()) {
            if (var5.getWidth() == var1.d && var5.getHeight() == var1.e && var5.isFullscreenCapable()) {
               var0.add(var5);
            }
         }

         var0.sort(Comparator.comparing(var0x -> var0x.getFrequency()));
         Collections.reverse(var0);
      } catch (Exception var7) {
      }

      boolean var8 = false;

      for (DisplayMode var10 : var0) {
         try {
            Display.setDisplayMode(var10);
            Keyboard.next();
         } catch (Throwable var6) {
            continue;
         }

         var1.d = Math.max(1, var10.getWidth());
         var1.e = Math.max(1, var10.getHeight());
         var8 = true;
         break;
      }

      if (!var8) {
         db.jZ = String.format("Current Mode %s, fullscreen %b, valid modes %s", Display.getDisplayMode(), A().T, Arrays.toString(var0.toArray()));
         Keyboard.next();
      }
   }

   public void onResourceLoadFinished() {
      if (!this.gameLoadFinished) {
         this.gameLoadFinished = true;
         if (Launch.quickLaunchWorld != null) {
            File var1 = new File(this.v, "saves");
            File var2 = new File(var1, Launch.quickLaunchWorld);
            if (var2.exists() && var2.isDirectory()) {
               ato var3 = this.an.c(var2.getName());
               if (var3 != null) {
                  this.a(var2.getName(), var3.k(), null);
                  return;
               }
            }
         } else if (Launch.quickLaunchServerIp != null) {
            this.a(new awz(new aPT(yQ.Aj()), this, new bde("Minecraft Server", Launch.FULL_ADDRESS, false)));
            return;
         }

         K.info("Loading Main Menu");
         this.a(new aPT(yQ.Aj()));
         K.info("Main Menu Loaded");
      }
   }

   private void an() {
      this.az.a(new boo(), bon.class);
      this.az.a(new boe(), bod.class);
      this.az.a(new bob(), boa.class);
      this.az.a(new bok(), boj.class);
      this.az.a(new boh(), bog.class);
   }

   private void ao() {
      this.aE = new bqo(new bL("Twitch streams are no longer supported"));
   }

   private void ap() throws LWJGLException {
      Display.setResizable(true);

      try {
         Display.create(new PixelFormat().withDepthBits(24));
      } catch (LWJGLException var4) {
         K.error("Couldn't set pixel format", var4);

         try {
            Thread.sleep(1000L);
         } catch (InterruptedException var3) {
         }

         if (this.T && !SystemUtils.IS_OS_MAC_OSX) {
            this.au();
         }

         Display.create();
      }
   }

   private void aq() throws LWJGLException {
      if (this.T && !SystemUtils.IS_OS_MAC_OSX) {
         Display.setFullscreen(true);
         DisplayMode var1 = Display.getDisplayMode();
         this.d = Math.max(1, var1.getWidth());
         this.e = Math.max(1, var1.getHeight());
      } else {
         Display.setDisplayMode(new DisplayMode(this.d, this.e));
      }
   }

   public avl getTimer() {
      return this.Y;
   }

   private void ar() throws IOException {
      g.a var1 = GNames.currentA();
      if (var1 != GNames.dConst()) {
         InputStream var2 = null;
         InputStream var3 = null;

         try {
            var2 = this.aB.c(new jy("icons/icon_16x16.png"));
            var3 = this.aB.c(new jy("icons/icon_32x32.png"));
            if (var2 != null && var3 != null) {
               Display.setIcon(new ByteBuffer[]{this.a(var2), this.a(var3)});
            }
         } catch (IOException var8) {
            K.error("Couldn't set icon", var8);
         } finally {
            IOUtils.closeQuietly(var2);
            IOUtils.closeQuietly(var3);
         }
      }
   }

   private static boolean as() {
      String[] var0 = new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"};

      for (String var4 : var0) {
         String var5 = System.getProperty(var4);
         if (var5 != null && var5.contains("64")) {
            return true;
         }
      }

      return false;
   }

   public bfw b() {
      return this.aF;
   }

   public String c() {
      return this.al;
   }

   private void at() {
      ave$11 var1 = new ave$11(this, "Timer hack thread");
      var1.setDaemon(true);
      var1.start();
   }

   public void a(b var1) {
      this.V = true;
      this.W = var1;
   }

   public void c(b var1) {
      File var2 = new File(A().v, "logs/blclient/crash-reports");
      File var3 = new File(var2, "crash-" + ManagementFactory.getRuntimeMXBean().getName().split("@")[0] + "-client.txt");
      kb.a(var1.e());
      db.v(var1.d());
      if (var1.f() != null) {
         kb.a("#@!@# Game crashed! Crash report saved to: #@!@# " + var1.f());
         System.exit(-1);
      } else if (var1.a(var3)) {
         kb.a("#@!@# Game crashed! Crash report saved to: #@!@# " + var3.getAbsolutePath());
         System.exit(-1);
      } else {
         kb.a("#@?@# Game crashed! Crash report could not be saved. #@?@#");
         System.exit(-2);
      }
   }

   public boolean d() {
      return this.aD.a() || this.t.aO;
   }

   public void e() {
      ArrayList var1 = Lists.newArrayList(this.aA);

      for (bnm.a var3 : this.aC.c()) {
         var1.add(var3.c());
      }

      if (this.aC.e() != null) {
         var1.add(this.aC.e());
      }

      try {
         this.ay.a(var1);
      } catch (RuntimeException var4) {
         K.info("Caught error stitching, removing all assigned resourcepacks", var4);
         var1.clear();
         var1.addAll(this.aA);
         this.aC.a(Collections.emptyList());
         this.ay.a(var1);
         this.t.k.clear();
         this.t.l.clear();
         this.t.b();
      }

      this.aD.a(var1);
      if (this.g != null) {
         this.g.a();
      }

      if (db.getInstance().getActiveModProfile() != null) {
         awt var5 = db.getInstance().getActiveModProfile().getMotionBlur();
         if (var5.bkr()) {
            var5.bdQ();
         }
      }

      net.badlion.a.G.resetCustomItems();
      net.badlion.clientcommon.hooks.n.Lc();
   }

   private ByteBuffer a(InputStream var1) throws IOException {
      BufferedImage var2 = ImageIO.read(var1);
      int[] var3 = var2.getRGB(0, 0, var2.getWidth(), var2.getHeight(), (int[])null, 0, var2.getWidth());
      ByteBuffer var4 = ByteBuffer.allocate(4 * var3.length);

      for (int var8 : var3) {
         var4.putInt(var8 << 8 | var8 >> 24 & 0xFF);
      }

      ((Buffer)var4).flip();
      return var4;
   }

   private void au() throws LWJGLException {
      HashSet<DisplayMode> var1 = Sets.<DisplayMode>newHashSet();
      Collections.addAll(var1, Display.getAvailableDisplayModes());
      DisplayMode var2 = Display.getDesktopDisplayMode();
      if (!var1.contains(var2) && GNames.isD()) {
         for (DisplayMode var4 : M) {
            boolean var5 = true;

            for (DisplayMode var7 : var1) {
               if (var7.getBitsPerPixel() == 32 && var7.getWidth() == var4.getWidth() && var7.getHeight() == var4.getHeight()) {
                  var5 = false;
                  break;
               }
            }

            if (!var5) {
               for (DisplayMode var11 : var1) {
                  if (var11.getBitsPerPixel() == 32 && var11.getWidth() == var4.getWidth() / 2 && var11.getHeight() == var4.getHeight() / 2) {
                     var2 = var11;
                     break;
                  }
               }
            }
         }
      }

      if (SystemUtils.IS_OS_WINDOWS) {
         try {
            Constructor var9 = DisplayMode.class.getDeclaredConstructor(int.class, int.class, int.class, int.class, boolean.class);
            var9.setAccessible(true);
            var2 = (DisplayMode)var9.newInstance(var2.getWidth(), var2.getHeight(), var2.getBitsPerPixel(), 0, var2.isFullscreenCapable());
         } catch (Exception var8) {
            K.warn("Failed to inject into display mode: " + var8.getMessage(), var8);
         }
      }

      Display.setDisplayMode(var2);
      this.d = Math.max(1, var2.getWidth());
      this.e = Math.max(1, var2.getHeight());
   }

   private void a(bmj var1) {
      avr var2 = new avr(this);
      int var3 = var2.e();
      bfw var4 = new bfw(var2.a() * var3, var2.b() * var3, true);
      var4.a(false);
      bfl.n(5889);
      bfl.D();
      bfl.a(0.0, var2.a(), var2.b(), 0.0, 1000.0, 3000.0);
      bfl.n(5888);
      bfl.D();
      bfl.b(0.0F, 0.0F, -2000.0F);
      bfl.f();
      bfl.n();
      bfl.i();
      bfl.x();
      bfx var5 = bfx.a();
      bfd var6 = var5.c();
      var6.a(7, bms.f);
      var6.b(0.0, (double)this.e, 0.0).b(15, 15, 15, 255).d();
      var6.b((double)this.d, (double)this.e, 0.0).b(15, 15, 15, 255).d();
      var6.b((double)this.d, 0.0, 0.0).b(15, 15, 15, 255).d();
      var6.b(0.0, 0.0, 0.0).b(15, 15, 15, 255).d();
      var5.b();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.w();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      short var7 = 232;
      byte var8 = 64;
      int var9 = (var2.a() - var7) / 2;
      int var10 = (var2.b() - var8) / 2;
      jy var11 = new jy("blc/textures/gui/badlion-client-30-logo.png");
      var1.a(var11);
      var6.a(7, bms.i);
      var6.b((double)var9, (double)(var10 + var8), 0.0).a(0.0, 1.0).b(255, 255, 255, 255).d();
      var6.b((double)(var9 + var7), (double)(var10 + var8), 0.0).a(1.0, 1.0).b(255, 255, 255, 255).d();
      var6.b((double)(var9 + var7), (double)var10, 0.0).a(1.0, 0.0).b(255, 255, 255, 255).d();
      var6.b((double)var9, (double)var10, 0.0).a(0.0, 0.0).b(255, 255, 255, 255).d();
      var5.b();
      bfl.k();
      bfl.f();
      bfl.n();
      var4.e();
      var4.c(var2.a() * var3, var2.b() * var3);
      bfl.d();
      bfl.a(516, 0.1F);
      this.h();
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      float var11 = 0.00390625F;
      float var12 = 0.00390625F;
      bfd var13 = bfx.a().c();
      var13.a(7, bms.i);
      var13.b((double)var1, (double)(var2 + var6), 0.0).a((double)(var3 * var11), (double)((var4 + var6) * var12)).b(var7, var8, var9, var10).d();
      var13.b((double)(var1 + var5), (double)(var2 + var6), 0.0)
         .a((double)((var3 + var5) * var11), (double)((var4 + var6) * var12))
         .b(var7, var8, var9, var10)
         .d();
      var13.b((double)(var1 + var5), (double)var2, 0.0).a((double)((var3 + var5) * var11), (double)(var4 * var12)).b(var7, var8, var9, var10).d();
      var13.b((double)var1, (double)var2, 0.0).a((double)(var3 * var11), (double)(var4 * var12)).b(var7, var8, var9, var10).d();
      bfx.a().b();
   }

   public atr f() {
      return this.an;
   }

   public void a(axu var1) {
      yQ.bc(false);
      if (var1 instanceof aya) {
         this.m = null;
         if (!this.loadingScreenManager.isFinished()) {
            this.loadingScreenManager.abJ();
         }

         db.getInstance().fI().l(yQ.Aj());
      } else {
         if (this.m != null && !db.getInstance().getActiveModProfile().getSkyblockAddons().bgV.aHu()) {
            this.m.m();
            if (var1 != null && this.m instanceof aPT) {
               ((aPT)this.m).bJy();
            }
         }

         if (Wrapper.getInstance().isPremium() && var1 instanceof axh) {
            Wrapper.getInstance().updateConnection(false);
         }

         if (var1 == null
            || !db.getInstance().fC().ayv()
            || var1 instanceof cs
            || var1 instanceof axn
            || var1 instanceof aPT
            || this.m instanceof axn
            || this.m instanceof ayb
            || var1 instanceof ayb) {
            if (this.loadingScreenManager.b((axu)var1) && !this.loadingScreenManager.isFinished()) {
               this.loadingScreenManager.abJ();
            }

            if (var1 == null && this.f == null) {
               var1 = new aPT(yQ.Aj());
            } else if (var1 == null && this.h.bn() <= 0.0F) {
               Wrapper.getInstance().getActiveModProfile().passEvent(fw.rk);
               var1 = new axe();
            }

            ais.bhd.n(var1 == null, var1 instanceof ayr);
            if (var1 instanceof aya) {
               this.t.aC = false;
               this.q.d().a();
            }

            boolean var2 = db.getInstance().fI().zZ().size() > 1;
            if (var1 == null && var2 && db.getInstance().getActiveModProfile().getSkyblockAddons().bgV.aHu()) {
               var1 = new aPT();
            }

            if (var1 == null && var2 && (db.getInstance().fI().r(ny.class) != null || db.getInstance().fI().r(nX.class) != null)) {
               var1 = new aPT();
            }

            this.m = (axu)var1;
            if (var1 != null) {
               if (var1 instanceof aPT) {
                  ((aPT)var1).bJx();
               }

               this.o();

               while (Mouse.next()) {
               }

               while (Keyboard.next()) {
               }

               avb.a();
               avr var3 = new avr(this);
               int var4 = var3.a();
               int var5 = var3.b();
               ((axu)var1).a(this, var4, var5);
               this.r = false;
            } else {
               if (!db.getInstance().fC().wr().aBP()) {
                  this.aH.e();
               }

               this.n();
               cV.eT();
            }
         }
      }
   }

   public void b(String var1) {
      if (this.U && db.getInstance().getActiveModProfile().getBetterframesConfig().getCheckGlError().isTrue()) {
         int var2 = GL11.glGetError();
         if (var2 != 0 && this.lastGlError < System.currentTimeMillis() - 3000L) {
            this.lastGlError = System.currentTimeMillis();
            String var3 = GLU.gluErrorString(var2);
            K.error("########## GL ERROR ##########");
            K.error("@ " + var1);
            K.error(var2 + ": " + var3);
         }
      }
   }

   public void g() {
      try {
         if (db.getInstance() != null) {
            db.getInstance().destroy();
         }

         this.aE.f();
         K.info("Stopping!");

         try {
            this.a((bdb)null);
         } catch (Throwable var5) {
         }

         this.aH.d();
      } finally {
         Display.destroy();
         if (!this.V) {
            System.exit(0);
         }
      }
   }

   private void av() {
      long var1 = System.nanoTime();
      this.A.a("root");
      dt.w("frametick");
      aDY.ay(var1);
      if (Display.isCreated() && Display.isCloseRequested()) {
         this.m();
      }

      boolean var3 = false;
      afR var4 = db.getInstance().fC();
      boolean var5 = var4.ayv();
      if (var5) {
         if (var4.ayt().isPaused() && !var4.ayt().ayT()) {
            this.af = true;
            var3 = true;
         }

         ahX var6 = var4.wr().aBL();
         aga var7 = var4.ayt();
         if ((var7.ayY() != null || var7.ayX() != null) && this.f != null && var6 != null) {
            this.f.a((pk)var6, true);
         }
      }

      if (this.af && this.f != null) {
         float var14 = this.Y.c;
         this.normalSpeedTimer.a();
         this.Y.a();
         if (var3) {
            ahU.cU(this.Y.c);
         }

         this.Y.c = var14;
      } else {
         this.normalSpeedTimer.a();
         this.Y.a();
         if (db.getInstance().fC().ayt().ayU()) {
            this.Y.c = ahU.lY();
         }
      }

      this.A.a("scheduledExecutables");
      dt.w("scheduledTasks");
      dt.w("sync");
      synchronized (this.aM) {
         dt.x("sync");
         dt.w("process");

         while (!this.aM.isEmpty()) {
            GNames.runTask(this.aM.poll(), K);
         }

         dt.x("process");
      }

      dt.x("scheduledTasks");
      this.A.b();
      long var16 = System.nanoTime();
      this.A.a("tick");
      if (!Wrapper.getInstance().frameTick()) {
         dt.x("frametick");
      } else {
         dt.x("frametick");
         dt.w("tick");

         for (Object var9 : avb.getKeybindArray()) {
            avb var10 = (avb)var9;
            Object var11 = avb.getHash().a(var10.i());
            avb var12 = (avb)var11;
            if (var12 == null) {
               avb.b();
            } else if (var12.i() != var10.i()) {
               avb.b();
            }
         }

         db.getInstance().fI().zS();
         if (var5 && this.Y.d != 1.0) {
            for (int var17 = 0; var17 < this.normalSpeedTimer.b; var17++) {
               dt.w("input-tick");
               this.runInputTick();
               dt.x("input-tick");
            }
         }

         if (!db.getInstance().fC().ayt().ayU()) {
            for (int var18 = 0; var18 < this.Y.b; var18++) {
               dt.w("run-tick");
               this.s();
               db.getInstance().postTick();
               dt.x("run-tick");
            }
         } else {
            boolean var19 = this.af;
            this.af = true;

            for (int var21 = 0; var21 < this.Y.b; var21++) {
               dt.w("run-tick");
               this.s();
               db.getInstance().postTick();
               dt.x("run-tick");
            }

            this.af = var19;
         }

         dt.x("tick");
         dt.w("render");
         this.A.c("preRenderErrors");
         long var20 = System.nanoTime() - var16;
         this.b("Pre render");
         this.A.c("sound");
         this.aH.a(this.h, this.Y.c);
         this.A.b();
         this.A.a("render");
         bfl.E();
         bfl.m(16640);
         this.aF.a(true);
         this.A.a("display");
         bfl.w();
         if (this.h != null && this.h.aj()) {
            this.t.aB = 0;
         }

         this.A.b();
         if (!this.r) {
            this.A.c("gameRenderer");
            dt.w("entityrenderer");
            this.o.a(this.Y.c, var1);
            dt.x("entityrenderer");
            this.A.b();
            dt.w("menus");
            db.getInstance().fI().render();
            dt.x("menus");
         }

         this.A.b();
         if (this.t.aC && this.t.aD && !this.t.aA) {
            if (!this.A.a) {
               this.A.a();
            }

            this.A.a = true;
            this.a(var20);
         } else {
            this.A.a = false;
            this.J = System.nanoTime();
         }

         if (!sv.No) {
            this.aF.e();
            bfl.F();
            bfl.E();
            this.aF.c(this.d, this.e);
            bfl.F();
            bfl.E();
         }

         dt.x("render");
         dt.w("end-render");
         dt.w("Render stream");
         this.o.b(this.Y.c);
         dt.x("Render stream");
         bfl.F();
         this.A.a("root");
         dt.w("Update display");
         this.h();
         dt.x("Update display");
         this.A.a("stream");
         this.A.a("update");
         this.aE.g();
         this.A.c("submit");
         this.aE.h();
         this.A.b();
         this.A.b();
         dt.w("glError");
         this.b("Post render");
         dt.x("glError");
         dt.w("Debug Loop");
         this.I++;
         this.af = this.F() && this.m != null && this.m.d() && !this.aj.b();
         long var22 = System.nanoTime();
         this.y.a(var22 - this.z);
         this.z = var22;

         while (J() >= this.H + 1000L) {
            ao = this.I;
            this.C = String.format(
               "%d fps (%d chunk update%s) T: %s%s%s%s%s",
               ao,
               bht.a,
               bht.a != 1 ? "s" : "",
               this.t.g == AvhNames.ciM() ? "inf" : this.t.g,
               this.t.t ? " vsync" : "",
               this.t.i ? "" : " fast",
               this.t.h == 0 ? "" : (this.t.h == 1 ? " fast-clouds" : " fancy-clouds"),
               bqs.f() ? " vbo" : ""
            );
            bht.a = 0;
            this.H += 1000L;
            this.I = 0;
            this.Z.b();
            if (!this.Z.d()) {
               this.Z.a();
            }
         }

         dt.x("Debug loop");
         dt.x("end-render");
         dt.w("fps-limit");
         if (this.k()) {
            this.A.a("fpslimit_wait");
            Display.sync(this.j());
            this.A.b();
         }

         dt.x("fps-limit");
         this.A.b();
      }
   }

   public void h() {
      this.A.a("display_update");
      Display.update();
      this.A.b();
      this.i();
   }

   protected void i() {
      if (!this.T && Display.wasResized()) {
         int var1 = this.d;
         int var2 = this.e;
         this.d = Display.getWidth();
         this.e = Display.getHeight();
         if (this.d != var1 || this.e != var2) {
            if (this.d <= 0) {
               this.d = 1;
            }

            if (this.e <= 0) {
               this.e = 1;
            }

            this.a(this.d, this.e);
         }
      }
   }

   public int j() {
      int var1 = dF.getUnfocusedFPSLimit();
      if (var1 != -1 && !Display.isActive()) {
         return Math.min(this.t.g, var1);
      } else {
         return this.f == null && this.m != null ? 120 : this.t.g;
      }
   }

   public boolean k() {
      return this.j() < AvhNames.ciM();
   }

   public void l() {
      try {
         b = new byte[0];
         this.g.k();
      } catch (Throwable var3) {
      }

      try {
         System.gc();
         if (this.f != null) {
            this.f.H();
         }

         this.a((bdb)null);
      } catch (Throwable var2) {
      }

      System.gc();
   }

   private void b(int var1) {
      List var2 = this.A.b(this.aR);
      if (var2 != null && !var2.isEmpty()) {
         nt.a var3 = (nt.a)var2.remove(0);
         if (var1 == 0) {
            if (var3.c.length() > 0) {
               int var4 = this.aR.lastIndexOf(".");
               if (var4 >= 0) {
                  this.aR = this.aR.substring(0, var4);
               }
            }
         } else {
            var1--;
            if (var1 < var2.size() && !((nt.a)var2.get(var1)).c.equals("unspecified")) {
               if (this.aR.length() > 0) {
                  this.aR = this.aR + ".";
               }

               this.aR = this.aR + ((nt.a)var2.get(var1)).c;
            }
         }
      }
   }

   private void a(long var1) {
      if (this.A.a) {
         List var3 = this.A.b(this.aR);
         nt.a var4 = (nt.a)var3.remove(0);
         bfl.m(256);
         bfl.n(5889);
         bfl.g();
         bfl.D();
         bfl.a(0.0, this.d, this.e, 0.0, 1000.0, 3000.0);
         bfl.n(5888);
         bfl.D();
         bfl.b(0.0F, 0.0F, -2000.0F);
         GL11.glLineWidth(1.0F);
         bfl.x();
         bfx var5 = bfx.a();
         bfd var6 = var5.c();
         short var7 = 160;
         int var8 = this.d - var7 - 10;
         int var9 = this.e - var7 * 2;
         bfl.l();
         var6.a(7, bms.f);
         var6.b((double)(var8 - var7 * 1.1F), (double)(var9 - var7 * 0.6F - 16.0F), 0.0).b(200, 0, 0, 0).d();
         var6.b((double)(var8 - var7 * 1.1F), (double)(var9 + var7 * 2), 0.0).b(200, 0, 0, 0).d();
         var6.b((double)(var8 + var7 * 1.1F), (double)(var9 + var7 * 2), 0.0).b(200, 0, 0, 0).d();
         var6.b((double)(var8 + var7 * 1.1F), (double)(var9 - var7 * 0.6F - 16.0F), 0.0).b(200, 0, 0, 0).d();
         var5.b();
         bfl.k();
         double var10 = 0.0;

         for (int var12 = 0; var12 < var3.size(); var12++) {
            nt.a var13 = (nt.a)var3.get(var12);
            int var14 = ns.c(var13.a / 4.0) + 1;
            var6.a(6, bms.f);
            int var15 = var13.a();
            int var16 = var15 >> 16 & 0xFF;
            int var17 = var15 >> 8 & 0xFF;
            int var18 = var15 & 0xFF;
            var6.b((double)var8, (double)var9, 0.0).b(var16, var17, var18, 255).d();

            for (int var19 = var14; var19 >= 0; var19--) {
               float var20 = (float)((var10 + var13.a * var19 / var14) * Math.PI * 2.0 / 100.0);
               float var21 = ns.a(var20) * var7;
               float var22 = ns.b(var20) * var7 * 0.5F;
               var6.b((double)(var8 + var21), (double)(var9 - var22), 0.0).b(var16, var17, var18, 255).d();
            }

            var5.b();
            var6.a(5, bms.f);

            for (int var35 = var14; var35 >= 0; var35--) {
               float var36 = (float)((var10 + var13.a * var35 / var14) * Math.PI * 2.0 / 100.0);
               float var37 = ns.a(var36) * var7;
               float var38 = ns.b(var36) * var7 * 0.5F;
               var6.b((double)(var8 + var37), (double)(var9 - var38), 0.0).b(var16 >> 1, var17 >> 1, var18 >> 1, 255).d();
               var6.b((double)(var8 + var37), (double)(var9 - var38 + 10.0F), 0.0).b(var16 >> 1, var17 >> 1, var18 >> 1, 255).d();
            }

            var5.b();
            var10 += var13.a;
         }

         DecimalFormat var23 = new DecimalFormat("##0.00");
         bfl.w();
         String var24 = "";
         if (!var4.c.equals("unspecified")) {
            var24 = var24 + "[0] ";
         }

         if (var4.c.length() == 0) {
            var24 = var24 + "ROOT ";
         } else {
            var24 = var24 + var4.c + " ";
         }

         int var27 = 16777215;
         this.k.a(var24, (float)(var8 - var7), (float)(var9 - var7 / 2 - 16), var27);
         this.k.a(var24 = var23.format(var4.b) + "%", (float)(var8 + var7 - this.k.a(var24)), (float)(var9 - var7 / 2 - 16), var27);

         for (int var28 = 0; var28 < var3.size(); var28++) {
            nt.a var29 = (nt.a)var3.get(var28);
            String var30 = "";
            if (var29.c.equals("unspecified")) {
               var30 = var30 + "[?] ";
            } else {
               var30 = var30 + "[" + (var28 + 1) + "] ";
            }

            var30 = var30 + var29.c;
            this.k.a(var30, (float)(var8 - var7), (float)(var9 + var7 / 2 + var28 * 8 + 20), var29.a());
            this.k.a(var30 = var23.format(var29.a) + "%", (float)(var8 + var7 - 50 - this.k.a(var30)), (float)(var9 + var7 / 2 + var28 * 8 + 20), var29.a());
            this.k.a(var30 = var23.format(var29.b) + "%", (float)(var8 + var7 - this.k.a(var30)), (float)(var9 + var7 / 2 + var28 * 8 + 20), var29.a());
         }
      }
   }

   public void m() {
      this.B = false;
   }

   public void n() {
      if (Display.isActive() && !this.w) {
         this.w = true;
         this.u.a();
         this.a((axu)null);
         this.ag = 10000;
      }
   }

   public void o() {
      if (this.w) {
         avb.a();
         this.w = false;
         this.u.b();
      }
   }

   public void p() {
      if (this.m == null) {
         if (db.getInstance().fC().wr().aBP()) {
            db.getInstance().fI().l(hS.class);
            return;
         }

         boolean var1 = db.eX() && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getLiteShowVanillaEscapeMenu().booleanValue();
         Class<? extends yM> var2 = var1 ? hL.class : hm.class;
         db.getInstance().fI().k(var2);
         if (this.F() && !this.aj.b()) {
            this.aH.a();
         }
      }
   }

   private void b(boolean var1) {
      if (!var1) {
         this.ag = 0;
      }

      if (this.ag <= 0 && !this.h.bS()) {
         if (!this.forceRemoveReset && var1 && this.s != null && this.s.a == AuhNames.rb()) {
            cj var2 = this.s.a();
            if (this.f.p(var2).c().t() != arm.a && this.c.c(var2, this.s.b)) {
               this.j.a(var2, this.s.b);
               this.h.bw();
            }
         } else {
            this.c.c();
         }
      }

      this.forceRemoveReset = false;
   }

   private void aw() {
      if (db.jE.hz(true)) {
         eS var1 = new eS(this.t.ai.i() + 100);
         Yl var2 = db.getInstance().getActiveModProfile();
         var2.passEvent(var1);
         if (!var1.isCancelled()) {
            boolean var3 = this.ag > 0 && this.s != null && this.s.a != AuhNames.rb() && var2.getAnimations().bcX().isTrue();
            if (this.ag > 0 && !var3) {
               net.badlion.a.R.fakeSwingItem(this.h);
            } else {
               this.h.bw();
               if (this.s == null) {
                  K.error("Null returned as 'hitResult', this shouldn't happen!");
                  if (this.c.g()) {
                     this.ag = 10;
                  }
               } else {
                  switch (this.s.a) {
                     case c:
                        this.c.a(this.h, this.s.d);
                        break;
                     case b:
                        cj var4 = this.s.a();
                        if (!this.legacyUsing && this.f.p(var4).c().t() != arm.a) {
                           this.c.b(var4, this.s.b);
                           break;
                        }
                     case a:
                     default:
                        if (this.c.g()) {
                           this.ag = 10;
                        }
                  }
               }
            }
         }
      }
   }

   private void ax() {
      if (!this.c.m() || this.forceRemoveReset) {
         if (ais.bhd.aEU()) {
            return;
         }

         this.ap = 4;
         boolean var1 = true;
         zx var2 = this.h.bi.h();
         if (this.s == null) {
            K.warn("Null returned as 'hitResult', this shouldn't happen!");
         } else {
            switch (this.s.a) {
               case c:
                  if (this.c.a(this.h, this.s.d, this.s)) {
                     var1 = false;
                  } else if (this.c.b(this.h, this.s.d)) {
                     var1 = false;
                  }
                  break;
               case b:
                  cj var3 = this.s.a();
                  if (this.f.p(var3).c().t() != arm.a) {
                     int var4 = var2 != null ? var2.b : 0;
                     if (this.c.a(this.h, this.f, var2, var3, this.s.b, this.s.c)) {
                        var1 = false;
                        this.h.bw();
                     }

                     if (var2 == null) {
                        return;
                     }

                     if (var2.b == 0) {
                        this.h.bi.a[this.h.bi.c] = null;
                     } else if (var2.b != var4 || this.c.h()) {
                        this.o.c.b();
                     }
                  }
            }
         }

         if (var1) {
            zx var5 = this.h.bi.h();
            if (var5 != null && this.c.a(this.h, this.f, var5)) {
               this.o.c.c();
            }
         }
      }
   }

   public void q() {
      try {
         this.T = !this.T;
         this.t.s = this.T;
         K.info("Toggling fullscreen: " + this.T);
         if (SystemUtils.IS_OS_MAC_OSX) {
            return;
         }

         if (this.T) {
            Display.setDisplayMode(new DisplayMode(this.d + 10, this.e + 10));
            this.au();
            this.d = Display.getDisplayMode().getWidth();
            this.e = Display.getDisplayMode().getHeight();
            if (this.d <= 0) {
               this.d = 1;
            }

            if (this.e <= 0) {
               this.e = 1;
            }
         } else {
            Display.setDisplayMode(new DisplayMode(this.ah, this.ai));
            this.d = this.ah;
            this.e = this.ai;
            if (this.d <= 0) {
               this.d = 1;
            }

            if (this.e <= 0) {
               this.e = 1;
            }
         }

         db.jZ = db.jZ + "Fullscreen update: (" + this.T + ", " + Display.getDesktopDisplayMode() + ", " + Display.getDisplayMode() + ')';
         if (this.m != null) {
            this.a(this.d, this.e);
         } else {
            this.ay();
            net.badlion.clientcommon.hooks.e.MinecraftHandleDisplayResize(this.d, this.e);
         }

         Display.setFullscreen(this.T);
         if (!this.T) {
            Display.setResizable(false);
            Display.setResizable(true);
         }

         Display.setVSyncEnabled(this.t.t);
         this.h();
      } catch (Exception var3) {
         K.error("Couldn't toggle fullscreen", var3);
      }

      Wrapper.getInstance().handleFullScreen();
   }

   public void frameResize(int var1, int var2) {
      if (bqs.i()) {
         if (!this.customFrameBufferSize) {
            this.windowWidth = this.d;
            this.windowHeight = this.e;
         }

         this.a(var1, var2);
         this.customFrameBufferSize = true;
      }
   }

   public void privateResize(int var1, int var2) {
      this.d = Math.max(1, var1);
      this.e = Math.max(1, var2);
      if (this.m != null) {
         avr var3 = new avr(this);
         this.m.b(this, var3.a(), var3.b());
      }

      yM var4 = db.getInstance().fI().r(sv.class);
      if (var4 != null) {
         var4.I(var1, var2);
      }
   }

   public void frameReset() {
      if (bqs.i()) {
         if (this.customFrameBufferSize) {
            this.a(this.windowWidth, this.windowHeight);
         }
      }
   }

   private void a(int var1, int var2) {
      this.customFrameBufferSize = false;
      this.d = Math.max(1, var1);
      this.e = Math.max(1, var2);
      if (this.m != null) {
         avr var3 = new avr(this);
         this.m.b(this, var3.a(), var3.b());
      }

      net.badlion.clientcommon.hooks.e.MinecraftHandleDisplayResize(this.d, this.e);
      this.n = new avi(this);
      this.n.a(bnq.a("menu.loadingLevel", new Object[0]));
      this.ay();
   }

   private void ay() {
      this.aF.a(this.d, this.e);
      if (this.o != null) {
         this.o.a(this.d, this.e);
      }
   }

   public bpv r() {
      return this.aI;
   }

   public void runInputTick() {
      if (this.m != null) {
         this.ag = 10000;
      }

      if (this.m != null) {
         try {
            this.m.p();
         } catch (Throwable var9) {
            b var2 = McNames.profStart(var9, "Updating screen events");
            c var3 = var2.a("Affected screen");
            var3.a("Screen name", new ave$12(this));
            throw new e(var2);
         }

         if (this.m != null) {
            try {
               this.m.e();
            } catch (Throwable var8) {
               b var12 = McNames.profStart(var8, "Ticking screen");
               c var17 = var12.a("Affected screen");
               var17.a("Screen name", new ave$13(this));
               throw new e(var12);
            }
         }
      }

      if (this.m == null || this.m.p) {
         this.A.c("mouse");
         dt.w("mouse");

         while (Mouse.next()) {
            dt.w("menu-mouse");
            if (Mouse.getEventButtonState()) {
               db.getInstance().fI().p(Mouse.getX(), this.e - Mouse.getY(), Mouse.getEventButton());
            }

            db.getInstance().fI().G(Mouse.getX(), this.e - Mouse.getY());
            int var1 = db.minecraft.Vo();
            if (var1 != 0) {
               db.getInstance().fI().aC(var1);
            }

            dt.x("menu-mouse");
            int var13 = Mouse.getEventButton();
            avb.a(var13 - 100, Mouse.getEventButtonState());
            if (Mouse.getEventButtonState()) {
               if (this.h != null && this.h.v() && var13 == 2) {
                  this.q.g().b();
               } else {
                  avb.a(var13 - 100);
               }
            }

            long var18 = J() - this.x;
            if (var18 <= 200L) {
               int var5 = Mouse.getEventDWheel();
               if (var5 != 0) {
                  if (this.h != null && this.h.v()) {
                     var5 = var5 < 0 ? -1 : 1;
                     if (this.q.g().a()) {
                        this.q.g().b(-var5);
                     } else if (db.getInstance().getActiveModProfile().getZoom().A(var5)) {
                        float var6 = ns.a(this.h.bA.a() + var5 * 0.005F, 0.0F, 0.2F);
                        this.h.bA.a(var6);
                     }
                  } else if (db.getInstance().getActiveModProfile().getZoom().A(var5) && !dF.isScrollingDisabled()) {
                     this.h.bi.d(var5);
                  }
               }

               if (this.m == null) {
                  if (!this.w && Mouse.getEventButtonState()) {
                     this.n();
                  }
               } else if (this.m != null) {
                  this.m.k();
               }
            }
         }

         if (this.ag > 0) {
            this.ag--;
         }

         dt.x("mouse");
         this.A.c("keyboard");
         dt.w("keyboard");

         label568:
         while (Keyboard.next()) {
            dt.w("blc-keyboard");
            boolean var10 = db.getInstance().fI().a(Keyboard.getEventKey(), Keyboard.getEventCharacter(), Keyboard.getEventKeyState());
            if (var10 && !db.getInstance().fC().ayv()) {
               for (yM var19 : db.getInstance().fI().zZ()) {
                  if (var19.zu() || var19 instanceof im) {
                     continue label568;
                  }
               }
            }

            dt.x("blc-keyboard");
            int var15 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
            avb.a(var15, Keyboard.getEventKeyState());
            if (db.jI.mf()) {
               db.jI.mg();
            } else {
               if (Keyboard.getEventKeyState()) {
                  avb.a(var15);
               }

               if (this.ax > 0L) {
                  if (J() - this.ax >= 6000L) {
                     throw new e(new b("Manually triggered debug crash", new Throwable()));
                  }

                  if (!Keyboard.isKeyDown(46) || !Keyboard.isKeyDown(61)) {
                     this.ax = -1L;
                  }
               } else if (Keyboard.isKeyDown(46) && Keyboard.isKeyDown(61)) {
                  this.ax = J();
               }

               this.Z();
               if (Keyboard.getEventKeyState()) {
                  if (var15 == 62 && this.o != null) {
                     this.o.c();
                  }

                  if (this.m != null) {
                     this.m.l();
                  } else {
                     if (var15 == 1 && !db.getInstance().eY().bsE().aA(500L)) {
                        this.p();
                     }

                     if (var15 == 32 && Keyboard.isKeyDown(61) && this.q != null) {
                        this.q.d().a();
                     }

                     if (var15 == 31 && Keyboard.isKeyDown(61)) {
                        db.jg.cT();
                     }

                     if (var15 == 17 && Keyboard.isKeyDown(61)) {
                     }

                     if (var15 == 18 && Keyboard.isKeyDown(61)) {
                     }

                     if (var15 == 47 && Keyboard.isKeyDown(61)) {
                     }

                     if (var15 == 38 && Keyboard.isKeyDown(61)) {
                     }

                     if (var15 == 22 && Keyboard.isKeyDown(61)) {
                     }

                     if (var15 == 20 && Keyboard.isKeyDown(61)) {
                        db.jg.cT();
                     }

                     if (var15 == 33 && Keyboard.isKeyDown(61)) {
                        this.t.a(AvhNames.rf(), axu.r() ? -1 : 1);
                     }

                     if (var15 == 30 && Keyboard.isKeyDown(61)) {
                        this.g.a();
                     }

                     if (var15 == 35 && Keyboard.isKeyDown(61)) {
                        this.t.y = !this.t.y;
                        this.t.b();
                     }

                     if (var15 == 48 && Keyboard.isKeyDown(61)) {
                        db.getInstance().getActiveModProfile().getHitboxes().toggle();
                     }

                     if (var15 == 34 && Keyboard.isKeyDown(61)) {
                        db.getInstance().getActiveModProfile().getChunkBorders().toggle();
                     }

                     if (var15 == 25 && Keyboard.isKeyDown(61)) {
                        this.t.z = !this.t.z;
                        this.t.b();
                     }

                     if (var15 == 59) {
                        this.t.aA = !this.t.aA;
                     }

                     if (var15 == 61) {
                        this.t.aC = !this.t.aC;
                        this.t.aD = axu.r();
                        this.t.aE = axu.s();
                     }
                  }

                  if (this.t.aC && this.t.aD) {
                     if (var15 == 11) {
                        this.b(0);
                     }

                     for (int var20 = 0; var20 < 9; var20++) {
                        if (var15 == 2 + var20) {
                           this.b(var20 + 1);
                        }
                     }
                  }
               }
            }
         }

         dt.x("keyboard");
         avb var11 = this.t.ai;
         avb var16 = this.t.ag;
         if (this.simSwinging) {
            int var21 = this.h.a(pe.e) ? 6 - (1 + this.h.b(pe.e).c()) : (this.h.a(pe.f) ? 6 + (1 + this.h.b(pe.f).c()) * 2 : 6);
            if (!this.h.ar || this.h.as >= var21 / 2 || this.h.as < 0) {
               this.h.as = -1;
               this.h.ar = true;
            }
         }

         boolean var22;
         if (var11.i() < 0) {
            var22 = Mouse.isButtonDown(100 + var11.i());
         } else {
            var22 = Keyboard.isKeyDown(var11.i());
         }

         boolean var4;
         if (var16.i() < 0) {
            var4 = Mouse.isButtonDown(100 + var16.i());
         } else {
            var4 = Keyboard.isKeyDown(var16.i());
         }

         if (var22 && var4 && this.c.m() && net.badlion.a.G.hasLegacyBlockAnimation()) {
            this.forceRemoveReset = true;
         }

         if (this.s == null || !this.s.a.equals(AuhNames.cb())) {
            var22 = false;
         }

         if (!var22 || !this.h.bS()) {
            this.simSwinging = false;
         }

         if (var22 && this.h.bS() && this.s != null && this.s.a.equals(AuhNames.cb()) && !this.h.bQ().m().equals(aba.a) && net.badlion.a.G.hasLegacyBlockAnimation()) {
            this.simSwinging = true;
         }

         for (int var24 = 0; var24 < 9; var24++) {
            if (this.t.aw[var24].f()) {
               if (this.h.v()) {
                  this.q.g().a(var24);
               } else {
                  this.h.bi.c = var24;
               }
            }
         }

         while (this.t.ao.f()) {
            if (!db.getInstance().getActiveModProfile().getPerspective().isEnabled()
               || !db.getInstance().getActiveModProfile().getPerspective().getToggleKeybind().a(this.t.ao.i(), false, false, false)) {
               this.t.aB++;
               if (this.t.aB > 2) {
                  if (!db.getInstance().getActiveModProfile().getPerspective().isEnabled()
                     || !db.getInstance().getActiveModProfile().getPerspective().isF5MenuOption()) {
                     this.t.aB = 0;
                  } else if (this.t.aB > 3) {
                     this.t.aB = 0;
                  }
               }

               if (!net.badlion.clientcommon.util.E.isRunning()) {
                  if (this.t.aB == 0) {
                     this.o.a(this.ac());
                  } else if (this.t.aB == 1) {
                     this.o.a((pk)null);
                  }
               }

               this.g.m();
            }
         }

         while (this.t.ap.f()) {
            this.t.aG = !this.t.aG;
         }

         boolean var25 = this.t.m != wn.b.c;

         while (this.t.af.f()) {
            if (this.c.j()) {
               this.h.u();
            } else {
               this.u().a(new ig(ig.a.c));
               this.a(new azc(this.h));
            }
         }

         while (this.t.ah.f()) {
            if (!this.h.v()) {
               this.h.a(axu.q());
            }
         }

         while (this.t.ak.f() && var25) {
            if (db.getInstance().fC().ayv()) {
               this.a(new cs());
            } else {
               this.a(new awv());
            }
         }

         if (this.m == null && this.t.am.f() && var25) {
            this.a(new awv("/"));
         }

         if (this.h.bS()) {
            if (!this.t.ag.d()) {
               this.c.c(this.h);
            }

            while (this.t.ai.f()) {
               if (db.jE.hz(true)) {
                  eN var27 = new eN(0);
                  db.getInstance().getActiveModProfile().passEvent(var27);
               }
            }

            while (this.t.ag.f()) {
               if (db.jE.hz(false)) {
                  eN var28 = new eN(1);
                  db.getInstance().getActiveModProfile().passEvent(var28);
               }
            }

            while (this.t.aj.f()) {
               eN var29 = new eN(2);
               db.getInstance().getActiveModProfile().passEvent(var29);
            }
         } else {
            this.legacyUsing = net.badlion.a.G.hasLegacyBlockAnimation() && var4 && !this.c.m();

            while (this.t.ai.f()) {
               this.aw();
            }

            while (this.t.ag.f()) {
               if (db.jE.hz(false)) {
                  eS var26 = new eS(this.t.ag.i() + 100);
                  db.getInstance().getActiveModProfile().passEvent(var26);
                  int var7 = this.h.bi.c;
                  if (var7 >= 0 && var7 < 9 && this.h.bi.a[var7] != null) {
                     this.h.controller.v(0);
                  }

                  this.ax();
               }
            }

            while (this.t.aj.f()) {
               this.az();
            }
         }

         if (this.t.ag.d() && this.ap == 0 && !this.h.bS()) {
            this.ax();
         }

         this.b(this.m == null && this.t.ai.d() && this.w && !db.getInstance().eY().bsE().aA(500L));
      }
   }

   public void s() {
      db.getInstance().fz();
      if (this.ap > 0) {
         this.ap--;
      }

      this.A.a("gui");
      dt.w("gui-tick");
      if (!this.af) {
         this.q.c();
      }

      dt.x("gui-tick");
      this.A.b();
      this.o.a(1.0F);
      this.A.a("gameMode");
      if (!this.af && this.f != null) {
         this.c.e();
      }

      this.A.c("textures");
      dt.w("texture-tick");
      if (!this.af) {
         this.R.e();
      }

      dt.x("texture-tick");
      if (this.m == null && this.h != null) {
         if (this.h.bn() <= 0.0F) {
            this.a((axu)null);
         } else if (this.h.bJ() && this.f != null) {
            this.a(new axk());
         }
      } else if (this.m != null && this.m instanceof axk && !this.h.bJ()) {
         this.a((axu)null);
         yQ.bc(false);
      }

      if (!db.getInstance().fC().ayv() || this.Y.d == 1.0) {
         dt.w("input-tick");
         this.runInputTick();
         dt.x("input-tick");
      }

      if (this.f != null) {
         if (this.h != null) {
            this.as++;
            if (this.as == 30) {
               this.as = 0;
               this.f.h(this.h);
            }
         }

         this.A.c("gameRenderer");
         if (!this.af) {
            dt.w("mc-update-gamerender");
            this.o.e();
            dt.x("mc-update-gamerender");
         }

         this.A.c("levelRenderer");
         if (!this.af) {
            dt.w("mc-clouds");
            this.g.j();
            dt.x("mc-clouds");
         }

         this.A.c("level");
         if (!this.af) {
            dt.w("mc-update-entities");
            if (this.f.ac() > 0) {
               this.f.d(this.f.ac() - 1);
            }

            this.f.i();
            dt.x("mc-update-entities");
         }
      } else if (this.o.a()) {
         this.o.b();
      }

      if (!this.af || asI.bbl()) {
         dt.w("mc-sound");
         this.aI.c();
         this.aH.c();
         dt.x("mc-sound");
      }

      if (this.f != null) {
         if (!this.af) {
            this.f.a(this.f.aa() != oj.a, true);

            try {
               dt.w("mc-world-tick");
               this.f.c();
               dt.x("mc-world-tick");
            } catch (Throwable var4) {
               b var2 = McNames.profStart(var4, "Exception in world tick");
               if (this.f == null) {
                  c var3 = var2.a("Affected level");
                  var3.a("Problem", "Level is null!");
               } else {
                  this.f.a(var2);
               }

               throw new e(var2);
            }
         }

         this.A.c("animateTick");
         if (!this.af && this.f != null) {
            dt.w("mc-void-fog");
            this.f.b(ns.c(this.h.s), ns.c(this.h.t), ns.c(this.h.u));
            dt.x("mc-void-fog");
         }

         this.A.c("particles");
         if (!this.af) {
            dt.w("mc-particles");
            this.j.a();
            dt.x("mc-particles");
         }
      } else if (this.av != null) {
         this.A.c("pendingConnection");
         dt.w("mc-packets");
         this.av.a();
         dt.x("mc-packets");
      }

      this.A.b();
      this.x = J();
   }

   public void a(String var1, String var2, adp var3) {
      db.jE.reset();
      this.a((bdb)null);
      System.gc();
      atp var4 = this.an.a(var1, false);
      ato var5 = var4.d();
      if (var5 == null && var3 != null) {
         var5 = new ato(var3, var1);
         var4.a(var5);
      }

      if (var3 == null) {
         var3 = new adp(var5);
      }

      try {
         this.aj = new bpo(this, var1, var2, var3);
         this.aj.D();
         this.aw = true;
      } catch (Throwable var10) {
         b var7 = McNames.profStart(var10, "Starting integrated server");
         c var8 = var7.a("Starting integrated server");
         var8.a("Level ID", var1);
         var8.a("Level Name", var2);
         throw new e(var7);
      }

      this.n.a(bnq.a("menu.loadingLevel", new Object[0]));

      while (!this.aj.ar()) {
         String var6 = this.aj.j();
         if (var6 != null) {
            this.n.c(bnq.a(var6, new Object[0]));
         } else {
            this.n.c("");
         }

         try {
            Thread.sleep(200L);
         } catch (InterruptedException var9) {
         }
      }

      db.getInstance().getActiveModProfile().passEvent(new fM());
      SocketAddress var11 = this.aj.aq().a();
      ek var12 = ek.a(var11);
      ((aO)db.getInstance().fC().ayr()).a(var12);
      if (db.getInstance().getActiveModProfile().getReplay().isEnabled() && db.getInstance().getActiveModProfile().getReplay().azv().booleanValue()) {
         db.getInstance().fC().stopRecording();
         db.getInstance().fC().startRecording();
      }

      var12.a(new bcx(var12, this, (axu)null));
      var12.a(new jc(47, var11.toString(), 0, el.d));
      var12.a(new jl(this.L().e()));
      this.av = var12;
   }

   public void a(bdb var1) {
      this.a(var1, "");
   }

   public void a(bdb var1, String var2) {
      if (this.f != null) {
         bF.d(this.f);
      }

      if (this.f != null) {
         ajd.b.remove(this.f);
      }

      if (this.f != null) {
         for (pk var4 : this.f.f) {
            net.badlion.clientcommon.hooks.m.b(var4.getBadlionEntity());
         }
      }

      net.badlion.a.R.unloadTextures();
      net.badlion.clientcommon.hooks.f.cU(var1 == null);
      if (var1 == null) {
         bcy var5 = this.u();
         if (var5 != null) {
            var5.b();
         }

         if (this.aj != null && this.aj.O()) {
            reclaimMemory();
            db.getInstance().getActiveModProfile().passEvent(new fL());
            this.aj.a();
         }

         this.aj = null;
         this.p.b();
         this.o.k().a();
      }

      if (this.n != null) {
         this.n.b(var2);
         this.n.c("");
      }

      this.ad = null;
      this.av = null;
      if (var1 == null && this.f != null) {
         this.aC.f();
         this.q.i();
         this.a((bde)null);
         this.aw = false;
      }

      this.aH.b();
      this.f = var1;
      db.minecraft.Vb();
      if (var1 != null) {
         this.aP.setAntiXray(!this.aw);
         if (this.g != null) {
            this.g.a(var1);
         }

         if (this.j != null) {
            this.j.a(var1);
         }

         if (this.h == null) {
            this.h = this.c.a(var1, new nb());
            this.c.b(this.h);
         }

         this.h.I();
         var1.d(this.h);
         this.h.b = new bev(this.t);
         this.c.a(this.h);
         this.ad = this.h;
         db.getInstance().getActiveModProfile().getWorldEditCUI().bcb();
      } else {
         this.an.d();
         bew var6 = this.h;
         if (var6 != null) {
            net.badlion.clientcommon.hooks.m.b(var6.getBadlionEntity());
         }

         this.h = null;
      }

      this.x = 0L;
   }

   public void a(int var1) {
      this.f.g();
      this.f.a();
      int var2 = 0;
      String var3 = null;
      if (this.h != null) {
         var2 = this.h.F();
         this.f.e(this.h);
         var3 = this.h.w();
      }

      this.ad = null;
      bew var4 = this.h;
      this.h = this.c.a(this.f, this.h == null ? new nb() : this.h.x());
      this.h.H().a(var4.H().c());
      this.h.am = var1;
      this.ad = this.h;
      this.h.I();
      this.h.f(var3);
      this.f.d(this.h);
      this.c.b(this.h);
      this.h.b = new bev(this.t);
      this.h.d(var2);
      this.c.a(this.h);
      this.h.k(var4.cq());
      if (this.m instanceof axe) {
         this.a((axu)null);
      }
   }

   public final boolean t() {
      return this.au;
   }

   public bcy u() {
      return this.h != null ? this.h.a : null;
   }

   public static boolean v() {
      return S == null || !S.t.aA;
   }

   public static boolean w() {
      return S != null && S.t.i;
   }

   public static boolean x() {
      return S != null && S.t.j != 0;
   }

   private void az() {
      eS var1 = new eS(this.t.aj.i() + 100);
      db.getInstance().getActiveModProfile().passEvent(var1);
      if (this.s != null) {
         boolean var2 = this.h.bA.d;
         int var3 = 0;
         boolean var4 = false;
         akw var5 = null;
         Object var6;
         if (this.s.a == AuhNames.rb()) {
            cj var7 = this.s.a();
            afh var8 = this.f.p(var7).c();
            if (var8.t() == arm.a) {
               return;
            }

            var6 = var8.c((adm)this.f, var7);
            if (var6 == null) {
               return;
            }

            if (var2 && axu.q()) {
               var5 = this.f.s(var7);
            }

            afh var9 = var6 instanceof yo && !var8.M() ? afh.a((zw)var6) : var8;
            var3 = var9.j(this.f, var7);
            var4 = ((zw)var6).k();
         } else {
            if (this.s.a != AuhNames.rc() || this.s.d == null || !var2) {
               return;
            }

            if (this.s.d instanceof uq) {
               var6 = zy.an;
            } else if (this.s.d instanceof up) {
               var6 = zy.cn;
            } else if (this.s.d instanceof uo) {
               uo var10 = (uo)this.s.d;
               zx var13 = var10.o();
               if (var13 == null) {
                  var6 = zy.bP;
               } else {
                  var6 = var13.b();
                  var3 = var13.i();
                  var4 = true;
               }
            } else if (this.s.d instanceof va) {
               va var11 = (va)this.s.d;
               switch (var11.s()) {
                  case c:
                     var6 = zy.aO;
                     break;
                  case b:
                     var6 = zy.aN;
                     break;
                  case d:
                     var6 = zy.ch;
                     break;
                  case f:
                     var6 = zy.ci;
                     break;
                  case g:
                     var6 = zy.cp;
                     break;
                  default:
                     var6 = zy.az;
               }
            } else if (this.s.d instanceof ux) {
               var6 = zy.aE;
            } else if (this.s.d instanceof um) {
               var6 = zy.cj;
            } else {
               var6 = zy.bJ;
               var3 = pm.a(this.s.d);
               var4 = true;
               if (!pm.a.containsKey(var3)) {
                  return;
               }
            }
         }

         wm var12 = this.h.bi;
         if (var5 == null) {
            var12.a((zw)var6, var3, var4, var2);
         } else {
            zx var14 = this.a((zw)var6, var3, var5);
            var12.a(var12.c, var14);
         }

         if (var2) {
            int var15 = this.h.bj.c.size() - 9 + var12.c;
            this.c.a(var12.a(var12.c), var15);
         }
      }
   }

   private zx a(zw var1, int var2, akw var3) {
      zx var4 = new zx(var1, 1, var2);
      dn var5 = new dn();
      var3.b(var5);
      if (var1 == zy.bX && var5.c("Owner")) {
         dn var8 = var5.m("Owner");
         dn var9 = new dn();
         var9.a("SkullOwner", var8);
         var4.d(var9);
         return var4;
      } else {
         var4.a("BlockEntityTag", var5);
         dn var6 = new dn();
         du var7 = new du();
         var7.a(new ea("(+NBT)"));
         var6.a("Lore", var7);
         var4.a("display", var6);
         return var4;
      }
   }

   public b b(b var1) {
      var1.g().a("Launched Version", new ave$14(this));
      var1.g().a("LWJGL", new ave$15(this));
      var1.g().a("OpenGL", new ave$16(this));
      var1.g().a("GL Caps", new ave$17(this));
      var1.g().a("Using VBOs", new ave$18(this));
      var1.g().a("Is Modded", new ave$2(this));
      var1.g().a("Type", new ave$3(this));
      var1.g().a("Resource Packs", new ave$4(this));
      var1.g().a("Current Language", new ave$5(this));
      var1.g().a("Profiler Position", new ave$6(this));
      var1.g().a("CPU", new ave$7(this));
      if (this.f != null) {
         this.f.a(var1);
      }

      return var1;
   }

   public static ave A() {
      return S;
   }

   public ListenableFuture<Object> B() {
      return this.a(new ave$8(this));
   }

   public void a(or var1) {
      var1.a("fps", ao);
      var1.a("vsync_enabled", this.t.t);
      var1.a("display_frequency", Display.getDisplayMode().getFrequency());
      var1.a("display_type", this.T ? "fullscreen" : "windowed");
      var1.a("run_time", (MinecraftServer.az() - var1.g()) / 60L * 1000L);
      var1.a("current_action", this.aA());
      String var2 = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? "little" : "big";
      var1.a("endianness", var2);
      var1.a("resource_packs", this.aC.c().size());
      int var3 = 0;

      for (bnm.a var5 : this.aC.c()) {
         var1.a("resource_pack[" + var3++ + "]", var5.d());
      }

      if (this.aj != null && this.aj.av() != null) {
         var1.a("snooper_partner", this.aj.av().f());
      }
   }

   private String aA() {
      return this.aj != null ? (this.aj.b() ? "hosting_lan" : "singleplayer") : (this.Q != null ? (this.Q.d() ? "playing_lan" : "multiplayer") : "out_of_game");
   }

   public void b(or var1) {
      var1.b("opengl_version", GL11.glGetString(7938));
      var1.b("opengl_vendor", GL11.glGetString(7936));
      var1.b("client_brand", ClientBrandRetriever.getClientModName());
      var1.b("launched_version", this.al);
      ContextCapabilities var2 = GLContext.getCapabilities();
      var1.b("gl_caps[ARB_arrays_of_arrays]", var2.GL_ARB_arrays_of_arrays);
      var1.b("gl_caps[ARB_base_instance]", var2.GL_ARB_base_instance);
      var1.b("gl_caps[ARB_blend_func_extended]", var2.GL_ARB_blend_func_extended);
      var1.b("gl_caps[ARB_clear_buffer_object]", var2.GL_ARB_clear_buffer_object);
      var1.b("gl_caps[ARB_color_buffer_float]", var2.GL_ARB_color_buffer_float);
      var1.b("gl_caps[ARB_compatibility]", var2.GL_ARB_compatibility);
      var1.b("gl_caps[ARB_compressed_texture_pixel_storage]", var2.GL_ARB_compressed_texture_pixel_storage);
      var1.b("gl_caps[ARB_compute_shader]", var2.GL_ARB_compute_shader);
      var1.b("gl_caps[ARB_copy_buffer]", var2.GL_ARB_copy_buffer);
      var1.b("gl_caps[ARB_copy_image]", var2.GL_ARB_copy_image);
      var1.b("gl_caps[ARB_depth_buffer_float]", var2.GL_ARB_depth_buffer_float);
      var1.b("gl_caps[ARB_compute_shader]", var2.GL_ARB_compute_shader);
      var1.b("gl_caps[ARB_copy_buffer]", var2.GL_ARB_copy_buffer);
      var1.b("gl_caps[ARB_copy_image]", var2.GL_ARB_copy_image);
      var1.b("gl_caps[ARB_depth_buffer_float]", var2.GL_ARB_depth_buffer_float);
      var1.b("gl_caps[ARB_depth_clamp]", var2.GL_ARB_depth_clamp);
      var1.b("gl_caps[ARB_depth_texture]", var2.GL_ARB_depth_texture);
      var1.b("gl_caps[ARB_draw_buffers]", var2.GL_ARB_draw_buffers);
      var1.b("gl_caps[ARB_draw_buffers_blend]", var2.GL_ARB_draw_buffers_blend);
      var1.b("gl_caps[ARB_draw_elements_base_vertex]", var2.GL_ARB_draw_elements_base_vertex);
      var1.b("gl_caps[ARB_draw_indirect]", var2.GL_ARB_draw_indirect);
      var1.b("gl_caps[ARB_draw_instanced]", var2.GL_ARB_draw_instanced);
      var1.b("gl_caps[ARB_explicit_attrib_location]", var2.GL_ARB_explicit_attrib_location);
      var1.b("gl_caps[ARB_explicit_uniform_location]", var2.GL_ARB_explicit_uniform_location);
      var1.b("gl_caps[ARB_fragment_layer_viewport]", var2.GL_ARB_fragment_layer_viewport);
      var1.b("gl_caps[ARB_fragment_program]", var2.GL_ARB_fragment_program);
      var1.b("gl_caps[ARB_fragment_shader]", var2.GL_ARB_fragment_shader);
      var1.b("gl_caps[ARB_fragment_program_shadow]", var2.GL_ARB_fragment_program_shadow);
      var1.b("gl_caps[ARB_framebuffer_object]", var2.GL_ARB_framebuffer_object);
      var1.b("gl_caps[ARB_framebuffer_sRGB]", var2.GL_ARB_framebuffer_sRGB);
      var1.b("gl_caps[ARB_geometry_shader4]", var2.GL_ARB_geometry_shader4);
      var1.b("gl_caps[ARB_gpu_shader5]", var2.GL_ARB_gpu_shader5);
      var1.b("gl_caps[ARB_half_float_pixel]", var2.GL_ARB_half_float_pixel);
      var1.b("gl_caps[ARB_half_float_vertex]", var2.GL_ARB_half_float_vertex);
      var1.b("gl_caps[ARB_instanced_arrays]", var2.GL_ARB_instanced_arrays);
      var1.b("gl_caps[ARB_map_buffer_alignment]", var2.GL_ARB_map_buffer_alignment);
      var1.b("gl_caps[ARB_map_buffer_range]", var2.GL_ARB_map_buffer_range);
      var1.b("gl_caps[ARB_multisample]", var2.GL_ARB_multisample);
      var1.b("gl_caps[ARB_multitexture]", var2.GL_ARB_multitexture);
      var1.b("gl_caps[ARB_occlusion_query2]", var2.GL_ARB_occlusion_query2);
      var1.b("gl_caps[ARB_pixel_buffer_object]", var2.GL_ARB_pixel_buffer_object);
      var1.b("gl_caps[ARB_seamless_cube_map]", var2.GL_ARB_seamless_cube_map);
      var1.b("gl_caps[ARB_shader_objects]", var2.GL_ARB_shader_objects);
      var1.b("gl_caps[ARB_shader_stencil_export]", var2.GL_ARB_shader_stencil_export);
      var1.b("gl_caps[ARB_shader_texture_lod]", var2.GL_ARB_shader_texture_lod);
      var1.b("gl_caps[ARB_shadow]", var2.GL_ARB_shadow);
      var1.b("gl_caps[ARB_shadow_ambient]", var2.GL_ARB_shadow_ambient);
      var1.b("gl_caps[ARB_stencil_texturing]", var2.GL_ARB_stencil_texturing);
      var1.b("gl_caps[ARB_sync]", var2.GL_ARB_sync);
      var1.b("gl_caps[ARB_tessellation_shader]", var2.GL_ARB_tessellation_shader);
      var1.b("gl_caps[ARB_texture_border_clamp]", var2.GL_ARB_texture_border_clamp);
      var1.b("gl_caps[ARB_texture_buffer_object]", var2.GL_ARB_texture_buffer_object);
      var1.b("gl_caps[ARB_texture_cube_map]", var2.GL_ARB_texture_cube_map);
      var1.b("gl_caps[ARB_texture_cube_map_array]", var2.GL_ARB_texture_cube_map_array);
      var1.b("gl_caps[ARB_texture_non_power_of_two]", var2.GL_ARB_texture_non_power_of_two);
      var1.b("gl_caps[ARB_uniform_buffer_object]", var2.GL_ARB_uniform_buffer_object);
      var1.b("gl_caps[ARB_vertex_blend]", var2.GL_ARB_vertex_blend);
      var1.b("gl_caps[ARB_vertex_buffer_object]", var2.GL_ARB_vertex_buffer_object);
      var1.b("gl_caps[ARB_vertex_program]", var2.GL_ARB_vertex_program);
      var1.b("gl_caps[ARB_vertex_shader]", var2.GL_ARB_vertex_shader);
      var1.b("gl_caps[EXT_bindable_uniform]", var2.GL_EXT_bindable_uniform);
      var1.b("gl_caps[EXT_blend_equation_separate]", var2.GL_EXT_blend_equation_separate);
      var1.b("gl_caps[EXT_blend_func_separate]", var2.GL_EXT_blend_func_separate);
      var1.b("gl_caps[EXT_blend_minmax]", var2.GL_EXT_blend_minmax);
      var1.b("gl_caps[EXT_blend_subtract]", var2.GL_EXT_blend_subtract);
      var1.b("gl_caps[EXT_draw_instanced]", var2.GL_EXT_draw_instanced);
      var1.b("gl_caps[EXT_framebuffer_multisample]", var2.GL_EXT_framebuffer_multisample);
      var1.b("gl_caps[EXT_framebuffer_object]", var2.GL_EXT_framebuffer_object);
      var1.b("gl_caps[EXT_framebuffer_sRGB]", var2.GL_EXT_framebuffer_sRGB);
      var1.b("gl_caps[EXT_geometry_shader4]", var2.GL_EXT_geometry_shader4);
      var1.b("gl_caps[EXT_gpu_program_parameters]", var2.GL_EXT_gpu_program_parameters);
      var1.b("gl_caps[EXT_gpu_shader4]", var2.GL_EXT_gpu_shader4);
      var1.b("gl_caps[EXT_multi_draw_arrays]", var2.GL_EXT_multi_draw_arrays);
      var1.b("gl_caps[EXT_packed_depth_stencil]", var2.GL_EXT_packed_depth_stencil);
      var1.b("gl_caps[EXT_paletted_texture]", var2.GL_EXT_paletted_texture);
      var1.b("gl_caps[EXT_rescale_normal]", var2.GL_EXT_rescale_normal);
      var1.b("gl_caps[EXT_separate_shader_objects]", var2.GL_EXT_separate_shader_objects);
      var1.b("gl_caps[EXT_shader_image_load_store]", var2.GL_EXT_shader_image_load_store);
      var1.b("gl_caps[EXT_shadow_funcs]", var2.GL_EXT_shadow_funcs);
      var1.b("gl_caps[EXT_shared_texture_palette]", var2.GL_EXT_shared_texture_palette);
      var1.b("gl_caps[EXT_stencil_clear_tag]", var2.GL_EXT_stencil_clear_tag);
      var1.b("gl_caps[EXT_stencil_two_side]", var2.GL_EXT_stencil_two_side);
      var1.b("gl_caps[EXT_stencil_wrap]", var2.GL_EXT_stencil_wrap);
      var1.b("gl_caps[EXT_texture_3d]", var2.GL_EXT_texture_3d);
      var1.b("gl_caps[EXT_texture_array]", var2.GL_EXT_texture_array);
      var1.b("gl_caps[EXT_texture_buffer_object]", var2.GL_EXT_texture_buffer_object);
      var1.b("gl_caps[EXT_texture_integer]", var2.GL_EXT_texture_integer);
      var1.b("gl_caps[EXT_texture_lod_bias]", var2.GL_EXT_texture_lod_bias);
      var1.b("gl_caps[EXT_texture_sRGB]", var2.GL_EXT_texture_sRGB);
      var1.b("gl_caps[EXT_vertex_shader]", var2.GL_EXT_vertex_shader);
      var1.b("gl_caps[EXT_vertex_weighting]", var2.GL_EXT_vertex_weighting);
      var1.b("gl_caps[gl_max_vertex_uniforms]", GL11.glGetInteger(35658));
      GL11.glGetError();
      var1.b("gl_caps[gl_max_fragment_uniforms]", GL11.glGetInteger(35657));
      GL11.glGetError();
      var1.b("gl_caps[gl_max_vertex_attribs]", GL11.glGetInteger(34921));
      GL11.glGetError();
      var1.b("gl_caps[gl_max_vertex_texture_image_units]", GL11.glGetInteger(35660));
      GL11.glGetError();
      var1.b("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger(34930));
      GL11.glGetError();
      var1.b("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger(35071));
      GL11.glGetError();
      var1.b("gl_max_texture_size", C());
   }

   public static int C() {
      for (short var0 = 16384; var0 > 0; var0 >>= 1) {
         GL11.glTexImage2D(32868, 0, 6408, var0, var0, 0, 6408, 5121, (ByteBuffer)null);
         int var1 = GL11.glGetTexLevelParameteri(32868, 0, 4096);
         if (var1 != 0) {
            return var0;
         }
      }

      return -1;
   }

   public boolean ad() {
      return this.t.r;
   }

   public void a(bde var1) {
      this.Q = var1;
   }

   public bde D() {
      return this.Q;
   }

   public boolean E() {
      return this.aw;
   }

   public boolean F() {
      return this.aw && this.aj != null;
   }

   public bpo G() {
      return this.aj;
   }

   public static void H() {
      if (S != null) {
         bpo var0 = S.G();
         if (var0 != null) {
            var0.t();
         }
      }
   }

   public or I() {
      return this.Z;
   }

   public static long J() {
      return Sys.getTime() * 1000L / Sys.getTimerResolution();
   }

   public boolean K() {
      return this.T;
   }

   public avm L() {
      return this.ae;
   }

   public void setSession(avm var1) {
      this.ae = var1;
   }

   public PropertyMap M() {
      return this.O;
   }

   public PropertyMap N() {
      if (this.P.isEmpty()) {
         GameProfile var1 = this.aa().fillProfileProperties(this.ae.e(), false);
         this.P.putAll(var1.getProperties());
      }

      return this.P;
   }

   public Proxy O() {
      return this.am;
   }

   public bmj P() {
      return this.R;
   }

   public bni Q() {
      return this.ay;
   }

   public bnm R() {
      return this.aC;
   }

   public bns S() {
      return this.aD;
   }

   public bmh T() {
      return this.aG;
   }

   public boolean U() {
      return this.at;
   }

   public boolean V() {
      return this.af;
   }

   public bpz W() {
      return this.aH;
   }

   public bpv.a X() {
      return this.h != null
         ? (
            this.h.o.t instanceof ann
               ? bpv.a.e
               : (this.h.o.t instanceof anp ? (bfc.c != null && bfc.b > 0 ? bpv.a.f : bpv.a.g) : (this.h.bA.d && this.h.bA.c ? bpv.a.c : bpv.a.b))
         )
         : bpv.a.a;
   }

   public bqm Y() {
      return this.aE;
   }

   public void Z() {
      int var1 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
      if (var1 != 0 && !Keyboard.isRepeatEvent() && (!(this.m instanceof ayj) || ((ayj)this.m).g <= J() - 20L)) {
         if (Keyboard.getEventKeyState()) {
            if (var1 == this.t.as.i()) {
               if (this.Y().k()) {
                  this.Y().r();
               } else if (this.Y().j()) {
                  this.a(new awy(new ave$9(this), bnq.a("stream.confirm_start", new Object[0]), "", 0));
               } else if (!this.Y().A() || !this.Y().i()) {
                  baa.a(this.m);
               } else if (this.f != null) {
                  this.q.d().a(new fa("Not ready to start streaming yet!"));
               }
            } else if (var1 == this.t.at.i()) {
               if (this.Y().k()) {
                  if (this.Y().l()) {
                     this.Y().o();
                  } else {
                     this.Y().n();
                  }
               }
            } else if (var1 == this.t.au.i()) {
               if (this.Y().k()) {
                  this.Y().m();
               }
            } else if (var1 == this.t.av.i()) {
               this.aE.a(true);
            } else if (var1 == this.t.aq.i()) {
               this.q();
               this.t.b();
            } else if (var1 == this.t.an.i()) {
               aKk.bDQ();
            }
         } else if (var1 == this.t.av.i()) {
            this.aE.a(false);
         }
      }
   }

   public MinecraftSessionService aa() {
      return this.aK;
   }

   public bnp ab() {
      return this.aL;
   }

   public pk ac() {
      return this.ad;
   }

   public void a(pk var1) {
      this.ad = var1;
      this.o.a(var1);
   }

   public void clearScheduledTasks() {
      synchronized (this.aM) {
         this.aM.clear();
      }
   }

   public <V> ListenableFuture<V> a(Callable<V> var1) {
      Validate.notNull(var1);
      if (!this.aJ()) {
         ListenableFutureTask var2 = ListenableFutureTask.create(var1);
         synchronized (this.aM) {
            this.aM.add(var2);
            return var2;
         }
      } else {
         try {
            return Futures.immediateFuture(var1.call());
         } catch (Exception var6) {
            return Futures.immediateFailedCheckedFuture(var6);
         }
      }
   }

   public ListenableFuture<Object> a(Runnable var1) {
      Validate.notNull(var1);
      return this.a(Executors.callable(var1));
   }

   public boolean aJ() {
      return Thread.currentThread() == this.aO;
   }

   public bgd ae() {
      return this.aQ;
   }

   public biu af() {
      return this.aa;
   }

   public bjh ag() {
      return this.ab;
   }

   public bfn ah() {
      return this.ac;
   }

   public static int ai() {
      return ao;
   }

   public nh aj() {
      return this.y;
   }

   public static Map<String, String> ak() {
      HashMap var0 = Maps.newHashMap();
      var0.put("X-Minecraft-Username", A().L().c());
      var0.put("X-Minecraft-UUID", A().L().b());
      var0.put("X-Minecraft-Version", "1.8.9");
      return var0;
   }

   public boolean al() {
      return this.X;
   }

   public void a(boolean var1) {
      this.X = var1;
   }

   public aOX getLoadingScreenManager() {
      return this.loadingScreenManager;
   }

   public static void reclaimMemory() {
      for (bht var3 : A().g.o.f) {
         var3.a();
      }
   }

   static String a(ave var0) {
      return var0.al;
   }

   static bns b(ave var0) {
      return var0.aD;
   }
}
