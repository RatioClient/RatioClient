package mc;
import mc.auh.a;
import com.google.common.base.Predicates;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.badlion.a.Mb;
import net.badlion.a.Ny;
import net.badlion.a.R;
import net.badlion.a.VQ;
import net.badlion.a.aCN;
import net.badlion.a.aPS;
import net.badlion.a.aQl;
import net.badlion.a.aaV;
import net.badlion.a.aar;
import net.badlion.a.abS;
import net.badlion.a.abU;
import net.badlion.a.afR;
import net.badlion.a.ahU;
import net.badlion.a.ais;
import net.badlion.a.amV;
import net.badlion.a.bF;
import net.badlion.a.db;
import net.badlion.a.fB;
import net.badlion.a.fD;
import net.badlion.a.fY;
import net.badlion.a.fZ;
import net.badlion.a.fg;
import net.badlion.a.ga;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.misc.Perspective;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.mods.render.aK;
import net.badlion.clientcommon.mods.render.f;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3f;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.Project;

public class bfk implements bnj {
   private static final Logger e = LogManager.getLogger();
   private static final jy f = new jy("textures/environment/rain.png");
   private static final jy g = new jy("textures/environment/snow.png");
   public static boolean a;
   public static int b;
   private ave h;

   static ave a(bfk var0) {
      return var0.h;
   }
   private final bni i;
   private Random j = new Random();
   private float k;
   public final bfn c;
   private final avq l;
   private int m;
   private pk n;
   public nv o = new nv();
   public nv p = new nv();
   private float q = 4.0F;
   private float r = 4.0F;
   private float s;
   private float t;
   private float u;
   private float v;
   private float w;
   private float x;
   private float y;
   private float z;
   private float A;
   private boolean B;
   private boolean C = true;
   private boolean D = true;
   private long E = ave.J();
   private long F;
   public final blz G;
   private final int[] H;
   private final jy I;
   public boolean J;
   private float K;
   private float L;
   private int M;
   private float[] N = new float[1024];
   private float[] O = new float[1024];
   private FloatBuffer P = avd.h(16);
   public float Q;
   public float R;
   public float S;
   private float T;
   private float U;
   private int V = 0;
   private boolean W = false;
   private double X = 1.0;
   private double Y;
   private double Z;
   public blr aa;
   private static final jy[] ab = new jy[]{
      new jy("shaders/post/notch.json"),
      new jy("shaders/post/fxaa.json"),
      new jy("shaders/post/art.json"),
      new jy("shaders/post/bumpy.json"),
      new jy("shaders/post/blobs2.json"),
      new jy("shaders/post/pencil.json"),
      new jy("shaders/post/color_convolve.json"),
      new jy("shaders/post/deconverge.json"),
      new jy("shaders/post/flip.json"),
      new jy("shaders/post/invert.json"),
      new jy("shaders/post/ntsc.json"),
      new jy("shaders/post/outline.json"),
      new jy("shaders/post/phosphor.json"),
      new jy("shaders/post/scan_pincushion.json"),
      new jy("shaders/post/sobel.json"),
      new jy("shaders/post/bits.json"),
      new jy("shaders/post/desaturate.json"),
      new jy("shaders/post/green.json"),
      new jy("shaders/post/blur.json"),
      new jy("shaders/post/wobble.json"),
      new jy("shaders/post/blobs.json"),
      new jy("shaders/post/antialias.json"),
      new jy("shaders/post/creeper.json"),
      new jy("shaders/post/spider.json")
   };
   public static final int d = ab.length;
   public int ac;
   private boolean ad;
   private int ae;
   private static final ann WORLD_PROVIDER_HELL = new ann();
   private static final ano WORLD_PROVIDER_OVERWORLD = new ano();
   private static final anp WORLD_PROVIDER_END = new anp();
   public boolean fogNormal = false;
   private boolean lightmapSet;
   public bia capturedFrustum;
   public boolean lightmap;

   public bfk(ave var1, bni var2) {
      this.ac = d;
      this.ad = false;
      this.ae = 0;
      this.h = var1;
      this.i = var2;
      this.c = var1.ah();
      this.l = new avq(var1.P());
      this.G = new blz(16, 16);
      this.I = var1.P().a("lightMap", this.G);
      this.H = this.G.e();
      this.aa = null;

      for (int var3 = 0; var3 < 32; var3++) {
         for (int var4 = 0; var4 < 32; var4++) {
            float var5 = var4 - 16;
            float var6 = var3 - 16;
            float var7 = ns.c(var5 * var5 + var6 * var6);
            this.N[var3 << 5 | var4] = -var6 / var7;
            this.O[var3 << 5 | var4] = var5 / var7;
         }
      }

      Arrays.fill(this.G.e(), 0, 256, -1);
      this.G.d();
      aF.cGc = this.G.a;
      aF.cFZ = new Vector3f(0.2F, 1.0F, -0.7F);
      aF.cGa = new Vector3f(-0.2F, 1.0F, 0.7F);
   }

   public boolean a() {
      return bqs.O && this.aa != null;
   }

   public void b() {
      if (this.aa != null) {
         this.aa.a();
      }

      this.aa = null;
      this.ac = d;
   }

   public void c() {
      this.ad = !this.ad;
   }

   public void a(pk var1) {
      if (bqs.O) {
         if (this.aa != null) {
            this.aa.a();
         }

         this.aa = null;
         if (var1 instanceof vn) {
            this.a(new jy("shaders/post/creeper.json"));
         } else if (var1 instanceof wc) {
            this.a(new jy("shaders/post/spider.json"));
         } else if (var1 instanceof vo) {
            this.a(new jy("shaders/post/invert.json"));
         }
      }
   }

   public void d() {
      if (bqs.O && this.h.ac() instanceof wn) {
         if (this.aa != null) {
            this.aa.a();
         }

         this.ac = (this.ac + 1) % (ab.length + 1);
         if (this.ac != d) {
            this.a(ab[this.ac]);
         } else {
            this.aa = null;
         }
      }
   }

   public void a(jy var1) {
      try {
         this.aa = new blr(this.h.P(), this.i, this.h.b(), var1);
         this.aa.a(this.h.d, this.h.e);
         this.ad = true;
      } catch (IOException var3) {
         e.warn("Failed to load shader: " + var1, var3);
         this.ac = d;
         this.ad = false;
      } catch (JsonSyntaxException var4) {
         e.warn("Failed to load shader: " + var1, var4);
         this.ac = d;
         this.ad = false;
      }
   }

   public void a(bni var1) {
      if (this.aa != null) {
         this.aa.a();
      }

      this.aa = null;
      if (this.ac != d) {
         this.a(ab[this.ac]);
      } else {
         this.a(this.h.ac());
      }
   }

   public void e() {
      if (bqs.O && blu.b() == null) {
         blu.a();
      }

      this.l();
      this.m();
      this.T = this.U;
      this.r = this.q;
      if (this.h.t.aG) {
         float var1 = this.h.t.aVolume * 0.6F + 0.2F;
         float var2 = var1 * var1 * var1 * 8.0F;
         this.u = this.o.a(this.s, 0.05F * var2);
         this.v = this.p.a(this.t, 0.05F * var2);
         this.w = 0.0F;
         this.s = 0.0F;
         this.t = 0.0F;
      } else {
         this.u = 0.0F;
         this.v = 0.0F;
         this.o.a();
         this.p.a();
      }

      if (this.h.ac() == null) {
         this.h.a(this.h.h);
      }

      float var4 = this.h.f.o(new cj(this.h.ac()));
      float var5 = this.h.t.c / 32.0F;
      float var3 = var4 * (1.0F - var5) + var5;
      this.U = this.U + (var3 - this.U) * 0.1F;
      this.m++;
      this.c.a();
      this.o();
      this.A = this.z;
      if (bfc.d) {
         this.z += 0.05F;
         if (this.z > 1.0F) {
            this.z = 1.0F;
         }

         bfc.d = false;
      } else if (this.z > 0.0F) {
         this.z -= 0.0125F;
      }
   }

