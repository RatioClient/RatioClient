package mc;
import mc.cj.a;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import net.badlion.a.MA;
import net.badlion.a.MC;
import net.badlion.a.NA;
import net.badlion.a.UI;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.aOp;
import net.badlion.a.aOq;
import net.badlion.a.aOr;
import net.badlion.a.aOs;
import net.badlion.a.aOt;
import net.badlion.a.aOu;
import net.badlion.a.aOx;
import net.badlion.a.aQu;
import net.badlion.a.cK;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.ao;
import net.badlion.clientcommon.util.aq;
import net.badlion.clientcommon.util.bK;
import net.badlion.clientcommon.util.bS;
import net.minecraft.server.MinecraftServer;

public abstract class pk implements m {
   private static final aug a = new aug(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   private static int b;
   private int c;
   public double j;
   public boolean k;
   public pk l;
   public pk m;
   public boolean n;
   public adm o;
   public double p;
   public double q;
   public double r;
   public double s;
   public double t;
   public double u;
   public double v;
   public double w;
   public double x;
   public float y;
   public float z;
   public float A;
   public float B;
   public aug f;
   public boolean C;
   public boolean D;
   public boolean E;
   public boolean F;
   public boolean G;
   protected boolean H;
   private boolean g;
   public boolean I;
   public float J;
   public float K;
   public float L;
   public float M;
   public float N;
   public float O;
   private int h;
   public double P;
   public double Q;
   public double R;
   public float S;
   public boolean T;
   public float U;
   protected Random V;
   public int W;
   public int X;
   private int i;
   protected boolean Y;
   public int Z;
   protected boolean aa;
   protected boolean ab;
   protected pz ac;
   private double ar;
   private double as;
   public boolean ad;
   public int ae;
   public int af;
   public int ag;
   public int bW;
   public int bX;
   public int bY;
   public boolean ah;
   public boolean ai;
   public int aj;
   protected boolean ak;
   protected int al;
   public int am;
   protected cj an;
   protected aui ao;
   protected cq ap;
   private boolean at;
   protected UUID aq;
   private final n au;
   private UI badlionEntity;
   public final NA nameTagHolder = new NA();
   private Boolean visible = null;
   public eu cachedName;
   public String cachedFormattedName;
   public aCN nametagTextColor = null;
   public biv<?> render;
   private final a mutablePos = new a();
   private final aug boundingBoxMirror = a.copy();
   public final bS<eu> renderNameCache = new bS<>();
   public final ao<eu> rewriteCache = (ao<eu>)(ao)cK.eP();
   private final aui lookVec = new aui(0.0, 0.0, 0.0);
   private final aui positionVec = new aui(0.0, 0.0, 0.0);
   protected String uuidAsString;
   protected ew hoverEvent;
   public MC renderInstance;
   public boolean inFrustum;
   public bK cullingQuery;
   private MA<Float> lightCacheBrightness;
   private MA<Integer> lightCacheBrightnessRender;

   public int F() {
      return this.c;
   }

   public void d(int var1) {
      this.c = var1;
   }

   public void G() {
      this.J();
   }

   public pk(adm var1) {
      this.c = b++;
      this.j = 1.0;
      this.f = a.copy();
      this.J = 0.6F;
      this.K = 1.8F;
      this.h = 1;
      this.V = new Random();
      this.X = 1;
      this.aa = true;
      this.aq = ns.a(this.V);
      this.au = new n();
      this.o = var1;
      this.b(0.0, 0.0, 0.0);
      if (var1 != null) {
         this.am = var1.t.q();
      }

      this.ac = new pz(this);
      this.ac.a(0, Byte.valueOf((byte)0));
      this.ac.a(1, Short.valueOf((short)300));
      this.ac.a(3, Byte.valueOf((byte)0));
      this.ac.a(2, "");
      this.ac.a(4, Byte.valueOf((byte)0));
      this.h();
   }

   protected abstract void h();

   public pz H() {
      return this.ac;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof pk ? ((pk)var1).c == this.c : false;
   }

   @Override
   public int hashCode() {
      return this.c;
   }

   protected void I() {
      if (this.o != null) {
         while (true) {
            if (this.t > 0.0 && this.t < 256.0) {
               this.b(this.s, this.t, this.u);
               if (this.o.hasCollidingBoundingBoxes(this, this.aR())) {
                  this.t++;
                  continue;
               }
            }

            this.v = this.w = this.x = 0.0;
            this.z = 0.0F;
            break;
         }
      }
   }

   public void J() {
      this.I = true;
   }

   protected void a(float var1, float var2) {
      if (var1 != this.J || var2 != this.K) {
         float var3 = this.J;
         this.J = var1;
         this.K = var2;
         aug var4 = this.aR();
         var4.set(var4.a, var4.b, var4.c, var4.a + this.J, var4.b + this.K, var4.c + this.J);
         if (this.J > var3 && !this.aa && !this.o.D) {
            this.d(var3 - this.J, 0.0, var3 - this.J);
         }
      }
   }

   protected void b(float var1, float var2) {
      this.y = var1 % 360.0F;
      this.z = var2 % 360.0F;
   }

   public void b(double var1, double var3, double var5) {
      this.s = var1;
      this.t = var3;
      this.u = var5;
      float var7 = this.J / 2.0F;
      float var8 = this.K;
      this.aR().set(var1 - var7, var3, var5 - var7, var1 + var7, var3 + var8, var5 + var7);
   }

   public void c(float var1, float var2) {
      float var3 = this.z;
      float var4 = this.y;
      this.y = (float)(this.y + var1 * 0.15);
      this.z = (float)(this.z - var2 * 0.15);
      this.z = ns.a(this.z, -90.0F, 90.0F);
      this.B = this.B + (this.z - var3);
      this.A = this.A + (this.y - var4);
   }

   public void t_() {
      this.K();
   }

   public void K() {
      this.o.B.a("entityBaseTick");
      if (this.m != null && this.m.I) {
         this.m = null;
      }

      this.L = this.M;
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      this.B = this.z;
      this.A = this.y;
      if (!this.o.D && this.o instanceof le) {
         this.o.B.a("portal");
         MinecraftServer var1 = ((le)this.o).r();
         int var2 = this.L();
         if (this.ak) {
            if (var1.C()) {
               if (this.m == null && this.al++ >= var2) {
                  this.al = var2;
                  this.aj = this.aq();
                  byte var3;
                  if (this.o.t.q() == -1) {
                     var3 = 0;
                  } else {
                     var3 = -1;
                  }

                  this.c((int)var3);
               }

               this.ak = false;
            }
         } else {
            if (this.al > 0) {
               this.al -= 4;
            }

            if (this.al < 0) {
               this.al = 0;
            }
         }

         if (this.aj > 0) {
            this.aj--;
         }

         this.o.B.b();
      }

      this.Y();
      this.W();
      if (this.o.D) {
         this.i = 0;
      } else if (this.i > 0) {
         if (this.ab) {
            this.i -= 4;
            if (this.i < 0) {
               this.i = 0;
            }
         } else {
            if (this.i % 20 == 0) {
               this.a(ow.c, 1.0F);
            }

            this.i--;
         }
      }

      if (this.ab()) {
         this.M();
         this.O *= 0.5F;
      }

      if (this.t < -64.0) {
         this.O();
      }

      if (!this.o.D) {
         this.b(0, this.i > 0);
      }

      this.aa = false;
      this.o.B.b();
   }

   public int L() {
      return 0;
   }

   protected void M() {
      if (!this.ab) {
         this.a(ow.d, 4.0F);
         this.e(15);
      }
   }

   public void e(int var1) {
      int var2 = var1 * 20;
      var2 = acr.a(this, var2);
      if (this.i < var2) {
         this.i = var2;
      }
   }

   public void N() {
      this.i = 0;
   }

   protected void O() {
      this.J();
   }

   public boolean c(double var1, double var3, double var5) {
      aug var7 = this.getBoundingBoxMirror().offsetThis(var1, var3, var5);
      return this.b(var7);
   }

   private boolean b(aug var1) {
      return !this.o.hasCollidingBoundingBoxes(this, var1) && !this.o.d(var1);
   }

   public void d(double var1, double var3, double var5) {
      if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getOptimizedEntityMovement().isTrue() && this.o.D && net.badlion.a.n.v(this)) {
         db.jO.a(var1, var3, var5, new net.badlion.a.n(this));
      } else {
         if (this.T) {
            this.aR().offsetThis(var1, var3, var5);
            this.m();
         } else {
            this.o.B.a("move");
            double var7 = this.s;
            double var9 = this.t;
            double var11 = this.u;
            if (this.H) {
               this.H = false;
               var1 *= 0.25;
               var3 *= 0.05F;
               var5 *= 0.25;
               this.v = 0.0;
               this.w = 0.0;
               this.x = 0.0;
            }

            double var13 = var1;
            double var15 = var3;
            double var17 = var5;
            boolean var19 = this.C && this.av() && this instanceof wn;
            if (var19) {
               double var20;
               for (var20 = 0.05; var1 != 0.0 && !this.o.hasCollidingBoundingBoxes(this, this.getBoundingBoxMirror().offsetThis(var1, -1.0, 0.0)); var13 = var1) {
                  if (var1 < var20 && var1 >= -var20) {
                     var1 = 0.0;
                  } else if (var1 > 0.0) {
                     var1 -= var20;
                  } else {
                     var1 += var20;
                  }
               }

               for (; var5 != 0.0 && !this.o.hasCollidingBoundingBoxes(this, this.getBoundingBoxMirror().offsetThis(0.0, -1.0, var5)); var17 = var5) {
                  if (var5 < var20 && var5 >= -var20) {
                     var5 = 0.0;
                  } else if (var5 > 0.0) {
                     var5 -= var20;
                  } else {
                     var5 += var20;
                  }
               }

               for (;
                  var1 != 0.0 && var5 != 0.0 && !this.o.hasCollidingBoundingBoxes(this, this.getBoundingBoxMirror().offsetThis(var1, -1.0, var5));
                  var17 = var5
               ) {
                  if (var1 < var20 && var1 >= -var20) {
                     var1 = 0.0;
                  } else if (var1 > 0.0) {
                     var1 -= var20;
                  } else {
                     var1 += var20;
                  }

                  var13 = var1;
                  if (var5 < var20 && var5 >= -var20) {
                     var5 = 0.0;
                  } else if (var5 > 0.0) {
                     var5 -= var20;
                  } else {
                     var5 += var20;
                  }
               }
            }

            List var55 = this.o.a(this, this.getBoundingBoxMirror().addCoordThis(var1, var3, var5));
            aug var21 = this.aR();
            int var22 = 0;

            for (int var23 = var55.size(); var22 < var23; var22++) {
               aug var24 = (aug)var55.get(var22);
               var3 = var24.b(this.aR(), var3);
            }

            this.a(this.aR().c(0.0, var3, 0.0));
            boolean var56 = this.C || var15 != var3 && var15 < 0.0;
            int var57 = 0;

            for (int var61 = var55.size(); var57 < var61; var57++) {
               aug var25 = (aug)var55.get(var57);
               var1 = var25.a(this.aR(), var1);
            }

            this.aR().offsetThis(var1, 0.0, 0.0);
            var57 = 0;

            for (int var62 = var55.size(); var57 < var62; var57++) {
               aug var64 = (aug)var55.get(var57);
               var5 = var64.c(this.aR(), var5);
            }

            this.aR().offsetThis(0.0, 0.0, var5);
            if (this.S > 0.0F && var56 && (var13 != var1 || var17 != var5)) {
               double var59 = var1;
               double var65 = var3;
               double var27 = var5;
               aug var29 = this.aR();
               this.a(var21);
               var3 = this.S;
               List var30 = this.o.a(this, this.getBoundingBoxMirror().addCoordThis(var13, var3, var17));
               aug var31 = this.aR();
               aug var32 = var31.a(var13, 0.0, var17);
               double var33 = var3;
               int var35 = 0;

               for (int var36 = var30.size(); var35 < var36; var35++) {
                  aug var37 = (aug)var30.get(var35);
                  var33 = var37.b(var32, var33);
               }

               var31 = var31.c(0.0, var33, 0.0);
               double var77 = var13;
               int var78 = 0;

               for (int var38 = var30.size(); var78 < var38; var78++) {
                  aug var39 = (aug)var30.get(var78);
                  var77 = var39.a(var31, var77);
               }

               var31 = var31.offsetThis(var77, 0.0, 0.0);
               double var79 = var17;
               int var80 = 0;

               for (int var40 = var30.size(); var80 < var40; var80++) {
                  aug var41 = (aug)var30.get(var80);
                  var79 = var41.c(var31, var79);
               }

               var31 = var31.offsetThis(0.0, 0.0, var79);
               aug var81 = this.aR();
               double var85 = var3;
               int var42 = 0;

               for (int var43 = var30.size(); var42 < var43; var42++) {
                  aug var44 = (aug)var30.get(var42);
                  var85 = var44.b(var81, var85);
               }

               aug var82 = var81.c(0.0, var85, 0.0);
               double var86 = var13;
               int var87 = 0;

               for (int var45 = var30.size(); var87 < var45; var87++) {
                  aug var46 = (aug)var30.get(var87);
                  var86 = var46.a(var82, var86);
               }

               aug var83 = var82.offsetThis(var86, 0.0, 0.0);
               double var88 = var17;
               int var89 = 0;

               for (int var47 = var30.size(); var89 < var47; var89++) {
                  aug var48 = (aug)var30.get(var89);
                  var88 = var48.c(var83, var88);
               }

               aug var84 = var83.offsetThis(0.0, 0.0, var88);
               double var90 = var77 * var77 + var79 * var79;
               double var91 = var86 * var86 + var88 * var88;
               if (var90 > var91) {
                  var1 = var77;
                  var5 = var79;
                  var3 = -var33;
                  this.a(var31);
               } else {
                  var1 = var86;
                  var5 = var88;
                  var3 = -var85;
                  this.a(var84);
               }

               int var50 = 0;

               for (int var51 = var30.size(); var50 < var51; var50++) {
                  aug var52 = (aug)var30.get(var50);
                  var3 = var52.b(this.aR(), var3);
               }

               this.aR().offsetThis(0.0, var3, 0.0);
               if (var59 * var59 + var27 * var27 >= var1 * var1 + var5 * var5) {
                  var1 = var59;
                  var3 = var65;
                  var5 = var27;
                  this.a(var29);
               }
            }

            this.o.B.b();
            this.o.B.a("rest");
            this.m();
            this.D = var13 != var1 || var17 != var5;
            this.E = var15 != var3;
            this.C = this.E && var15 < 0.0;
            this.F = this.D || this.E;
            var57 = ns.c(this.s);
            int var63 = ns.c(this.t - 0.2F);
            int var66 = ns.c(this.u);
            afh var26 = this.o.getBlockState(var57, var63, var66).c();
            if (var26.t() == arm.a) {
               afh var67 = this.o.getBlockState(var57, var63 - 1, var66).c();
               if (var67 instanceof agt || var67 instanceof akl || var67 instanceof agu) {
                  var26 = var67;
                  var63--;
               }
            }

            a var68 = this.mutablePos;
            var68.c(var57, var63, var66);
            this.a(var3, this.C, var26, var68);
            if (var13 != var1) {
               this.v = 0.0;
            }

            if (var17 != var5) {
               this.x = 0.0;
            }

            if (var15 != var3) {
               var26.a(this.o, this);
            }

            if (this.s_() && !var19 && this.m == null) {
               double var28 = this.s - var7;
               double var71 = this.t - var9;
               double var76 = this.u - var11;
               if (var26 != afi.au) {
                  var71 = 0.0;
               }

               if (var26 != null && this.C) {
                  var26.a(this.o, var68, this);
               }

               this.M = (float)(this.M + ns.a(var28 * var28 + var76 * var76) * 0.6);
               this.N = (float)(this.N + ns.a(var28 * var28 + var71 * var71 + var76 * var76) * 0.6);
               if (this.executeServersideAction() && this.N > this.h && var26.t() != arm.a) {
                  this.h = (int)this.N + 1;
                  if (this.V()) {
                     float var34 = ns.a(this.v * this.v * 0.2F + this.w * this.w + this.x * this.x * 0.2F) * 0.35F;
                     if (var34 > 1.0F) {
                        var34 = 1.0F;
                     }

                     this.a(this.P(), var34, 1.0F + (this.V.nextFloat() - this.V.nextFloat()) * 0.4F);
                  }

                  this.a(var68, var26);
               }
            }

            try {
               this.Q();
            } catch (Throwable var53) {
               mc.b b = mc.b.a(var53, "Checking entity block collision");
               mc.c var72 = var70.a("Entity being checked for collision");
               this.a(var72);
               throw new mc.e(var70);
            }

            boolean var69 = this.U();
            if (this.o.e(this.getBoundingBoxMirror().contractThis(0.001, 0.001, 0.001))) {
               this.f(1);
               if (!var69) {
                  this.i++;
                  if (this.i == 0) {
                     this.e(8);
                  }
               }
            } else if (this.i <= 0) {
               this.i = -this.X;
            }

            if (var69 && this.i > 0) {
               if (this.executeServersideAction()) {
                  this.a("random.fizz", 0.7F, 1.6F + (this.V.nextFloat() - this.V.nextFloat()) * 0.4F);
               }

               this.i = -this.X;
            }

            this.o.B.b();
         }
      }
   }

