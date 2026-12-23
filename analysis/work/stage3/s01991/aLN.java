package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

public class aLN {
   private final aLM cPh;
   private final aLM cPi;
   private final aLM cPj;
   private int[] cPk = new int[0];
   private int[] cPl = new int[0];
   private int[] cPm = new int[0];

   protected aLN(aLM var1, @Nullable aLM var2, @Nullable aLM var3) {
      if (var2 != null || var3 != null) {
         if (var2 == null) {
            var2 = var1;
         }

         if (var3 == null) {
            var3 = var2;
         }
      }

      this.cPh = var1;
      this.cPi = var2;
      this.cPj = var3;
   }

   public boolean a(Yc var1, float var2, Uu var3, boolean var4, float var5, float var6) {
      int var7 = var3.getWidth() * var3.getHeight();
      if (this.cPm.length != var7) {
         this.cPm = new int[var7];
      }

      var3.Wk().get(this.cPm);
      boolean var8 = this.a(var1, var2, this.cPm, var4, var5, var6);
      if (var8) {
         var3.Wk().put(this.cPm);
      }

      return var8;
   }

   public boolean a(Yc var1, float var2, int[] var3, boolean var4, float var5, float var6) {
      if (this.cPi == null && this.cPj == null) {
         return this.cPh.a(var1, var2, var3, var4, var5);
      } else if (var1.ani() != XT.END && var1.ani() != XT.NETHER) {
         float var7 = var1.cC(var6);
         float var8 = var1.cD(var6);
         float var9 = 1.0E-4F;
         boolean var10 = var7 > var9;
         boolean var11 = var8 > var9;
         if (!var10 && !var11) {
            return this.cPh.a(var1, var2, var3, var4, var5);
         } else {
            if (var7 > 0.0F) {
               var8 /= var7;
            }

            float var12 = 1.0F - var7;
            float var13 = var7 - var8;
            if (this.cPk.length != var3.length) {
               this.cPk = new int[var3.length];
               this.cPl = new int[var3.length];
            }

            int var14 = 0;
            int[][] var15 = new int[][]{var3, this.cPk, this.cPl};
            float[] var16 = new float[3];
            if (var12 > var9 && this.cPh.a(var1, var2, var15[var14], var4, var5)) {
               var16[var14] = var12;
               var14++;
            }

            if (var13 > var9 && this.cPi != null && this.cPi.a(var1, var2, var15[var14], var4, var5)) {
               var16[var14] = var13;
               var14++;
            }

            if (var8 > var9 && this.cPj != null && this.cPj.a(var1, var2, var15[var14], var4, var5)) {
               var16[var14] = var8;
               var14++;
            }

            if (var14 == 2) {
               return this.a(var15[0], var16[0], var15[1], var16[1]);
            } else {
               return var14 == 3 ? this.a(var15[0], var16[0], var15[1], var16[1], var15[2], var16[2]) : true;
            }
         }
      } else {
         return this.cPh.a(var1, var2, var3, var4, var5);
      }
   }

   private boolean a(int[] var1, float var2, int[] var3, float var4) {
      if (var3.length != var1.length) {
         return false;
      } else {
         for (int var5 = 0; var5 < var1.length; var5++) {
            int var6 = var1[var5];
            int var7 = var6 >> 16 & 0xFF;
            int var8 = var6 >> 8 & 0xFF;
            int var9 = var6 & 0xFF;
            int var10 = var3[var5];
            int var11 = var10 >> 16 & 0xFF;
            int var12 = var10 >> 8 & 0xFF;
            int var13 = var10 & 0xFF;
            int var14 = (int)(var7 * var2 + var11 * var4);
            int var15 = (int)(var8 * var2 + var12 * var4);
            int var16 = (int)(var9 * var2 + var13 * var4);
            var1[var5] = 267386880 | var14 << 16 | var15 << 8 | var16;
         }

         return true;
      }
   }

   private boolean a(int[] var1, float var2, int[] var3, float var4, int[] var5, float var6) {
      if (var3.length == var1.length && var5.length == var1.length) {
         for (int var7 = 0; var7 < var1.length; var7++) {
            int var8 = var1[var7];
            int var9 = var8 >> 16 & 0xFF;
            int var10 = var8 >> 8 & 0xFF;
            int var11 = var8 & 0xFF;
            int var12 = var3[var7];
            int var13 = var12 >> 16 & 0xFF;
            int var14 = var12 >> 8 & 0xFF;
            int var15 = var12 & 0xFF;
            int var16 = var5[var7];
            int var17 = var16 >> 16 & 0xFF;
            int var18 = var16 >> 8 & 0xFF;
            int var19 = var16 & 0xFF;
            int var20 = (int)(var9 * var2 + var13 * var4 + var17 * var6);
            int var21 = (int)(var10 * var2 + var14 * var4 + var18 * var6);
            int var22 = (int)(var11 * var2 + var15 * var4 + var19 * var6);
            var1[var7] = 267386880 | var20 << 16 | var21 << 8 | var22;
         }

         return true;
      } else {
         return false;
      }
   }
}
