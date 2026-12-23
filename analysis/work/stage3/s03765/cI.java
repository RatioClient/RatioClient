package net.badlion.a;
import mc.*;

import org.joml.Vector3d;
import org.lwjgl.opengl.GL11;

public class cI {
   private static final bmt il = new bmt(bms.l);
   private static boolean im;
   private static Vector3d in;
   private static float io;
   private static float iq;
   private static float minY;
   private static float maxY;

   public static void a(bfd var0, float var1, float var2, float var3, float var4, float var5, float var6, boolean var7, int var8) {
      float var9 = 1.0F / var8;
      Vector3d var10 = new Vector3d(var4, var5, var6);
      int var11 = ns.d(var1 * var9 * 0.125F) * 8;
      int var12 = ns.d(var3 * var9 * 0.125F) * 8;
      boolean var13 = false;
      if (im != var7) {
         im = var7;
         var13 = true;
      }

      if (in == null || in.distance(var10) > 2.0E-4) {
         in = var10;
         var13 = true;
      }

      if (io != var11) {
         io = var11;
         var13 = true;
      }

      if (var7 && (var2 < minY || var2 > maxY)) {
         if (var2 < -5.0F) {
            minY = Float.NEGATIVE_INFINITY;
            maxY = -5.0F;
         } else if (var2 > 5.0F) {
            minY = 5.0F;
            maxY = Float.POSITIVE_INFINITY;
         } else {
            minY = -5.0F;
            maxY = 5.0F;
         }

         var13 = true;
      }

      if (iq != var12) {
         iq = var12;
         var13 = true;
      }

      if (var13) {
         if (var7) {
            a(var0, var11, var2, var12, var4, var5, var6, var8);
         } else {
            a(var0, var11, var12, var4, var5, var6, var8);
         }
      }

      il.a();
      GL11.glEnableClientState(32884);
      GL11.glEnableClientState(32888);
      GL11.glEnableClientState(32886);
      GL11.glEnableClientState(32885);
      GL11.glVertexPointer(3, 5126, 28, 0L);
      GL11.glTexCoordPointer(2, 5126, 28, 12L);
      GL11.glColorPointer(4, 5121, 28, 20L);
      GL11.glNormalPointer(5120, 28, 24L);
      bfl.E();
      bfl.b(-var1, var2, -var3);
      il.a(7);
      bfl.F();
      GL11.glDisableClientState(32884);
      GL11.glDisableClientState(32888);
      GL11.glDisableClientState(32886);
      GL11.glDisableClientState(32885);
      il.b();
   }

   private static void a(bfd var0, int var1, int var2, float var3, float var4, float var5, int var6) {
      var0.a(7, bms.l);

      for (int var7 = -3; var7 <= 3; var7++) {
         for (int var8 = -3; var8 <= 3; var8++) {
            int var9 = var7 * 8 + var1;
            int var10 = var8 * 8 + var2;
            var0.b((double)(var9 * var6), 0.0, (double)((var10 + 8) * var6))
               .a(var9 * 0.00390625, (var10 + 8) * 0.00390625)
               .a(var3, var4, var5, 0.8F)
               .c(0.0F, -1.0F, 0.0F)
               .d();
            var0.b((double)((var9 + 8) * var6), 0.0, (double)((var10 + 8) * var6))
               .a((var9 + 8) * 0.00390625, (var10 + 8) * 0.00390625)
               .a(var3, var4, var5, 0.8F)
               .c(0.0F, -1.0F, 0.0F)
               .d();
            var0.b((double)((var9 + 8) * var6), 0.0, (double)(var10 * var6))
               .a((var9 + 8) * 0.00390625, var10 * 0.00390625)
               .a(var3, var4, var5, 0.8F)
               .c(0.0F, -1.0F, 0.0F)
               .d();
            var0.b((double)(var9 * var6), 0.0, (double)(var10 * var6))
               .a(var9 * 0.00390625, var10 * 0.00390625)
               .a(var3, var4, var5, 0.8F)
               .c(0.0F, -1.0F, 0.0F)
               .d();
         }
      }

      var0.e();
      var0.b();
      il.a(var0.f());
   }