   private void m() {
      this.s = (this.aR().a + this.aR().d) / 2.0;
      this.t = this.aR().b;
      this.u = (this.aR().c + this.aR().f) / 2.0;
   }

   public void badlionResetPositionToBB() {
      this.m();
   }

   protected String P() {
      return "game.neutral.swim";
   }

   protected void Q() {
      aug var1 = this.aR();
      int var2 = ns.c(var1.a + 0.001);
      int var3 = ns.c(var1.b + 0.001);
      int var4 = ns.c(var1.c + 0.001);
      int var5 = ns.c(var1.d - 0.001);
      int var6 = ns.c(var1.e - 0.001);
      int var7 = ns.c(var1.f - 0.001);
      if (this.o.D || this.o.a(var2, var3, var4, var5, var6, var7, true)) {
         a var8 = this.mutablePos;

         for (int var9 = var2; var9 <= var5; var9++) {
            for (int var10 = var3; var10 <= var6; var10++) {
               for (int var11 = var4; var11 <= var7; var11++) {
                  alz var12 = this.o.getBlockState(var9, var10, var11);
                  var8.c(var9, var10, var11);

                  try {
                     var12.c().a(this.o, var8, var12, this);
                  } catch (Throwable var16) {
                     mc.b b = mc.b.a(var16, "Colliding entity with block");
                     mc.c var15 = var14.a("Block being collided with");
                     mc.c.a(var15, var8, var12);
                     throw new mc.e(var14);
                  }
               }
            }
         }
      }
   }

