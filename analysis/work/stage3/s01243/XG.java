package net.badlion.a;
import mc.*;

import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class XG {
   public static final double aPx = Math.log10(10.0);
   private static final double[] aPy = new double[65536];
   private static final double[] aPz = new double[360];

   public static double sin(double var0) {
      return aPy[(int)(var0 * 10430.378F) & 65535];
   }

   public static double cos(double var0) {
      return aPy[(int)(var0 * 10430.378F + 16384.0) & 65535];
   }

   public static double dU(int var0) {
      var0 %= 360;
      return aPz[var0 < 0 ? 360 + var0 : var0];
   }

   public static double dV(int var0) {
      var0 += 90;
      var0 %= 360;
      return aPz[var0 < 0 ? 360 + var0 : var0];
   }

   public static int O(int var0, int var1, int var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   public static long a(long var0, long var2, long var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   public static float v(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   public static double E(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   public static int w(double var0) {
      int var2 = (int)var0;
      return var0 < var2 ? var2 - 1 : var2;
   }

   public static int cx(float var0) {
      int var1 = (int)var0;
      return var0 < var1 ? var1 - 1 : var1;
   }

   public static int cy(float var0) {
      int var1 = (int)var0;
      return var0 == var1 ? var1 : var1 + 1;
   }

   public static double x(double var0) {
      return var0 - Math.floor(var0);
   }

   public static int ceil(double var0) {
      int var2 = (int)var0;
      return var0 > var2 ? var2 + 1 : var2;
   }

   public static double abs(double var0) {
      return var0 >= 0.0 ? var0 : -var0;
   }

   public static float cz(float var0) {
      var0 %= 360.0F;
      if (var0 >= 180.0F) {
         var0 -= 360.0F;
      }

      if (var0 < -180.0F) {
         var0 += 360.0F;
      }

      return var0;
   }

   public static double d(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var0 - var6;
      double var14 = var2 - var8;
      double var16 = var4 - var10;
      return var12 * var12 + var14 * var14 + var16 * var16;
   }

   public static double distance(double var0, double var2, double var4, double var6, double var8, double var10) {
      return Math.sqrt(d(var0, var2, var4, var6, var8, var10));
   }

   public static Vector3dc M(float var0, float var1) {
      double var2 = cos(Math.toRadians(var0));
      return new Vector3d(-var2 * sin(Math.toRadians(var1)), -sin(Math.toRadians(var0)), var2 * cos(Math.toRadians(var1)));
   }

   public static float e(float var0, float var1, float var2) {
      return var1 + var0 * (var2 - var1);
   }

   public static float c(float var0, int var1) {
      int var2 = (int)Math.pow(10.0, var1);
      return (float)Math.round(var0 * var2) / var2;
   }

   public static float w(float var0, float var1, float var2) {
      var2 = v((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var2 * var2 * (3.0F - 2.0F * var2);
   }

   public static double atan(double var0) {
      if (!(var0 < -1.0) && !(var0 > 1.0)) {
         double var2 = Math.abs(var0);
         return (Math.PI / 4) * var0 - var0 * (var2 - 1.0) * (0.2447 + 0.0663 * var2);
      } else {
         return Math.atan(var0);
      }
   }

   public static float x(float var0, float var1, float var2) {
      float var3 = (var1 - var0) % (float) (Math.PI * 2);
      if (var3 < -Math.PI) {
         var3 = (float)(var3 + (Math.PI * 2));
      }

      if (var3 >= Math.PI) {
         var3 = (float)(var3 - (Math.PI * 2));
      }

      return var0 + var2 * var3;
   }

   public static float cA(float var0) {
      return -65.0F * var0 + var0 * var0;
   }

   public static float N(float var0, float var1) {
      return (float)(var0 - var1 * Math.floor(var0 / var1));
   }

   public static boolean a(Vector4f var0, float var1, float var2, float var3, float var4) {
      return var0.x == var1 && var0.y == var2 && var0.z == var3 && var0.w == var4;
   }

   public static boolean a(Vector2f var0, float var1, float var2) {
      return var0.x == var1 && var0.y == var2;
   }

   public static float lengthSquared(float var0, float var1, float var2) {
      return var0 * var0 + var1 * var1 + var2 * var2;
   }

   public static double lengthSquared(double var0, double var2, double var4) {
      return var0 * var0 + var2 * var2 + var4 * var4;
   }

   public static float length(float var0, float var1, float var2) {
      return (float)Math.sqrt(lengthSquared(var0, var1, var2));
   }

   public static double length(double var0, double var2, double var4) {
      return Math.sqrt(lengthSquared(var0, var2, var4));
   }

   public static float lengthSquared(float var0, float var1) {
      return var0 * var0 + var1 * var1;
   }

   public static double lengthSquared(double var0, double var2) {
      return var0 * var0 + var2 * var2;
   }

   public static float length(float var0, float var1) {
      return (float)Math.sqrt(lengthSquared(var0, var1));
   }

   public static double length(double var0, double var2) {
      return Math.sqrt(lengthSquared(var0, var2));
   }

   public static float y(float var0, float var1, float var2) {
      return var1 + var0 * cz(var2 - var1);
   }

   public static double signum(double var0) {
      return var0 != 0.0 && !Double.isNaN(var0) ? Math.copySign(1.0, var0) : var0;
   }

   public static boolean F(double var0, double var2, double var4) {
      return Math.abs(var0 - var2) < var4;
   }

   public static float a(Matrix3f var0, float var1, float var2, float var3) {
      return var0.m00 * var1 + var0.m10 * var2 + var0.m20 * var3;
   }

   public static float b(Matrix3f var0, float var1, float var2, float var3) {
      return var0.m01 * var1 + var0.m11 * var2 + var0.m21 * var3;
   }

   public static float c(Matrix3f var0, float var1, float var2, float var3) {
      return var0.m02 * var1 + var0.m12 * var2 + var0.m22 * var3;
   }

   public static float a(Matrix4f var0, float var1, float var2, float var3, float var4) {
      return var0.m00() * var1 + var0.m10() * var2 + var0.m20() * var3 + var0.m30() * var4;
   }

   public static float b(Matrix4f var0, float var1, float var2, float var3, float var4) {
      return var0.m01() * var1 + var0.m11() * var2 + var0.m21() * var3 + var0.m31() * var4;
   }

   public static float c(Matrix4f var0, float var1, float var2, float var3, float var4) {
      return var0.m02() * var1 + var0.m12() * var2 + var0.m22() * var3 + var0.m32() * var4;
   }

   public static float d(Matrix4f var0, float var1, float var2, float var3, float var4) {
      return var0.m03() * var1 + var0.m13() * var2 + var0.m23() * var3 + var0.m33() * var4;
   }

   public static float a(Matrix4f var0, float var1, float var2, float var3) {
      return var0.m00() * var1 + var0.m10() * var2 + var0.m20() * var3 + var0.m30();
   }

   public static float b(Matrix4f var0, float var1, float var2, float var3) {
      return var0.m01() * var1 + var0.m11() * var2 + var0.m21() * var3 + var0.m31();
   }

   public static float c(Matrix4f var0, float var1, float var2, float var3) {
      return var0.m02() * var1 + var0.m12() * var2 + var0.m22() * var3 + var0.m32();
   }

   public static void a(Matrix4f var0, Vector3f var1, Vector3f var2) {
      float var3 = var1.x;
      float var4 = var1.y;
      float var5 = var1.z;
      var2.x = var0.m00() * var3 + var0.m10() * var4 + var0.m20() * var5 + var0.m30();
      var2.y = var0.m01() * var3 + var0.m11() * var4 + var0.m21() * var5 + var0.m31();
      var2.z = var0.m02() * var3 + var0.m12() * var4 + var0.m22() * var5 + var0.m32();
   }

   public static double log2(double var0) {
      return Math.log(var0) / Math.log(2.0);
   }

   public static boolean isPowerOfTwo(int var0) {
      return var0 != 0 && (var0 & var0 - 1) == 0;
   }

   static {
      for (int var0 = 0; var0 < 65536; var0++) {
         aPy[var0] = Math.sin(var0 * Math.PI * 2.0 / 65536.0);
      }

      for (int var1 = 0; var1 < 360; var1++) {
         aPz[var1] = Math.sin(Math.toRadians(var1));
      }
   }
}
