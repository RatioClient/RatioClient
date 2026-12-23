package net.badlion.clientcommon.util;
import mc.*;

import java.awt.Color;
import net.badlion.a.XG;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.db;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class W {
   private static final U cEg = new U(-1);

   public static int c(U var0) {
      return S(var0.getAlpha(), var0.getRed(), var0.getGreen(), var0.getBlue());
   }

   public static int S(int var0, int var1, int var2, int var3) {
      var0 = var0 << 24 & 0xFF000000;
      var1 = var1 << 16 & 0xFF0000;
      var2 = var2 << 8 & 0xFF00;
      var3 &= 255;
      return var0 | var1 | var2 | var3;
   }

   public static Color mo(String var0) {
      long var1 = Long.valueOf(var0, 16);
      float var3 = (float)(var1 >> 16 & 255L) / 255.0F;
      float var4 = (float)(var1 >> 8 & 255L) / 255.0F;
      float var5 = (float)(var1 & 255L) / 255.0F;
      float var6 = (float)(var1 >> 24 & 255L) / 255.0F;
      return new Color(var3, var4, var5, var6);
   }

   public static U ij(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      int var4 = var0 >> 24 & 0xFF;
      return new U(var1, var2, var3, var4);
   }

   public static void a(U var0) {
      db.iW.aeq();
      db.iW.color(var0.getRed() / 255.0F, var0.getGreen() / 255.0F, var0.getBlue() / 255.0F, var0.getAlpha() / 255.0F);
   }

   public static void f(Vector4f var0) {
      db.iW.color(var0.x(), var0.y(), var0.z(), var0.w());
   }

   public static void aeq() {
      a(cEg);
   }

   @aBP
   public static void bindHexColorRGBA(int var0) {
      v(var0, false);
   }

   public static void v(int var0, boolean var1) {
      float var2 = (var0 >> 16 & 0xFF) / 255.0F;
      float var3 = (var0 >> 8 & 0xFF) / 255.0F;
      float var4 = (var0 & 0xFF) / 255.0F;
      float var5 = (var0 >> 24 & 0xFF) / 255.0F;
      if (!var1) {
         var5 = (float)(var5 * 0.9);
      }

      db.iW.aeq();
      db.iW.color(var2, var3, var4, var5);
   }

   public static int getRed(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int getGreen(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static int getBlue(int var0) {
      return var0 & 0xFF;
   }

   public static int getAlpha(int var0) {
      return var0 >> 24 & 0xFF;
   }

   public static int o(int var0, float var1) {
      return var0 & 16777215 | (int)(var1 * 255.0F) << 24;
   }

   public static Color J(float var0, float var1, float var2) {
      int var3 = (int)(var0 * 6.0F);
      float var4 = var0 * 6.0F - var3;
      float var5 = var2 * (1.0F - var1);
      float var6 = var2 * (1.0F - var4 * var1);
      float var7 = var2 * (1.0F - (1.0F - var4) * var1);
      switch (var3) {
         case 0:
            return new Color(var2, var7, var5);
         case 1:
            return new Color(var6, var2, var5);
         case 2:
            return new Color(var5, var2, var7);
         case 3:
            return new Color(var5, var6, var2);
         case 4:
            return new Color(var7, var5, var2);
         case 5:
            return new Color(var2, var5, var6);
         default:
            throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + var0 + ", " + var1 + ", " + var2);
      }
   }

   public static U a(U var0, U var1, double var2) {
      if (Double.isNaN(var2) || var2 < 0.0) {
         var2 = 0.0;
      }

      if (var2 > 1.0) {
         var2 = 1.0;
      }

      int var4 = (int)(var0.getAlpha() * var2 + var1.getAlpha() * (1.0 - var2));
      int var5 = (int)(var0.getRed() * var2 + var1.getRed() * (1.0 - var2));
      int var6 = (int)(var0.getGreen() * var2 + var1.getGreen() * (1.0 - var2));
      int var7 = (int)(var0.getBlue() * var2 + var1.getBlue() * (1.0 - var2));
      return new U(var5, var6, var7, var4);
   }

   @aBP
   public static int getChromaColor(int var0, int var1) {
      return Color.HSBtoRGB((float)((System.currentTimeMillis() - var0 * 10 - var1 * 10) % 2000L) / 2000.0F, 0.8F, 0.8F);
   }

   @aBP
   public static int getChromaColor(float var0, int var1, int var2) {
      return Color.HSBtoRGB((float)((System.currentTimeMillis() * (Math.round(10.0F * var0) / 5.0) - var1 * 10 - var2 * 10) % 2000.0) / 2000.0F, 0.8F, 0.8F);
   }

   public static int a(float var0, double var1, double var3) {
      return Color.HSBtoRGB((float)((System.currentTimeMillis() * (Math.round(10.0F * var0) / 5.0) - var1 * 10.0 - var3 * 10.0) % 2000.0) / 2000.0F, 0.8F, 0.8F);
   }

   public static int j(double var0, double var2) {
      return Color.HSBtoRGB((float)((System.currentTimeMillis() - var0 * 10.0 - var2 * 10.0) % 2000.0) / 2000.0F, 0.8F, 0.8F);
   }

   @aBP
   public static int getChromaColor(float var0, double var1, double var3, double var5, float var7) {
      return Color.HSBtoRGB(
         (float)((System.currentTimeMillis() * (Math.round(10.0F * var0) / 5.0) - var1 * 20.0 - var3 * 20.0 - var5 * 20.0) % 2000.0) / 2000.0F, var7, 0.8F
      );
   }

   @aBP
   public static int getChromaColor(float var0, double var1, double var3, double var5) {
      return getChromaColor(var0, var1, var3, var5, 0.8F);
   }

   public static int ik(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      int var4 = var0 >> 24 & 0xFF;
      return var4 << 24 | var3 << 16 | var2 << 8 | var1;
   }

   public static int il(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      int var4 = var0 >> 24 & 0xFF;
      return var4 << 24 | var3 << 16 | var2 << 8 | var1;
   }

   public static int im(int var0) {
      int var1 = var0 >> 24 & 0xFF;
      int var2 = var0 >> 16 & 0xFF;
      int var3 = var0 >> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      return var3 << 24 | var2 << 16 | var1 << 8 | var4;
   }

   public static int E(float var0, float var1, float var2, float var3) {
      int var4 = (int)(var0 * 255.0F);
      int var5 = (int)(var1 * 255.0F);
      int var6 = (int)(var2 * 255.0F);
      int var7 = (int)(var3 * 255.0F);
      return var4 << 24 | var5 << 16 | var6 << 8 | var7;
   }

   public static float aq(int var0, int var1, int var2) {
      int var3 = Math.max(Math.max(var0, var1), var2);
      if (var3 != 0) {
         int var4 = Math.min(Math.min(var0, var1), var2);
         return (float)(var3 - var4) / var3;
      } else {
         return 0.0F;
      }
   }

   public static float d(U var0) {
      return aq(var0.getRed(), var0.getGreen(), var0.getBlue());
   }

   public static float O(aCN var0) {
      return d(var0.Ay());
   }

   public static void g(Vector3f var0) {
      float var1 = 1.0F;
      float var2 = 0.6666667F;
      float var3 = 0.33333334F;
      float var4 = 3.0F;
      float var5 = var0.x + var1;
      float var6 = var0.x + var2;
      float var7 = var0.x + var3;
      var5 -= XG.cx(var5);
      var6 -= XG.cx(var6);
      var7 -= XG.cx(var7);
      var5 *= 6.0F;
      var6 *= 6.0F;
      var7 *= 6.0F;
      var5 -= var4;
      var6 -= var4;
      var7 -= var4;
      float var8 = Math.abs(var5);
      float var9 = Math.abs(var6);
      float var10 = Math.abs(var7);
      float var11 = var8 - var1;
      float var12 = var9 - var1;
      float var13 = var10 - var1;
      var11 = XG.v(var11, 0.0F, 1.0F);
      var12 = XG.v(var12, 0.0F, 1.0F);
      var13 = XG.v(var13, 0.0F, 1.0F);
      float var14 = K(var1, var11, var0.y);
      float var15 = K(var1, var12, var0.y);
      float var16 = K(var1, var13, var0.y);
      var0.x = var14 * var0.z;
      var0.y = var15 * var0.z;
      var0.z = var16 * var0.z;
   }

   public static void h(Vector3f var0) {
      float var1 = 0.0F;
      float var2 = -0.33333334F;
      float var3 = 0.6666667F;
      float var4 = -1.0F;
      float var5 = var0.y < var0.z ? 0.0F : 1.0F;
      float var6 = K(var0.z, var0.y, var5);
      float var7 = K(var0.y, var0.z, var5);
      float var8 = K(var4, var1, var5);
      float var9 = K(var3, var2, var5);
      float var10 = var0.x < var6 ? 0.0F : 1.0F;
      float var11 = K(var6, var0.x, var10);
      float var12 = K(var7, var7, var10);
      float var13 = K(var9, var8, var10);
      float var14 = K(var0.x, var6, var10);
      float var15 = var11 - Math.min(var14, var12);
      float var16 = 1.0E-10F;
      var0.x = Math.abs(var13 + (var14 - var12) / (6.0F * var15 + var16));
      var0.y = var15 / (var11 + var16);
      var0.z = var11;
   }

   public static void a(Vector3f var0, float var1, float var2) {
      float var3 = 0.125F * -Math.abs(var0.x % 16.0F - 8.0F) + 1.0F;
      float var4 = 0.125F * -Math.abs(var0.y % 16.0F - 8.0F) + 1.0F;
      float var5 = 0.125F * -Math.abs(var0.z % 16.0F - 8.0F) + 1.0F;
      h(var0.set(var3, var4, var5));
      var0.x = (var0.x + var1) % 1.0F;
      var0.y = var2;
      var0.z = 1.0F;
      g(var0);
   }

   private static float K(float var0, float var1, float var2) {
      return var0 * (1.0F - var2) + var1 * var2;
   }

   public static int bW(int var0, int var1) {
      return var0 & 16777215 | var1 << 24;
   }

   public static int bX(int var0, int var1) {
      return var0 & -16711681 | var1 << 16;
   }

   public static int bY(int var0, int var1) {
      return var0 & -65281 | var1 << 8;
   }

   public static int bZ(int var0, int var1) {
      return var0 & -256 | var1;
   }

   public static int in(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      int var4 = var0 >> 24 & 0xFF;
      return var1 << 24 | var2 << 16 | var3 << 8 | var4;
   }

   public static int io(int var0) {
      int var1 = var0 >> 24 & 0xFF;
      int var2 = var0 >> 16 & 0xFF;
      int var3 = var0 >> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      return var4 << 24 | var3 << 16 | var2 << 8 | var1;
   }

   public static float ip(int var0) {
      boolean var1 = var0 == -1;
      float var2 = Float.intBitsToFloat(var0);
      return !var1 && Float.isNaN(var2) ? Float.intBitsToFloat(var0 & -16777217) : var2;
   }

   public static int iq(int var0) {
      int var1 = var0 >> 24 & 0xFF;
      int var2 = var0 >> 16 & 0xFF;
      int var3 = var0 >> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      return var4 << 24 | var1 << 16 | var2 << 8 | var3;
   }

   public static int ir(int var0) {
      int var1 = var0 >> 24 & 0xFF;
      int var2 = var0 >> 16 & 0xFF;
      int var3 = var0 >> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      return var3 << 24 | var1 << 16 | var2 << 8 | var4;
   }
}