   public blr f() {
      return this.aa;
   }

   public void a(int var1, int var2) {
      if (bqs.O) {
         if (this.aa != null) {
            this.aa.a(var1, var2);
         }

         this.h.g.a(var1, var2);
      }
   }

   public void a(float var1) {
      pk var2 = this.h.ac();
      if (var2 != null && this.h.f != null) {
         this.h.A.a("pick");
         this.h.i = null;
         double var3 = this.h.c.d();
         this.h.s = var2.a(var3, var1);
         double var5 = var3;
         aui var7 = var2.e(var1);
         boolean var8 = false;
         byte var9 = 3;
         if (this.h.c.i()) {
            var3 = 6.0;
            var5 = 6.0;
         } else {
            if (var3 > 3.0) {
               var8 = true;
            }

            var3 = var3;
         }

         if (this.h.s != null) {
            var5 = this.h.s.c.f(var7);
         }

         aui var10 = var2.d(var1);
         aui var11 = var7.b(var10.a * var3, var10.b * var3, var10.c * var3);
         this.n = null;
         aui var12 = null;
         float var13 = 1.0F;
         List var14 = this.h
            .f
            .a(var2, var2.aR().a(var10.a * var3, var10.b * var3, var10.c * var3).b(var13, var13, var13), Predicates.and(po.d, new bfk$1(this)));
         double var15 = var5;
         net.badlion.a.R.removeEntities(var14);

         for (int var17 = 0; var17 < var14.size(); var17++) {
            pk var18 = (pk)var14.get(var17);
            float var19 = var18.ao();
            aug var20 = var18.aR().b(var19, var19, var19);
            auh var21 = var20.a(var7, var11);
            if (var20.a(var7)) {
               if (var15 >= 0.0) {
                  this.n = var18;
                  var12 = var21 == null ? var7 : var21.c;
                  var15 = 0.0;
               }
            } else if (var21 != null) {
               double var22 = var7.f(var21.c);
               if (var22 < var15 || var15 == 0.0) {
                  if (var18 == var2.m) {
                     if (var15 == 0.0) {
                        this.n = var18;
                        var12 = var21.c;
                     }
                  } else {
                     this.n = var18;
                     var12 = var21.c;
                     var15 = var22;
                  }
               }
            }
         }

         if (this.n != null && var8 && var7.f(var12) > 3.0) {
            this.n = null;
            this.h.s = new auh(AuhNames.ra(), var12, (cq)null, new cj(var12));
         }

         if (this.n != null && (var15 < var5 || this.h.s == null)) {
            this.h.s = new auh(this.n, var12);
            if (this.n instanceof pr || this.n instanceof uo) {
               this.h.i = this.n;
            }
         }

         this.h.A.b();
      }
   }

   private void l() {
      float var1 = 1.0F;
      if (this.h.ac() instanceof bet) {
         bet var2 = (bet)this.h.ac();
         var1 = var2.o();
      }

      this.y = this.x;
      this.x = this.x + (var1 - this.x) * 0.5F;
      float var3 = aaV.apY();
      if (this.x > var3) {
         this.x = var3;
      }

      if (this.x < 0.1F) {
         this.x = 0.1F;
      }

      aaV.tickFov();
   }

   private float a(float var1, boolean var2) {
      if (this.W) {
         return 90.0F;
      } else {
         afR var3 = db.getInstance().fC();
         if (var3.ayv() && var3.wr() != null && var3.wr().aBO() != null) {
            float var4 = ahU.aBE();
            if (var4 != 0.0F && db.getInstance().getWrapper().getActiveModProfile().getReplay().azn().running) {
               return var4;
            }
         }

         pk var8 = this.h.ac();
         float var5 = 70.0F;
         if (var2) {
            var5 = aaV.getDefaultFOV(this.h.t.aI);
            var5 *= this.y + (this.x - this.y) * var1;
            var5 = aaV.getFov(var5, var1);
         }

         float var6 = net.badlion.a.R.getZoomModFactor();
         if (var6 != -1.0F) {
            var5 /= var6;
         }

         if (var8 instanceof pr && ((pr)var8).bn() <= 0.0F) {
            float var7 = ((pr)var8).ax + var1;
            var5 /= (1.0F - 500.0F / (var7 + 500.0F)) * 2.0F + 1.0F;
         }

         afh var11 = auz.a(this.h.f, var8, var1);
         if (var11.t() == arm.h) {
            var5 = var5 * 60.0F / 70.0F;
         }

         return var5;
      }
   }

   private void d(float var1) {
      if (this.h.ac() instanceof pr) {
         float var2 = Wrapper.getInstance().getActiveModProfile().getAnimations().bdb();
         if (var2 == 0.0F) {
            return;
         }

         pr var3 = (pr)this.h.ac();
         float var4 = var3.au - var1;
         if (var3.bn() <= 0.0F) {
            float var5 = var3.ax + var1;
            aF.glRotatef(40.0F - 8000.0F / (var5 + 200.0F), 0.0F, 0.0F, 1.0F);
         }

         if (var4 < 0.0F) {
            return;
         }

         var4 /= var3.av;
         var4 = ns.a(var4 * var4 * var4 * var4 * (float) Math.PI);
         var4 *= var2;
         float var9 = var3.aw;
         aF.glRotatef(-var9, 0.0F, 1.0F, 0.0F);
         aF.glRotatef(-var4 * 14.0F, 0.0F, 0.0F, 1.0F);
         aF.glRotatef(var9, 0.0F, 1.0F, 0.0F);
      }
   }

   private void e(float var1) {
      if (this.h.ac() instanceof wn) {
         wn var2 = (wn)this.h.ac();
         float var3 = var2.M - var2.L;
         float var4 = -(var2.M + var3 * var1);
         float var5 = var2.bn + (var2.bo - var2.bn) * var1;
         float var6 = var2.aE + (var2.aF - var2.aE) * var1;
         aF.glTranslatef(ns.a(var4 * (float) Math.PI) * var5 * 0.5F, -Math.abs(ns.b(var4 * (float) Math.PI) * var5), 0.0F);
         aF.glRotatef((float)Math.toRadians(ns.a(var4 * (float) Math.PI) * var5 * 3.0F), 0.0F, 0.0F, 1.0F);
         aF.glRotatef((float)Math.toRadians(Math.abs(ns.b(var4 * (float) Math.PI - 0.2F) * var5) * 5.0F), 1.0F, 0.0F, 0.0F);
         aF.glRotatef((float)Math.toRadians(var6), 1.0F, 0.0F, 0.0F);
      }
   }

   private void f(float var1) {
      this.orientCamera(var1, false);
   }

