package mc;

import mc.adp.a;
import net.badlion.a.VI;
import net.badlion.a.Yj;
import net.badlion.a.aN;
import net.badlion.a.aOI;
import net.badlion.a.aPq;
import net.badlion.a.aQ;
import net.badlion.a.aQD;
import net.badlion.a.aQG;
import net.badlion.a.aQt;
import net.badlion.a.ahV;
import net.badlion.a.ais;
import net.badlion.a.aki;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eM;
import net.badlion.a.fk;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.ck;

public class bda {
   private final ave a;
   private final bcy b;
   private cj c = new cj(-1, -1, -1);
   private zx d;
   private float e;
   private float f;
   private int g;
   private boolean h;
   private a i = adp.a.b;
   private int j;
   private afh block;
   public final VI badlionController = new aPq(this);

   public bda(ave var1, bcy var2) {
      this.a = var1;
      this.b = var2;
   }

   public static void a(ave var0, bda var1, cj var2, cq var3) {
      if (!var0.f.a(var0.h, var2, var3)) {
         var1.a(var2, var3);
      }
   }

   public void a(wn var1) {
      this.i.a(var1.bA);
   }

   public boolean a() {
      return this.i == adp.a.e;
   }

   public void a(a var1) {
      this.i = var1;
      this.i.a(this.a.h.bA);
   }

   public void b(wn var1) {
      var1.y = -180.0F;
   }

   public boolean b() {
      return this.i.e();
   }

   public boolean a(cj var1, cq var2) {
      if (this.i.c()) {
         if (this.i == adp.a.e) {
            return false;
         }

         if (!this.a.h.cn()) {
            afh var3 = this.a.f.p(var1).c();
            zx var4 = this.a.h.bZ();
            if (var4 == null) {
               return false;
            }

            if (!var4.c(var3)) {
               return false;
            }
         }
      }

      if (this.i.d() && this.a.h.bA() != null && this.a.h.bA().b() instanceof aay) {
         return false;
      } else {
         bdb var8 = this.a.f;
         alz var9 = var8.p(var1);
         afh var5 = var9.c();
         if (var5.t() == arm.a) {
            return false;
         } else {
            if (db.getInstance().fC().isRecording()) {
               gq var6 = new gq(2001, var1, afh.a(var5), false);
               db.getInstance().fC().d(new aN(var6));
            }

            ais.bhd.a(new aQt(var1), new aQD(this.block));
            var8.b(2001, var1, afh.f(var9));
            boolean var10 = var8.g(var1);
            if (var10) {
               var5.d(var8, var1, var9);
            }

            this.c = new cj(this.c.n(), -1, this.c.p());
            if (!this.i.d()) {
               zx var7 = this.a.h.bZ();
               if (var7 != null) {
                  var7.a(var8, var5, var1, this.a.h);
                  if (var7.b == 0) {
                     this.a.h.ca();
                  }
               }
            }

            return var10;
         }
      }
   }

   public boolean b(cj var1, cq var2) {
      if (ahV.aBS()) {
         return false;
      } else if (ais.bhd.ac(var1.n(), var1.o(), var1.p())) {
         return false;
      } else {
         if (this.i.c()) {
            if (this.i == adp.a.e) {
               return false;
            }

            if (!this.a.h.cn()) {
               afh var3 = this.a.f.p(var1).c();
               zx var4 = this.a.h.bZ();
               if (var4 == null) {
                  return false;
               }

               if (!var4.c(var3)) {
                  return false;
               }
            }
         }

         if (!this.a.f.af().a(var1)) {
            return false;
         } else {
            if (this.i.d()) {
               this.b.a(new ir(ir.a.a, var1, var2));
               a(this.a, this, var1, var2);
               this.g = 5;
            } else if (!this.h || !this.a(var1)) {
               if (this.h) {
                  this.b.a(new ir(ir.a.b, this.c, var2));
               }

               this.b.a(new ir(ir.a.a, var1, var2));
               afh var5 = this.a.f.p(var1).c();
               boolean var6 = var5.t() != arm.a;
               if (var6) {
                  this.block = var5;
               }

               if (var6 && this.e == 0.0F) {
                  var5.a(this.a.f, var1, (wn)this.a.h);
               }

               if (var6 && var5.a(this.a.h, this.a.h.o, var1) >= 1.0F) {
                  this.a(var1, var2);
               } else {
                  this.h = true;
                  this.c = var1;
                  this.d = this.a.h.bA();
                  this.e = 0.0F;
                  this.f = 0.0F;
                  this.a.f.c(this.a.h.F(), this.c, (int)(this.e * 10.0F) - 1);
               }
            }

            return true;
         }
      }
   }

   public void c() {
      if (this.h) {
         this.b.a(new ir(ir.a.b, this.c, cq.a));
         this.h = false;
         this.e = 0.0F;
         this.a.f.c(this.a.h.F(), this.c, -1);
      }
   }

