package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class asq {
   public static Pair<asq.a, asq.a> i(Vector3d var0) {
      double var1 = j(var0);
      int var3 = 0;
      int var4 = 0;
      Vector3d var5 = null;
      Vector3d var6 = null;
      double var7 = 0.0;
      double var9 = Double.MAX_VALUE;

      for (int var11 = 150; var11 < 250; var11++) {
         double var12 = Math.PI * var11 / 200.0;
         Pair var14 = U(var1, var12, var0.y);
         double var15 = var0.distanceSquared((Vector3dc)var14.getA());
         if (var15 < var9) {
            var9 = var15;
            var7 = var12;
            var3 = (Integer)var14.getB();
            var5 = (Vector3d)var14.getA();
         }
      }

      double var27 = 0.0;
      double var13 = Double.MAX_VALUE;

      for (int var28 = 250; var28 < 300; var28++) {
         double var16 = Math.PI * var28 / 200.0;
         Pair var18 = U(var1, var16, var0.y);
         double var19 = var0.distanceSquared((Vector3dc)var18.getA());
         if (var19 < var13) {
            var13 = var19;
            var27 = var16;
            var4 = (Integer)var18.getB();
            var6 = (Vector3d)var18.getA();
         }
      }

      double var29 = -Math.sin(var1) * Math.cos(var7);
      double var17 = -Math.sin(var7);
      double var30 = Math.cos(var1) * Math.cos(var7);
      double var21 = -Math.sin(var1) * Math.cos(var27);
      double var23 = -Math.sin(var27);
      double var25 = Math.cos(var1) * Math.cos(var27);
      return Pair.of(
         new asq.a(new Vector3d(var29 * 10.0, var17 * 10.0, var30 * 10.0), var3, var5),
         new asq.a(new Vector3d(var21 * 10.0, var23 * 10.0, var25 * 10.0), var4, var6)
      );
   }

   public static Pair<Vector3d, Integer> U(double var0, double var2, double var4) {
      float var6 = db.minecraft.UR().ake();
      double var7 = 1.5;
      double var9 = -Math.sin(var0) * Math.cos(var2);
      double var11 = -Math.sin(var2);
      double var13 = Math.cos(var0) * Math.cos(var2);
      Vector3d var15 = new Vector3d(var9, var11, var13).normalize().add(0.00375F, 0.00375F, 0.00375F).mul(var7);
      double var16 = db.minecraft.UP().bV(var6);
      double var18 = db.minecraft.UP().bW(var6) + 1.7;
      double var20 = db.minecraft.UP().bX(var6);
      double var22 = var15.x;
      double var24 = var15.y;
      double var26 = var15.z;
      int var28 = 0;

      while (var18 > var4 || var24 > 0.0) {
         var28++;
         var16 += var22;
         var18 += var24;
         var20 += var26;
         var22 *= 0.99;
         var24 *= 0.99;
         var26 *= 0.99;
         var24 -= 0.03;
      }

      return Pair.of(new Vector3d(var16, var18, var20), var28);
   }

   public static asq.a a(Vector3d var0, boolean var1) {
      double var2 = j(var0);
      int var4 = 0;
      Vector3d var5 = null;
      double var6 = 0.0;
      double var8 = Double.MAX_VALUE;

      for (byte var10 = 100; var10 < 300; var10 += 10) {
         double var11 = Math.PI * var10 / 200.0;
         Pair var13 = a(var2, var11, var1);
         double var14 = var0.distanceSquared((Vector3dc)var13.getA());
         if (var14 < var8) {
            var8 = var14;
            var6 = var10;
            var5 = (Vector3d)var13.getA();
            var4 = (Integer)var13.getB();
         }
      }

      for (double var18 = var6 - 5.0; var18 <= var6 + 5.0; var18++) {
         double var12 = Math.PI * var18 / 200.0;
         Pair var23 = a(var2, var12, var1);
         double var15 = var0.distanceSquared((Vector3dc)var23.getA());
         if (var15 < var8) {
            var8 = var15;
            var6 = var18;
            var5 = (Vector3d)var23.getA();
            var4 = (Integer)var23.getB();
         }
      }

      for (double var19 = var6 - 0.5; var19 <= var6 + 0.5; var19 += 0.2) {
         double var21 = Math.PI * var19 / 200.0;
         Pair var24 = a(var2, var21, var1);
         double var26 = var0.distanceSquared((Vector3dc)var24.getA());
         if (var26 < var8) {
            var8 = var26;
            var6 = var19;
            var5 = (Vector3d)var24.getA();
            var4 = (Integer)var24.getB();
         }
      }

      double var20 = Math.PI * var6 / 200.0;
      double var22 = -Math.sin(var2) * Math.cos(var20);
      double var25 = -Math.sin(var20);
      double var16 = Math.cos(var2) * Math.cos(var20);
      return new asq.a(new Vector3d(var22 * 10.0, var25 * 10.0, var16 * 10.0), var4, var5);
   }

   public static Pair<Vector3d, Integer> a(double var0, double var2, boolean var4) {
      float var5 = db.minecraft.UR().ake();
      Yc var6 = db.minecraft.kA();
      double var7 = 1.5;
      double var9 = -Math.sin(var0) * Math.cos(var2);
      double var11 = -Math.sin(var2);
      double var13 = Math.cos(var0) * Math.cos(var2);
      Vector3d var15 = new Vector3d(var9, var11, var13).normalize().add(0.00375F, 0.00375F, 0.00375F).mul(var7);
      double var16 = db.minecraft.UP().bV(var5);
      double var18 = db.minecraft.UP().bW(var5) + 1.7;
      double var20 = db.minecraft.UP().bX(var5);
      double var22 = var15.x;
      double var24 = var15.y;
      double var26 = var15.z;
      int var28 = 0;
      Vector3d var29 = new Vector3d(var16, var18, var20);

      while (var18 > 0.0) {
         if (!var4 || ++var28 % 3 == 0) {
            Vector3d var30 = new Vector3d(var16 + var22, var18 + var24, var20 + var26);
            Xw var31 = var6.a(var29, var30);
            var29 = var30;
            if (var31 != null && var31.ajU() == Xw.a.BLOCK) {
               var16 = var31.ajW().x();
               var18 = var31.ajW().y();
               var20 = var31.ajW().z();
               break;
            }
         }

         var16 += var22;
         var18 += var24;
         var20 += var26;
         var22 *= 0.99;
         var24 *= 0.99;
         var26 *= 0.99;
         var24 -= 0.03;
      }

      return Pair.of(new Vector3d(var16, var18, var20), var28);
   }

   public static double j(Vector3d var0) {
      float var1 = db.minecraft.UR().ake();
      double var2 = Math.atan((var0.x - db.minecraft.UP().bV(var1)) / (var0.z - db.minecraft.UP().bX(var1)));
      var2 = Math.PI - var2;
      if (db.minecraft.UP().bX(var1) > var0.z) {
         var2 += Math.PI;
      }

      return var2;
   }

   public static class a {
      private final Vector3d bWQ;
      private final int bWR;
      private final Vector3d bWS;

      public a(Vector3d var1, int var2, Vector3d var3) {
         this.bWQ = var1;
         this.bWR = var2;
         this.bWS = var3;
      }

      public Vector3d baH() {
         return this.bWQ;
      }

      public int baI() {
         return this.bWR;
      }

      public Vector3d baJ() {
         return this.bWS;
      }
   }
}
