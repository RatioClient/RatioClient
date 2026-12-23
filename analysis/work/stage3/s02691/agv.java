package net.badlion.a;
import mc.*;

public class agv {
   public static float e(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public static double a(double var0, double var2, double var4, double var6, double var8) {
      double var10 = -0.5 * var0 + 1.5 * var2 - 1.5 * var4 + 0.5 * var6;
      double var12 = var0 - 2.5 * var2 + 2.0 * var4 - 0.5 * var6;
      double var14 = -0.5 * var0 + 0.5 * var4;
      return ((var10 * var8 + var12) * var8 + var14) * var8 + var2;
   }

   public static float d(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var3 - var2 - var0 + var1;
      float var6 = var0 - var1 - var5;
      float var7 = var2 - var0;
      return ((var5 * var4 + var6) * var4 + var7) * var4 + var1;
   }

   public static float C(float var0, float var1, float var2, float var3) {
      float var4 = var2;
      float var5 = e(0.0F, var0, var1, 1.0F, var2);
      float var6 = Math.copySign(0.1F, var2 - var5);

      while (Math.abs(var2 - var5) > var3) {
         var4 += var6;
         var5 = e(0.0F, var0, var1, 1.0F, var4);
         if (Math.copySign(var6, var2 - var5) != var6) {
            var6 *= -0.25F;
         }
      }

      return var4;
   }

   public static float A(float var0, float var1, float var2) {
      return C(var0, var1, var2, 5.0E-4F);
   }

   public static float e(float var0, float var1, float var2, float var3, float var4) {
      float var5 = e(var0, var1, var4);
      float var6 = e(var1, var2, var4);
      float var7 = e(var2, var3, var4);
      float var8 = e(var5, var6, var4);
      float var9 = e(var6, var7, var4);
      return e(var8, var9, var4);
   }

   public static float O(float var0, float var1) {
      float var2 = var0 - var1;
      if (!(var2 > 180.0F) && !(var2 < -180.0F)) {
         return var1;
      } else {
         var2 = Math.copySign(360.0F - Math.abs(var2), var2);
         return var0 + var2;
      }
   }

   public static float B(float var0, float var1, float var2) {
      var2 *= 2.0F;
      if (var2 < 1.0F) {
         return var0 + (var1 - var0) / 2.0F * var2 * var2 * var2;
      } else {
         var2 -= 2.0F;
         return var0 + (var1 - var0) / 2.0F * (var2 * var2 * var2 + 2.0F);
      }
   }

   public static double H(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   public static double b(double var0, double var2, double var4, double var6, double var8) {
      double var10 = var6 - var4 - var0 + var2;
      double var12 = var0 - var2 - var10;
      double var14 = var4 - var0;
      return ((var10 * var8 + var12) * var8 + var14) * var8 + var2;
   }

   public static double d(double var0, double var2, double var4, double var6) {
      double var8 = var4;
      double var10 = c(0.0, var0, var2, 1.0, var4);
      double var12 = Math.copySign(0.1F, var4 - var10);

      while (Math.abs(var4 - var10) > var6) {
         var8 += var12;
         var10 = c(0.0, var0, var2, 1.0, var8);
         if (Math.copySign(var12, var4 - var10) != var12) {
            var12 *= -0.25;
         }
      }

      return var8;
   }

   public static double a(double var0, double var2, float var4) {
      return d(var0, var2, var4, 5.0E-4F);
   }

   public static double c(double var0, double var2, double var4, double var6, double var8) {
      double var10 = H(var0, var2, var8);
      double var12 = H(var2, var4, var8);
      double var14 = H(var4, var6, var8);
      double var16 = H(var10, var12, var8);
      double var18 = H(var12, var14, var8);
      return H(var16, var18, var8);
   }

   public static double d(double var0, double var2) {
      double var4 = var0 - var2;
      if (!(var4 > 180.0) && !(var4 < -180.0)) {
         return var2;
      } else {
         var4 = Math.copySign(360.0 - Math.abs(var4), var4);
         return var0 + var4;
      }
   }

   public static float C(float var0, float var1, float var2) {
      return f(var0, 0.0F, var2, var1 - var2, var1);
   }

   public static float f(float var0, float var1, float var2, float var3, float var4) {
      if (var0 < var1 || var0 > var4) {
         return 0.0F;
      } else if (var0 < var2) {
         return (var0 - var1) / (var2 - var1);
      } else {
         return var0 > var3 ? 1.0F - (var0 - var3) / (var4 - var3) : 1.0F;
      }
   }
}