   private void orientCamera(float var1, boolean var2) {
      pk var3 = this.h.ac();
      float var4 = var3.aS();
      f var5 = Wrapper.getInstance().getActiveModProfile().getAnimations();
      wn var6 = null;
      if (var3 instanceof wn) {
         var6 = (wn)var3;
      }

      if (!var2 && var6 != null && !var6.bJ() && ave.A().h == var3 && var5.isEnabled() && var5.bcM().isTrue()) {
         var5.dl(var3.aS());
         var4 = var5.Zq();
      }

      double var7 = var3.p + (var3.s - var3.p) * var1;
      double var9 = var3.q + (var3.t - var3.q) * var1 + var4;
      double var11 = var3.r + (var3.u - var3.r) * var1;
      if (var3 instanceof pr && ((pr)var3).bJ()) {
         var4 = (float)(var4 + 1.0);
         aF.glTranslatef(0.0F, 0.3F, 0.0F);
         if (!this.h.t.aH) {
            cj var33 = new cj(var3);
            alz var14 = this.h.f.p(var33);
            afh var35 = var14.c();
            if (var35 == afi.C) {
               int var36 = ((cq)var14.b(afg.O)).b();
               aF.glRotatef(var36 * 90, 0.0F, 1.0F, 0.0F);
            }

            aF.glRotatef(var3.A + (var3.y - var3.A) * var1 + 180.0F, 0.0F, -1.0F, 0.0F);
            aF.glRotatef(var3.B + (var3.z - var3.B) * var1, -1.0F, 0.0F, 0.0F);
         }
      } else if (this.h.t.aB > 0) {
         double var13 = this.r + (this.q - this.r) * var1;
         if (this.h.t.aH) {
            aF.glTranslatef(0.0F, 0.0F, (float)(-var13));
         } else {
            float var15 = Perspective.getYaw();
            float var16 = Perspective.getPitch();
            if (this.h.t.aB == 2) {
               var16 += 180.0F;
            }

            double var17 = -ns.a(var15 / 180.0F * (float) Math.PI) * ns.b(var16 / 180.0F * (float) Math.PI) * var13;
            double var19 = ns.b(var15 / 180.0F * (float) Math.PI) * ns.b(var16 / 180.0F * (float) Math.PI) * var13;
            double var21 = -ns.a(var16 / 180.0F * (float) Math.PI) * var13;

            for (int var23 = 0; var23 < 8; var23++) {
               float var24 = (var23 & 1) * 2 - 1;
               float var25 = (var23 >> 1 & 1) * 2 - 1;
               float var26 = (var23 >> 2 & 1) * 2 - 1;
               var24 *= 0.1F;
               var25 *= 0.1F;
               var26 *= 0.1F;
               auh var27 = this.h
                  .f
                  .a(
                     new aui(var7 + var24, var9 + var25, var11 + var26),
                     new aui(var7 - var17 + var24 + var26, var9 - var21 + var25, var11 - var19 + var26),
                     false,
                     true,
                     false
                  );
               if (var27 != null) {
                  double var28 = var27.c.f(new aui(var7, var9, var11));
                  if (var28 < var13) {
                     var13 = var28;
                  }
               }
            }

            if (this.h.t.aB == 2) {
               aF.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
            }

            aF.glRotatef(Perspective.getPitch() - var16, 1.0F, 0.0F, 0.0F);
            aF.glRotatef(Perspective.getYaw() - var15, 0.0F, 1.0F, 0.0F);
            aF.glTranslatef(0.0F, 0.0F, (float)(-var13 * aar.getSmoothProgress(var1)));
            aF.glRotatef(var15 - Perspective.getYaw(), 0.0F, 1.0F, 0.0F);
            aF.glRotatef(var16 - Perspective.getPitch(), 1.0F, 0.0F, 0.0F);
         }
      } else {
         aF.glTranslatef(0.0F, 0.0F, -0.1F);
      }

      if (!this.h.t.aH) {
         Perspective.rotatePitch(var3.B + (var3.z - var3.B) * var1, 1.0F, 0.0F, 0.0F);
         if (var3 instanceof tm) {
            tm var34 = (tm)var3;
            aF.glRotatef(var34.aL + (var34.aK - var34.aL) * var1 + 180.0F, 0.0F, 1.0F, 0.0F);
         } else {
            Perspective.rotateYaw(var3.A + (var3.y - var3.A) * var1 + 180.0F, 0.0F, 1.0F, 0.0F);
         }
      }

      aF.glTranslatef(amV.aOD());
      aF.glTranslatef(0.0F, -var4, 0.0F);
      var7 = var3.p + (var3.s - var3.p) * var1;
      var9 = var3.q + (var3.t - var3.q) * var1 + var4;
      var11 = var3.r + (var3.u - var3.r) * var1;
      this.B = this.h.g.a(var7, var9, var11, var1);
   }