   protected void a(cj var1, afh var2) {
      afh.b var3 = var2.H;
      if (this.o.p(var1.a()).c() == afi.aH) {
         var3 = afi.aH.H;
         this.a(var3.c(), var3.d() * 0.15F, var3.e());
      } else if (!var2.t().d()) {
         this.a(var3.c(), var3.d() * 0.15F, var3.e());
      }
   }

   public void a(String var1, float var2, float var3) {
      if (!this.R()) {
         this.o.a(this, var1, var2, var3);
      }
   }

   public boolean R() {
      return this.ac.a(4) == 1;
   }

   public void b(boolean var1) {
      this.ac.b(4, (byte)(var1 ? 1 : 0));
   }

   protected boolean s_() {
      return true;
   }

   protected void a(double var1, boolean var3, afh var4, cj var5) {
      if (var3) {
         if (this.O > 0.0F) {
            if (var4 != null) {
               var4.a(this.o, var5, this, this.O);
            } else {
               this.e(this.O, 1.0F);
            }

            this.O = 0.0F;
         }
      } else if (var1 < 0.0) {
         this.O = (float)(this.O - var1);
      }
   }

   public aug S() {
      return null;
   }

   protected void f(int var1) {
      if (!this.ab) {
         this.a(ow.a, (float)var1);
      }
   }

