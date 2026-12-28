package mc;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.ParameterizedType;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.Xv;
import net.badlion.a.db;
import org.apache.commons.io.input.BoundedInputStream;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class avh {
   public int ofAaLevel;
   public int ofAfLevel;
   public boolean ofAlternateBlocks;
   public boolean ofAnimatedExplosion;
   public boolean ofAnimatedFire;
   public boolean ofAnimatedFlame;
   public int ofAnimatedLava;
   public boolean ofAnimatedPortal;
   public boolean ofAnimatedRedstone;
   public boolean ofAnimatedSmoke;
   public boolean ofAnimatedTerrain;
   public boolean ofAnimatedTextures;
   public int ofAnimatedWater;
   public int ofAoLevel;
   public int ofBetterGrass;
   public boolean ofBetterSnow;
   public int ofChunkUpdates;
   public boolean ofChunkUpdatesDynamic;
   public boolean ofClearWater;
   public int ofClouds;
   public int ofConnectedTextures;
   public boolean ofCustomColors;
   public boolean ofCustomEntityModels;
   public boolean ofCustomFonts;
   public boolean ofCustomGuis;
   public boolean ofCustomItems;
   public boolean ofCustomSky;
   public boolean ofDrippingWaterLava;
   public int ofDroppedItems;
   public boolean ofDynamicFov;
   public int ofDynamicLights;
   public boolean ofEmissiveTextures;
   public boolean ofFastRender;
   public boolean ofFireworkParticles;
   public float ofFogStart;
   public int ofFogType;
   public java.lang.String ofFullscreenMode;
   public boolean ofLazyChunkLoading;
   public int ofMipmapType;
   public boolean ofNaturalTextures;
   public boolean ofPortalParticles;
   public boolean ofPotionParticles;
   public int ofRain;
   public boolean ofRainSplash;
   public boolean ofRandomEntities;
   public int ofScreenshotSize;
   public boolean ofShowCapes;
   public boolean ofShowGlErrors;
   public boolean ofSky;
   public boolean ofSmoothBiomes;
   public boolean ofSmoothFps;
   public boolean ofSmoothWorld;
   public boolean ofStars;
   public boolean ofSunMoon;
   public boolean ofSwampColors;
   public int ofTime;
   public int ofTranslucentBlocks;
   public int ofTrees;
   public int ofVignette;
   public boolean ofVoidParticles;
   public boolean ofWaterParticles;
   public boolean ofWeather;

   private static final Logger aP = LogManager.getLogger();
   private static final Gson aQ = new Gson();
   private static final ParameterizedType aR = new avh$1();
   private static final String[] aS = new String[]{"options.guiScale.auto", "options.guiScale.small", "options.guiScale.normal", "options.guiScale.large"};
   private static final String[] aT = new String[]{"options.particles.all", "options.particles.decreased", "options.particles.minimal"};
   private static final String[] aU = new String[]{"options.ao.off", "options.ao.min", "options.ao.max"};
   private static final String[] aV = new String[]{"options.stream.compression.low", "options.stream.compression.medium", "options.stream.compression.high"};
   private static final String[] aW = new String[]{
      "options.stream.chat.enabled.streaming", "options.stream.chat.enabled.always", "options.stream.chat.enabled.never"
   };
   private static final String[] aX = new String[]{
      "options.stream.chat.userFilter.all", "options.stream.chat.userFilter.subs", "options.stream.chat.userFilter.mods"
   };
   private static final String[] aY = new String[]{"options.stream.mic_toggle.mute", "options.stream.mic_toggle.talk"};
   private static final String[] aZ = new String[]{"options.off", "options.graphics.fast", "options.graphics.fancy"};
   // renamed from jar field 'a': collides with nested enum avh.a (GameSettings$Options)
   public float aVolume = 0.5F;
   public boolean b;
   public int c = -1;
   public boolean d = true;
   public boolean e;
   public boolean f = true;
   public int g = 120;
   public int h = 2;
   public boolean i = true;
   public int j = 2;
   public List<String> k = Lists.newArrayList();
   public List<String> l = Lists.newArrayList();
   public wn.b m = wn.b.a;
   public boolean n = true;
   public boolean o = true;
   public boolean p = true;
   public float q = 1.0F;
   public boolean r = true;
   public boolean s;
   public boolean t = true;
   public boolean u = false;
   public boolean v = true;
   public boolean w = false;
   public boolean x;
   public boolean y;
   public boolean z = true;
   private final Set<wo> ba = Sets.newHashSet(wo.values());
   public boolean A;
   public int B;
   public int C;
   public boolean D = true;
   public float E = 1.0F;
   public float F = 1.0F;
   public float G = 0.44366196F;
   public float H = 1.0F;
   public boolean I = true;
   public int J = 4;
   private Map<bpg, Float> bb = Maps.newEnumMap(bpg.class);
   public float K = 0.5F;
   public float L = 1.0F;
   public float M = 1.0F;
   public float N = 0.5412844F;
   public float O = 0.31690142F;
   public int P = 1;
   public boolean Q = true;
   public String R = "";
   public int S = 0;
   public int T = 0;
   public int U = 0;
   public boolean V = true;
   public boolean W = true;
   public boolean X = true;
   public avb Y = new avb("key.forward", 17, "key.categories.movement");
   public avb Z = new avb("key.left", 30, "key.categories.movement");
   public avb aa = new avb("key.back", 31, "key.categories.movement");
   public avb ab = new avb("key.right", 32, "key.categories.movement");
   public avb ac = new avb("key.jump", 57, "key.categories.movement");
   public avb ad = new avb("key.sneak", 42, "key.categories.movement");
   public avb ae = new avb("key.sprint", 29, "key.categories.movement");
   public avb af = new avb("key.inventory", 18, "key.categories.inventory");
   public avb ag = new avb("key.use", -99, "key.categories.gameplay");
   public avb ah = new avb("key.drop", 16, "key.categories.gameplay");
   public avb ai = new avb("key.attack", -100, "key.categories.gameplay");
   public avb aj = new avb("key.pickItem", -98, "key.categories.gameplay");
   public avb ak = new avb("key.chat", 20, "key.categories.multiplayer");
   public avb al = new avb("key.playerlist", 15, "key.categories.multiplayer");
   public avb am = new avb("key.command", 53, "key.categories.multiplayer");
   public avb an = new avb("key.screenshot", 60, "key.categories.misc");
   public avb ao = new avb("key.togglePerspective", 63, "key.categories.misc");
   public avb ap = new avb("key.smoothCamera", 0, "key.categories.misc");
   public avb aq = new avb("key.fullscreen", 87, "key.categories.misc");
   public avb ar = new avb("key.spectatorOutlines", 0, "key.categories.misc");
   public avb as = new avb("key.streamStartStop", 64, "key.categories.stream");
   public avb at = new avb("key.streamPauseUnpause", 65, "key.categories.stream");
   public avb au = new avb("key.streamCommercial", 0, "key.categories.stream");
   public avb av = new avb("key.streamToggleMic", 0, "key.categories.stream");
   public avb[] aw = new avb[]{
      new avb("key.hotbar.1", 2, "key.categories.inventory"),
      new avb("key.hotbar.2", 3, "key.categories.inventory"),
      new avb("key.hotbar.3", 4, "key.categories.inventory"),
      new avb("key.hotbar.4", 5, "key.categories.inventory"),
      new avb("key.hotbar.5", 6, "key.categories.inventory"),
      new avb("key.hotbar.6", 7, "key.categories.inventory"),
      new avb("key.hotbar.7", 8, "key.categories.inventory"),
      new avb("key.hotbar.8", 9, "key.categories.inventory"),
      new avb("key.hotbar.9", 10, "key.categories.inventory")
   };
   public avb[] ax;
   protected ave ay;
   private File bc;
   public oj az;
   public boolean aA;
   public int aB;
   public boolean aC;
   public boolean aD;
   public boolean aE;
   public String aF;
   public boolean aG;
   public boolean aH;
   public float aI;
   public float aJ;
   public float aK;
   public int aL;
   public int aM;
   public String aN;
   public boolean aO;
   public boolean ofRenderRegions = false;

   public avh(ave var1, File var2) {
      this.ax = (avb[])ArrayUtils.addAll(
         new avb[]{
            this.ai,
            this.ag,
            this.Y,
            this.Z,
            this.aa,
            this.ab,
            this.ac,
            this.ad,
            this.ae,
            this.ah,
            this.af,
            this.ak,
            this.al,
            this.aj,
            this.am,
            this.an,
            this.ao,
            this.ap,
            this.as,
            this.at,
            this.au,
            this.av,
            this.aq,
            this.ar
         },
         this.aw
      );
      this.az = oj.c;
      this.aF = "";
      this.aI = 70.0F;
      this.aN = "en_US";
      this.aO = false;
      this.ay = var1;
      this.bc = new File(var2, "options.txt");
      if (var1.U() && Runtime.getRuntime().maxMemory() >= 1000000000L) {
         AvhNames.rf().a(32.0F);
      } else {
         AvhNames.rf().a(16.0F);
      }

      this.c = var1.U() ? 12 : 8;
      this.a();
   }

   public avh() {
      this.ax = (avb[])ArrayUtils.addAll(
         new avb[]{
            this.ai,
            this.ag,
            this.Y,
            this.Z,
            this.aa,
            this.ab,
            this.ac,
            this.ad,
            this.ae,
            this.ah,
            this.af,
            this.ak,
            this.al,
            this.aj,
            this.am,
            this.an,
            this.ao,
            this.ap,
            this.as,
            this.at,
            this.au,
            this.av,
            this.aq,
            this.ar
         },
         this.aw
      );
      this.az = oj.c;
      this.aF = "";
      this.aI = 70.0F;
      this.aN = "en_US";
      this.aO = false;
   }

   public void updateVSync() {
      if (SystemUtils.IS_OS_WINDOWS && Display.isCreated()) {
         GL11.glGetError();
      }

      Display.setVSyncEnabled(this.t);
   }

   public static String c(int var0) {
      return var0 < 0
         ? bnq.a("key.mouseButton", new Object[]{var0 + 101})
         : (
            var0 < 256
               ? (var0 != 0 ? Xv.KEYNAME_TO_KEYCHAR.get(Keyboard.getKeyName(var0)) : Keyboard.getKeyName(var0))
               : String.format("%c", (char)(var0 - 256)).toUpperCase()
         );
   }

   public static boolean a(avb var0) {
      int var1 = var0.i();
      if (var1 != 0 && var1 < 256) {
         return var1 < 0 ? Mouse.isButtonDown(var1 + 100) : Keyboard.isKeyDown(var1);
      } else {
         return false;
      }
   }

   public void a(avb var1, int var2) {
      var1.b(var2);
      this.b();
   }

   public void a(avh.a var1, float var2) {
      if (var1 == AvhNames.rb()) {
         this.aVolume = var2;
      }

      if (var1 == AvhNames.rc()) {
         this.aI = var2;
      }

      if (var1 == AvhNames.rd()) {
         this.aJ = var2;
      }

      if (var1 == AvhNames.ri()) {
         this.g = (int)var2;
      }

      if (var1 == AvhNames.rs()) {
         this.q = var2;
         this.ay.q.d().b();
      }

      if (var1 == AvhNames.upB()) {
         this.H = var2;
         this.ay.q.d().b();
      }

      if (var1 == AvhNames.upC()) {
         this.G = var2;
         this.ay.q.d().b();
      }

      if (var1 == AvhNames.upA()) {
         this.F = var2;
         this.ay.q.d().b();
      }

      if (var1 == AvhNames.rz()) {
         this.E = var2;
         this.ay.q.d().b();
      }

      if (var1 == AvhNames.upD()) {
         int var3 = this.J;
         this.J = (int)var2;
         if (var3 != var2) {
            this.ay.T().a(this.J);
            this.ay.P().a(bmh.g);
            this.ay.T().a(false, this.J > 0);
            this.ay.B();
         }
      }

      if (var1 == AvhNames.upP()) {
         this.v = !this.v;
         this.ay.g.a();
      }

      if (var1 == AvhNames.rf()) {
         this.c = (int)var2;
         this.ay.g.m();
      }

      if (var1 == AvhNames.upF()) {
         this.K = var2;
      }

      if (var1 == AvhNames.upG()) {
         this.L = var2;
         this.ay.Y().p();
      }

      if (var1 == AvhNames.upH()) {
         this.M = var2;
         this.ay.Y().p();
      }

      if (var1 == AvhNames.upI()) {
         this.N = var2;
      }

      if (var1 == AvhNames.upJ()) {
         this.O = var2;
      }
   }

   public void a(avh.a var1, int var2) {
      if (var1 == AvhNames.ra()) {
         this.b = !this.b;
      }

      if (var1 == AvhNames.rn()) {
         this.aL = this.aL + var2 & 3;
      }

      if (var1 == AvhNames.ro()) {
         this.aM = (this.aM + var2) % 3;
      }

      if (var1 == AvhNames.rg()) {
         this.d = !this.d;
      }

      if (var1 == AvhNames.rk()) {
         this.h = (this.h + var2) % 3;
      }

      if (var1 == AvhNames.upE()) {
         this.aO = !this.aO;
         this.ay.k.a(this.ay.S().a() || this.aO);
      }

      if (var1 == AvhNames.rj()) {
         this.f = !this.f;
      }

      if (var1 == AvhNames.rh()) {
         this.e = !this.e;
         this.ay.e();
      }

      if (var1 == AvhNames.rl()) {
         this.i = !this.i;
         this.ay.g.a();
      }

      if (var1 == AvhNames.rm()) {
         this.j = (this.j + var2) % 3;
         this.ay.g.a();
      }

      if (var1 == AvhNames.rp()) {
         this.m = wn.b.a((this.m.a() + var2) % 3);
      }

      if (var1 == AvhNames.upK()) {
         this.P = (this.P + var2) % 3;
      }

      if (var1 == AvhNames.upL()) {
         this.Q = !this.Q;
      }

      if (var1 == AvhNames.upM()) {
         this.S = (this.S + var2) % 3;
      }

      if (var1 == AvhNames.upN()) {
         this.T = (this.T + var2) % 3;
      }

      if (var1 == AvhNames.upO()) {
         this.U = (this.U + var2) % 2;
      }

      if (var1 == AvhNames.rq()) {
         this.n = !this.n;
      }

      if (var1 == AvhNames.rr()) {
         this.o = !this.o;
      }

      if (var1 == AvhNames.rt()) {
         this.p = !this.p;
      }

      if (var1 == AvhNames.ru()) {
         this.r = !this.r;
      }

      if (var1 == AvhNames.ry()) {
         this.A = !this.A;
      }

      if (var1 == AvhNames.rv()) {
         this.s = !this.s;
         if (this.ay.K() != this.s) {
            this.ay.q();
         }
      }

      if (var1 == AvhNames.rw()) {
         this.t = !this.t;
         this.updateVSync();
      }

      if (var1 == AvhNames.rx()) {
         this.u = !this.u;
         this.ay.g.a();
      }

      if (var1 == AvhNames.upP()) {
         this.v = !this.v;
         this.ay.g.a();
      }

      if (var1 == AvhNames.upQ()) {
         this.w = !this.w;
      }

      if (var1 == AvhNames.upR()) {
         this.W = !this.W;
      }

      if (var1 == AvhNames.upS()) {
         this.X = !this.X;
      }

      this.b();
   }

   public float a(avh.a var1) {
      return var1 == AvhNames.rc()
         ? this.aI
         : (
            var1 == AvhNames.rd()
               ? this.aJ
               : (
                  var1 == AvhNames.re()
                     ? this.aK
                     : (
                        var1 == AvhNames.rb()
                           ? this.aVolume
                           : (
                              var1 == AvhNames.rs()
                                 ? this.q
                                 : (
                                    var1 == AvhNames.upB()
                                       ? this.H
                                       : (
                                          var1 == AvhNames.upC()
                                             ? this.G
                                             : (
                                                var1 == AvhNames.rz()
                                                   ? this.E
                                                   : (
                                                      var1 == AvhNames.upA()
                                                         ? this.F
                                                         : (
                                                            var1 == AvhNames.ri()
                                                               ? this.g
                                                               : (
                                                                  var1 == AvhNames.upD()
                                                                     ? this.J
                                                                     : (
                                                                        var1 == AvhNames.rf()
                                                                           ? this.c
                                                                           : (
                                                                              var1 == AvhNames.upF()
                                                                                 ? this.K
                                                                                 : (
                                                                                    var1 == AvhNames.upG()
                                                                                       ? this.L
                                                                                       : (
                                                                                          var1 == AvhNames.upH()
                                                                                             ? this.M
                                                                                             : (var1 == AvhNames.upI() ? this.N : (var1 == AvhNames.upJ() ? this.O : 0.0F))
                                                                                       )
                                                                                 )
                                                                           )
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   public boolean b(avh.a var1) {
      switch (var1) {
         case a:
            return this.b;
         case g:
            return this.d;
         case h:
            return this.e;
         case j:
            return this.f;
         case q:
            return this.n;
         case r:
            return this.o;
         case t:
            return this.p;
         case u:
            return this.r;
         case v:
            return this.s;
         case w:
            return this.t;
         case x:
            return this.u;
         case y:
            return this.A;
         case L:
            return this.Q;
         case E:
            return this.aO;
         case P:
            return this.v;
         case Q:
            return this.w;
         case R:
            return this.W;
         case S:
            return this.X;
         default:
            return false;
      }
   }

   private static String a(String[] var0, int var1) {
      if (var1 < 0 || var1 >= var0.length) {
         var1 = 0;
      }

      return bnq.a(var0[var1], new Object[0]);
   }

   public String c(avh.a var1) {
      String var2 = bnq.a(var1.d(), new Object[0]) + ": ";
      if (var1.a()) {
         float var6 = this.a(var1);
         float var4 = var1.c(var6);
         return var1 == AvhNames.rb()
            ? (
               var4 == 0.0F
                  ? var2 + bnq.a("options.sensitivity.min", new Object[0])
                  : (var4 == 1.0F ? var2 + bnq.a("options.sensitivity.max", new Object[0]) : var2 + (int)(var4 * 200.0F) + "%")
            )
            : (
               var1 == AvhNames.rc()
                  ? (
                     var6 == 70.0F
                        ? var2 + bnq.a("options.fov.min", new Object[0])
                        : (var6 == 110.0F ? var2 + bnq.a("options.fov.max", new Object[0]) : var2 + (int)var6)
                  )
                  : (
                     var1 == AvhNames.ri()
                        ? (var6 == var1.Y ? var2 + bnq.a("options.framerateLimit.max", new Object[0]) : var2 + (int)var6 + " fps")
                        : (
                           var1 == AvhNames.rk()
                              ? (var6 == var1.X ? var2 + bnq.a("options.cloudHeight.min", new Object[0]) : var2 + ((int)var6 + 128))
                              : (
                                 var1 == AvhNames.rd()
                                    ? (
                                       var4 == 0.0F
                                          ? var2 + bnq.a("options.gamma.min", new Object[0])
                                          : (var4 == 1.0F ? var2 + bnq.a("options.gamma.max", new Object[0]) : var2 + "+" + (int)(var4 * 100.0F) + "%")
                                    )
                                    : (
                                       var1 == AvhNames.re()
                                          ? var2 + (int)(var4 * 400.0F) + "%"
                                          : (
                                             var1 == AvhNames.rs()
                                                ? var2 + (int)(var4 * 90.0F + 10.0F) + "%"
                                                : (
                                                   var1 == AvhNames.upC()
                                                      ? var2 + avt.b(var4) + "px"
                                                      : (
                                                         var1 == AvhNames.upB()
                                                            ? var2 + avt.b(var4) + "px"
                                                            : (
                                                               var1 == AvhNames.upA()
                                                                  ? var2 + avt.a(var4) + "px"
                                                                  : (
                                                                     var1 == AvhNames.rf()
                                                                        ? var2 + (int)var6 + " chunks"
                                                                        : (
                                                                           var1 == AvhNames.upD()
                                                                              ? (var6 == 0.0F ? var2 + bnq.a("options.off", new Object[0]) : var2 + (int)var6)
                                                                              : (
                                                                                 var1 == AvhNames.upJ()
                                                                                    ? var2 + bqn.a(var4) + " fps"
                                                                                    : (
                                                                                       var1 == AvhNames.upI()
                                                                                          ? var2 + bqn.b(var4) + " Kbps"
                                                                                          : (
                                                                                             var1 == AvhNames.upF()
                                                                                                ? var2 + String.format("%.3f bpp", bqn.c(var4))
                                                                                                : (
                                                                                                   var4 == 0.0F
                                                                                                      ? var2 + bnq.a("options.off", new Object[0])
                                                                                                      : var2 + (int)(var4 * 100.0F) + "%"
                                                                                                )
                                                                                          )
                                                                                    )
                                                                              )
                                                                        )
                                                                  )
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
            );
      } else if (var1.b()) {
         boolean var5 = this.b(var1);
         return var5 ? var2 + bnq.a("options.on", new Object[0]) : var2 + bnq.a("options.off", new Object[0]);
      } else if (var1 == AvhNames.rn()) {
         return var2 + a(aS, this.aL);
      } else if (var1 == AvhNames.rp()) {
         return var2 + bnq.a(this.m.b(), new Object[0]);
      } else if (var1 == AvhNames.ro()) {
         return var2 + a(aT, this.aM);
      } else if (var1 == AvhNames.rm()) {
         return var2 + a(aU, this.j);
      } else if (var1 == AvhNames.upK()) {
         return var2 + a(aV, this.P);
      } else if (var1 == AvhNames.upM()) {
         return var2 + a(aW, this.S);
      } else if (var1 == AvhNames.upN()) {
         return var2 + a(aX, this.T);
      } else if (var1 == AvhNames.upO()) {
         return var2 + a(aY, this.U);
      } else if (var1 == AvhNames.rk()) {
         return var2 + a(aZ, this.h);
      } else if (var1 == AvhNames.rl()) {
         if (this.i) {
            return var2 + bnq.a("options.graphics.fancy", new Object[0]);
         } else {
            String var3 = "options.graphics.fast";
            return var2 + bnq.a("options.graphics.fast", new Object[0]);
         }
      } else {
         return var2;
      }
   }

   public void a() {
      try {
         if (!this.bc.exists()) {
            return;
         }

         BufferedReader var1 = new BufferedReader(
            new InputStreamReader(new BoundedInputStream(Files.newInputStream(this.bc.toPath()), 1048576L), Charsets.UTF_8)
         );
         String var2 = "";
         this.bb.clear();

         while ((var2 = var1.readLine()) != null) {
            try {
               String[] var3 = var2.split(":");
               if (var3[0].equals("mouseSensitivity")) {
                  this.aVolume = this.a(var3[1]);
               }

               if (var3[0].equals("fov")) {
                  this.aI = this.a(var3[1]) * 40.0F + 70.0F;
               }

               if (var3[0].equals("gamma")) {
                  this.aJ = this.a(var3[1]);
               }

               if (var3[0].equals("saturation")) {
                  this.aK = this.a(var3[1]);
               }

               if (var3[0].equals("invertYMouse")) {
                  this.b = var3[1].equals("true");
               }

               if (var3[0].equals("renderDistance")) {
                  this.c = Integer.parseInt(var3[1]);
               }

               if (var3[0].equals("guiScale")) {
                  this.aL = Integer.parseInt(var3[1]);
               }

               if (var3[0].equals("particles")) {
                  this.aM = Integer.parseInt(var3[1]);
               }

               if (var3[0].equals("bobView")) {
                  this.d = var3[1].equals("true");
               }

               if (var3[0].equals("anaglyph3d")) {
                  this.e = var3[1].equals("true");
               }

               if (var3[0].equals("maxFps")) {
                  this.g = Integer.parseInt(var3[1]);
                  if (this.t) {
                     this.g = (int)AvhNames.ciM();
                  }

                  if (this.g <= 0 || this.g > AvhNames.ciM()) {
                     this.g = (int)AvhNames.ciM();
                  }
               }

               if (var3[0].equals("fboEnable")) {
                  this.f = var3[1].equals("true");
               }

               if (var3[0].equals("difficulty")) {
                  this.az = oj.a(Integer.parseInt(var3[1]));
               }

               if (var3[0].equals("fancyGraphics")) {
                  this.i = var3[1].equals("true");
               }

               if (var3[0].equals("ao")) {
                  if (var3[1].equals("true")) {
                     this.j = 2;
                  } else if (var3[1].equals("false")) {
                     this.j = 0;
                  } else {
                     this.j = Integer.parseInt(var3[1]);
                  }
               }

               if (var3[0].equals("renderClouds")) {
                  if (var3[1].equals("true")) {
                     this.h = 2;
                  } else if (var3[1].equals("false")) {
                     this.h = 0;
                  } else if (var3[1].equals("fast")) {
                     this.h = 1;
                  }
               }

               if (var3[0].equals("resourcePacks")) {
                  this.k = (List<String>)aQ.fromJson(var2.substring(var2.indexOf(58) + 1), aR);
                  if (this.k == null) {
                     this.k = Lists.newArrayList();
                  }
               }

               if (var3[0].equals("incompatibleResourcePacks")) {
                  this.l = (List<String>)aQ.fromJson(var2.substring(var2.indexOf(58) + 1), aR);
                  if (this.l == null) {
                     this.l = Lists.newArrayList();
                  }
               }

               if (var3[0].equals("lastServer") && var3.length >= 2) {
                  this.aF = var2.substring(var2.indexOf(58) + 1);
               }

               if (var3[0].equals("lang") && var3.length >= 2) {
                  this.aN = var3[1];
               }

               if (var3[0].equals("chatVisibility")) {
                  this.m = wn.b.a(Integer.parseInt(var3[1]));
               }

               if (var3[0].equals("chatColors")) {
                  this.n = var3[1].equals("true");
               }

               if (var3[0].equals("chatLinks")) {
                  this.o = var3[1].equals("true");
               }

               if (var3[0].equals("chatLinksPrompt")) {
                  this.p = var3[1].equals("true");
               }

               if (var3[0].equals("chatOpacity")) {
                  this.q = this.a(var3[1]);
               }

               if (var3[0].equals("snooperEnabled")) {
                  this.r = var3[1].equals("true");
               }

               if (var3[0].equals("fullscreen")) {
                  this.s = var3[1].equals("true");
               }

               if (var3[0].equals("enableVsync")) {
                  this.t = var3[1].equals("true");
               }

               if (var3[0].equals("useVbo")) {
                  this.u = var3[1].equals("true");
               }

               if (var3[0].equals("hideServerAddress")) {
                  this.x = var3[1].equals("true");
               }

               if (var3[0].equals("advancedItemTooltips")) {
                  this.y = var3[1].equals("true");
               }

               if (var3[0].equals("pauseOnLostFocus")) {
                  this.z = var3[1].equals("true");
               }

               if (var3[0].equals("touchscreen")) {
                  this.A = var3[1].equals("true");
               }

               if (var3[0].equals("overrideHeight")) {
                  this.C = Integer.parseInt(var3[1]);
               }

               if (var3[0].equals("overrideWidth")) {
                  this.B = Integer.parseInt(var3[1]);
               }

               if (var3[0].equals("heldItemTooltips")) {
                  this.D = var3[1].equals("true");
               }

               if (var3[0].equals("chatHeightFocused")) {
                  this.H = this.a(var3[1]);
               }

               if (var3[0].equals("chatHeightUnfocused")) {
                  this.G = this.a(var3[1]);
               }

               if (var3[0].equals("chatScale")) {
                  this.E = this.a(var3[1]);
               }

               if (var3[0].equals("chatWidth")) {
                  this.F = this.a(var3[1]);
               }

               if (var3[0].equals("showInventoryAchievementHint")) {
                  this.I = var3[1].equals("true");
               }

               if (var3[0].equals("mipmapLevels")) {
                  this.J = Integer.parseInt(var3[1]);
               }

               if (var3[0].equals("streamBytesPerPixel")) {
                  this.K = this.a(var3[1]);
               }

               if (var3[0].equals("streamMicVolume")) {
                  this.L = this.a(var3[1]);
               }

               if (var3[0].equals("streamSystemVolume")) {
                  this.M = this.a(var3[1]);
               }

               if (var3[0].equals("streamKbps")) {
                  this.N = this.a(var3[1]);
               }

               if (var3[0].equals("streamFps")) {
                  this.O = this.a(var3[1]);
               }

               if (var3[0].equals("streamCompression")) {
                  this.P = Integer.parseInt(var3[1]);
               }

               if (var3[0].equals("streamSendMetadata")) {
                  this.Q = var3[1].equals("true");
               }

               if (var3[0].equals("streamPreferredServer") && var3.length >= 2) {
                  this.R = var2.substring(var2.indexOf(58) + 1);
               }

               if (var3[0].equals("streamChatEnabled")) {
                  this.S = Integer.parseInt(var3[1]);
               }

               if (var3[0].equals("streamChatUserFilter")) {
                  this.T = Integer.parseInt(var3[1]);
               }

               if (var3[0].equals("streamMicToggleBehavior")) {
                  this.U = Integer.parseInt(var3[1]);
               }

               if (var3[0].equals("forceUnicodeFont")) {
                  this.aO = var3[1].equals("true");
               }

               if (var3[0].equals("allowBlockAlternatives")) {
                  this.v = var3[1].equals("true");
               }

               if (var3[0].equals("reducedDebugInfo")) {
                  this.w = var3[1].equals("true");
               }

               if (var3[0].equals("useNativeTransport")) {
                  this.V = var3[1].equals("true");
               }

               if (var3[0].equals("entityShadows")) {
                  this.W = var3[1].equals("true");
               }

               if (var3[0].equals("realmsNotifications")) {
                  this.X = var3[1].equals("true");
               }

               for (avb var7 : this.ax) {
                  if (var3[0].equals("key_" + var7.g())) {
                     var7.b(Integer.parseInt(var3[1]));
                  }
               }

               for (bpg var17 : bpg.values()) {
                  if (var3[0].equals("soundCategory_" + var17.a())) {
                     this.bb.put(var17, this.a(var3[1]));
                  }
               }

               for (wo var18 : wo.values()) {
                  if (var3[0].equals("modelPart_" + var18.c())) {
                     this.a(var18, var3[1].equals("true"));
                  }
               }
            } catch (Exception var8) {
               aP.warn("Skipping bad option: " + var2);
            }
         }

         avb.b();
         var1.close();
      } catch (Exception var9) {
         aP.error("Failed to load options", var9);
      }
   }

   private float a(String var1) {
      return var1.equals("true") ? 1.0F : (var1.equals("false") ? 0.0F : Float.parseFloat(var1));
   }

   public void b() {
      try {
         PrintWriter var1 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(this.bc), StandardCharsets.UTF_8));
         var1.println("invertYMouse:" + this.b);
         var1.println("mouseSensitivity:" + this.aVolume);
         var1.println("fov:" + (this.aI - 70.0F) / 40.0F);
         var1.println("gamma:" + this.aJ);
         var1.println("saturation:" + this.aK);
         var1.println("renderDistance:" + this.c);
         var1.println("guiScale:" + this.aL);
         var1.println("particles:" + this.aM);
         var1.println("bobView:" + this.d);
         var1.println("anaglyph3d:" + this.e);
         var1.println("maxFps:" + this.g);
         var1.println("fboEnable:" + this.f);
         var1.println("difficulty:" + this.az.a());
         var1.println("fancyGraphics:" + this.i);
         var1.println("ao:" + this.j);
         switch (this.h) {
            case 0:
               var1.println("renderClouds:false");
               break;
            case 1:
               var1.println("renderClouds:fast");
               break;
            case 2:
               var1.println("renderClouds:true");
         }

         var1.println("resourcePacks:" + aQ.toJson(this.k));
         var1.println("incompatibleResourcePacks:" + aQ.toJson(this.l));
         var1.println("lastServer:" + this.aF);
         var1.println("lang:" + this.aN);
         var1.println("chatVisibility:" + this.m.a());
         var1.println("chatColors:" + this.n);
         var1.println("chatLinks:" + this.o);
         var1.println("chatLinksPrompt:" + this.p);
         var1.println("chatOpacity:" + this.q);
         var1.println("snooperEnabled:" + this.r);
         var1.println("fullscreen:" + this.s);
         var1.println("enableVsync:" + this.t);
         var1.println("useVbo:" + this.u);
         var1.println("hideServerAddress:" + this.x);
         var1.println("advancedItemTooltips:" + this.y);
         var1.println("pauseOnLostFocus:" + this.z);
         var1.println("touchscreen:" + this.A);
         var1.println("overrideWidth:" + this.B);
         var1.println("overrideHeight:" + this.C);
         var1.println("heldItemTooltips:" + this.D);
         var1.println("chatHeightFocused:" + this.H);
         var1.println("chatHeightUnfocused:" + this.G);
         var1.println("chatScale:" + this.E);
         var1.println("chatWidth:" + this.F);
         var1.println("showInventoryAchievementHint:" + this.I);
         var1.println("mipmapLevels:" + this.J);
         var1.println("streamBytesPerPixel:" + this.K);
         var1.println("streamMicVolume:" + this.L);
         var1.println("streamSystemVolume:" + this.M);
         var1.println("streamKbps:" + this.N);
         var1.println("streamFps:" + this.O);
         var1.println("streamCompression:" + this.P);
         var1.println("streamSendMetadata:" + this.Q);
         var1.println("streamPreferredServer:" + this.R);
         var1.println("streamChatEnabled:" + this.S);
         var1.println("streamChatUserFilter:" + this.T);
         var1.println("streamMicToggleBehavior:" + this.U);
         var1.println("forceUnicodeFont:" + this.aO);
         var1.println("allowBlockAlternatives:" + this.v);
         var1.println("reducedDebugInfo:" + this.w);
         var1.println("useNativeTransport:" + this.V);
         var1.println("entityShadows:" + this.W);
         var1.println("realmsNotifications:" + this.X);

         for (avb var5 : this.ax) {
            var1.println("key_" + var5.g() + ":" + var5.i());
         }

         for (bpg var13 : bpg.values()) {
            var1.println("soundCategory_" + var13.a() + ":" + this.a(var13));
         }

         for (wo var14 : wo.values()) {
            var1.println("modelPart_" + var14.c() + ":" + this.ba.contains(var14));
         }

         var1.close();
      } catch (Exception var6) {
         aP.error("Failed to save options", var6);
      }

      this.c();
      db.getInstance().fQ();
   }

   public float a(bpg var1) {
      return this.bb.containsKey(var1) ? this.bb.get(var1) : 1.0F;
   }

   public void a(bpg var1, float var2) {
      this.ay.W().a(var1, var2);
      this.bb.put(var1, var2);
   }

   public void c() {
      if (this.ay.h != null) {
         int var1 = 0;

         for (wo var3 : this.ba) {
            var1 |= var3.a();
         }

         this.ay.h.a.a(new ih(this.aN, this.c, this.m, this.n, var1));
      }
   }

   public Set<wo> d() {
      return ImmutableSet.copyOf(this.ba);
   }

   public void a(wo var1, boolean var2) {
      if (var2) {
         this.ba.add(var1);
      } else {
         this.ba.remove(var1);
      }

      this.c();
   }

   public void a(wo var1) {
      if (!this.d().contains(var1)) {
         this.ba.add(var1);
      } else {
         this.ba.remove(var1);
      }

      this.c();
   }

   public int e() {
      return this.c >= 4 ? this.h : 0;
   }

   public boolean f() {
      return this.V;
   }

   public void updateOF() {
   }

   public static enum a {
      a("options.invertMouse", false, true),
      b("options.sensitivity", true, false),
      c("options.fov", true, false, 30.0F, 110.0F, 1.0F),
      d("options.gamma", true, false),
      e("options.saturation", true, false),
      f("options.renderDistance", true, false, 2.0F, 16.0F, 1.0F),
      g("options.viewBobbing", false, true),
      h("options.anaglyph", false, true),
      i("options.framerateLimit", true, false, 0.0F, 260.0F, 5.0F),
      j("options.fboEnable", false, true),
      k("options.renderClouds", false, false),
      l("options.graphics", false, false),
      m("options.ao", false, false),
      n("options.guiScale", false, false),
      o("options.particles", false, false),
      p("options.chat.visibility", false, false),
      q("options.chat.color", false, true),
      r("options.chat.links", false, true),
      s("options.chat.opacity", true, false),
      t("options.chat.links.prompt", false, true),
      u("options.snooper", false, true),
      v("options.fullscreen", false, true),
      w("options.vsync", false, true),
      x("options.vbo", false, true),
      y("options.touchscreen", false, true),
      z("options.chat.scale", true, false),
      A("options.chat.width", true, false),
      B("options.chat.height.focused", true, false),
      C("options.chat.height.unfocused", true, false),
      D("options.mipmapLevels", true, false, 0.0F, 4.0F, 1.0F),
      E("options.forceUnicodeFont", false, true),
      F("options.stream.bytesPerPixel", true, false),
      G("options.stream.micVolumne", true, false),
      H("options.stream.systemVolume", true, false),
      I("options.stream.kbps", true, false),
      J("options.stream.fps", true, false),
      K("options.stream.compression", false, false),
      L("options.stream.sendMetadata", false, true),
      M("options.stream.chat.enabled", false, false),
      N("options.stream.chat.userFilter", false, false),
      O("options.stream.micToggleBehavior", false, false),
      P("options.blockAlternatives", false, true),
      Q("options.reducedDebugInfo", false, true),
      R("options.entityShadows", false, true),
      S("options.realmsNotifications", false, true),
      FOG_FANCY("of.options.FOG_FANCY", false, false),
      FOG_START("of.options.FOG_START", false, false),
      MIPMAP_TYPE("of.options.MIPMAP_TYPE", true, false, 0.0F, 3.0F, 1.0F),
      SMOOTH_FPS("of.options.SMOOTH_FPS", false, false),
      CLOUDS("of.options.CLOUDS", false, false),
      CLOUD_HEIGHT("of.options.CLOUD_HEIGHT", true, false),
      TREES("of.options.TREES", false, false),
      RAIN("of.options.RAIN", false, false),
      ANIMATED_WATER("of.options.ANIMATED_WATER", false, false),
      ANIMATED_LAVA("of.options.ANIMATED_LAVA", false, false),
      ANIMATED_FIRE("of.options.ANIMATED_FIRE", false, false),
      ANIMATED_PORTAL("of.options.ANIMATED_PORTAL", false, false),
      AO_LEVEL("of.options.AO_LEVEL", true, false),
      LAGOMETER("of.options.LAGOMETER", false, false),
      SHOW_FPS("of.options.SHOW_FPS", false, false),
      AUTOSAVE_TICKS("of.options.AUTOSAVE_TICKS", false, false),
      BETTER_GRASS("of.options.BETTER_GRASS", false, false),
      ANIMATED_REDSTONE("of.options.ANIMATED_REDSTONE", false, false),
      ANIMATED_EXPLOSION("of.options.ANIMATED_EXPLOSION", false, false),
      ANIMATED_FLAME("of.options.ANIMATED_FLAME", false, false),
      ANIMATED_SMOKE("of.options.ANIMATED_SMOKE", false, false),
      WEATHER("of.options.WEATHER", false, false),
      SKY("of.options.SKY", false, false),
      STARS("of.options.STARS", false, false),
      SUN_MOON("of.options.SUN_MOON", false, false),
      VIGNETTE("of.options.VIGNETTE", false, false),
      CHUNK_UPDATES("of.options.CHUNK_UPDATES", false, false),
      CHUNK_UPDATES_DYNAMIC("of.options.CHUNK_UPDATES_DYNAMIC", false, false),
      TIME("of.options.TIME", false, false),
      CLEAR_WATER("of.options.CLEAR_WATER", false, false),
      SMOOTH_WORLD("of.options.SMOOTH_WORLD", false, false),
      VOID_PARTICLES("of.options.VOID_PARTICLES", false, false),
      WATER_PARTICLES("of.options.WATER_PARTICLES", false, false),
      RAIN_SPLASH("of.options.RAIN_SPLASH", false, false),
      PORTAL_PARTICLES("of.options.PORTAL_PARTICLES", false, false),
      POTION_PARTICLES("of.options.POTION_PARTICLES", false, false),
      FIREWORK_PARTICLES("of.options.FIREWORK_PARTICLES", false, false),
      PROFILER("of.options.PROFILER", false, false),
      DRIPPING_WATER_LAVA("of.options.DRIPPING_WATER_LAVA", false, false),
      BETTER_SNOW("of.options.BETTER_SNOW", false, false),
      FULLSCREEN_MODE("of.options.FULLSCREEN_MODE", true, false, 0.0F, Config.getDisplayModes().length, 1.0F),
      ANIMATED_TERRAIN("of.options.ANIMATED_TERRAIN", false, false),
      SWAMP_COLORS("of.options.SWAMP_COLORS", false, false),
      RANDOM_ENTITIES("of.options.RANDOM_ENTITIES", false, false),
      SMOOTH_BIOMES("of.options.SMOOTH_BIOMES", false, false),
      CUSTOM_FONTS("of.options.CUSTOM_FONTS", false, false),
      CUSTOM_COLORS("of.options.CUSTOM_COLORS", false, false),
      SHOW_CAPES("of.options.SHOW_CAPES", false, false),
      CONNECTED_TEXTURES("of.options.CONNECTED_TEXTURES", false, false),
      CUSTOM_ITEMS("of.options.CUSTOM_ITEMS", false, false),
      AA_LEVEL("of.options.AA_LEVEL", true, false, 0.0F, 16.0F, 1.0F),
      AF_LEVEL("of.options.AF_LEVEL", true, false, 1.0F, 16.0F, 1.0F),
      ANIMATED_TEXTURES("of.options.ANIMATED_TEXTURES", false, false),
      NATURAL_TEXTURES("of.options.NATURAL_TEXTURES", false, false),
      EMISSIVE_TEXTURES("of.options.EMISSIVE_TEXTURES", false, false),
      HELD_ITEM_TOOLTIPS("of.options.HELD_ITEM_TOOLTIPS", false, false),
      DROPPED_ITEMS("of.options.DROPPED_ITEMS", false, false),
      LAZY_CHUNK_LOADING("of.options.LAZY_CHUNK_LOADING", false, false),
      CUSTOM_SKY("of.options.CUSTOM_SKY", false, false),
      FAST_MATH("of.options.FAST_MATH", false, false),
      FAST_RENDER("of.options.FAST_RENDER", false, false),
      TRANSLUCENT_BLOCKS("of.options.TRANSLUCENT_BLOCKS", false, false),
      DYNAMIC_FOV("of.options.DYNAMIC_FOV", false, false),
      DYNAMIC_LIGHTS("of.options.DYNAMIC_LIGHTS", false, false),
      ALTERNATE_BLOCKS("of.options.ALTERNATE_BLOCKS", false, false),
      CUSTOM_ENTITY_MODELS("of.options.CUSTOM_ENTITY_MODELS", false, false),
      ADVANCED_TOOLTIPS("of.options.ADVANCED_TOOLTIPS", false, false),
      SCREENSHOT_SIZE("of.options.SCREENSHOT_SIZE", false, false),
      CUSTOM_GUIS("of.options.CUSTOM_GUIS", false, false),
      RENDER_REGIONS("of.options.RENDER_REGIONS", false, false),
      SHOW_GL_ERRORS("of.options.SHOW_GL_ERRORS", false, false),
      SMART_ANIMATIONS("of.options.SMART_ANIMATIONS", false, false);

      private final boolean T;
      private final boolean U;
      private final String V;
      private final float W;
      private float X;
      private float Y;

      public static avh.a a(int var0) {
         for (avh.a var4 : values()) {
            if (var4.c() == var0) {
               return var4;
            }
         }

         return null;
      }

      private a(String var3, boolean var4, boolean var5) {
         this(var3, var4, var5, 0.0F, 1.0F, 0.0F);
      }

      private a(String var3, boolean var4, boolean var5, float var6, float var7, float var8) {
         this.V = var3;
         this.T = var4;
         this.U = var5;
         this.X = var6;
         this.Y = var7;
         this.W = var8;
      }

      public boolean a() {
         return this.T;
      }

      public boolean b() {
         return this.U;
      }

      public int c() {
         return this.ordinal();
      }

      public String d() {
         return this.V;
      }

      public float f() {
         return this.Y;
      }

      public void a(float var1) {
         this.Y = var1;
      }

      public float c(float var1) {
         return ns.a((this.e(var1) - this.X) / (this.Y - this.X), 0.0F, 1.0F);
      }

      public float d(float var1) {
         return this.e(this.X + (this.Y - this.X) * ns.a(var1, 0.0F, 1.0F));
      }

      public float e(float var1) {
         var1 = this.f(var1);
         return ns.a(var1, this.X, this.Y);
      }

      protected float f(float var1) {
         if (this.W > 0.0F) {
            var1 = this.W * Math.round(var1 / this.W);
         }

         return var1;
      }
   }

   public void saveOfOptions() {
   }
}