   private static void a(bfd var0, int var1, float var2, int var3, float var4, float var5, float var6, int var7) {
      var0.a(7, bms.l);

      for (int var8 = -3; var8 <= 3; var8++) {
         for (int var9 = -3; var9 <= 3; var9++) {
            int var10 = var8 * 8 + var1;
            int var11 = var9 * 8 + var3;
            if (var2 > -5.0F) {
               float var12 = var4 * 0.7F;
               float var13 = var5 * 0.7F;
               float var14 = var6 * 0.7F;
               var0.b((double)(var10 * var7), 0.0, (double)((var11 + 8) * var7))
                  .a(var10 * 0.00390625, (var11 + 8) * 0.00390625)
                  .a(var12, var13, var14, 0.8F)
                  .c(0.0F, -1.0F, 0.0F)
                  .d();
               var0.b((double)((var10 + 8) * var7), 0.0, (double)((var11 + 8) * var7))
                  .a((var10 + 8) * 0.00390625, (var11 + 8) * 0.00390625)
                  .a(var12, var13, var14, 0.8F)
                  .c(0.0F, -1.0F, 0.0F)
                  .d();
               var0.b((double)((var10 + 8) * var7), 0.0, (double)(var11 * var7))
                  .a((var10 + 8) * 0.00390625, var11 * 0.00390625)
                  .a(var12, var13, var14, 0.8F)
                  .c(0.0F, -1.0F, 0.0F)
                  .d();
               var0.b((double)(var10 * var7), 0.0, (double)(var11 * var7))
                  .a(var10 * 0.00390625, var11 * 0.00390625)
                  .a(var12, var13, var14, 0.8F)
                  .c(0.0F, -1.0F, 0.0F)
                  .d();
            }

            if (var2 <= 5.0F) {
               var0.b((double)(var10 * var7), 4.0, (double)((var11 + 8) * var7))
                  .a(var10 * 0.00390625, (var11 + 8) * 0.00390625)
                  .a(var4, var5, var6, 0.8F)
                  .c(0.0F, -1.0F, 0.0F)
                  .d();
               var0.b((double)((var10 + 8) * var7), 4.0, (double)((var11 + 8) * var7))
                  .a((var10 + 8) * 0.00390625, (var11 + 8) * 0.00390625)
                  .a(var4, var5, var6, 0.8F)
                  .c(0.0F, -1.0F, 0.0F)
                  .d();
               var0.b((double)((var10 + 8) * var7), 4.0, (double)(var11 * var7))
                  .a((var10 + 8) * 0.00390625, var11 * 0.00390625)
                  .a(var4, var5, var6, 0.8F)
                  .c(0.0F, -1.0F, 0.0F)
                  .d();
               var0.b((double)(var10 * var7), 4.0, (double)(var11 * var7))
                  .a(var10 * 0.00390625, var11 * 0.00390625)
                  .a(var4, var5, var6, 0.8F)
                  .c(0.0F, -1.0F, 0.0F)
                  .d();
            }

            if (var8 > -1) {
               float var16 = var4 * 0.9F;
               float var20 = var5 * 0.9F;
               float var24 = var6 * 0.9F;

               for (int var15 = 0; var15 < 8; var15++) {
                  var0.b((double)((var10 + var15) * var7), 0.0, (double)((var11 + 8) * var7))
                     .a((var10 + var15 + 0.5) * 0.00390625, (var11 + 8) * 0.00390625)
                     .a(var16, var20, var24, 0.8F)
                     .c(-1.0F, 0.0F, 0.0F)
                     .d();
                  var0.b((double)((var10 + var15) * var7), 4.0, (double)((var11 + 8) * var7))
                     .a((var10 + var15 + 0.5) * 0.00390625, (var11 + 8) * 0.00390625)
                     .a(var16, var20, var24, 0.8F)
                     .c(-1.0F, 0.0F, 0.0F)
                     .d();
                  var0.b((double)((var10 + var15) * var7), 4.0, (double)(var11 * var7))
                     .a((var10 + var15 + 0.5) * 0.00390625, var11 * 0.00390625)
                     .a(var16, var20, var24, 0.8F)
                     .c(-1.0F, 0.0F, 0.0F)
                     .d();
                  var0.b((double)((var10 + var15) * var7), 0.0, (double)(var11 * var7))
                     .a((var10 + var15 + 0.5) * 0.00390625, var11 * 0.00390625)
                     .a(var16, var20, var24, 0.8F)
                     .c(-1.0F, 0.0F, 0.0F)
                     .d();
               }
            }

            if (var8 <= 1) {
               float var17 = var4 * 0.9F;
               float var21 = var5 * 0.9F;
               float var25 = var6 * 0.9F;

               for (int var28 = 0; var28 < 8; var28++) {
                  var0.b((double)((var10 + var28 + 1) * var7), 0.0, (double)((var11 + 8) * var7))
                     .a((var10 + var28 + 0.5) * 0.00390625, (var11 + 8) * 0.00390625)
                     .a(var17, var21, var25, 0.8F)
                     .c(1.0F, 0.0F, 0.0F)
                     .d();
                  var0.b((double)((var10 + var28 + 1) * var7), 4.0, (double)((var11 + 8) * var7))
                     .a((var10 + var28 + 0.5) * 0.00390625, (var11 + 8) * 0.00390625)
                     .a(var17, var21, var25, 0.8F)
                     .c(1.0F, 0.0F, 0.0F)
                     .d();
                  var0.b((double)((var10 + var28 + 1) * var7), 4.0, (double)(var11 * var7))
                     .a((var10 + var28 + 0.5) * 0.00390625, var11 * 0.00390625)
                     .a(var17, var21, var25, 0.8F)
                     .c(1.0F, 0.0F, 0.0F)
                     .d();
                  var0.b((double)((var10 + var28 + 1) * var7), 0.0, (double)(var11 * var7))
                     .a((var10 + var28 + 0.5) * 0.00390625, var11 * 0.00390625)
                     .a(var17, var21, var25, 0.8F)
                     .c(1.0F, 0.0F, 0.0F)
                     .d();
               }
            }

            if (var9 > -1) {
               float var18 = var4 * 0.8F;
               float var22 = var5 * 0.8F;
               float var26 = var6 * 0.8F;

               for (int var29 = 0; var29 < 8; var29++) {
                  var0.b((double)(var10 * var7), 4.0, (double)((var11 + var29) * var7))
                     .a(var10 * 0.00390625, (var11 + var29 + 0.5) * 0.00390625)
                     .a(var18, var22, var26, 0.8F)
                     .c(0.0F, 0.0F, -1.0F)
                     .d();
                  var0.b((double)((var10 + 8) * var7), 4.0, (double)((var11 + var29) * var7))
                     .a((var10 + 8) * 0.00390625, (var11 + var29 + 0.5) * 0.00390625)
                     .a(var18, var22, var26, 0.8F)
                     .c(0.0F, 0.0F, -1.0F)
                     .d();
                  var0.b((double)((var10 + 8) * var7), 0.0, (double)((var11 + var29) * var7))
                     .a((var10 + 8) * 0.00390625, (var11 + var29 + 0.5) * 0.00390625)
                     .a(var18, var22, var26, 0.8F)
                     .c(0.0F, 0.0F, -1.0F)
                     .d();
                  var0.b((double)(var10 * var7), 0.0, (double)((var11 + var29) * var7))
                     .a(var10 * 0.00390625, (var11 + var29 + 0.5) * 0.00390625)
                     .a(var18, var22, var26, 0.8F)
                     .c(0.0F, 0.0F, -1.0F)
                     .d();
               }
            }

            if (var9 <= 1) {
               float var19 = var4 * 0.8F;
               float var23 = var5 * 0.8F;
               float var27 = var6 * 0.8F;

               for (int var30 = 0; var30 < 8; var30++) {
                  var0.b((double)(var10 * var7), 4.0, (double)((var11 + var30 + 1) * var7))
                     .a(var10 * 0.00390625, (var11 + var30 + 0.5) * 0.00390625)
                     .a(var19, var23, var27, 0.8F)
                     .c(0.0F, 0.0F, 1.0F)
                     .d();
                  var0.b((double)((var10 + 8) * var7), 4.0, (double)((var11 + var30 + 1) * var7))
                     .a((var10 + 8) * 0.00390625, (var11 + var30 + 0.5) * 0.00390625)
                     .a(var19, var23, var27, 0.8F)
                     .c(0.0F, 0.0F, 1.0F)
                     .d();
                  var0.b((double)((var10 + 8) * var7), 0.0, (double)((var11 + var30 + 1) * var7))
                     .a((var10 + 8) * 0.00390625, (var11 + var30 + 0.5) * 0.00390625)
                     .a(var19, var23, var27, 0.8F)
                     .c(0.0F, 0.0F, 1.0F)
                     .d();
                  var0.b((double)(var10 * var7), 0.0, (double)((var11 + var30 + 1) * var7))
                     .a(var10 * 0.00390625, (var11 + var30 + 0.5) * 0.00390625)
                     .a(var19, var23, var27, 0.8F)
                     .c(0.0F, 0.0F, 1.0F)
                     .d();
               }
            }
         }
      }

      var0.e();
      var0.b();
      il.a(var0.f());
   }
}
