package net.badlion.a;
import mc.*;

import java.util.HashSet;
import java.util.Set;

public abstract class PW {
   private static final int SCROLLBAR_WIDTH = 6;
   private final PY[] aGO;
   private final Set<Integer> aGP = new HashSet<>();
   private int index = 0;
   protected int left;
   protected int right;
   protected int top;
   protected int bottom;
   protected float aGQ;
   protected float aGR;
   protected int aGS;
   protected int aGT;
   protected int aGU;
   protected int aGV;
   protected int aGW;
   protected int aGX;
   private int aGY;
   private int scrollDirection;
   private boolean aGZ;
   private boolean eP;
   private int ace;

   public PW(int var1) {
      this.aGO = new PY[var1];
   }

   public void a(PY var1) {
      this.aGO[this.index++] = var1;
      this.aGP.add(var1.getId());
   }

   public boolean isFull() {
      return this.index == this.aGO.length;
   }

   public void aI(int var1, int var2) {
      this.reset();
      int[] var3 = this.aJ(var1, var2);
      var3[1] += 6;
      this.left = var3[0];
      this.right = var3[1];
      this.top = var3[2];
      this.bottom = var3[3];
      this.a(var1, var2, var3);
   }

   private int[] aJ(int var1, int var2) {
      int var3 = Integer.MAX_VALUE;
      int var4 = Integer.MAX_VALUE;
      int var5 = 0;
      int var6 = 0;

      for (int var7 = 0; var7 < this.index; var7++) {
         PY var8 = this.aGO[var7];
         Qa var9 = var8.Tu();
         int var10 = var8.getWidth();
         int var11 = var8.getHeight();
         int var12 = var9.aL(var10, var1);
         int var13 = var9.aM(var11, var2) - var9.TI().TJ();
         var3 = Math.min(var3, var12);
         var4 = Math.min(var4, var13);
         var5 = Math.max(var5, var12 + var10);
         var6 = Math.max(var6, var13 + var11);
      }

      return new int[]{var3, var5, var4, var6};
   }

   private void a(int var1, int var2, int[] var3) {
      int var4 = var3[0];
      int var5 = var3[1];
      int var6 = var3[2];
      int var7 = var3[3];
      int var8;
      if (var7 > var2) {
         var8 = var7 - var2;
      } else if (var6 < 0) {
         var8 = -var6;
      } else {
         var8 = var7 - var6 - var2;
      }

      this.aGY = var8;
      if (var8 != 0 && (var6 < 0 || var7 > var2)) {
         this.scrollDirection = var6 < 0 ? -1 : 1;
         this.aGZ = true;
         float var9 = var8 / (var2 * 2.0F);
         this.aGR = 1.0F - var9;
         this.aGR = Math.min(1.0F, Math.max(0.1F, this.aGR));
         this.aGS = Math.min(var1, var5) - 6;
         this.aGT = this.aGS + 6;
         this.aGU = 0;
         this.aGV = var2;
         if (var6 < 0) {
            this.a(this.aGP, -var6 + 1);
         }

         this.Tr();
      }
   }

   private void reset() {
      this.aGZ = false;
      this.left = this.right = this.top = this.bottom = 0;
      this.aGS = this.aGT = this.aGU = this.aGV = 0;
      this.aGR = 0.0F;
      this.aGQ = 0.0F;
      this.scrollDirection = 0;
   }

   private void Tr() {
      float var1 = this.aGV - this.aGU;
      float var2 = this.aGR * var1;
      this.aGW = (int)Math.ceil(this.aGU + this.aGQ * (this.aGV - var2));
      this.aGX = (int)Math.ceil(this.aGW + var2);
   }

   public void a(int var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (this.aGZ) {
         if (this.left >= 0 && this.left < var1 - 6 && this.right > 0 && this.right < var1 + (this.right - this.left)) {
            if (var6 && var3 >= this.aGS - 1 && var3 <= this.aGT + 1 && var4 >= this.aGU && var4 <= this.aGV) {
               this.eP = true;
            }

            if (!var6) {
               this.eP = false;
               this.ace = -1;
            }

            float var7 = this.aGQ;
            if (this.eP) {
               if (this.ace != -1) {
                  float var8 = var4 - this.ace;
                  if (var8 != 0.0F) {
                     float var9 = this.aGV - this.aGU;
                     float var10 = this.aGR * var9;
                     float var11 = this.aGV - var10;
                     this.aGQ = (this.aGQ * var11 + var8) / var11;
                  }
               }

               this.ace = var4;
            }

            if (var5 != 0) {
               this.aGQ = this.aGQ + -Math.signum((float)var5) * (10.0F / this.aGY);
            }

            this.aGQ = Math.min(1.0F, Math.max(0.0F, this.aGQ));
            if (this.aGQ != var7) {
               this.Tr();
               int var12 = 0;
               if (this.scrollDirection == 1 && this.bottom - this.top > var2) {
                  var12 = -Math.max(0, this.top - this.aGY) - 2;
               } else if (this.scrollDirection == -1 && this.top < 0) {
                  var12 = this.aGY;
               }

               this.a(this.aGP, Math.round(this.aGQ * -this.aGY) + var12);
            }

            this.Ts();
         }
      }
   }

   public boolean aK(int var1, int var2) {
      return var1 >= this.left && var1 <= this.right;
   }

   private void Ts() {
      db.iW.adW();
      db.iW.adZ();
      db.iW.n(770, 771, 0, 1);
      db.iW.adS();
      db.iW.aen();
      Wf var1 = db.ja;
      var1.a(7, Wf.a.POSITION_COLOR);
      var1.A(this.aGS, this.aGV, 0.0).p(0, 0, 0, 255).endVertex();
      var1.A(this.aGT, this.aGV, 0.0).p(0, 0, 0, 255).endVertex();
      var1.A(this.aGT, this.aGU, 0.0).p(0, 0, 0, 255).endVertex();
      var1.A(this.aGS, this.aGU, 0.0).p(0, 0, 0, 255).endVertex();
      var1.RH();
      var1.a(7, Wf.a.POSITION_COLOR);
      var1.A(this.aGS, this.aGX, 0.0).p(128, 128, 128, 255).endVertex();
      var1.A(this.aGT, this.aGX, 0.0).p(128, 128, 128, 255).endVertex();
      var1.A(this.aGT, this.aGW, 0.0).p(128, 128, 128, 255).endVertex();
      var1.A(this.aGS, this.aGW, 0.0).p(128, 128, 128, 255).endVertex();
      var1.RH();
      var1.a(7, Wf.a.POSITION_COLOR);
      var1.A(this.aGS, this.aGX - 1, 0.0).p(192, 192, 192, 255).endVertex();
      var1.A(this.aGT - 1, this.aGX - 1, 0.0).p(192, 192, 192, 255).endVertex();
      var1.A(this.aGT - 1, this.aGW, 0.0).p(192, 192, 192, 255).endVertex();
      var1.A(this.aGS, this.aGW, 0.0).p(192, 192, 192, 255).endVertex();
      var1.RH();
      db.iW.adT();
      db.iW.aea();
   }

   protected abstract void a(Set<Integer> var1, int var2);
}