   public final boolean T() {
      return this.ab;
   }

   public void e(float var1, float var2) {
      if (this.l != null) {
         this.l.e(var1, var2);
      }
   }

   public boolean U() {
      if (this.Y) {
         return true;
      } else {
         int var1 = ns.c(this.s);
         int var2 = ns.c(this.u);
         double var3 = this.t;
         a var5 = this.mutablePos;
         return this.o.C(var5.c(var1, ns.c(var3), var2)) || this.o.C(var5.c(var1, ns.c(var3 + this.K), var2));
      }
   }

   public boolean V() {
      return this.Y;
   }

   public boolean W() {
      if (this.o.a(this.getBoundingBoxMirror().expandThis(0.0, -0.4F, 0.0).contractThis(0.001, 0.001, 0.001), arm.h, this)) {
         if (!this.Y && !this.aa) {
            this.X();
         }

         this.O = 0.0F;
         this.Y = true;
         this.i = 0;
      } else {
         this.Y = false;
      }

      return this.Y;
   }

   protected void X() {
      float var1 = ns.a(this.v * this.v * 0.2F + this.w * this.w + this.x * this.x * 0.2F) * 0.2F;
      if (var1 > 1.0F) {
         var1 = 1.0F;
      }

      this.a(this.aa(), var1, 1.0F + (this.V.nextFloat() - this.V.nextFloat()) * 0.4F);
      float var2 = ns.c(this.aR().b);

      for (int var3 = 0; var3 < 1.0F + this.J * 20.0F; var3++) {
         float var4 = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         float var5 = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         this.o.a(cy.e, this.s + var4, var2 + 1.0F, this.u + var5, this.v, this.w - this.V.nextFloat() * 0.2F, this.x);
      }

      for (int var6 = 0; var6 < 1.0F + this.J * 20.0F; var6++) {
         float var7 = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         float var8 = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         this.o.a(cy.f, this.s + var7, var2 + 1.0F, this.u + var8, this.v, this.w, this.x);
      }
   }

   public void Y() {
      if (this.aw() && !this.V()) {
         this.Z();
      }
   }

   protected void Z() {
      int var1 = ns.c(this.s);
      int var2 = ns.c(this.t - 0.2F);
      int var3 = ns.c(this.u);
      alz var4 = this.o.getBlockState(var1, var2, var3);
      afh var5 = var4.c();
      if (var5.b() != -1) {
         this.o
            .a(
               cy.L,
               this.s + (this.V.nextFloat() - 0.5) * this.J,
               this.aR().b + 0.1,
               this.u + (this.V.nextFloat() - 0.5) * this.J,
               -this.v * 4.0,
               1.5,
               -this.x * 4.0,
               afh.f(var4)
            );
      }
   }

   protected String aa() {
      return "game.neutral.swim.splash";
   }

   public boolean a(arm var1) {
      double var2 = this.t + this.aS();
      int var4 = ns.c(var2);
      alz var5 = this.o.getBlockState(ns.c(this.s), var4, ns.c(this.u));
      afh var6 = var5.c();
      if (var6.t() == var1) {
         float var7 = ahv.b(var5.c().c(var5)) - 0.11111111F;
         float var8 = var4 + 1 - var7;
         boolean var9 = var2 < var8;
         return !var9 && this instanceof wn ? false : var9;
      } else {
         return false;
      }
   }

   public boolean ab() {
      return this.o.a(this.getBoundingBoxMirror().expandThis(-0.1F, -0.4F, -0.1F), arm.i);
   }

   public void a(float var1, float var2, float var3) {
      float var4 = var1 * var1 + var2 * var2;
      if (var4 >= 1.0E-4F) {
         var4 = ns.c(var4);
         if (var4 < 1.0F) {
            var4 = 1.0F;
         }

         var4 = var3 / var4;
         var1 *= var4;
         var2 *= var4;
         float var5 = ns.a(this.y * (float) Math.PI / 180.0F);
         float var6 = ns.b(this.y * (float) Math.PI / 180.0F);
         this.v += var1 * var6 - var2 * var5;
         this.x += var2 * var6 + var1 * var5;
      }
   }

   public int b(float var1) {
      if (this instanceof beb && Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisableParticleLighting().booleanValue()) {
         return 15728880;
      } else if (Wrapper.getInstance().getActiveModProfile().getFullbright().useFullbright()) {
         return 15728880;
      } else {
         int var2 = ns.c(this.s);
         int var3 = ns.c(this.t + this.aS());
         int var4 = ns.c(this.u);
         if (this.lightCacheBrightnessRender != null) {
            if (!this.lightCacheBrightnessRender.G(var2, var3, var4)) {
               return this.lightCacheBrightnessRender.Or();
            }

            int var5 = this.o.isBlockLoaded(var2, var3, var4) ? this.o.getCombinedLight(var2, var3, var4, 0) : 0;
            this.lightCacheBrightnessRender.b(var2, var3, var4, var5);
         }

         int var6 = this.o.isBlockLoaded(var2, var3, var4) ? this.o.getCombinedLight(var2, var3, var4, 0) : 0;
         if (this.lightCacheBrightnessRender == null) {
            this.lightCacheBrightnessRender = new MA<>(var2, var3, var4, var6);
         }

         return var6;
      }
   }

   public float c(float var1) {
      int var2 = ns.c(this.s);
      int var3 = ns.c(this.t + this.aS());
      int var4 = ns.c(this.u);
      if (this.lightCacheBrightness != null) {
         if (!this.lightCacheBrightness.G(var2, var3, var4)) {
            return this.lightCacheBrightness.Or();
         }

         float var5 = this.o.isBlockLoaded(var2, var3, var4) ? this.o.getLightBrightness(var2, var3, var4) : 0.0F;
         this.lightCacheBrightness.b(var2, var3, var4, var5);
      }

      float var6 = this.o.isBlockLoaded(var2, var3, var4) ? this.o.getLightBrightness(var2, var3, var4) : 0.0F;
      if (this.lightCacheBrightness == null) {
         this.lightCacheBrightness = new MA<>(var2, var3, var4, var6);
      }

      return var6;
   }

   public void a(adm var1) {
      this.o = var1;
   }