   private void a(float var1, int var2) {
      this.k = this.h.t.c * 16;
      aF.matrixMode(5889);
      aF.identity();
      float var3 = 0.07F;
      if (this.h.t.e) {
         aF.glTranslatef(-(var2 * 2 - 1) * var3, 0.0F, 0.0F);
      }

      if (this.X != 1.0) {
         aF.glTranslatef((float)this.Y, (float)(-this.Z), 0.0F);
         aF.glScaled(this.X, this.X, 1.0);
      }

      aF.glPerspective(this.a(var1, true), (float)this.h.d / this.h.e, 0.05F, this.k * ns.a);
      aF.matrixToBuffer(5889);
      aF.matrixMode(5888);
      aF.identity();
      if (this.h.t.e) {
         aF.glTranslatef((var2 * 2 - 1) * 0.1F, 0.0F, 0.0F);
      }

      this.d(var1);
      if (this.h.t.d && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getModelBobbingOnly().isFalse()) {
         this.e(var1);
      }

      float var4 = this.h.h.bI + (this.h.h.bH - this.h.h.bI) * var1;
      if (var4 > 0.0F) {
         byte var5 = 20;
         if (this.h.h.a(pe.k)) {
            var5 = 7;
         }

         float var6 = 5.0F / (var4 * var4 + 5.0F) - var4 * 0.04F;
         var6 *= var6;
         aF.glRotatef((this.m + var1) * var5, 0.0F, 1.0F, 1.0F);
         aF.glScalef(1.0F / var6, 1.0F, 1.0F);
         aF.glRotatef(-(this.m + var1) * var5, 0.0F, 1.0F, 1.0F);
      }

      this.f(var1);
      if (this.W) {
         switch (this.V) {
            case 0:
               aF.glRotatef(90.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 1:
               aF.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 2:
               aF.glRotatef(-90.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 3:
               aF.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
               break;
            case 4:
               aF.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
         }
      }

      aF.matrixToBuffer(5888);
      aF.setLightMatrix();
   }

   private void b(float var1, int var2) {
      if (!this.W) {
         bfl.n(5889);
         bfl.D();
         float var3 = 0.07F;
         if (this.h.t.e) {
            bfl.b(-(var2 * 2 - 1) * var3, 0.0F, 0.0F);
         }

         Project.gluPerspective(this.a(var1, false), (float)this.h.d / this.h.e, 0.05F, this.k * 2.0F);
         bfl.n(5888);
         bfl.D();
         if (this.h.t.e) {
            bfl.b((var2 * 2 - 1) * 0.1F, 0.0F, 0.0F);
         }

         bfl.E();
         this.d(var1);
         if (this.h.t.d) {
            this.e(var1);
         }

         boolean var4 = this.h.ac() instanceof pr && ((pr)this.h.ac()).bJ();
         if (this.h.t.aB == 0 && !var4 && !this.h.t.aA && !this.h.c.a()) {
            this.i();
            this.c.a(var1);
            this.h();
         }

         bfl.F();
         if (this.h.t.aB == 0 && !var4) {
            this.c.b(var1);
            this.d(var1);
         }

         if (this.h.t.d) {
            this.e(var1);
         }
      }
   }

   public void h() {
      bfl.g(bqs.r);
      bfl.x();
      bfl.g(bqs.q);
      this.lightmap = false;
   }

   public void i() {
      bfl.g(bqs.r);
      if (!this.lightmapSet) {
         this.lightmapSet = true;
         bfl.n(5890);
         bfl.D();
         bfl.a(0.00390625F, 0.00390625F, 0.00390625F);
         bfl.b(8.0F, 8.0F, 8.0F);
         bfl.n(5888);
      }

      if (db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
         this.h.P().a(((aQl)db.getInstance().getWrapper().getActiveModProfile().getFullbright().getFullbrightLightmapTexture()).getResourceLocation());
      } else {
         this.h.P().a(this.I);
      }

      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10242, 10496);
      GL11.glTexParameteri(3553, 10243, 10496);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.w();
      bfl.g(bqs.q);
      this.lightmap = true;
   }

   private void m() {
      if (!db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
         this.L = (float)(this.L + (Math.random() - Math.random()) * Math.random() * Math.random());
         this.L = (float)(this.L * 0.9);
         this.K = this.K + (this.L - this.K) * 1.0F;
         this.J = true;
      }
   }

   private void g(float var1) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
         if (this.J) {
            this.h.A.a("lightTex");
            bdb var2 = this.h.f;
            if (var2 != null) {
               float var3 = var2.b(1.0F);
               float var4 = var3 * 0.95F + 0.05F;

               for (int var5 = 0; var5 < 256; var5++) {
                  float var6 = var2.t.p()[var5 / 16] * var4;
                  float var7 = var2.t.p()[var5 % 16] * (this.K * 0.1F + 1.5F);
                  if (var2.ac() > 0) {
                     var6 = var2.t.p()[var5 / 16];
                  }

                  float var8 = var6 * (var3 * 0.65F + 0.35F);
                  float var9 = var6 * (var3 * 0.65F + 0.35F);
                  float var10 = var7 * ((var7 * 0.6F + 0.4F) * 0.6F + 0.4F);
                  float var11 = var7 * (var7 * var7 * 0.6F + 0.4F);
                  float var12 = var8 + var7;
                  float var13 = var9 + var10;
                  float var14 = var6 + var11;
                  var12 = var12 * 0.96F + 0.03F;
                  var13 = var13 * 0.96F + 0.03F;
                  var14 = var14 * 0.96F + 0.03F;
                  if (this.z > 0.0F) {
                     float var15 = this.A + (this.z - this.A) * var1;
                     var12 = var12 * (1.0F - var15) + var12 * 0.7F * var15;
                     var13 = var13 * (1.0F - var15) + var13 * 0.6F * var15;
                     var14 = var14 * (1.0F - var15) + var14 * 0.6F * var15;
                  }

                  if (var2.t.q() == 1) {
                     var12 = 0.22F + var7 * 0.75F;
                     var13 = 0.28F + var10 * 0.75F;
                     var14 = 0.25F + var11 * 0.75F;
                  }

                  if (this.h.h.a(pe.r)) {
                     float var32 = this.a(this.h.h, var1);
                     float var16 = 1.0F / var12;
                     if (var16 > 1.0F / var13) {
                        var16 = 1.0F / var13;
                     }

                     if (var16 > 1.0F / var14) {
                        var16 = 1.0F / var14;
                     }

                     var12 = var12 * (1.0F - var32) + var12 * var16 * var32;
                     var13 = var13 * (1.0F - var32) + var13 * var16 * var32;
                     var14 = var14 * (1.0F - var32) + var14 * var16 * var32;
                  }

                  if (var12 > 1.0F) {
                     var12 = 1.0F;
                  }

                  if (var13 > 1.0F) {
                     var13 = 1.0F;
                  }

                  if (var14 > 1.0F) {
                     var14 = 1.0F;
                  }

                  float var33 = this.h.t.aJ;
                  float var34 = 1.0F - var12;
                  float var17 = 1.0F - var13;
                  float var18 = 1.0F - var14;
                  var34 = 1.0F - var34 * var34 * var34 * var34;
                  var17 = 1.0F - var17 * var17 * var17 * var17;
                  var18 = 1.0F - var18 * var18 * var18 * var18;
                  var12 = var12 * (1.0F - var33) + var34 * var33;
                  var13 = var13 * (1.0F - var33) + var17 * var33;
                  var14 = var14 * (1.0F - var33) + var18 * var33;
                  var12 = var12 * 0.96F + 0.03F;
                  var13 = var13 * 0.96F + 0.03F;
                  var14 = var14 * 0.96F + 0.03F;
                  if (var12 > 1.0F) {
                     var12 = 1.0F;
                  }

                  if (var13 > 1.0F) {
                     var13 = 1.0F;
                  }

                  if (var14 > 1.0F) {
                     var14 = 1.0F;
                  }

                  if (var12 < 0.0F) {
                     var12 = 0.0F;
                  }

                  if (var13 < 0.0F) {
                     var13 = 0.0F;
                  }

                  if (var14 < 0.0F) {
                     var14 = 0.0F;
                  }

                  short var19 = 255;
                  int var20 = (int)(var12 * 255.0F);
                  int var21 = (int)(var13 * 255.0F);
                  int var22 = (int)(var14 * 255.0F);
                  this.H[var5] = var19 << 24 | var20 << 16 | var21 << 8 | var22;
               }

               this.G.d();
               this.J = false;
               this.h.A.b();
            }
         }
      }
   }

   private float a(pr var1, float var2) {
      if (ais.bhn.shouldOverrideNightVisionBrightness()) {
         return 1.0F;
      } else {
         int var3 = var1.b(pe.r).b();
         return var3 > 200 ? 1.0F : 0.7F + ns.a((var3 - var2) * (float) Math.PI * 0.2F) * 0.3F;
      }
   }

   public void a(float var1, long var2) {
      boolean var4 = Display.isActive();
      if (!var4 && this.h.t.z && (!this.h.t.A || !Mouse.isButtonDown(1))) {
         if (ave.J() - this.E > 500L) {
            this.h.p();
         }
      } else {
         this.E = ave.J();
      }

      this.h.A.a("mouse");
      if (var4 && ave.a && this.h.w && !Mouse.isInsideWindow()) {
         Mouse.setGrabbed(false);
         Mouse.setCursorPosition(Display.getWidth() / 2, Display.getHeight() / 2);
         Mouse.setGrabbed(true);
      }

      if (this.h.w && var4) {
         this.h.u.c();
         float var5 = this.h.t.aVolume * 0.6F + 0.2F;
         float var6 = var5 * var5 * var5 * 8.0F;
         float var7 = this.h.u.a * var6;
         float var8 = this.h.u.b * var6;
         byte var9 = 1;
         if (this.h.t.b) {
            var9 = -1;
         }

         if (this.h.t.aG) {
            this.s += var7;
            this.t += var8;
            float var10 = var1 - this.w;
            this.w = var1;
            var7 = this.u * var10;
            var8 = this.v * var10;
            Perspective.setAngles(var7, var8 * var9);
         } else {
            this.s = 0.0F;
            this.t = 0.0F;
            Perspective.setAngles(var7, var8 * var9);
         }
      }

      this.h.A.b();
      if (!this.h.r) {
         a = this.h.t.e;
         avr var21 = new avr(this.h);
         int var22 = var21.a();
         int var24 = var21.b();
         int var26 = Mouse.getX() * var22 / this.h.d;
         int var27 = var24 - Mouse.getY() * var24 / this.h.e - 1;
         int var28 = this.h.t.g;
         if (this.h.f != null) {
            this.h.A.a("level");
            int var11 = Math.min(ave.ai(), var28);
            var11 = Math.max(var11, 60);
            long var12 = System.nanoTime() - var2;
            long var14 = Math.max(1000000000 / var11 / 4 - var12, 0L);
            net.badlion.a.R.resizeFramebuffer1(this.h);
            Wrapper.getInstance().getActiveModProfile().passEvent(ga.rP);
            this.b(var1, System.nanoTime() + var14);
            Wrapper.getInstance().getActiveModProfile().passEvent(new fZ());
            net.badlion.a.R.resizeFramebuffer2(this.h);
            if (bqs.O) {
               this.h.g.c();
               if (this.aa != null && this.ad) {
                  bfl.n(5890);
                  bfl.E();
                  bfl.D();
                  this.aa.a(var1);
                  bfl.j();
                  bfl.F();
               }

               net.badlion.a.R.resizeFramebuffer3(this.h);
            }

            this.F = System.nanoTime();
            this.h.A.c("gui");
            if (!this.h.t.aA || this.h.m != null) {
               bfl.a(516, 0.1F);
               this.h.q.a(var1);
            }

            this.h.A.b();
         } else {
            bfl.b(0, 0, this.h.d, this.h.e);
            bfl.n(5889);
            bfl.D();
            bfl.n(5888);
            bfl.D();
            this.j();
            this.F = System.nanoTime();
         }

         if (this.h.m != null) {
            bfl.m(256);

            try {
               boolean var30 = db.minecraft.UO().ace();

               try {
                  db.minecraft.UO().dF(db.getInstance().getActiveModProfile().getChat().arK() && this.h.m instanceof awv);
                  if (ais.bia.aVU()) {
                     if (!ais.bia.aVV().aVQ()) {
                        int var32 = var26;
                        int var33 = var27;
                        if (ais.bia.aVV().aVR()) {
                           var33 = -1;
                           var32 = -1;
                        }

                        this.h.m.a(var32, var33, var1);
                     }

                     ais.bia.aVV().a(new aPS(this.h.m), var26, var27, var1);
                  } else {
                     this.h.m.a(var26, var27, var1);
                  }
               } finally {
                  db.minecraft.UO().dF(var30);
               }
            } catch (Throwable var20) {
               b var31 = McNames.profStart(var20, "Rendering screen");
               c var13 = var31.a("Screen render details");
               var13.a("Screen name", new bfk$2(this));
               var13.a("Mouse location", new bfk$3(this, var26, var27));
               var13.a("Screen size", new bfk$4(this, var21));
               throw new e(var31);
            }
         }
      }

      db.getInstance().getActiveModProfile().passEvent(new fD());
   }

   public void b(float var1) {
      this.j();
      this.h.q.c(new avr(this.h));
   }

   private boolean n() {
      if (net.badlion.clientcommon.hooks.m.La()) {
         return false;
      } else if (!this.D) {
         return false;
      } else {
         pk var1 = this.h.ac();
         boolean var2 = var1 instanceof wn && !this.h.t.aA;
         if (var2 && !((wn)var1).bA.e) {
            zx var3 = ((wn)var1).bZ();
            if (this.h.s != null && this.h.s.a == AuhNames.rb()) {
               cj var4 = this.h.s.a();
               afh var5 = this.h.f.p(var4).c();
               if (this.h.c.l() == adp.a.e) {
                  var2 = var5.z() && this.h.f.s(var4) instanceof og;
               } else {
                  var2 = var3 != null && (var3.c(var5) || var3.d(var5));
               }
            }
         }

         return var2;
      }
   }

   private void h(float var1) {
      if (this.h.t.aC && !this.h.t.aA && !this.h.h.cq() && !this.h.t.w) {
         pk var2 = this.h.ac();
         aF.matrixMode(5889);
         aF.glPushMatrix();
         aF.identity();
         Project.gluPerspective(90.0F, (float)this.h.d / this.h.e, 0.05F, this.k * 2.0F);
         aF.matrixMode(5888);
         aF.glPushMatrix();
         aF.identity();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         GL11.glLineWidth(1.0F);
         bfl.x();
         bfl.a(false);
         this.orientCamera(var1, true);
         bfl.b(0.0F, var2.aS(), 0.0F);
         bfr.a(new aug(0.0, 0.0, 0.0, 0.005, 1.0E-4, 1.0E-4), 255, 0, 0, 255);
         bfr.a(new aug(0.0, 0.0, 0.0, 1.0E-4, 1.0E-4, 0.005), 0, 0, 255, 255);
         bfr.a(new aug(0.0, 0.0, 0.0, 1.0E-4, 0.0033, 1.0E-4), 0, 255, 0, 255);
         bfl.a(true);
         bfl.w();
         bfl.k();
         aF.glPopMatrix();
         aF.matrixMode(5889);
         aF.glPopMatrix();
      }
   }

   public void b(float var1, long var2) {
      this.g(var1);
      if (this.h.ac() == null) {
         this.h.a(this.h.h);
      }

      this.a(var1);
      bfl.j();
      bfl.d();
      bfl.a(516, 0.5F);
      this.h.A.a("center");
      if (this.h.t.e) {
         b = 0;
         bfl.a(false, true, true, false);
         this.a(0, var1, var2);
         b = 1;
         bfl.a(true, false, false, false);
         this.a(1, var1, var2);
         bfl.a(true, true, true, false);
      } else {
         this.a(2, var1, var2);
      }

      this.h.A.b();
   }

   private void a(int var1, float var2, long var3) {
      bfr var5 = this.h.g;
      bec var6 = this.h.j;
      boolean var7 = this.n();
      bfl.o();
      this.h.A.c("clear");
      aF.viewport(0, 0, this.h.d, this.h.e);
      db.getInstance().fY().start();
      this.i(var2);
      bfl.m(16640);
      this.h.A.c("camera");
      this.a(var2, var1);
      auz.a(this.h.h, this.h.t.aB == 2);
      this.h.A.c("frustum");
      bib.a();
      this.h.A.c("culling");
      bic var8 = new bic();
      pk var9 = this.h.ac();
      double var10 = var9.P + (var9.s - var9.P) * var2;
      double var12 = var9.Q + (var9.t - var9.Q) * var2;
      double var14 = var9.R + (var9.u - var9.R) * var2;
      var8.a(var10, var12, var14);
      this.capturedFrustum = var8;
      if (this.h.t.c >= 4) {
         aF.glTranslatef(amV.aOD().negate(amV.bzl));
         this.a(-1, var2);
         this.h.A.c("sky");
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(var2, true), (float)this.h.d / this.h.e, 0.05F, this.k * 2.0F);
         bfl.n(5888);
         var5.a(var2, var1);
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(var2, true), (float)this.h.d / this.h.e, 0.05F, this.k * ns.a);
         bfl.n(5888);
         aF.glTranslatef(amV.aOD());
      }

      this.a(0, var2);
      bfl.j(7425);
      if (var9.t + var9.aS() < 128.0) {
         this.a(var5, var2, var1);
      }

      this.h.A.c("prepareterrain");
      this.a(0, var2);
      this.h.P().a(bmh.g);
      avc.a();
      this.h.A.c("terrain_setup");
      var5.a(var9, var2, var8, this.ae++, this.h.h.v());
      if (var1 == 0 || var1 == 2) {
         this.h.A.c("updatechunks");
         this.h.g.a(var3);
      }

      this.h.A.c("terrain");
      bfl.n(5888);
      bfl.E();
      bfl.c();
      Mb.Nb().setup();
      var5.a(adf.a, var2, var1, var9);
      bfl.d();
      var5.a(adf.b, var2, var1, var9);
      this.h.P().b(bmh.g).b(false, false);
      var5.a(adf.c, var2, var1, var9);
      this.h.P().b(bmh.g).a();
      bfl.j(7424);
      bfl.a(516, 0.1F);
      this.h.A.c("destroyProgress");
      bfl.l();
      bfl.a(770, 1, 1, 0);
      this.h.P().b(bmh.g).b(false, false);
      aF.matrixMode(5889);
      aF.glPushMatrix();
      aF.glScalef(1.0F, 1.0F, 0.999F);
      aF.matrixMode(5888);
      var5.a(bfx.a(), bfx.a().c(), var9, var2);
      aF.matrixMode(5889);
      aF.glPopMatrix();
      aF.matrixMode(5888);
      this.h.P().b(bmh.g).a();
      bfl.k();
      if (!this.W) {
         bfl.n(5888);
         bfl.F();
         bfl.E();
         avc.b();
         this.h.A.c("entities");
         Wrapper.getInstance().getActiveModProfile().passEvent(fB.ro);
         var5.a(var9, var8, var2);
         avc.a();
         this.h();
         bfl.n(5888);
         bfl.F();
         bfl.E();
         if (this.h.s != null && var9.a(arm.h) && var7) {
            wn var16 = (wn)var9;
            bfl.c();
            this.h.A.c("outline");
            var5.a(var16, this.h.s, 0, var2);
            bfl.d();
         }
      }

      if (db.kG == null) {
         db.kG = new Ny();
      }

      db.kG.render();
      Wrapper.getInstance().getActiveModProfile().passEvent(fB.rp);
      bfl.n(5888);
      bfl.F();
      if (var7 && this.h.s != null && !var9.a(arm.h)) {
         wn var17 = (wn)var9;
         bfl.c();
         this.h.A.c("outline");
         var5.a(var17, this.h.s, 0, var2);
         bfl.d();
      }

      Wrapper.getInstance().getActiveModProfile().passEvent(new fg());
      if (!this.W) {
         this.i();
         this.h.A.c("litParticles");
         var6.b(var9, var2);
         avc.a();
         this.a(0, var2);
         this.h.A.c("particles");
         db.ju.LK();
         var6.a(var9, var2);
         db.ju.LN();
         this.h();
      }

      bfl.a(false);
      bfl.o();
      this.h.A.c("weather");
      this.c(var2);
      bfl.a(true);
      var5.a(var9, var2);
      bfl.k();
      bfl.o();
      bfl.a(770, 771, 1, 0);
      bfl.a(516, 0.1F);
      this.a(0, var2);
      bfl.l();
      bfl.a(false);
      this.h.P().a(bmh.g);
      bfl.j(7425);
      this.h.A.c("translucent");
      var5.a(adf.d, var2, var1, var9);
      bfl.j(7424);
      bfl.a(true);
      bfl.o();
      bfl.k();
      bfl.n();
      if (var9.t + var9.aS() >= 128.0) {
         this.h.A.c("aboveClouds");
         this.a(var5, var2, var1);
      }

      db.iW.adY();
      Wrapper.getInstance().getActiveModProfile().passEvent(new fY());
      bF.INSTANCE.onRenderWorldLast(var2);
      db.getInstance().fY().render();
      this.h.A.c("hand");
      if (this.C && net.badlion.clientcommon.hooks.m.EntityRendererShouldRenderHand()) {
         bfl.m(256);
         this.b(var2, var1);
         this.h(var2);
      }
   }

   private void a(bfr var1, float var2, int var3) {
      if (this.h.t.e() != 0) {
         this.h.A.c("clouds");
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(var2, true), (float)this.h.d / this.h.e, 0.05F, this.k * 4.0F);
         bfl.n(5888);
         bfl.E();
         this.a(0, var2);
         var1.b(var2, var3);
         bfl.n();
         bfl.F();
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(var2, true), (float)this.h.d / this.h.e, 0.05F, this.k * ns.a);
         bfl.n(5888);
      }
   }

   private void o() {
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().isWeather().booleanValue()) {
         abU var1 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
         float var2 = this.h.f.j(1.0F);
         if (!this.h.t.i) {
            var2 /= 2.0F;
         }

         if (var2 != 0.0F) {
            this.j.setSeed(this.m * 312987231L);
            pk var3 = this.h.ac();
            bdb var4 = this.h.f;
            cj var5 = new cj(var3);
            byte var6 = 10;
            double var7 = 0.0;
            double var9 = 0.0;
            double var11 = 0.0;
            int var13 = 0;
            int var14 = (int)(100.0F * var2 * var2);
            if (this.h.t.aM == 1) {
               var14 >>= 1;
            } else if (this.h.t.aM == 2) {
               var14 = 0;
            }

            for (int var15 = 0; var15 < var14; var15++) {
               cj var16 = var4.q(var5.a(this.j.nextInt(var6) - this.j.nextInt(var6), 0, this.j.nextInt(var6) - this.j.nextInt(var6)));
               ady var17 = var4.b(var16);
               cj var18 = var16.b();
               afh var19 = var4.p(var18).c();
               if (var1.asn() || !var1.aso() && var16.o() <= var5.o() + var6 && var16.o() >= var5.o() - var6 && var17.e() && var17.a(var16) >= 0.15F) {
                  double var20 = this.j.nextDouble();
                  double var22 = this.j.nextDouble();
                  if (var19.t() == arm.i) {
                     this.h.f.a(cy.l, var16.n() + var20, var16.o() + 0.1F - var19.D(), var16.p() + var22, 0.0, 0.0, 0.0, new int[0]);
                  } else if (var19.t() != arm.a) {
                     var19.a((adq)var4, var18);
                     if (this.j.nextInt(++var13) == 0) {
                        var7 = var18.n() + var20;
                        var9 = var18.o() + 0.1F + var19.E() - 1.0;
                        var11 = var18.p() + var22;
                     }

                     this.h.f.a(cy.N, var18.n() + var20, var18.o() + 0.1F + var19.E(), var18.p() + var22, 0.0, 0.0, 0.0, new int[0]);
                  }
               }
            }

            if (var13 > 0 && this.j.nextInt(3) < this.M++) {
               this.M = 0;
               if (var9 > var5.o() + 1 && var4.getPrecipitationHeight(var5.n(), var5.p()) > ns.d(var5.o())) {
                  this.h.f.a(var7, var9, var11, "ambient.weather.rain", 0.1F, 0.5F, false);
               } else {
                  this.h.f.a(var7, var9, var11, "ambient.weather.rain", 0.2F, 1.0F, false);
               }
            }
         }
      }
   }

   protected void c(float var1) {
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().isWeather().booleanValue()) {
         abU var2 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
         float var3 = this.h.f.j(var1);
         if (var3 > 0.0F) {
            this.i();
            pk var4 = this.h.ac();
            bdb var5 = this.h.f;
            int var6 = ns.c(var4.s);
            int var7 = ns.c(var4.t);
            int var8 = ns.c(var4.u);
            bfx var9 = bfx.a();
            bfd var10 = var9.c();
            bfl.p();
            GL11.glNormal3f(0.0F, 1.0F, 0.0F);
            bfl.l();
            bfl.a(770, 771, 1, 0);
            bfl.a(516, 0.1F);
            double var11 = var4.P + (var4.s - var4.P) * var1;
            double var13 = var4.Q + (var4.t - var4.Q) * var1;
            double var15 = var4.R + (var4.u - var4.R) * var1;
            int var17 = ns.c(var13);
            byte var18 = 5;
            if (this.h.t.i) {
               var18 = 10;
            }

            byte var19 = -1;
            float var20 = this.m + var1;
            var10.c(-var11, -var13, -var15);
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            cj.a var21 = new cj.a();

            for (int var22 = var8 - var18; var22 <= var8 + var18; var22++) {
               for (int var23 = var6 - var18; var23 <= var6 + var18; var23++) {
                  int var24 = (var22 - var8 + 16) * 32 + var23 - var6 + 16;
                  double var25 = this.N[var24] * 0.5;
                  double var27 = this.O[var24] * 0.5;
                  var21.c(var23, 0, var22);
                  ady var29 = var5.b(var21);
                  if (var29.e() || var29.d() || var2.asl()) {
                     int var30 = var5.getPrecipitationHeight(var23, var22);
                     int var31 = var7 - var18;
                     int var32 = var7 + var18;
                     if (var31 < var30) {
                        var31 = var30;
                     }

                     if (var32 < var30) {
                        var32 = var30;
                     }

                     int var33 = var30;
                     if (var30 < var17) {
                        var33 = var17;
                     }

                     if (var31 != var32 || var2.asl()) {
                        aCN var34 = var2.ask();
                        float var35 = var34.bqZ();
                        float var36 = var34.bra();
                        float var37 = var34.brb();
                        if (var34.brj()) {
                           var35 = (net.badlion.clientcommon.util.W.getChromaColor(var34.brd(), var23, var22) >> 16 & 0xFF) / 255.0F;
                           var36 = (net.badlion.clientcommon.util.W.getChromaColor(var34.brd(), var22, var23) >> 8 & 0xFF) / 255.0F;
                           var37 = (net.badlion.clientcommon.util.W.getChromaColor(var34.brd(), var23, var22) & 0xFF) / 255.0F;
                        }

                        this.j.setSeed(var23 * var23 * 3121 + var23 * 45238971 ^ var22 * var22 * 418711 + var22 * 13761);
                        var21.c(var23, var31, var22);
                        float var38 = var29.a(var21);
                        if ((var2.aso() || !(var5.v().a(var38, var30) >= 0.15F)) && !var2.asn()) {
                           if (var19 != 1) {
                              if (var19 >= 0) {
                                 var9.b();
                              }

                              var19 = 1;
                              this.h.P().a(g);
                              var10.a(7, bms.d);
                           }

                           double var54 = ((this.m & 511) + var1) / 512.0F;
                           double var55 = this.j.nextDouble() + var20 * 0.01 * (float)this.j.nextGaussian();
                           double var56 = this.j.nextDouble() + var20 * (float)this.j.nextGaussian() * 0.001;
                           double var57 = var23 + 0.5F - var4.s;
                           double var59 = var22 + 0.5F - var4.u;
                           float var60 = ns.a(var57 * var57 + var59 * var59) / var18;
                           float var50 = ((1.0F - var60 * var60) * 0.3F + 0.5F) * var3;
                           var21.c(var23, var33, var22);
                           int var51 = (var5.b(var21, 0) * 3 + 15728880) / 4;
                           int var52 = var51 >> 16 & 65535;
                           int var53 = var51 & 65535;
                           var50 *= var34.getAlpha();
                           var10.b(var23 - var25 + 0.5, (double)var31, var22 - var27 + 0.5)
                              .a(0.0 + var55, var31 * 0.25 + var54 + var56)
                              .a(var35, var36, var37, var50)
                              .a(var52, var53)
                              .d();
                           var10.b(var23 + var25 + 0.5, (double)var31, var22 + var27 + 0.5)
                              .a(1.0 + var55, var31 * 0.25 + var54 + var56)
                              .a(var35, var36, var37, var50)
                              .a(var52, var53)
                              .d();
                           var10.b(var23 + var25 + 0.5, (double)var32, var22 + var27 + 0.5)
                              .a(1.0 + var55, var32 * 0.25 + var54 + var56)
                              .a(var35, var36, var37, var50)
                              .a(var52, var53)
                              .d();
                           var10.b(var23 - var25 + 0.5, (double)var32, var22 - var27 + 0.5)
                              .a(0.0 + var55, var32 * 0.25 + var54 + var56)
                              .a(var35, var36, var37, var50)
                              .a(var52, var53)
                              .d();
                        } else {
                           if (var19 != 0) {
                              if (var19 >= 0) {
                                 var9.b();
                              }

                              var19 = 0;
                              this.h.P().a(f);
                              var10.a(7, bms.d);
                           }

                           double var39 = ((double)(this.m + var23 * var23 * 3121 + var23 * 45238971 + var22 * var22 * 418711 + var22 * 13761 & 31) + var1)
                              / 32.0
                              * (3.0 + this.j.nextDouble());
                           double var41 = var23 + 0.5F - var4.s;
                           double var43 = var22 + 0.5F - var4.u;
                           float var45 = ns.a(var41 * var41 + var43 * var43) / var18;
                           float var46 = ((1.0F - var45 * var45) * 0.5F + 0.5F) * var3;
                           var21.c(var23, var33, var22);
                           int var47 = var5.b(var21, 0);
                           int var48 = var47 >> 16 & 65535;
                           int var49 = var47 & 65535;
                           var46 *= var34.getAlpha();
                           var10.b(var23 - var25 + 0.5, (double)var31, var22 - var27 + 0.5)
                              .a(0.0, var31 * 0.25 + var39)
                              .a(var35, var36, var37, var46)
                              .a(var48, var49)
                              .d();
                           var10.b(var23 + var25 + 0.5, (double)var31, var22 + var27 + 0.5)
                              .a(1.0, var31 * 0.25 + var39)
                              .a(var35, var36, var37, var46)
                              .a(var48, var49)
                              .d();
                           var10.b(var23 + var25 + 0.5, (double)var32, var22 + var27 + 0.5)
                              .a(1.0, var32 * 0.25 + var39)
                              .a(var35, var36, var37, var46)
                              .a(var48, var49)
                              .d();
                           var10.b(var23 - var25 + 0.5, (double)var32, var22 - var27 + 0.5)
                              .a(0.0, var32 * 0.25 + var39)
                              .a(var35, var36, var37, var46)
                              .a(var48, var49)
                              .d();
                        }
                     }
                  }
               }
            }

            if (var19 >= 0) {
               var9.b();
            }

            var10.c(0.0, 0.0, 0.0);
            bfl.o();
            bfl.k();
            bfl.a(516, 0.1F);
            this.h();
         }
      }
   }

   public void j() {
      avr var1 = new avr(this.h);
      bfl.m(256);
      bfl.n(5889);
      bfl.D();
      bfl.a(0.0, var1.c(), var1.d(), 0.0, 1000.0, 3000.0);
      bfl.n(5888);
      bfl.D();
      bfl.b(0.0F, 0.0F, -2000.0F);
   }

   private void i(float var1) {
      bdb var2 = this.h.f;
      pk var3 = this.h.ac();
      float var4 = 0.25F + 0.75F * this.h.t.c / 32.0F;
      var4 = 1.0F - (float)Math.pow(var4, 0.25);
      aui var5 = this.getSkyColor(var2, var3, var1);
      float var6 = (float)var5.a;
      float var7 = (float)var5.b;
      float var8 = (float)var5.c;
      aui var9 = this.getFogColor(var1);
      this.Q = (float)var9.a;
      this.R = (float)var9.b;
      this.S = (float)var9.c;
      if (aK.bew().bev()) {
         bfl.a(this.Q, this.R, this.S, 0.0F);
      } else {
         abS var10 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
         if ((!var10.isEnabled() || var10.ash() == abS.a.REGULAR) && this.h.t.c >= 4) {
            double var11 = -1.0;
            aui var13 = ns.a(var2.d(var1)) > 0.0F ? new aui(var11, 0.0, 0.0) : new aui(1.0, 0.0, 0.0);
            float var14 = (float)var3.d(var1).b(var13);
            if (var14 < 0.0F) {
               var14 = 0.0F;
            }

            if (var14 > 0.0F) {
               float[] var15 = var2.t.a(var2.c(var1), var1);
               if (var15 != null) {
                  var14 *= var15[3];
                  this.Q = this.Q * (1.0F - var14) + var15[0] * var14;
                  this.R = this.R * (1.0F - var14) + var15[1] * var14;
                  this.S = this.S * (1.0F - var14) + var15[2] * var14;
               }
            }
         }

         this.Q = this.Q + (var6 - this.Q) * var4;
         this.R = this.R + (var7 - this.R) * var4;
         this.S = this.S + (var8 - this.S) * var4;
         float var21 = var2.j(var1);
         if (var21 > 0.0F) {
            float var12 = 1.0F - var21 * 0.5F;
            float var23 = 1.0F - var21 * 0.4F;
            this.Q *= var12;
            this.R *= var12;
            this.S *= var23;
         }

         float var22 = var2.h(var1);
         if (var22 > 0.0F) {
            float var24 = 1.0F - var22 * 0.5F;
            this.Q *= var24;
            this.R *= var24;
            this.S *= var24;
         }

         afh var25 = auz.a(this.h.f, var3, var1);
         if (this.B) {
            aui var27 = var2.e(var1);
            this.Q = (float)var27.a;
            this.R = (float)var27.b;
            this.S = (float)var27.c;
         } else if (var25.t() == arm.h) {
            float var28 = ack.a(var3) * 0.2F;
            if (var3 instanceof pr && ((pr)var3).a(pe.o)) {
               var28 = var28 * 0.3F + 0.6F;
            }

            this.Q = 0.02F + var28;
            this.R = 0.02F + var28;
            this.S = 0.2F + var28;
         } else if (var25.t() == arm.i) {
            this.Q = 0.6F;
            this.R = 0.1F;
            this.S = 0.0F;
         }

         float var29 = this.T + (this.U - this.T) * var1;
         this.Q *= var29;
         this.R *= var29;
         this.S *= var29;
         double var30 = (var3.Q + (var3.t - var3.Q) * var1) * var2.t.j();
         if (var3 instanceof pr && ((pr)var3).a(pe.q)) {
            int var17 = ((pr)var3).b(pe.q).b();
            if (var17 < 20) {
               var30 *= 1.0F - var17 / 20.0F;
            } else {
               var30 = 0.0;
            }
         }

         if (var30 < 1.0) {
            if (var30 < 0.0) {
               var30 = 0.0;
            }

            var30 *= var30;
            this.Q = (float)(this.Q * var30);
            this.R = (float)(this.R * var30);
            this.S = (float)(this.S * var30);
         }

         if (this.z > 0.0F) {
            float var32 = this.A + (this.z - this.A) * var1;
            this.Q = this.Q * (1.0F - var32) + this.Q * 0.7F * var32;
            this.R = this.R * (1.0F - var32) + this.R * 0.6F * var32;
            this.S = this.S * (1.0F - var32) + this.S * 0.6F * var32;
         }

         if (var3 instanceof pr && ((pr)var3).a(pe.r)) {
            float var33 = this.a((pr)var3, var1);
            float var18 = 1.0F / this.Q;
            if (var18 > 1.0F / this.R) {
               var18 = 1.0F / this.R;
            }

            if (var18 > 1.0F / this.S) {
               var18 = 1.0F / this.S;
            }

            this.Q = this.Q * (1.0F - var33) + this.Q * var18 * var33;
            this.R = this.R * (1.0F - var33) + this.R * var18 * var33;
            this.S = this.S * (1.0F - var33) + this.S * var18 * var33;
         }

         if (this.h.t.e) {
            float var34 = (this.Q * 30.0F + this.R * 59.0F + this.S * 11.0F) / 100.0F;
            float var35 = (this.Q * 30.0F + this.R * 70.0F) / 100.0F;
            float var19 = (this.Q * 30.0F + this.S * 70.0F) / 100.0F;
            this.Q = var34;
            this.R = var35;
            this.S = var19;
         }

         bfl.a(this.Q, this.R, this.S, 0.0F);
      }
   }

   private void a(int var1, float var2) {
      this.fogNormal = false;
      pk var3 = this.h.ac();
      boolean var4 = false;
      if (var3 instanceof wn) {
         var4 = ((wn)var3).bA.d;
      }

      VQ.y(this.Q, this.R, this.S, 1.0F);
      GL11.glFog(2918, this.a(this.Q, this.R, this.S, 1.0F));
      GL11.glNormal3f(0.0F, -1.0F, 0.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      afh var5 = auz.a(this.h.f, var3, var2);
      if (var3 instanceof pr && ((pr)var3).a(pe.q)) {
         float var10 = 5.0F;
         int var7 = ((pr)var3).b(pe.q).b();
         if (var7 < 20) {
            var10 = 5.0F + (this.k - 5.0F) * (1.0F - var7 / 20.0F);
         }

         bfl.d(9729);
         if (var1 == -1) {
            bfl.b(0.0F);
            bfl.c(var10 * 0.8F);
         } else {
            bfl.b(var10 * 0.25F);
            bfl.c(var10);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance) {
            GL11.glFogi(34138, 34139);
         }
      } else if (this.B) {
         bfl.d(2048);
         bfl.a(0.1F);
      } else if (var5.t() == arm.h) {
         Wrapper.getInstance().getActiveModProfile().getClearWater().setupWaterFog(var3);
      } else if (var5.t() == arm.i) {
         bfl.d(2048);
         bfl.a(2.0F);
      } else {
         this.fogNormal = true;
         float var6 = this.k;
         var6 = aK.bew().dr(var6);
         bfl.d(9729);
         if (var1 == -1) {
            bfl.b(0.0F);
            bfl.c(var6);
         } else {
            bfl.b(aK.bew().dq(var6 * 0.75F));
            bfl.c(var6);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance) {
            GL11.glFogi(34138, 34139);
         }

         if (this.h.f.t.b((int)var3.s, (int)var3.u)) {
            bfl.b(aK.bew().ds(var6));
            bfl.c(aK.bew().dt(Math.min(var6, 192.0F)));
         }
      }

      bfl.g();
      bfl.m();
      bfl.a(1028, 4608);
   }

   private FloatBuffer a(float var1, float var2, float var3, float var4) {
      ((Buffer)this.P).clear();
      this.P.put(var1).put(var2).put(var3).put(var4);
      ((Buffer)this.P).flip();
      return this.P;
   }

   public avq k() {
      return this.l;
   }

   private aui getFogColor(float var1) {
      aCN var2 = aK.bew().beu();
      if (var2 != null) {
         return new aui(var2.bqZ(), var2.bra(), var2.brb());
      } else {
         abS var3 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
         bdb var4 = this.h.f;
         if (var3.isEnabled() && var4.t.q() == 0) {
            if (var3.ash() == abS.a.NETHER) {
               return WORLD_PROVIDER_HELL.b(var4.c(var1), var1);
            } else if (var3.ash() == abS.a.REGULAR) {
               return WORLD_PROVIDER_OVERWORLD.b(var4.c(var1), var1);
            } else {
               return var3.ash() == abS.a.END ? WORLD_PROVIDER_END.b(var4.c(var1), var1) : var4.f(var1);
            }
         } else {
            return var4.f(var1);
         }
      }
   }

   private aui getSkyColor(adm var1, pk var2, float var3) {
      abS var4 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
      if (var4.isEnabled() && var1.t.q() == 0) {
         return var4.ash() == abS.a.NETHER ? new aui(0.0, 0.0, 0.0) : var1.a(var2, var3);
      } else {
         return var1.a(var2, var3);
      }
   }
}