   public boolean c(cj var1, cq var2) {
      if (ahV.aBS()) {
         return false;
      } else {
         this.n();
         if (this.g > 0) {
            this.g--;
            return true;
         } else if (this.i.d() && this.a.f.af().a(var1)) {
            this.g = 5;
            this.b.a(new ir(ir.a.a, var1, var2));
            a(this.a, this, var1, var2);
            return true;
         } else if (this.a(var1)) {
            afh var3 = this.a.f.p(var1).c();
            if (var3.t() == arm.a) {
               this.h = false;
               return false;
            } else {
               this.e = this.e + var3.a(this.a.h, this.a.h.o, var1);
               if (this.f % 4.0F == 0.0F) {
                  this.a.W().a(new bpf(new jy(var3.H.c()), (var3.H.d() + 1.0F) / 8.0F, var3.H.e() * 0.5F, var1.n() + 0.5F, var1.o() + 0.5F, var1.p() + 0.5F));
               }

               this.f++;
               if (this.e >= 1.0F) {
                  this.h = false;
                  this.b.a(new ir(ir.a.c, var1, var2));
                  this.a(var1, var2);
                  this.e = 0.0F;
                  this.f = 0.0F;
                  this.g = 5;
               }

               if (db.getInstance().fC().isRecording()) {
                  db.getInstance().fC().d(new aN(new fs(this.a.h.F(), this.c, (int)(this.e * 10.0F) - 1)));
               }

               this.a.f.c(this.a.h.F(), this.c, (int)(this.e * 10.0F) - 1);
               return true;
            }
         } else {
            return this.b(var1, var2);
         }
      }
   }

   public float d() {
      return this.i.d() ? 5.0F : 4.5F;
   }

   public void e() {
      this.n();
      if (this.b.a().g()) {
         this.b.a().a();
      } else {
         this.b.a().l();
      }
   }

   private boolean a(cj var1) {
      zx var2 = this.a.h.bA();
      boolean var3 = this.d == null && var2 == null;
      if (this.d != null && var2 != null) {
         var3 = var2.b() == this.d.b() && zx.a(var2, this.d) && (var2.e() || var2.i() == this.d.i());
      }

      return var1.equals(this.c) && var3;
   }

   private void n() {
      if (this.a.h != null) {
         int var1 = this.a.h.bi.c;
         if (var1 != this.j) {
            this.j = var1;
            this.b.a(new iv(this.j));
         }
      }
   }

   public boolean a(bew var1, bdb var2, zx var3, cj var4, cq var5, aui var6) {
      if (ais.bhd.t(new aQt(var4))) {
         return false;
      } else {
         this.n();
         float var7 = (float)(var6.a - var4.n());
         float var8 = (float)(var6.b - var4.o());
         float var9 = (float)(var6.c - var4.p());
         boolean var10 = false;
         if (!this.a.f.af().a(var4)) {
            return false;
         } else if (db.getInstance().fC().ayv()) {
            return false;
         } else {
            if (this.i != adp.a.e) {
               alz var11 = var2.p(var4);
               if ((!var1.av() || var1.bA() == null) && var11.c().a(var2, var4, var11, var1, var5, var7, var8, var9)) {
                  var10 = true;
               }

               if (!var10 && var3 != null && var3.b() instanceof yo) {
                  yo var12 = (yo)var3.b();
                  if (!var12.a(var2, var4, var5, var1, var3)) {
                     return false;
                  }

                  eM var13 = new eM(new aQG(var2), new aQt(var4), new aOI(var12), var5.a());
                  db.getInstance().getWrapper().getActiveModProfile().passEvent(var13);
               }
            }

            this.b.a(new ja(var4, var5.a(), var1.bi.h(), var7, var8, var9));
            if (var10 || this.i == adp.a.e) {
               return true;
            } else if (var3 == null) {
               return false;
            } else if (this.i.d()) {
               int var14 = var3.i();
               int var15 = var3.b;
               boolean var16 = var3.a(var1, var2, var4, var5, var7, var8, var9);
               var3.b(var14);
               var3.b = var15;
               return var16;
            } else {
               return var3.a(var1, var2, var4, var5, var7, var8, var9);
            }
         }
      }
   }