   public void a(double var1, double var3, double var5, float var7, float var8) {
      this.p = this.s = var1;
      this.q = this.t = var3;
      this.r = this.u = var5;
      this.A = this.y = var7;
      this.B = this.z = var8;
      double var9 = this.A - var7;
      if (var9 < -180.0) {
         this.A += 360.0F;
      }

      if (var9 >= 180.0) {
         this.A -= 360.0F;
      }

      this.b(this.s, this.t, this.u);
      this.b(var7, var8);
   }

   public void a(cj var1, float var2, float var3) {
      this.b(var1.n() + 0.5, var1.o(), var1.p() + 0.5, var2, var3);
   }

   public void b(double var1, double var3, double var5, float var7, float var8) {
      this.P = this.p = this.s = var1;
      this.Q = this.q = this.t = var3;
      this.R = this.r = this.u = var5;
      this.y = var7;
      this.z = var8;
      this.b(this.s, this.t, this.u);
   }

   public float g(pk var1) {
      float var2 = (float)(this.s - var1.s);
      float var3 = (float)(this.t - var1.t);
      float var4 = (float)(this.u - var1.u);
      return ns.c(var2 * var2 + var3 * var3 + var4 * var4);
   }

   public double e(double var1, double var3, double var5) {
      double var7 = this.s - var1;
      double var9 = this.t - var3;
      double var11 = this.u - var5;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public double b(cj var1) {
      return var1.c(this.s, this.t, this.u);
   }

   public double c(cj var1) {
      return var1.d(this.s, this.t, this.u);
   }

   public double f(double var1, double var3, double var5) {
      double var7 = this.s - var1;
      double var9 = this.t - var3;
      double var11 = this.u - var5;
      return ns.a(var7 * var7 + var9 * var9 + var11 * var11);
   }

   public double h(pk var1) {
      double var2 = this.s - var1.s;
      double var4 = this.t - var1.t;
      double var6 = this.u - var1.u;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public void d(wn var1) {
   }

   public void i(pk var1) {
      if (var1.l != this && var1.m != this && !var1.T && !this.T) {
         double var2 = var1.s - this.s;
         double var4 = var1.u - this.u;
         double var6 = ns.a(var2, var4);
         if (var6 >= 0.01F) {
            var6 = ns.a(var6);
            var2 /= var6;
            var4 /= var6;
            double var8 = 1.0 / var6;
            if (var8 > 1.0) {
               var8 = 1.0;
            }

            var2 *= var8;
            var4 *= var8;
            var2 *= 0.05F;
            var4 *= 0.05F;
            var2 *= 1.0F - this.U;
            var4 *= 1.0F - this.U;
            if (this.l == null) {
               this.g(-var2, 0.0, -var4);
            }

            if (var1.l == null) {
               var1.g(var2, 0.0, var4);
            }
         }
      }
   }

   public void g(double var1, double var3, double var5) {
      this.v += var1;
      this.w += var3;
      this.x += var5;
      this.ai = true;
   }

   protected void ac() {
      this.G = true;
   }

   public boolean a(ow var1, float var2) {
      if (this.b(var1)) {
         return false;
      } else {
         this.ac();
         return false;
      }
   }

   public aui d(float var1) {
      if (var1 == 1.0F) {
         return this.f(this.z, this.y);
      } else {
         float var2 = this.B + (this.z - this.B) * var1;
         float var3 = this.A + (this.y - this.A) * var1;
         return this.f(var2, var3);
      }
   }

   protected final aui f(float var1, float var2) {
      float var3 = ns.b(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var4 = ns.a(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = -ns.b(-var1 * (float) (Math.PI / 180.0));
      float var6 = ns.a(-var1 * (float) (Math.PI / 180.0));
      aui var7 = this.lookVec;
      var7.a = var4 * var5;
      var7.b = var6;
      var7.c = var3 * var5;
      return var7;
   }

   public aui e(float var1) {
      if (var1 == 1.0F) {
         return this.positionVec.set(this.s, this.t + this.aS(), this.u);
      } else {
         double var2 = this.p + (this.s - this.p) * var1;
         double var4 = this.q + (this.t - this.q) * var1 + this.aS();
         double var6 = this.r + (this.u - this.r) * var1;
         return this.positionVec.set(var2, var4, var6);
      }
   }

   public auh a(double var1, float var3) {
      aui var4 = this.e(var3);
      aui var5 = this.d(var3);
      aui var6 = var4.b(var5.a * var1, var5.b * var1, var5.c * var1);
      return this.o.a(var4, var6, false, false, true);
   }

   public boolean ad() {
      return false;
   }

   public boolean ae() {
      return false;
   }

   public void b(pk var1, int var2) {
   }

   public boolean h(double var1, double var3, double var5) {
      double var7 = this.s - var1;
      double var9 = this.t - var3;
      double var11 = this.u - var5;
      double var13 = var7 * var7 + var9 * var9 + var11 * var11;
      return this.a(var13);
   }

   public boolean a(double var1) {
      double var3 = this.aR().a();
      if (Double.isNaN(var3)) {
         var3 = 1.0;
      }

      var3 = var3 * 64.0 * this.j * net.badlion.clientcommon.util.aq.aj(this.getBadlionEntity());
      return var1 < var3 * var3;
   }

   public boolean c(dn var1) {
      String var2 = this.ag();
      if (!this.I && var2 != null) {
         var1.a("id", var2);
         this.e(var1);
         return true;
      } else {
         return false;
      }
   }

   public boolean d(dn var1) {
      String var2 = this.ag();
      if (!this.I && var2 != null && this.l == null) {
         var1.a("id", var2);
         this.e(var1);
         return true;
      } else {
         return false;
      }
   }

   public void e(dn var1) {
      try {
         var1.a("Pos", this.a(new double[]{this.s, this.t, this.u}));
         var1.a("Motion", this.a(new double[]{this.v, this.w, this.x}));
         var1.a("Rotation", this.a(new float[]{this.y, this.z}));
         var1.a("FallDistance", this.O);
         var1.a("Fire", (short)this.i);
         var1.a("Air", (short)this.az());
         var1.a("OnGround", this.C);
         var1.a("Dimension", this.am);
         var1.a("Invulnerable", this.at);
         var1.a("PortalCooldown", this.aj);
         var1.a("UUIDMost", this.aK().getMostSignificantBits());
         var1.a("UUIDLeast", this.aK().getLeastSignificantBits());
         if (this.aM() != null && this.aM().length() > 0) {
            var1.a("CustomName", this.aM());
            var1.a("CustomNameVisible", this.aN());
         }

         this.au.b(var1);
         if (this.R()) {
            var1.a("Silent", this.R());
         }

         this.b(var1);
         if (this.m != null) {
            dn var2 = new dn();
            if (this.m.c(var2)) {
               var1.a("Riding", var2);
            }
         }
      } catch (Throwable var5) {
         mc.b b = mc.b.a(var5, "Saving entity NBT");
         mc.c var4 = var3.a("Entity being saved");
         this.a(var4);
         throw new mc.e(var3);
      }
   }

   public void f(dn var1) {
      try {
         du var2 = var1.c("Pos", 6);
         du var6 = var1.c("Motion", 6);
         du var7 = var1.c("Rotation", 5);
         this.v = var6.d(0);
         this.w = var6.d(1);
         this.x = var6.d(2);
         if (Math.abs(this.v) > 10.0) {
            this.v = 0.0;
         }

         if (Math.abs(this.w) > 10.0) {
            this.w = 0.0;
         }

         if (Math.abs(this.x) > 10.0) {
            this.x = 0.0;
         }

         this.p = this.P = this.s = var2.d(0);
         this.q = this.Q = this.t = var2.d(1);
         this.r = this.R = this.u = var2.d(2);
         this.A = this.y = var7.e(0);
         this.B = this.z = var7.e(1);
         this.f(this.y);
         this.g(this.y);
         this.O = var1.h("FallDistance");
         this.i = var1.e("Fire");
         this.h(var1.e("Air"));
         this.C = var1.n("OnGround");
         this.am = var1.f("Dimension");
         this.at = var1.n("Invulnerable");
         this.aj = var1.f("PortalCooldown");
         if (var1.b("UUIDMost", 4) && var1.b("UUIDLeast", 4)) {
            this.aq = new UUID(var1.g("UUIDMost"), var1.g("UUIDLeast"));
         } else if (var1.b("UUID", 8)) {
            this.aq = UUID.fromString(var1.j("UUID"));
         }

         this.uuidAsString = null;
         this.b(this.s, this.t, this.u);
         this.b(this.y, this.z);
         if (var1.b("CustomName", 8) && var1.j("CustomName").length() > 0) {
            this.a(var1.j("CustomName"));
         }

         this.g(var1.n("CustomNameVisible"));
         this.au.a(var1);
         this.b(var1.n("Silent"));
         this.a(var1);
         if (this.af()) {
            this.b(this.s, this.t, this.u);
         }
      } catch (Throwable var5) {
         mc.b var3 = mc.b.a(var5, "Loading entity NBT");
         mc.c var4 = var3.a("Entity being loaded");
         this.a(var4);
         throw new mc.e(var3);
      }
   }

   protected boolean af() {
      return true;
   }

   protected final String ag() {
      return pm.b(this);
   }

   protected abstract void a(dn var1);

   protected abstract void b(dn var1);

   public void ah() {
   }

   protected du a(double... var1) {
      du var2 = new du();

      for (double var6 : var1) {
         var2.a(new dp(var6));
      }

      return var2;
   }

   protected du a(float... var1) {
      du var2 = new du();

      for (float var6 : var1) {
         var2.a(new dr(var6));
      }

      return var2;
   }

   public uz a(zw var1, int var2) {
      return this.a(var1, var2, 0.0F);
   }

   public uz a(zw var1, int var2, float var3) {
      return this.a(new zx(var1, var2, 0), var3);
   }

   public uz a(zx var1, float var2) {
      if (var1.b != 0 && var1.b() != null) {
         uz var3 = new uz(this.o, this.s, this.t + var2, this.u, var1);
         var3.p();
         this.o.d(var3);
         return var3;
      } else {
         return null;
      }
   }

   public boolean ai() {
      return !this.I;
   }

   public boolean aj() {
      if (this.T) {
         return false;
      } else {
         int var1 = Integer.MIN_VALUE;
         int var2 = Integer.MIN_VALUE;
         int var3 = Integer.MIN_VALUE;
         double var4 = this.aS();

         for (int var6 = 0; var6 < 8; var6++) {
            int var7 = ns.c(this.t + ((var6 >> 0) % 2 - 0.5F) * 0.1F + var4);
            int var8 = ns.c(this.s + ((var6 >> 1) % 2 - 0.5F) * this.J * 0.8F);
            int var9 = ns.c(this.u + ((var6 >> 2) % 2 - 0.5F) * this.J * 0.8F);
            if (var1 != var8 || var2 != var7 || var3 != var9) {
               var1 = var8;
               var2 = var7;
               var3 = var9;
               if (this.o.getBlockState(var8, var7, var9).c().w()) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean e(wn var1) {
      return false;
   }

   public aug j(pk var1) {
      return null;
   }

   public void ak() {
      if (this.m.I) {
         this.m = null;
      } else {
         this.v = 0.0;
         this.w = 0.0;
         this.x = 0.0;
         this.t_();
         if (this.m != null) {
            this.m.al();
            this.as = this.as + (this.m.y - this.m.A);
            this.ar = this.ar + (this.m.z - this.m.B);

            while (this.as >= 180.0) {
               this.as -= 360.0;
            }

            while (this.as < -180.0) {
               this.as += 360.0;
            }

            while (this.ar >= 180.0) {
               this.ar -= 360.0;
            }

            while (this.ar < -180.0) {
               this.ar += 360.0;
            }

            double var1 = this.as * 0.5;
            double var3 = this.ar * 0.5;
            float var5 = 10.0F;
            if (var1 > var5) {
               var1 = var5;
            }

            if (var1 < -var5) {
               var1 = -var5;
            }

            if (var3 > var5) {
               var3 = var5;
            }

            if (var3 < -var5) {
               var3 = -var5;
            }

            this.as -= var1;
            this.ar -= var3;
         }
      }
   }

   public void al() {
      if (this.l != null) {
         this.l.b(this.s, this.t + this.an() + this.l.am(), this.u);
      }
   }

   public double am() {
      return 0.0;
   }

   public double an() {
      return this.K * 0.75;
   }

   public void a(pk var1) {
      this.ar = 0.0;
      this.as = 0.0;
      if (var1 == null) {
         if (this.m != null) {
            this.b(this.m.s, this.m.aR().b + this.m.K, this.m.u, this.y, this.z);
            this.m.l = null;
         }

         this.m = null;
      } else {
         if (this.m != null) {
            this.m.l = null;
         }

         if (var1 != null) {
            for (pk var2 = var1.m; var2 != null; var2 = var2.m) {
               if (var2 == this) {
                  return;
               }
            }
         }

         this.m = var1;
         var1.l = this;
      }
   }

   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.b(var1, var3, var5);
      this.b(var7, var8);
      List<aug> var11 = this.o.a(this, this.getBoundingBoxMirror().contractThis(0.03125, 0.0, 0.03125));
      if (!var11.isEmpty()) {
         double var12 = 0.0;

         for (aug var15 : var11) {
            if (var15.e > var12) {
               var12 = var15.e;
            }
         }

         var3 += var12 - this.aR().b;
         this.b(var1, var3, var5);
      }
   }

   public float ao() {
      return 0.1F;
   }

   public aui ap() {
      return null;
   }

   public void d(cj var1) {
      if (this.aj > 0) {
         this.aj = this.aq();
      } else {
         if (!this.o.D && !var1.equals(this.an)) {
            this.an = var1;
            amd.b var2 = afi.aY.f(this.o, var1);
            double var3 = var2.b().k() == mc.cq.a.a ? var2.a().p() : var2.a().n();
            double var5 = var2.b().k() == mc.cq.a.a ? this.u : this.s;
            var5 = Math.abs(ns.c(var5 - (var2.b().e().c() == cq.b.b ? 1 : 0), var3, var3 - var2.d()));
            double var7 = ns.c(this.t - 1.0, var2.a().o(), var2.a().o() - var2.e());
            this.ao = new aui(var5, var7, 0.0);
            this.ap = var2.b();
         }

         this.ak = true;
      }
   }

   public int aq() {
      return 300;
   }

   public void i(double var1, double var3, double var5) {
      this.v = var1;
      this.w = var3;
      this.x = var5;
   }

   public void a(byte var1) {
   }

   public void ar() {
   }

   public zx[] as() {
      return null;
   }

   public void c(int var1, zx var2) {
   }

   public boolean at() {
      boolean var1 = this.o != null && this.o.D;
      return !this.ab && (this.i > 0 || var1 && this.g(0));
   }

   public boolean au() {
      return this.m != null;
   }

   public boolean av() {
      return this.g(1);
   }

   public void c(boolean var1) {
      this.b(1, var1);
   }

   public boolean aw() {
      return this.g(3);
   }

   public void d(boolean var1) {
      this.b(3, var1);
   }

   public boolean ax() {
      if (this.ac.a() || this.visible == null) {
         this.visible = this.g(5);
      }

      return this.visible;
   }

   public boolean f(wn var1) {
      return var1.v() ? false : this.ax();
   }

   public void e(boolean var1) {
      this.visible = var1;
      this.b(5, var1);
   }

   public boolean ay() {
      return this.g(4);
   }

   public void f(boolean var1) {
      this.b(4, var1);
   }

   protected boolean g(int var1) {
      return (this.ac.a(0) & 1 << var1) != 0;
   }

   protected void b(int var1, boolean var2) {
      byte var3 = this.ac.a(0);
      if (var2) {
         this.ac.b(0, (byte)(var3 | 1 << var1));
      } else {
         this.ac.b(0, (byte)(var3 & ~(1 << var1)));
      }
   }

   public int az() {
      return this.ac.b(1);
   }

   public void h(int var1) {
      Short var2 = (Short)this.ac.j(1).b();
      short var3 = (short)var1;
      if (var2 != var3) {
         this.ac.b(1, var3);
      }
   }

   public void a(uv var1) {
      this.a(ow.b, 5.0F);
      this.i++;
      if (this.i == 0) {
         this.e(8);
      }
   }

   public void a(pr var1) {
   }

   protected boolean j(double var1, double var3, double var5) {
      int var7 = ns.c(var1);
      int var8 = ns.c(var3);
      int var9 = ns.c(var5);
      double var10 = var1 - var7;
      double var12 = var3 - var8;
      double var14 = var5 - var9;
      a var16 = this.mutablePos.c(var7, var8, var9);
      if (!this.o.u(var16) && !this.o.hasCollisionBoxes(this.aR())) {
         return false;
      } else {
         byte var17 = 3;
         double var18 = 9999.0;
         if (!this.o.u(var16.c(var7 - 1, var8, var9)) && var10 < var18) {
            var18 = var10;
            var17 = 0;
         }

         if (!this.o.u(var16.c(var7 + 1, var8, var9)) && 1.0 - var10 < var18) {
            var18 = 1.0 - var10;
            var17 = 1;
         }

         if (!this.o.u(var16.c(var7, var8 + 1, var9)) && 1.0 - var12 < var18) {
            var18 = 1.0 - var12;
            var17 = 3;
         }

         if (!this.o.u(var16.c(var7, var8, var9 - 1)) && var14 < var18) {
            var18 = var14;
            var17 = 4;
         }

         if (!this.o.u(var16.c(var7, var8, var9 + 1)) && 1.0 - var14 < var18) {
            var18 = 1.0 - var14;
            var17 = 5;
         }

         float var20 = this.V.nextFloat() * 0.2F + 0.1F;
         if (var17 == 0) {
            this.v = -var20;
         }

         if (var17 == 1) {
            this.v = var20;
         }

         if (var17 == 3) {
            this.w = var20;
         }

         if (var17 == 4) {
            this.x = -var20;
         }

         if (var17 == 5) {
            this.x = var20;
         }

         return true;
      }
   }

   public void aA() {
      this.H = true;
      this.O = 0.0F;
   }

   public String e_() {
      if (this.l_()) {
         return this.aM();
      } else {
         String var1 = pm.b(this);
         if (var1 == null) {
            var1 = "generic";
         }

         return di.a("entity." + var1 + ".name");
      }
   }

   public pk[] aB() {
      return null;
   }

   public boolean k(pk var1) {
      return this == var1;
   }

   public float aC() {
      return 0.0F;
   }

   public void f(float var1) {
   }

   public void g(float var1) {
   }

   public boolean aD() {
      return true;
   }

   public boolean l(pk var1) {
      return false;
   }

   @Override
   public String toString() {
      return String.format(
         "%s['%s'/%d, l='%s', x=%.2f, y=%.2f, z=%.2f]",
         this.getClass().getSimpleName(),
         this.e_(),
         this.c,
         this.o == null ? "~NULL~" : this.o.P().k(),
         this.s,
         this.t,
         this.u
      );
   }

   public boolean b(ow var1) {
      return this.at && var1 != ow.j && !var1.u();
   }

   public void m(pk var1) {
      this.b(var1.s, var1.t, var1.u, var1.y, var1.z);
   }

   public void n(pk var1) {
      dn var2 = new dn();
      var1.e(var2);
      this.f(var2);
      this.aj = var1.aj;
      this.an = var1.an;
      this.ao = var1.ao;
      this.ap = var1.ap;
   }

   public void c(int var1) {
      if (!this.o.D && !this.I) {
         this.o.B.a("changeDimension");
         MinecraftServer var2 = MinecraftServer.N();
         int var3 = this.am;
         le var4 = var2.a(var3);
         le var5 = var2.a(var1);
         this.am = var1;
         if (var3 == 1 && var1 == 1) {
            var5 = var2.a(0);
            this.am = 0;
         }

         this.o.e(this);
         this.I = false;
         this.o.B.a("reposition");
         var2.ap().a(this, var3, var4, var5);
         this.o.B.c("reloading");
         pk var6 = pm.a(pm.b(this), var5);
         if (var6 != null) {
            var6.n(this);
            if (var3 == 1 && var1 == 1) {
               cj var7 = this.o.r(var5.M());
               var6.a(var7, var6.y, var6.z);
            }

            var5.d(var6);
         }

         this.I = true;
         this.o.B.b();
         var4.j();
         var5.j();
         this.o.B.b();
      }
   }

   public float a(adi var1, adm var2, cj var3, alz var4) {
      return var4.c().a(this);
   }

   public boolean a(adi var1, adm var2, cj var3, alz var4, float var5) {
      return true;
   }

   public int aE() {
      return 3;
   }

   public aui aG() {
      return this.ao;
   }

   public cq aH() {
      return this.ap;
   }

   public boolean aI() {
      return false;
   }

   public void a(mc.c var1) {
      var1.a("Entity Type", new pk$1(this));
      var1.a("Entity ID", this.c);
      var1.a("Entity Name", new pk$2(this));
      var1.a("Entity's Exact location", String.format("%.2f, %.2f, %.2f", this.s, this.t, this.u));
      var1.a("Entity's Block location", mc.c.a(ns.c(this.s), ns.c(this.t), ns.c(this.u)));
      var1.a("Entity's Momentum", String.format("%.2f, %.2f, %.2f", this.v, this.w, this.x));
      var1.a("Entity's Rider", new pk$3(this));
      var1.a("Entity's Vehicle", new pk$4(this));
   }

   public boolean aJ() {
      return this.at();
   }

   public UUID aK() {
      return this.aq;
   }

   public boolean aL() {
      return true;
   }

   public eu f_() {
      if (this.shouldResetNameCache()) {
         this.refreshDisplayNameCache();
         this.cachedFormattedName = null;
      }

      return this.cachedName;
   }

   public String getCachedFormattedName() {
      String var1 = this.cachedFormattedName;
      return var1 == null ? (this.cachedFormattedName = this.f_().d()) : var1;
   }

   protected boolean shouldResetNameCache() {
      return this.cachedName == null;
   }

   public void refreshDisplayNameCache() {
      this.cachedName = ((aQu)WY.getComponentWithFormattingCodesFromParagraph(this.e_())).bJH();
      this.hoverEvent = null;
      this.cachedName.b().a(this.aQ());
      this.cachedName.b().a(this.getUuidAsString());
   }

   public void a(String var1) {
      this.ac.b(2, var1);
   }

   public String aM() {
      return this.ac.e(2);
   }

   public boolean l_() {
      return this.ac.e(2).length() > 0;
   }

   public void g(boolean var1) {
      this.ac.b(3, (byte)(var1 ? 1 : 0));
   }

   public boolean aN() {
      return this.ac.a(3) == 1;
   }

   public void a(double var1, double var3, double var5) {
      this.b(var1, var3, var5, this.y, this.z);
   }

   public boolean aO() {
      return this.aN();
   }

   public void i(int var1) {
      if (var1 == 2) {
         this.cachedName = null;
         this.cachedFormattedName = null;
      }
   }

   public cq aP() {
      return cq.b(ns.c(this.y * 4.0F / 360.0F + 0.5) & 3);
   }

   protected ew aQ() {
      ew var1 = this.hoverEvent;
      if (var1 != null) {
         return var1;
      } else {
         dn var2 = new dn();
         String var3 = pm.b(this);
         var2.a("id", this.getUuidAsString());
         if (var3 != null) {
            var2.a("type", var3);
         }

         var2.a("name", this.e_());
         return this.hoverEvent = new ew(ew.a.d, new fa(var2.toString()));
      }
   }

   public boolean a(lf var1) {
      return true;
   }

   public aug aR() {
      return this.f;
   }

   public void a(aug var1) {
      this.f = var1;
   }

   public float aS() {
      return this.K * 0.85F;
   }

   public boolean aT() {
      return this.g;
   }

   public void h(boolean var1) {
      this.g = var1;
   }

   public boolean d(int var1, zx var2) {
      return false;
   }

   public void a(eu var1) {
   }

   public boolean a(int var1, String var2) {
      return true;
   }

   public cj c() {
      return new cj(this.s, this.t + 0.5, this.u);
   }

   public aui d() {
      return new aui(this.s, this.t, this.u);
   }

   public adm e() {
      return this.o;
   }

   public pk f() {
      return this;
   }

   public boolean u_() {
      return false;
   }

   public void a(n.a var1, int var2) {
      this.au.a(this, var1, var2);
   }

   public n aU() {
      return this.au;
   }

   public void o(pk var1) {
      this.au.a(var1.aU());
   }

   public dn aV() {
      return null;
   }

   public void g(dn var1) {
   }

   public boolean a(wn var1, aui var2) {
      return false;
   }

   public boolean aW() {
      return false;
   }

   protected void a(pr var1, pk var2) {
      if (var2 instanceof pr) {
         ack.a((pr)var2, var1);
      }

      ack.b(var1, var2);
   }

   public UI getBadlionEntity() {
      UI var1 = this.badlionEntity;
      if (var1 == null) {
         this.setBadlionEntity();
         return this.badlionEntity;
      } else {
         return var1;
      }
   }

   private void setBadlionEntity() {
      Object var1;
      if (this instanceof wn) {
         var1 = new aOu((wn)this);
      } else if (this instanceof pr) {
         var1 = new aOt((pr)this);
      } else if (this instanceof beb) {
         var1 = new aOr((beb)this);
      } else if (this instanceof wq) {
         var1 = new aOp((wq)this);
      } else if (this instanceof ur) {
         var1 = new aOs((ur)this);
      } else if (this instanceof xc) {
         var1 = new aOx((xc)this);
      } else {
         var1 = new aOq(this);
      }

      this.badlionEntity = (UI)var1;
   }

   public aug getBoundingBoxMirror() {
      return this.boundingBoxMirror.copyFrom(this.f);
   }

   public aug getRawBoundingBoxMirror() {
      return this.boundingBoxMirror;
   }

   public boolean executeServersideAction() {
      return !this.o.D;
   }

   public String getUuidAsString() {
      String var1 = this.uuidAsString;
      return var1 == null ? (this.uuidAsString = this.aq.toString()) : var1;
   }
}
