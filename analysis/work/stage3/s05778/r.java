package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.UI;
import net.badlion.a.Vw;
import net.badlion.a.db;

public class r {
   public static aF.a a(
      UI var0, boolean var1, boolean var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      aF.a var12 = a(var0, var3, var4, var5);
      if (var1) {
         var12.M(0.0F, 0.2F, 0.0F);
      }

      if (var2) {
         float var13 = 2.0F;
         float var14 = 1.4F;
         var12.L(var14 / var13, var14 / var13, var14 / var13);
         var12.M(0.0F, 1.0F, 0.0F);
      }

      a(var12, var6, var7, var8, var9, var10, var11);
      var12.M(0.0F, -0.25F, 0.0F);
      var12.F(180.0F, 0.0F, 1.0F, 0.0F);
      float var15 = 0.625F;
      var12.L(var15, -var15, -var15);
      var12.M(-0.5F, -0.5F, -0.5F);
      return var12;
   }

   private static float I(float var0, float var1, float var2) {
      float var3 = var1 - var0;

      while (var3 < -180.0F) {
         var3 += 360.0F;
      }

      while (var3 >= 180.0F) {
         var3 -= 360.0F;
      }

      return var0 + var2 * var3;
   }

   public static aF.a a(
      UI var0,
      boolean var1,
      boolean var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      boolean var12
   ) {
      aF.a var13 = a(var0, var3, var4, var5);
      if (var2) {
         float var14 = 0.5F;
         var13.M(0.0F, 0.625F, 0.0F);
         var13.F(-20.0F, -1.0F, 0.0F, 0.0F);
         var13.L(var14, var14, var14);
      }

      a(var13, var6, var7, var8, var9, var10, var11);
      var13.M(-0.0625F, 0.4375F, 0.0625F);
      if (var12) {
         var13.M(0.0F, 0.1875F, -0.3125F);
         var13.F(20.0F, 1.0F, 0.0F, 0.0F);
         var13.F(45.0F, 0.0F, 1.0F, 0.0F);
         float var15 = 0.375F;
         var13.L(-var15, -var15, var15);
      }

      if (var1) {
         var13.M(0.0F, 0.203125F, 0.0F);
      }

      return var13;
   }

   private static aF.a a(UI var0, float var1, float var2, float var3) {
      aF.a var4 = new aF.a();
      Vw var5 = db.minecraft.getRenderManager();
      double var6 = var0.Xu() + (var0.lO() - var0.Xu()) * var3 - var5.acs();
      double var8 = var0.Xv() + (var0.lP() - var0.Xv()) * var3 - var5.act();
      double var10 = var0.Xw() + (var0.lQ() - var0.Xw()) * var3 - var5.acu();
      var4.M((float)var6, (float)var8, (float)var10);
      float var12 = I(var1, var2, var3);
      var4.F(180.0F - var12, 0.0F, 1.0F, 0.0F);
      var4.L(-1.0F, -1.0F, 1.0F);
      if (var0.Wz()) {
         float var13 = 0.9375F;
         var4.L(var13, var13, var13);
      }

      var4.M(0.0F, -1.5078125F, 0.0F);
      return var4;
   }

   private static void a(aF.a var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      if (var4 != 0.0F || var5 != 0.0F || var6 != 0.0F) {
         var0.M(var1 * 0.0625F, var2 * 0.0625F, var3 * 0.0625F);
         if (var6 != 0.0F) {
            var0.F(var6 * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
         }

         if (var5 != 0.0F) {
            var0.F(var5 * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
         }

         if (var4 != 0.0F) {
            var0.F(var4 * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
         }
      } else if (var1 != 0.0F || var2 != 0.0F || var3 != 0.0F) {
         var0.M(var1 * 0.0625F, var2 * 0.0625F, var3 * 0.0625F);
      }
   }

   public static void a(aF.a var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      var0.M(var1, var2, var3);
      var0.F(var5, 0.0F, 1.0F, 0.0F);
      var0.F(var4, 1.0F, 0.0F, 0.0F);
      var0.F(var6, 0.0F, 0.0F, 1.0F);
      var0.L(var7, var8, var9);
   }
}