   public boolean a(wn var1, adm var2, zx var3) {
      if (ais.bhd.aEV()) {
         return false;
      } else if (this.i == adp.a.e) {
         return false;
      } else {
         this.n();
         this.b.a(new ja(var1.bi.h()));
         int var4 = var3.b;
         zx var5 = var3.a(var2, var1);
         if (var5 != var3 || var5 != null && var5.b != var4) {
            var1.bi.a[var1.bi.c] = var5;
            if (var5.b == 0) {
               var1.bi.a[var1.bi.c] = null;
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public bew a(adm var1, nb var2) {
      return (bew)(db.getInstance().fC().ayv() ? new aQ(this.a, var1, this.b, var2) : new bew(this.a, var1, this.b, var2));
   }

   public void a(wn var1, pk var2) {
      this.n();
      this.b.a(new in(var2, in.a.b));
      if (this.i != adp.a.e) {
         var1.f(var2);
      }
   }

   public boolean b(wn var1, pk var2) {
      this.n();
      this.b.a(new in(var2, in.a.a));
      return this.i != adp.a.e && var1.u(var2);
   }

   public boolean a(wn var1, pk var2, auh var3) {
      this.n();
      aui var4 = new aui(var3.c.a - var2.s, var3.c.b - var2.t, var3.c.c - var2.u);
      this.b.a(new in(var2, var4));
      return this.i != adp.a.e && var2.a(var1, var4);
   }

   public zx a(int var1, int var2, int var3, int var4, wn var5) {
      ais var6 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (asw.isOnSkyblock() && var6.enableExperimentationSolver.getValue()) {
         var6.aCM().gK(var2);
      }

      if (aki.bqW) {
         aki.bqW = false;
         return null;
      } else {
         if (asw.isOnSkyblock() && var3 == 2) {
            ais.bhJ.gd(var3);
         }

         int var7 = var2 + var5.bk.getBadlionContainer().ZU();
         yg var8 = var5.bk.a(var2);
         yg var9 = null;
         if (var4 == Yj.SWAP.ordinal() && var8 != null) {
            var9 = var5.bk.a(fk.a(var5.bk.getBadlionContainer(), var1 == 0) + var3);
         }

         fk var10 = new fk(Yj.fromMinecraftIndex(var4), var8 != null ? var8.getBadlionSlot() : null, var9 != null ? var9.getBadlionSlot() : null);
         Wrapper.getInstance().getActiveModProfile().passEvent(var10);
         if (var10.isCancelled()) {
            return null;
         } else {
            if (asw.isInDungeon() && var6.enableTerminalSolver.getValue()) {
               var6.aCK().gt(var2);
            }

            if (!var6.aCD() || !asw.isOnSkyblock() || !var6.aDA().contains(var7) || var7 < 9 && (!(var5.bk instanceof xy) || var7 < 5)) {
               yg var11;
               try {
                  var11 = var5.bk.a(var2);
               } catch (ArrayIndexOutOfBoundsException var16) {
                  var11 = null;
               }

               if (var11 != null && var6.isEnabled() && var6.craftingPatterns.isTrue() && asw.isOnSkyblock()) {
                  zx var12 = var11.d();
                  if (ais.bhp
                     .a(var5.bk.getBadlionContainer(), var12 == null ? null : var12.getBadlionItemStack(), var11.d.equals(this.a.h.bi), var11.a, var4 == 1)) {
                     return null;
                  }
               }

               if (asw.isOnSkyblock() && var11 != null && var4 == Yj.QUICK_MOVE.ordinal() && var6.aCF()) {
                  xi var17 = var5.bk;
                  if (var17 instanceof xy) {
                     Integer var13 = ais.bhk.a(var2, var6);
                     if (var13 != null) {
                        yg var14 = var5.bk.a(var13);
                        if (var14 != null && (var11.e() || var14.e())) {
                           boolean var15 = var2 - 36 < 0;
                           var3 = (!var15 ? var2 : var13) - 36;
                           var2 = !var15 ? var13 : var2;
                           var4 = Yj.SWAP.ordinal();
                        }
                     }
                  }
               }

               if (ais.biu.gw(var4)) {
                  return null;
               } else {
                  short var18 = var5.bk.a(var5.bi);
                  zx var19 = var5.bk.a(var2, var3, var4, var5);
                  this.b.a(new ik(var1, var2, var3, var4, var19, var18));
                  return var19;
               }
            } else {
               db.minecraft.a(ck.BASS, 0.5F);
               return null;
            }
         }
      }
   }

   public void a(int var1, int var2) {
      this.b.a(new ij(var1, var2));
   }

   public void a(zx var1, int var2) {
      if (this.i.d()) {
         this.b.a(new iw(var2, var1));
      }
   }

   public void a(zx var1) {
      if (this.i.d() && var1 != null) {
         this.b.a(new iw(-1, var1));
      }
   }

   public void c(wn var1) {
      this.n();
      this.b.a(new ir(ir.a.f, cj.a, cq.a));
      var1.bU();
   }

   public boolean f() {
      return this.i.e();
   }

   public boolean g() {
      return !this.i.d();
   }

   public boolean h() {
      return this.i.d();
   }

   public boolean i() {
      return this.i.d();
   }

   public boolean j() {
      return this.a.h.au() && this.a.h.m instanceof tp;
   }

   public boolean k() {
      return this.i == adp.a.e;
   }

   public a l() {
      return this.i;
   }

   public boolean m() {
      return this.h;
   }
}
