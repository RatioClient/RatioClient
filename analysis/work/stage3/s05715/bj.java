package net.badlion.clientcommon.util;
import mc.*;

import java.lang.reflect.Array;
import net.badlion.a.Vw;
import net.badlion.a.db;
import org.joml.Math;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;

public class bj<T> {
   private static final Matrix4f dv = new Matrix4f();
   private static final Quaternionf axl = new Quaternionf();
   private static final Quaternionf axm = new Quaternionf();
   private static final Vector3f cGR = new Vector3f();
   private static final Vector3f cGS = new Vector3f();
   private static final Vector3f scale = new Vector3f();

   public static <T> T[][] a(Class<? extends T> var0, T[][] var1, int var2) {
      Object[][] var3 = (Object[][])Array.newInstance(var0, var2, var2);

      for (int var4 = 0; var4 < var2; var4++) {
         for (int var5 = 0; var5 < var2; var5++) {
            var3[var4][var5] = var1[var4][var2 - 1 - var5];
         }
      }

      return (T[][])var3;
   }

   public static <T> T[][] b(Class<? extends T> var0, T[][] var1, int var2) {
      Object[][] var3 = (Object[][])Array.newInstance(var0, var2, var2);

      for (int var4 = 0; var4 < var2; var4++) {
         for (int var5 = 0; var5 < var2; var5++) {
            var3[var4][var5] = var1[var2 - 1 - var4][var5];
         }
      }

      return (T[][])var3;
   }

   public static <T> T[][] c(Class<? extends T> var0, T[][] var1, int var2) {
      Object[][] var3 = (Object[][])Array.newInstance(var0, var2, var2);

      for (int var4 = 0; var4 < var2; var4++) {
         for (int var5 = 0; var5 < var2; var5++) {
            var3[var5][var2 - 1 - var4] = var1[var4][var5];
         }
      }

      return (T[][])var3;
   }

   public static <T> T[][] a(Class<? extends T> var0, T[][] var1, int var2, int var3) {
      Object[][] var4 = (Object[][])Array.newInstance(var0, var2, var3);

      for (int var5 = 0; var5 < var2; var5++) {
         var4[var5] = (Object[])var1[var5].clone();
      }

      return (T[][])var4;
   }

   public static <T> String a(T[][] var0) {
      StringBuilder var1 = new StringBuilder();

      for (Object[] var5 : var0) {
         for (Object var9 : var5) {
            if (var9 == null) {
               var1.append('O');
            } else {
               var1.append(var9.toString());
            }
         }
      }

      return var1.toString();
   }

   public static Matrix4f a(Matrix4f var0, Matrix4f var1, Matrix4f var2, float var3) {
      Quaternionf var4 = axl.identity();
      Quaternionf var5 = axm.identity();
      var0.getUnnormalizedRotation(var4);
      var1.getUnnormalizedRotation(var5);
      a(var5, var3, var4, var4);
      Vector3f var6 = scale.zero();
      var1.getScale(var6);
      Vector3f var7 = cGR.zero();
      Vector3f var8 = cGS.zero();
      var0.getTranslation(var7);
      var1.getTranslation(var8);
      Vw var9 = db.minecraft.getRenderManager();
      var7.lerp(var8, var3).add((float)(-var9.acs()), (float)(-var9.act()), (float)(-var9.acu()));
      var4.get(var2);
      var2.m30(var7.x);
      var2.m31(var7.y);
      var2.m32(var7.z);
      var2.scale(var6);
      return var2;
   }

   public static void a(Matrix4f var0, Vector3f var1) {
      Matrix4f var2 = dv.identity();
      Vector3f var3 = cGR.zero();
      var3.set(var0.m00(), var0.m01(), var0.m02());
      var3.normalize();
      var2.m00(var3.x);
      var2.m01(var3.y);
      var2.m02(var3.z);
      var3.set(var0.m10(), var0.m11(), var0.m12());
      var3.normalize();
      var2.m10(var3.x);
      var2.m11(var3.y);
      var2.m12(var3.z);
      var3.set(var0.m20(), var0.m21(), var0.m22());
      var3.normalize();
      var2.m20(var3.x);
      var2.m21(var3.y);
      var2.m22(var3.z);
      Quaternionf var4 = axl.setFromNormalized(var2);
      float var5 = Math.sqrt(var4.x * var4.x + var4.y * var4.y + var4.z * var4.z);
      float var6 = (float)atan2(var4.w, var5);
      float var7 = Math.sqrt(var4.x * var4.x + var4.z * var4.z);
      float var8 = (float)atan2(var4.y, var7);
      float var9 = (float)atan2(var4.z, var4.x);
      var1.x = var6;
      var1.y = var8;
      var1.z = var9;
   }

