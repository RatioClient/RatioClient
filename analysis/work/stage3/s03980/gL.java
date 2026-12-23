package net.badlion.a;
import mc.*;

public class gL implements Kd {
   private static final aCN tm = new aCN(0);
   private static final aCN tn = new aCN(805306368);
   public static final int tp = 9;
   protected float hs;
   private float tq;
   private boolean tr = false;
   protected int ts;
   protected int tt = -1;
   public float tu;
   protected int tv = 30;
   protected int tw = 20;
   protected int tx = 20;
   protected int ty = 50;
   protected float tz = 0.0F;
   protected float tA = 0.0F;
   protected float tB;
   protected float tC;
   protected float tD;
   protected float tE;
   protected Ka tF;
   protected boolean tG;
   protected boolean tH;
   protected gL.a tI = gL.a.NONE;
   protected boolean tJ = false;
   private adM<gL.a> tK;
   private long tL;
   protected final net.badlion.a.zw tM;
   protected gL.b tN;
   protected boolean hidden = false;
   private boolean tO = false;

   public gL(net.badlion.a.zw var1, gL.b var2) {
      this.tM = var1;
      this.tN = var2;
   }

   @Override
   public void a(IR var1) {
      if (!this.tO) {
         if (this.tN == gL.b.VERTICAL) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.s(0.0F, 0.0F, 1.0F);
            gM var2 = this.tM.Bd().nv();
            Jj var3 = var2.nV();
            float var4 = var3.nm().Kg();
            float var5 = var3.IS() != null ? var3.IS().intValue() : 9.0F;
            float var6 = this.tu - var4 - var5;
            float var7 = this.tA - this.tz - var3.nm().Ke() - var3.nm().Kf();
            int var8 = this.tt - this.ts;
            if (var8 > 0 || var3.IP()) {
               db.iW.adT();
               gI.b(var6, this.tz + var3.nm().Ke(), var5, var7, 4.5F, var3.HO());
               if (var8 > 0) {
                  float var9 = var7 * var7 / this.tt;
                  var9 = this.f(var9, 32.0F, var7);
                  float var10 = this.hs * (var7 - var9) / var8 + this.tz + var3.nm().Ke();
                  if (var10 < this.tz) {
                     var10 = this.tz;
                  }

                  gI.b(var6, var10, var5, var9, 4.5F, var3.IL() != null ? var3.IL() : var1.HO());
                  this.tB = var10;
                  this.tC = var10 + var9;
               }

               gI.a(var6, this.tz + var3.nm().Ke(), var5, var7, var3.IO());
            }

            db.iW.s(0.0F, 0.0F, -1.0F);
         } else if (this.tN == gL.b.HORIZONTAL_BAR) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.s(0.0F, 0.0F, 1.0F);
            gM var11 = this.tM.Bd().nv();
            Jj var13 = var11.nV();
            float var14 = var13.nm().Kg();
            float var15 = this.tM.x + var13.nm().Ke();
            float var16 = this.tu - 9.0F - var14;
            float var17 = this.tA - var13.nm().Ke() - var13.nm().Kf();
            if (var11.nT().Bw() == net.badlion.a.zw.d.SCROLL) {
               var17 -= 9.0F + var14 + var13.nm().Kh();
            }

            int var18 = this.tt - this.ts;
            if (var18 > 0 || var13.IP()) {
               db.iW.adT();
               gI.b(var15, var16, var17, 9.0F, 4.5F, var13.HO());
               if (var18 > 0) {
                  float var20 = var17 * var17 / this.tt;
                  var20 = this.f(var20, 32.0F, var17);
                  float var22 = this.tM.x + this.hs * (var17 - var20) / var18 + this.tz + var13.nm().Ke();
                  if (var22 < this.tM.x) {
                     var22 = this.tM.x;
                  }

                  gI.b(var22, var16, var20, 9.0F, 4.5F, var1.HO());
                  this.tD = var22;
                  this.tE = var22 + var20;
               }

               gI.a(var15, var16, var17, 9.0F, var13.IO());
            }

            db.iW.s(0.0F, 0.0F, -1.0F);
         } else if (this.ts < this.tt) {
            db.iW.adT();
            db.iW.i(516, 0.0F);
            db.iW.dM(false);
            byte var12 = 80;
            if (this.hs + this.ts != this.tt) {
               gI.a(this.tM.x + this.tM.width - var12, this.tM.y, var12, this.tM.height, tm, tm, tn, tn);
            }

            if (this.hs != 0.0F) {
               gI.a(this.tM.x, this.tM.y, var12, this.tM.height, tn, tn, tm, tm);
            }

            db.iW.dM(true);
         }
      }
   }

   public void a(gL.b var1) {
      this.tN = var1;
   }

   public boolean af(int var1) {
      if (this.tO) {
         return false;
      } else {
         float var2 = 0.0F;
         if (var1 == db.jG.j(Xv.a.KEY_PAGE_UP)) {
            var2 = -1.0F;
         } else if (var1 == db.jG.j(Xv.a.KEY_PAGE_DOWN)) {
            var2 = 1.0F;
         }

         if (var2 != 0.0F) {
            this.tq = (int)(var2 * 0.75F * (this.tA - this.tz));
            this.tv = this.ty;
            this.tJ = false;
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean l(int var1, int var2, int var3) {
      if (this.tO) {
         return false;
      } else if (this.tt < this.ts) {
         this.tq = 0.0F;
         return false;
      } else if (var3 == 0 && this.F(var1, var2)) {
         this.tr = true;
         return true;
      } else {
         return false;
      }
   }

   public void nA() {
      this.c(true, true);
   }

   public void c(boolean var1, boolean var2) {
      this.a(var1, var2, db.minecraft.Vo());
   }

   public void a(boolean var1, boolean var2, double var3) {
      if (!this.tO) {
         if (this.tt <= this.ts) {
            this.tq = 0.0F;
         } else if (var1 && this.tr) {
            if (db.minecraft.cG(0)) {
               gM var5 = this.tM.Bd().nv();
               Jj var6 = var5.nV();
               int var7 = yQ.aD(db.minecraft.kY());
               int var8 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
               float var9;
               if (this.tN == gL.b.VERTICAL) {
                  float var10 = this.tz + var6.nm().Ke();
                  float var11 = this.tA - var6.nm().Kf();
                  float var12 = var8 - var10;
                  var9 = var12 / (var11 - var10);
               } else {
                  float var15 = this.tz + var6.nm().Kh();
                  float var17 = this.tA + var6.nm().Kg();
                  float var19 = var7 - var15;
                  var9 = var19 / (var17 - var15);
               }

               float var16 = (float)this.ts / this.tt;
               float var18 = var16 / 2.0F;
               var9 -= var18;
               var9 = XG.v(var9, 0.0F, 1.0F);
               this.tq = var9 * this.tt - this.hs;
               this.tv = this.tx;
               this.tJ = false;
            } else {
               this.tr = false;
            }

            this.nE();
         } else {
            if (var2 && var3 != 0.0) {
               if (var3 > 0.0) {
                  if (this.tq > 0.0F) {
                     this.tq = 0.0F;
                  }
               } else if (this.tq < 0.0F) {
                  this.tq = 0.0F;
               }

               this.tq = (float)(this.tq - var3);
               this.tv = this.tw;
               this.tJ = false;
            }

            if (this.tK != null) {
               if (this.hs == 0.0F && var3 > 0.0) {
                  this.tK.accept(gL.a.START);
               } else if (this.hs >= this.tt - this.ts && var3 < 0.0) {
                  this.tK.accept(gL.a.END);
               }
            }
         }
      }
   }

   public void k(float var1, float var2) {
      this.nK();
      long var3 = System.nanoTime();
      float var5 = (float)(var3 - this.tL) / 1000000.0F;
      this.tL = var3;
      float var6 = this.tq * Math.min(1.0F, var5 * (1.0F / this.tv));
      this.hs += var6;
      this.tq -= var6;
      this.nE();
      this.tz = var1;
      this.tA = var2;
   }

   protected boolean E(int var1, int var2) {
      if (this.tN == gL.b.VERTICAL) {
         gM var8 = this.tM.Bd().nv();
         Jj var9 = var8.nV();
         float var10 = var9.nm().Kg();
         float var11 = 9.0F;
         float var7 = this.tu - var10 - var11;
         return var1 >= var7 && var1 < var7 + var11 && var2 >= this.tB && var2 < this.tC;
      } else if (this.tN != gL.b.HORIZONTAL_BAR) {
         return false;
      } else {
         gM var3 = this.tM.Bd().nv();
         Jj var4 = var3.nV();
         float var5 = var4.nm().Kg();
         float var6 = this.tu - 9.0F - var5;
         return var1 >= this.tD && var1 < this.tE && var2 >= var6 && var2 < var6 + 9.0F;
      }
   }

   protected boolean F(int var1, int var2) {
      if (this.tN == gL.b.VERTICAL) {
         gM var9 = this.tM.Bd().nv();
         Jj var10 = var9.nV();
         float var11 = var10.nm().Kg();
         float var12 = 9.0F;
         float var13 = this.tu - var11 - var12;
         return var1 >= var13 && var1 < var13 + var12 && var2 >= this.tz + var10.nm().Ke() && var2 < this.tA - var10.nm().Kf();
      } else if (this.tN == gL.b.HORIZONTAL_BAR) {
         gM var3 = this.tM.Bd().nv();
         Jj var4 = var3.nV();
         float var5 = var4.nm().Kg();
         float var6 = this.tM.x + var4.nm().Ke();
         float var7 = this.tu - 9.0F - var5;
         float var8 = this.tA - var4.nm().Ke() - var4.nm().Kf();
         if (var3.nT().Bw() == net.badlion.a.zw.d.SCROLL) {
            var8 -= 9.0F + var5 + var4.nm().Kh();
         }

         return var1 >= var6 && var1 < var6 + var8 && var2 >= var7 && var2 < var7 + 9.0F;
      } else {
         return false;
      }
   }

   public float nB() {
      return this.tq;
   }

   public float nC() {
      return this.tt > this.ts ? this.hs : 0.0F;
   }

   public float nD() {
      return this.hs;
   }

   private void nE() {
      if (this.hs < 0.0F || this.tt < this.ts) {
         this.hs = 0.0F;
         this.tq = 0.0F;
      }

      if (this.tt > this.ts && this.hs > this.tt - this.ts) {
         this.hs = this.tt - this.ts;
         this.tq = 0.0F;
      }
   }

   public void nF() {
      if (this.tI != gL.a.END) {
         this.hs = 0.0F;
      } else {
         this.hs = this.tt - this.ts;
      }

      this.tq = 0.0F;
      if (this.tI != gL.a.NONE) {
         this.tJ = true;
      }
   }

   protected float f(float var1, float var2, float var3) {
      return var1 < var2 ? var2 : Math.min(var1, var3);
   }

   public void ag(int var1) {
      this.ts = var1;
   }

   public void ah(int var1) {
      this.tt = var1;
   }

   public boolean nG() {
      return this.tr;
   }

   public void y(float var1) {
      this.c(var1, true);
   }

   public void c(float var1, boolean var2) {
      this.hs = var1;
      if (var2) {
         this.nE();
      }
   }

   public void z(float var1) {
      this.tJ = false;
      this.tq = var1;
   }

   public void ai(int var1) {
      this.tv = var1;
   }

   public int nH() {
      return this.ts;
   }

   public int nI() {
      return this.tt;
   }

   public void a(gL.a var1) {
      this.tI = var1;
      if (var1 != gL.a.NONE) {
         this.tJ = true;
      }
   }

   public gL.a nJ() {
      return this.tI;
   }

   private void nK() {
      if (this.tJ) {
         if (this.tI == gL.a.START) {
            this.hs = 0.0F;
            this.tq = 0.0F;
         } else if (this.tI == gL.a.END) {
            this.hs = this.tt - this.ts;
            this.tq = 0.0F;
         }
      } else if ((this.tI == gL.a.START && this.hs == 0.0F || this.tI == gL.a.END && this.hs >= this.tt - this.ts) && this.tq == 0.0F) {
         this.tJ = true;
      }
   }

   public void a(adM<gL.a> var1) {
      this.tK = var1;
   }

   public void f(float var1, float var2, float var3, float var4) {
      this.tO = false;
      if (this.tF != null) {
         this.tF.x1 = var1;
         this.tF.x2 = var3;
         this.tF.y1 = var2;
         this.tF.y2 = var4;
      } else {
         this.tF = new Ka(var1, var2, var3, var4);
      }

      this.tG = true;
   }

   public void nL() {
      this.tG = false;
      this.tF = null;
      this.tO = false;
   }

   public void setHidden(boolean var1) {
      this.hidden = var1;
   }

   public boolean nM() {
      return this.tt > this.ts;
   }

   public gL.b nN() {
      return this.tN;
   }

   @Override
   public boolean a(Kc var1) {
      return !this.hidden;
   }

   @Override
   public void c(IR var1) {
      if (this.tG) {
         net.badlion.clientcommon.util.cc.V((int)this.tF.x1, (int)this.tF.y1, (int)(this.tF.x2 - this.tF.x1), (int)(this.tF.y2 - this.tF.y1));
         this.tH = true;
      }
   }

   @Override
   public void nO() {
      if (this.tH) {
         this.tH = false;
         this.tG = false;
         net.badlion.clientcommon.util.cc.bCY();
      }
   }

   @Override
   public void tick() {
   }

   @Override
   public void J(boolean var1) {
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      return false;
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      return false;
   }

   @Override
   public boolean n(int var1, int var2, int var3) {
      return false;
   }

   @Override
   public void G(int var1, int var2) {
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      return false;
   }

   @Override
   public boolean aj(int var1) {
      return false;
   }

   @Override
   public boolean d(char var1, int var2) {
      return false;
   }

   @Override
   public boolean e(char var1, int var2) {
      return false;
   }

   @Override
   public gG.a B(int var1, int var2) {
      return null;
   }

   @Override
   public zu<?> nP() {
      return null;
   }

   @Override
   public void o(int var1, int var2, int var3) {
   }

   @Override
   public boolean H(int var1, int var2) {
      return false;
   }

   @Override
   public void nQ() {
   }

   public void nR() {
      this.tO = true;
   }

   public static enum a {
      NONE,
      START,
      END;
   }

   public static enum b {
      HORIZONTAL,
      HORIZONTAL_BAR,
      VERTICAL;
   }
}