   public static void a(Matrix4f var0, Matrix4f var1, Matrix4f var2) {
      if (var0 == null) {
         var0 = var1;
      }

      Vector3f var3 = cGR;
      var3.set(var0.m00(), var0.m01(), var0.m02());
      float var4 = var3.length();
      var3.normalize();
      var2.m00(var3.x);
      var2.m01(var3.y);
      var2.m02(var3.z);
      var3.set(var0.m10(), var0.m11(), var0.m12());
      float var5 = var3.length();
      var3.normalize();
      var2.m10(var3.x);
      var2.m11(var3.y);
      var2.m12(var3.z);
      var3.set(var0.m20(), var0.m21(), var0.m22());
      float var6 = var3.length();
      var3.normalize();
      var2.m20(var3.x);
      var2.m21(var3.y);
      var2.m22(var3.z);
      Quaternionf var7 = axl.identity().setFromNormalized(var2);
      var3.set(var1.m00(), var1.m01(), var1.m02());
      var3.normalize();
      var2.m00(var3.x);
      var2.m01(var3.y);
      var2.m02(var3.z);
      var3.set(var1.m10(), var1.m11(), var1.m12());
      var3.normalize();
      var2.m10(var3.x);
      var2.m11(var3.y);
      var2.m12(var3.z);
      var3.set(var1.m20(), var1.m21(), var1.m22());
      var3.normalize();
      var2.m20(var3.x);
      var2.m21(var3.y);
      var2.m22(var3.z);
      Quaternionf var8 = axm.identity().setFromNormalized(var2);
      float var9 = Math.sqrt(var7.x * var7.x + var7.y * var7.y + var7.z * var7.z);
      float var10 = (float)atan2(var7.w, var9);
      float var11 = Math.sqrt(var7.x * var7.x + var7.z * var7.z);
      float var12 = (float)atan2(var7.y, var11);
      float var13 = (float)atan2(var7.z, var7.x);
      var2.m00(var10);
      var2.m01(var12);
      var2.m02(var13);
      var2.m10(var0.m30());
      var2.m11(var0.m31());
      var2.m12(var0.m32());
      var9 = Math.sqrt(var8.x * var8.x + var8.y * var8.y + var8.z * var8.z);
      var10 = (float)atan2(var8.w, var9);
      var11 = Math.sqrt(var8.x * var8.x + var8.z * var8.z);
      var12 = (float)atan2(var8.y, var11);
      var13 = (float)atan2(var8.z, var8.x);
      var2.m20(var10);
      var2.m21(var12);
      var2.m22(var13);
      var2.m30(var1.m30());
      var2.m31(var1.m31());
      var2.m32(var1.m32());
      var2.m03(var4);
      var2.m13(var5);
      var2.m23(var6);
   }

   private static double atan2(double var0, double var2) {
      double var4 = var2 >= 0.0 ? var2 : -var2;
      double var6 = var0 >= 0.0 ? var0 : -var0;
      double var8 = (var4 < var6 ? var4 : var6) / (var4 > var6 ? var4 : var6);
      double var10 = var8 * var8;
      double var12 = ((-0.0464964749 * var10 + 0.15931422) * var10 - 0.327622764) * var10 * var8 + var8;
      if (var6 > var4) {
         var12 = 1.57079637 - var12;
      }

      if (var2 < 0.0) {
         var12 = 3.14159274 - var12;
      }

      return var0 >= 0.0 ? var12 : -var12;
   }

   public static Quaternionf a(Quaternionfc var0, float var1, Quaternionf var2, Quaternionf var3) {
      float var4 = Math.fma(var2.x, var0.x(), Math.fma(var2.y, var0.y(), Math.fma(var2.z, var0.z(), var2.w * var0.w())));
      float var5 = Math.abs(var4);
      float var6;
      float var7;
      if (1.0F - var5 > 1.0E-6F) {
         float var8 = 1.0F - var5 * var5;
         float var9 = Math.invsqrt(var8);
         float var10 = (float)atan2(var8 * var9, var5);
         var6 = (float)(Math.sin((1.0 - var1) * var10) * var9);
         var7 = Math.sin(var1 * var10) * var9;
      } else {
         var6 = 1.0F - var1;
         var7 = var1;
      }

      var7 = var4 >= 0.0F ? var7 : -var7;
      var3.x = Math.fma(var6, var2.x, var7 * var0.x());
      var3.y = Math.fma(var6, var2.y, var7 * var0.y());
      var3.z = Math.fma(var6, var2.z, var7 * var0.z());
      var3.w = Math.fma(var6, var2.w, var7 * var0.w());
      return var2;
   }
}
