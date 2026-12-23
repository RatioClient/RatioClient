package net.badlion.a;
import mc.*;

public class gI {
   public static boolean tb = false;
   public static float tc;
   public static Ka td = null;
   public static final JE te = new JE();
   public static boolean tf = false;

   public static void d(float var0, float var1, float var2, float var3) {
      float var6 = Math.round(var0 + var2);
      float var7 = Math.round(var1 + var3);
      float var4 = Math.round(var0);
      float var5 = Math.round(var1);
      db.iW.adZ();
      db.iW.aen();
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var4, var7, 0.0).endVertex();
      db.ja.A(var6, var7, 0.0).endVertex();
      db.ja.A(var6, var5, 0.0).endVertex();
      db.ja.A(var4, var5, 0.0).endVertex();
      db.ja.RH();
      db.iW.aea();
      db.iW.aem();
   }

   public static void a(float var0, float var1, float var2, float var3, aCN var4) {
      JK var5 = te.JN();
      if (var5.JV()) {
         var5.a(new JH(var0, var1, tc, var2, var3, 0.0F, 0.0F, 0.0F, 0.0F, var4, 0.0F));
      } else {
         if (var4.bqU() != aCN.a.CHROMA && var4.bqU() != aCN.a.GRADIENT) {
            a(var0, var1, var2, var3, var4, var4, var4, var4);
         } else {
            float var8 = var0 + var2;
            float var9 = var1 + var3;
            int[] var10 = JH.a(var4, var4, var4, var4, var0, var1, var2, var3);
            int var11 = var10[0];
            int var12 = var10[1];
            int var13 = var10[2];
            int var14 = var10[3];
            db.iW.adZ();
            db.iW.aen();
            db.iW.aW(770, 771);
            db.iW.dg(7425);
            db.ja.a(7, Wf.a.POSITION_COLOR);
            db.ja.A(var0, var9, 0.0).dj(var12).endVertex();
            db.ja.A(var8, var9, 0.0).dj(var13).endVertex();
            db.ja.A(var8, var1, 0.0).dj(var14).endVertex();
            db.ja.A(var0, var1, 0.0).dj(var11).endVertex();
            db.ja.RH();
            db.iW.dg(7424);
            db.iW.aea();
            db.iW.aem();
         }
      }
   }

   public static void a(float var0, float var1, float var2, float var3, aCN var4, aCN var5, aCN var6, aCN var7) {
      float var10 = var0 + var2;
      float var11 = var1 + var3;
      int var12 = var4.brc();
      float var13 = (var12 >> 24 & 0xFF) / 255.0F;
      float var14 = (var12 >> 16 & 0xFF) / 255.0F;
      float var15 = (var12 >> 8 & 0xFF) / 255.0F;
      float var16 = (var12 & 0xFF) / 255.0F;
      int var17 = var5.brc();
      float var18 = (var17 >> 24 & 0xFF) / 255.0F;
      float var19 = (var17 >> 16 & 0xFF) / 255.0F;
      float var20 = (var17 >> 8 & 0xFF) / 255.0F;
      float var21 = (var17 & 0xFF) / 255.0F;
      int var22 = var6.brc();
      float var23 = (var22 >> 24 & 0xFF) / 255.0F;
      float var24 = (var22 >> 16 & 0xFF) / 255.0F;
      float var25 = (var22 >> 8 & 0xFF) / 255.0F;
      float var26 = (var22 & 0xFF) / 255.0F;
      int var27 = var7.brc();
      float var28 = (var27 >> 24 & 0xFF) / 255.0F;
      float var29 = (var27 >> 16 & 0xFF) / 255.0F;
      float var30 = (var27 >> 8 & 0xFF) / 255.0F;
      float var31 = (var27 & 0xFF) / 255.0F;
      db.iW.adZ();
      db.iW.aen();
      db.iW.aW(770, 771);
      db.iW.dg(7425);
      db.ja.a(7, Wf.a.POSITION_COLOR);
      db.ja.A(var0, var11, 0.0).B(var14, var15, var16, var13).endVertex();
      db.ja.A(var10, var11, 0.0).B(var29, var30, var31, var28).endVertex();
      db.ja.A(var10, var1, 0.0).B(var24, var25, var26, var23).endVertex();
      db.ja.A(var0, var1, 0.0).B(var19, var20, var21, var18).endVertex();
      db.ja.RH();
      db.iW.dg(7424);
      db.iW.aem();
      db.iW.aea();
   }

   public static void b(float var0, float var1, float var2, float var3, float var4, float var5) {
      a(var0, var1, var2, var3, var4, var5, var4, var5);
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = 1.0F / var6;
      float var9 = 1.0F / var7;
      db.ja.a(7, Wf.a.POSITION_TEX);
      db.ja.A(var0, var1 + var5, 0.0).b(var2 * var8, (var3 + var5) * var9).endVertex();
      db.ja.A(var0 + var4, var1 + var5, 0.0).b((var2 + var4) * var8, (var3 + var5) * var9).endVertex();
      db.ja.A(var0 + var4, var1, 0.0).b((var2 + var4) * var8, var3 * var9).endVertex();
      db.ja.A(var0, var1, 0.0).b(var2 * var8, var3 * var9).endVertex();
      db.ja.RH();
   }

   public static void b(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      db.ja.a(7, Wf.a.POSITION_TEX);
      db.ja.A(var0, var1 + var3, 0.0).b(var4, var7).endVertex();
      db.ja.A(var0 + var2, var1 + var3, 0.0).b(var6, var7).endVertex();
      db.ja.A(var0 + var2, var1, 0.0).b(var6, var5).endVertex();
      db.ja.A(var0, var1, 0.0).b(var4, var5).endVertex();
      db.ja.RH();
   }

   public static void a(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      float var12 = 1.0F / var6;
      float var13 = 1.0F / var7;
      e(var8, var9, var10, var11);
      double var14 = tf ? 0.01 : 0.0;
      db.ja.a(7, Wf.a.POSITION_TEX);
      db.ja.A(var0, var1 + var5, var14).b(var2 * var12, (var3 + var5) * var13).endVertex();
      db.ja.A(var0 + var4, var1 + var5, var14).b((var2 + var4) * var12, (var3 + var5) * var13).endVertex();
      db.ja.A(var0 + var4, var1, var14).b((var2 + var4) * var12, var3 * var13).endVertex();
      db.ja.A(var0, var1, var14).b(var2 * var12, var3 * var13).endVertex();
      db.ja.RH();
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, float var5, aCN var6) {
      if (var6.brj()) {
         b(var0, var1, var2, var3, var4, var5, var6);
      } else {
         float var7 = var6.bqZ();
         float var8 = var6.bra();
         float var9 = var6.brb();
         float var10 = var6.getAlpha();
         float var11 = 1.0F / var4;
         float var12 = 1.0F / var5;
         db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
         db.ja.A(var0, var1 + var5, 0.0).b(var2 * var11, (var3 + var5) * var12).B(var7, var8, var9, var10).endVertex();
         db.ja.A(var0 + var4, var1 + var5, 0.0).b((var2 + var4) * var11, (var3 + var5) * var12).B(var7, var8, var9, var10).endVertex();
         db.ja.A(var0 + var4, var1, 0.0).b((var2 + var4) * var11, var3 * var12).B(var7, var8, var9, var10).endVertex();
         db.ja.A(var0, var1, 0.0).b(var2 * var11, var3 * var12).B(var7, var8, var9, var10).endVertex();
         db.ja.RH();
      }
   }

   public static void b(float var0, float var1, float var2, float var3, float var4, float var5, aCN var6) {
      a(var0, var1, var2, var3, var4, var5, var4, var5, var6);
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, aCN var8) {
      float var9 = 1.0F / var6;
      float var10 = 1.0F / var7;
      db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
      a(var0, var1 + var5, 0.0F, var2 * var9, (var3 + var5) * var10, var8);
      a(var0 + var4, var1 + var5, 0.0F, (var2 + var4) * var9, (var3 + var5) * var10, var8);
      a(var0 + var4, var1, 0.0F, (var2 + var4) * var9, var3 * var10, var8);
      a(var0, var1, 0.0F, var2 * var9, var3 * var10, var8);
      db.ja.RH();
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, aCN var5) {
      int var6 = net.badlion.clientcommon.util.W.getChromaColor(var5.brd(), var0, var1, var2, net.badlion.clientcommon.util.W.O(var5));
      db.ja
         .A(var0, var1, var2)
         .b(var3, var4)
         .p(
            net.badlion.clientcommon.util.W.getRed(var6),
            net.badlion.clientcommon.util.W.getGreen(var6),
            net.badlion.clientcommon.util.W.getBlue(var6),
            net.badlion.clientcommon.util.W.getAlpha(var6)
         )
         .endVertex();
   }

   public static void a(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      int var12
   ) {
      float var13 = 1.0F / var6;
      float var14 = 1.0F / var7;
      double var15 = tf ? 0.01 : 0.0;
      if (var12 != -1) {
         db.ja.A(var0, var1 + var5, var15).b(var2 * var13, (var3 + var5) * var14).B(var8, var9, var10, var11).dk(var12).endVertex();
         db.ja.A(var0 + var4, var1 + var5, var15).b((var2 + var4) * var13, (var3 + var5) * var14).B(var8, var9, var10, var11).dk(var12).endVertex();
         db.ja.A(var0 + var4, var1, var15).b((var2 + var4) * var13, var3 * var14).B(var8, var9, var10, var11).dk(var12).endVertex();
         db.ja.A(var0, var1, var15).b(var2 * var13, var3 * var14).B(var8, var9, var10, var11).dk(var12).endVertex();
      } else {
         db.ja.A(var0, var1 + var5, var15).b(var2 * var13, (var3 + var5) * var14).B(var8, var9, var10, var11).endVertex();
         db.ja.A(var0 + var4, var1 + var5, var15).b((var2 + var4) * var13, (var3 + var5) * var14).B(var8, var9, var10, var11).endVertex();
         db.ja.A(var0 + var4, var1, var15).b((var2 + var4) * var13, var3 * var14).B(var8, var9, var10, var11).endVertex();
         db.ja.A(var0, var1, var15).b(var2 * var13, var3 * var14).B(var8, var9, var10, var11).endVertex();
      }
   }

   public static void a(float var0, float var1, float var2, float var3, WJ var4) {
      a(var0, var1, var2, var3, aCN.afV, var4);
   }

   public static void a(float var0, float var1, float var2, float var3, String var4) {
      a(var0, var1, var2, var3, aCN.afV, var4);
   }

   public static void a(float var0, float var1, float var2, float var3, gN var4) {
      a(var0, var1, var2, var3, var4.nz());
   }

   public static void a(float var0, float var1, float var2, float var3, aCN var4, WJ var5) {
      a(var0, var1, var2, var3, 0.0F, 0.0F, 0.0F, 0.0F, var4, true, var5);
   }

   public static void a(float var0, float var1, float var2, float var3, aCN var4, String var5) {
      a(var0, var1, var2, var3, 0.0F, 0.0F, 0.0F, 0.0F, var4, true, var5);
   }

   public static void a(float var0, float var1, float var2, float var3, aCN var4, gN var5) {
      a(var0, var1, var2, var3, var4, var5.nz());
   }

   public static void a(float var0, float var1, float var2, float var3, float var4) {
      b(var0, var1, var2, var3, var4, aCN.afV);
   }

   public static void b(float var0, float var1, float var2, float var3, float var4, aCN var5) {
      c(var0, var1, var2, var3, var4, var4, var4, var4, var5);
   }

   public static void a(float var0, float var1, float var2, float var3, Ji var4, aCN var5) {
      c(var0, var1, var2, var3, var4.IG(), var4.II(), var4.IH(), var4.IJ(), var5);
   }

   public static void b(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, aCN var8) {
      a(var0, var1, var2 - var0, var3 - var1, var4, var5, var6, var7, var8, false, (String)null);
   }

   public static void c(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, aCN var8) {
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, false, (String)null);
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, aCN var8, boolean var9, String var10) {
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, null, var10, 0.0F, 0.0F, 1.0F, 1.0F);
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, aCN var8, boolean var9, WJ var10) {
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, null, 0.0F, 0.0F, 1.0F, 1.0F);
   }

   public static void a(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      aCN var8,
      boolean var9,
      WJ var10,
      String var11,
      float var12,
      float var13,
      float var14,
      float var15
   ) {
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, false, var10, var11, var12, var13, var14, var15);
   }

   public static void a(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      aCN var8,
      boolean var9,
      boolean var10,
      WJ var11,
      String var12,
      float var13,
      float var14,
      float var15,
      float var16
   ) {
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var8, var8, var8, var9, var10, var11, var12, var13, var14, var15, var16);
   }

   public static void a(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      aCN var8,
      aCN var9,
      aCN var10,
      aCN var11,
      boolean var12,
      boolean var13,
      WJ var14,
      String var15,
      float var16,
      float var17,
      float var18,
      float var19
   ) {
      JK var20 = te.JN();
      if (var20.JV()) {
         var20.a(new JH(var0, var1, tc, var2, var3, var4, var5, var7, var6, var8, var9, var10, var11, 0.0F, var12, var14, var15, var16, var17, var18, var19));
      } else {
         int var34;
         if (var8.bqU() == aCN.a.CHROMA) {
            var34 = net.badlion.clientcommon.util.W.a(var8.brd(), var0 + var2 / 2.0F, var1 + var3 / 2.0F);
            var34 = net.badlion.clientcommon.util.W.o(var34, var8.getAlpha());
         } else {
            var34 = var8.brc();
         }

         float var22 = (var34 >> 24 & 0xFF) / 255.0F;
         float var23 = (var34 >> 16 & 0xFF) / 255.0F;
         float var24 = (var34 >> 8 & 0xFF) / 255.0F;
         float var25 = (var34 & 0xFF) / 255.0F;
         e(var23, var24, var25, var22);
         if (var12) {
            db.iW.aem();
            if (var15 != null) {
               db.jl.lZ(var15);
            } else if (var14 != null) {
               if (var13) {
                  db.minecraft.UM().q(var14);
               } else {
                  db.jl.a(var14);
               }
            }

            b(var0, var1, var2, var3, var16, var17, var18, var19);
         } else {
            int var28 = (int)var4;
            int var29 = (int)var5;
            int var30 = (int)var6;
            int var31 = (int)var7;
            float var32 = var0 + var2;
            float var33 = var1 + var3;
            db.iW.aej();
            db.iW.aen();
            db.iW.adZ();
            db.iW.aW(770, 771);
            db.ja.a(7, Wf.a.POSITION);
            db.ja.A(var0 + var28, var1, 0.0).endVertex();
            db.ja.A(var32 - var30, var1, 0.0).endVertex();
            db.ja.A(var32 - var30, var1 + var30, 0.0).endVertex();
            db.ja.A(var0 + var28, var1 + var28, 0.0).endVertex();
            db.ja.A(var32 - var30, var1 + var30, 0.0).endVertex();
            db.ja.A(var32, var1 + var30, 0.0).endVertex();
            db.ja.A(var32, var33 - var31, 0.0).endVertex();
            db.ja.A(var32 - var31, var33 - var31, 0.0).endVertex();
            db.ja.A(var0 + var29, var33 - var29, 0.0).endVertex();
            db.ja.A(var32 - var31, var33 - var31, 0.0).endVertex();
            db.ja.A(var32 - var31, var33, 0.0).endVertex();
            db.ja.A(var0 + var29, var33, 0.0).endVertex();
            db.ja.A(var0, var1 + var28, 0.0).endVertex();
            db.ja.A(var0 + var28, var1 + var28, 0.0).endVertex();
            db.ja.A(var0 + var29, var33 - var29, 0.0).endVertex();
            db.ja.A(var0, var33 - var29, 0.0).endVertex();
            db.ja.A(var0 + var28, var1 + var28, 0.0).endVertex();
            db.ja.A(var32 - var30, var1 + var30, 0.0).endVertex();
            db.ja.A(var32 - var31, var33 - var31, 0.0).endVertex();
            db.ja.A(var0 + var29, var33 - var29, 0.0).endVertex();
            db.ja.RH();
            db.iW.aes();
            db.iW.aem();
            if (var28 > 0) {
               db.jl.c(gP.uw);
               b(var0, var1, 0.0F, 0.0F, var28, var28);
            }

            if (var29 > 0) {
               db.jl.c(gP.ux);
               b(var0, var33 - var29, 0.0F, 0.0F, var29, var29);
            }

            if (var31 > 0) {
               db.jl.c(gP.uy);
               b(var32 - var31, var33 - var31, 0.0F, 0.0F, var31, var31);
            }

            if (var30 > 0) {
               db.jl.c(gP.uz);
               b(var32 - var30, var1, 0.0F, 0.0F, var30, var30);
            }

            db.iW.aet();
         }
      }
   }

   public static void c(float var0, float var1, float var2, float var3, float var4, aCN var5) {
      db.iW.aen();
      int var6 = var5.brc();
      float var7 = (var6 >> 24 & 0xFF) / 255.0F;
      float var8 = (var6 >> 16 & 0xFF) / 255.0F;
      float var9 = (var6 >> 8 & 0xFF) / 255.0F;
      float var10 = (var6 & 0xFF) / 255.0F;
      e(var8, var9, var10, var7);
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var0, var1 - var4, 0.0).endVertex();
      db.ja.A(var0 - var4, var1 - var4, 0.0).endVertex();
      db.ja.A(var0 - var4, var1 + var3 + var4, 0.0).endVertex();
      db.ja.A(var0, var1 + var3 + var4, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var0 + var2, var1 - var4, 0.0).endVertex();
      db.ja.A(var0 + var2, var1 + var3 + var4, 0.0).endVertex();
      db.ja.A(var0 + var2 + var4, var1 + var3 + var4, 0.0).endVertex();
      db.ja.A(var0 + var2 + var4, var1 - var4, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var0, var1, 0.0).endVertex();
      db.ja.A(var0 + var2, var1, 0.0).endVertex();
      db.ja.A(var0 + var2, var1 - var4, 0.0).endVertex();
      db.ja.A(var0, var1 - var4, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var0, var1 + var3, 0.0).endVertex();
      db.ja.A(var0, var1 + var3 + var4, 0.0).endVertex();
      db.ja.A(var0 + var2, var1 + var3 + var4, 0.0).endVertex();
      db.ja.A(var0 + var2, var1 + var3, 0.0).endVertex();
      db.ja.RH();
      db.iW.aem();
   }

   public static void c(float var0, float var1, float var2, float var3, float var4, float var5, aCN var6) {
      a(var0, var1, var2, var3, var4, var4, var4, var4, var5, var6);
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, aCN var9) {
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var9, var9, var9);
   }

   public static void a(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, aCN var9, aCN var10, aCN var11, aCN var12
   ) {
      float var13 = var0 + var2;
      float var14 = var1 + var3;
      db.iW.aej();
      db.iW.aen();
      db.iW.adZ();
      db.iW.aW(770, 771);
      byte var15 = 18;
      float var16 = 90.0F / var15;
      net.badlion.clientcommon.util.U var17 = new net.badlion.clientcommon.util.U(var10.Ay());
      var17.setAlpha(Math.min(var17.getAlpha() + 25, 255));
      net.badlion.clientcommon.util.U var18 = new net.badlion.clientcommon.util.U(var9.Ay());
      var18.setAlpha(Math.min(var18.getAlpha() + 25, 255));
      net.badlion.clientcommon.util.U var19 = new net.badlion.clientcommon.util.U(var11.Ay());
      var19.setAlpha(Math.min(var19.getAlpha() + 25, 255));
      net.badlion.clientcommon.util.U var20 = new net.badlion.clientcommon.util.U(var12.Ay());
      var20.setAlpha(Math.min(var20.getAlpha() + 25, 255));
      db.ja.a(8, Wf.a.POSITION);
      a(var18);
      db.ja.A(var0 + var4, var1 + var8, 0.0).endVertex();
      db.ja.A(var0 + var4, var1 - var8, 0.0).endVertex();
      db.ja.A(var13 - var6, var1 + var8, 0.0).endVertex();
      db.ja.A(var13 - var6, var1 - var8, 0.0).endVertex();
      a(var18);
      float var21 = var13 - var6;
      float var22 = var1 + var6;

      for (int var23 = 0; var23 < var15; var23++) {
         float var24 = 90.0F - var23 * var16;
         double var25 = Math.cos(Math.toRadians(var24));
         double var27 = Math.sin(Math.toRadians(var24));
         db.ja.A((float)(var21 + (var6 + var8) * var25), (float)(var22 - (var6 + var8) * var27), 0.0).endVertex();
         db.ja.A((float)(var21 + (var6 - var8) * var25), (float)(var22 - (var6 - var8) * var27), 0.0).endVertex();
      }

      a(var20);
      db.ja.A(var13 + var8, var14 - var7, 0.0).endVertex();
      db.ja.A(var13 - var8, var14 - var7, 0.0).endVertex();
      a(var20);
      var21 = var13 - var7;
      var22 = var14 - var7;

      for (int var35 = var15; var35 >= 0; var35--) {
         float var38 = var35 * var16 + 270.0F;
         double var41 = Math.cos(Math.toRadians(var38));
         double var44 = Math.sin(Math.toRadians(var38));
         db.ja.A((float)(var21 + (var7 + var8) * var41), (float)(var22 - (var7 + var8) * var44), 0.0).endVertex();
         db.ja.A((float)(var21 + (var7 - var8) * var41), (float)(var22 - (var7 - var8) * var44), 0.0).endVertex();
      }

      a(var17);
      db.ja.A(var0 + var5, var14 + var8, 0.0).endVertex();
      db.ja.A(var0 + var5, var14 - var8, 0.0).endVertex();
      a(var17);
      var21 = var0 + var5;
      var22 = var14 - var5;

      for (int var36 = var15; var36 >= 0; var36--) {
         float var39 = var36 * var16 + 180.0F;
         double var42 = Math.cos(Math.toRadians(var39));
         double var45 = Math.sin(Math.toRadians(var39));
         db.ja.A((float)(var21 + (var5 + var8) * var42), (float)(var22 - (var5 + var8) * var45), 0.0).endVertex();
         db.ja.A((float)(var21 + (var5 - var8) * var42), (float)(var22 - (var5 - var8) * var45), 0.0).endVertex();
      }

      a(var19);
      db.ja.A(var0 - var8, var1 + var4, 0.0).endVertex();
      db.ja.A(var0 + var8, var1 + var4, 0.0).endVertex();
      a(var19);
      var21 = var0 + var4;
      var22 = var1 + var4;

      for (int var37 = var15; var37 >= 0; var37--) {
         float var40 = var37 * var16 + 90.0F;
         double var43 = Math.cos(Math.toRadians(var40));
         double var46 = Math.sin(Math.toRadians(var40));
         db.ja.A((float)(var21 + (var4 + var8) * var43), (float)(var22 - (var4 + var8) * var46), 0.0).endVertex();
         db.ja.A((float)(var21 + (var4 - var8) * var43), (float)(var22 - (var4 - var8) * var46), 0.0).endVertex();
      }

      db.ja.RH();
      db.iW.aem();
      db.iW.aei();
      db.iW.aea();
   }

   public static void a(float var0, float var1, float var2, float var3, Jg var4) {
      if (var4.Iu()) {
         var0 -= var4.Ik();
         var1 -= var4.Ik();
         var2 += var4.Ik() * 2.0F;
         var3 += var4.Ik() * 2.0F;
         if (tb) {
            float var5 = var4.Ij();
            float var8 = var5 * 2.0F;
            float var9 = var5 * 2.0F;
            if (var4.Io().zM() && !var4.Il().zM()) {
               float var6 = 0.0F;
               var8 -= var5;
            }

            if (var4.Im().zM() && !var4.Il().zM()) {
               var8 -= var5;
            }

            boolean var10 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue();
            te.JO()
               .a(
                  new JG(
                     var0, var1, tc + (var10 ? 0 : 1), var2, var3, var4.Ip(), var4.Is(), var4.Ir(), var4.Iq(), var4.Il(), var4.In(), var4.Io(), var4.Im(), var5
                  )
               );
         } else {
            a(var0, var1, var2, var3, var4.Ip(), var4.Is(), var4.Iq(), var4.Ir(), var4.Ij(), var4.Il(), var4.In(), var4.Io(), var4.Im());
         }
      }
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var6 / var4;
      db.ja.a(7, Wf.a.POSITION_TEX);
      db.ja.A(var0, var1, 0.0).b(0.0, 0.0).endVertex();
      db.ja.A(var0 + var6, var1, 0.0).b(var7, 0.0).endVertex();
      db.ja.A(var0, var1 + var3, 0.0).b(0.0, 1.0).endVertex();
      db.ja.A(var0 + var6, var1 + var3, 0.0).b(var7, 1.0).endVertex();
      db.ja.RH();
      db.ja.a(7, Wf.a.POSITION_TEX);
      db.ja.A(var0 + var6, var1, 0.0).b(var7, 0.0).endVertex();
      db.ja.A(var0 + var2 - var6, var1, 0.0).b(1.0F - var7, 0.0).endVertex();
      db.ja.A(var0 + var6, var1 + var3, 0.0).b(var7, 1.0).endVertex();
      db.ja.A(var0 + var2 - var6, var1 + var3, 0.0).b(1.0F - var7, 1.0).endVertex();
      db.ja.RH();
      db.ja.a(7, Wf.a.POSITION_TEX);
      db.ja.A(var0 + var2 - var6, var1, 0.0).b(1.0F - var6, 0.0).endVertex();
      db.ja.A(var0 + var2, var1, 0.0).b(1.0, 0.0).endVertex();
      db.ja.A(var0 + var2 - var6, var1 + var3, 0.0).b(1.0F - var6, 1.0).endVertex();
      db.ja.A(var0 + var2, var1 + var3, 0.0).b(1.0, 1.0).endVertex();
      db.ja.RH();
   }

   public static void b(float var0, float var1, float var2, float var3, float var4) {
      a(var0, var1, var2, var3, aCN.afV, new aCN(-16777216), var4);
   }

   public static void a(float var0, float var1, float var2, float var3, aCN var4, float var5) {
      a(var0, var1, var2, var3, var4, new aCN(-16777216), var5);
   }

   public static void a(float var0, float var1, float var2, float var3, aCN var4, aCN var5, float var6) {
      int var7 = var5.brc();
      a(var0, var1, var2, var3, var4);
      e(
         net.badlion.clientcommon.util.W.getRed(var7) / 255.0F,
         net.badlion.clientcommon.util.W.getGreen(var7) / 255.0F,
         net.badlion.clientcommon.util.W.getBlue(var7) / 255.0F,
         net.badlion.clientcommon.util.W.getAlpha(var7) / 255.0F
      );
      c(var0, var1, var2, var3, var6, new aCN(-16777216));
   }

   public static void b(float var0, float var1, float var2, float var3, aCN var4, aCN var5, aCN var6, aCN var7) {
      db.iW.dg(7425);
      db.ja.a(7, Wf.a.POSITION_COLOR);
      db.ja.A(var0, var1, 0.0).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
      db.ja.A(var0, var1 + var3, 0.0).B(var5.bqZ(), var5.bra(), var5.brb(), var5.getAlpha()).endVertex();
      db.ja.A(var0 + var2, var1 + var3, 0.0).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + var2, var1, 0.0).B(var7.bqZ(), var7.bra(), var7.brb(), var7.getAlpha()).endVertex();
      db.ja.RH();
      db.iW.dg(7424);
   }

   public static void a(float var0, float var1, float var2, float var3, Jk var4) {
      float var5 = var4.IU();
      float var6 = var4.IV();
      float var7 = var4.IX();
      aCN var8 = var4.IW();
      float var9 = var4.IY();
      float var10 = var4.IZ();
      b(var0 + var5 - var7 - var9 / 2.0F, var1 + var6 - var7 - var10 / 2.0F, var2 + var7 * 2.0F + var9, var3 + var7 * 2.0F + var10, var8, var7 * 2.0F);
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, aCN var7) {
      b(var0 + var4, var1 + var5, var2, var3, var7, var6);
   }

   public static void b(float var0, float var1, float var2, float var3, aCN var4, float var5) {
      JK var6 = te.JN();
      if (var6.JV()) {
         var6.a(new JH(var0, var1, tc, var2, var3, 0.0F, 0.0F, 0.0F, 0.0F, var4, var5));
      } else {
         db.iW.adT();
         db.iW.adZ();
         db.iW.aW(770, 771);
         db.iW.i(516, 0.0F);
         db.iW.aen();
         db.iW.aej();
         int var7 = var4.brc();
         float var8 = net.badlion.clientcommon.util.W.getRed(var7) / 255.0F;
         float var9 = net.badlion.clientcommon.util.W.getGreen(var7) / 255.0F;
         float var10 = net.badlion.clientcommon.util.W.getBlue(var7) / 255.0F;
         float var11 = net.badlion.clientcommon.util.W.getAlpha(var7) / 255.0F;
         db.iW.dg(7425);
         e(var8, var9, var10, var11);
         db.ja.a(7, Wf.a.POSITION);
         db.ja.A(var0, var1, 0.0).endVertex();
         db.ja.A(var0, var1 + var3, 0.0).endVertex();
         db.ja.A(var0 + var2, var1 + var3, 0.0).endVertex();
         db.ja.A(var0 + var2, var1, 0.0).endVertex();
         db.ja.RH();
         db.ja.a(7, Wf.a.POSITION_COLOR);
         db.ja.A(var0 - var5, var1, 0.0).B(var8, var9, var10, 0.0F).endVertex();
         db.ja.A(var0 - var5, var1 + var3, 0.0).B(var8, var9, var10, 0.0F).endVertex();
         db.ja.A(var0, var1 + var3, 0.0).B(var8, var9, var10, var11).endVertex();
         db.ja.A(var0, var1, 0.0).B(var8, var9, var10, var11).endVertex();
         db.ja.RH();
         db.ja.a(7, Wf.a.POSITION_COLOR);
         db.ja.A(var0 + var2, var1, 0.0).B(var8, var9, var10, var11).endVertex();
         db.ja.A(var0 + var2, var1 + var3, 0.0).B(var8, var9, var10, var11).endVertex();
         db.ja.A(var0 + var2 + var5, var1 + var3, 0.0).B(var8, var9, var10, 0.0F).endVertex();
         db.ja.A(var0 + var2 + var5, var1, 0.0).B(var8, var9, var10, 0.0F).endVertex();
         db.ja.RH();
         db.ja.a(7, Wf.a.POSITION_COLOR);
         db.ja.A(var0, var1 + var3, 0.0).B(var8, var9, var10, var11).endVertex();
         db.ja.A(var0, var1 + var3 + var5, 0.0).B(var8, var9, var10, 0.0F).endVertex();
         db.ja.A(var0 + var2, var1 + var3 + var5, 0.0).B(var8, var9, var10, 0.0F).endVertex();
         db.ja.A(var0 + var2, var1 + var3, 0.0).B(var8, var9, var10, var11).endVertex();
         db.ja.RH();
         db.ja.a(7, Wf.a.POSITION_COLOR);
         db.ja.A(var0, var1 - var5, 0.0).B(var8, var9, var10, 0.0F).endVertex();
         db.ja.A(var0, var1, 0.0).B(var8, var9, var10, var11).endVertex();
         db.ja.A(var0 + var2, var1, 0.0).B(var8, var9, var10, var11).endVertex();
         db.ja.A(var0 + var2, var1 - var5, 0.0).B(var8, var9, var10, 0.0F).endVertex();
         db.ja.RH();
         float var12 = var0 + var2;
         float var13 = var1 + var3;
         byte var14 = 18;
         float var15 = 90.0F / var14;
         db.ja.a(6, Wf.a.POSITION_COLOR);
         float var16 = var12;
         float var17 = var1;
         db.ja.A(var12, var1, 0.0).B(var8, var9, var10, var11).endVertex();

         for (int var18 = 0; var18 <= var14; var18++) {
            float var19 = var18 * var15;
            db.ja
               .A((float)(var16 + var5 * Math.cos(Math.toRadians(var19))), (float)(var17 - var5 * Math.sin(Math.toRadians(var19))), 0.0)
               .B(var8, var9, var10, 0.0F)
               .endVertex();
         }

         db.ja.RH();
         db.ja.a(6, Wf.a.POSITION_COLOR);
         var16 = var0;
         var17 = var1;
         db.ja.A(var0, var1, 0.0).B(var8, var9, var10, var11).endVertex();

         for (int var26 = 0; var26 <= var14; var26++) {
            float var29 = var26 * var15;
            db.ja
               .A((float)(var16 - var5 * Math.cos(Math.toRadians(var29))), (float)(var17 - var5 * Math.sin(Math.toRadians(var29))), 0.0)
               .B(var8, var9, var10, 0.0F)
               .endVertex();
         }

         db.ja.RH();
         db.ja.a(6, Wf.a.POSITION_COLOR);
         var16 = var0;
         var17 = var13;
         db.ja.A(var0, var13, 0.0).B(var8, var9, var10, var11).endVertex();

         for (int var27 = 0; var27 <= var14; var27++) {
            float var30 = var27 * var15;
            db.ja
               .A((float)(var16 - var5 * Math.cos(Math.toRadians(var30))), (float)(var17 + var5 * Math.sin(Math.toRadians(var30))), 0.0)
               .B(var8, var9, var10, 0.0F)
               .endVertex();
         }

         db.ja.RH();
         db.ja.a(6, Wf.a.POSITION_COLOR);
         var16 = var12;
         var17 = var13;
         db.ja.A(var12, var13, 0.0).B(var8, var9, var10, var11).endVertex();

         for (int var28 = 0; var28 <= var14; var28++) {
            float var31 = var28 * var15;
            db.ja
               .A((float)(var16 + var5 * Math.cos(Math.toRadians(var31))), (float)(var17 + var5 * Math.sin(Math.toRadians(var31))), 0.0)
               .B(var8, var9, var10, 0.0F)
               .endVertex();
         }

         db.ja.RH();
         db.iW.aem();
         db.iW.aea();
      }
   }

   public static void a(float var0, float var1, float var2, float var3, boolean var4, aCN var5) {
      db.iW.adZ();
      db.iW.aW(770, 771);
      db.iW.aen();
      a(var5.Ay());
      db.ja.a(4, Wf.a.POSITION);
      if (var4) {
         db.ja.A(var0, var1, 0.0).endVertex();
         db.ja.A(var0, var1 + var3, 0.0).endVertex();
         db.ja.A(var0 + var2, var1 + var3 / 2.0F, 0.0).endVertex();
      } else {
         db.ja.A(var0 + var2, var1 + var3, 0.0).endVertex();
         db.ja.A(var0 + var2, var1, 0.0).endVertex();
         db.ja.A(var0, var1 + var3 / 2.0F, 0.0).endVertex();
      }

      db.ja.RH();
      db.iW.aei();
      db.iW.aem();
      db.iW.aea();
      db.iW.dg(7424);
   }

   public static void c(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var0 + var2;
      float var6 = var1 + var3;
      byte var7 = 18;
      float var8 = 90.0F / var7;
      db.iW.aej();
      db.iW.adZ();
      db.iW.aW(770, 771);
      e(1.0F, 1.0F, 1.0F, 1.0F);
      float var9 = var4 / var2;
      db.ja.a(7, Wf.a.POSITION_TEX);
      db.ja.A(var0 + var4, var1, 0.0).b(var9, 0.0).endVertex();
      db.ja.A(var5 - var4, var1, 0.0).b(1.0F - var9, 0.0).endVertex();
      db.ja.A(var5 - var4, var6, 0.0).b(1.0F - var9, 1.0).endVertex();
      db.ja.A(var0 + var4, var6, 0.0).b(var9, 1.0).endVertex();
      db.ja.RH();
      db.ja.a(7, Wf.a.POSITION_TEX);
      db.ja.A(var0, var1 + var4, 0.0).b(0.0, var9).endVertex();
      db.ja.A(var0 + var4, var1 + var4, 0.0).b(var9, var9).endVertex();
      db.ja.A(var0 + var4, var6 - var4, 0.0).b(var9, 1.0F - var9).endVertex();
      db.ja.A(var0, var6 - var4, 0.0).b(0.0, 1.0F - var9).endVertex();
      db.ja.RH();
      db.ja.a(7, Wf.a.POSITION_TEX);
      db.ja.A(var5, var1 + var4, 0.0).b(1.0, var9).endVertex();
      db.ja.A(var5 - var4, var1 + var4, 0.0).b(1.0F - var9, var9).endVertex();
      db.ja.A(var5 - var4, var6 - var4, 0.0).b(1.0F - var9, 1.0F - var9).endVertex();
      db.ja.A(var5, var6 - var4, 0.0).b(1.0, 1.0F - var9).endVertex();
      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION_TEX);
      float var10 = var5 - var4;
      float var11 = var1 + var4;
      db.ja.A(var10, var11, 0.0).b(1.0F - var9, var9).endVertex();

      for (int var12 = 0; var12 <= var7; var12++) {
         float var13 = var12 * var8;
         db.ja
            .A((float)(var10 + var4 * Math.cos(Math.toRadians(var13))), (float)(var11 - var4 * Math.sin(Math.toRadians(var13))), 0.0)
            .b(1.0F - var9, var9)
            .endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION_TEX);
      var10 = var0 + var4;
      var11 = var1 + var4;
      db.ja.A(var10, var11, 0.0).b(var9, var9).endVertex();

      for (int var20 = 0; var20 <= var7; var20++) {
         float var23 = var20 * var8;
         db.ja
            .A((float)(var10 - var4 * Math.cos(Math.toRadians(var23))), (float)(var11 - var4 * Math.sin(Math.toRadians(var23))), 0.0)
            .b(var9, var9)
            .endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION_TEX);
      var10 = var0 + var4;
      var11 = var6 - var4;
      db.ja.A(var10, var11, 0.0).b(var9, 1.0F - var9).endVertex();

      for (int var21 = 0; var21 <= var7; var21++) {
         float var24 = var21 * var8;
         db.ja
            .A((float)(var10 - var4 * Math.cos(Math.toRadians(var24))), (float)(var11 + var4 * Math.sin(Math.toRadians(var24))), 0.0)
            .b(var9, 1.0F - var9)
            .endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION_TEX);
      var10 = var5 - var4;
      var11 = var6 - var4;
      db.ja.A(var10, var11, 0.0).b(1.0F - var9, 1.0F - var9).endVertex();

      for (int var22 = 0; var22 <= var7; var22++) {
         float var25 = var22 * var8;
         db.ja
            .A((float)(var10 + var4 * Math.cos(Math.toRadians(var25))), (float)(var11 + var4 * Math.sin(Math.toRadians(var25))), 0.0)
            .b(1.0F - var9, 1.0F - var9)
            .endVertex();
      }

      db.ja.RH();
      db.iW.aei();
      db.iW.aea();
   }

   public static void ny() {
      te.JM();
   }

   public static void d(float var0, float var1, float var2, float var3, float var4, aCN var5) {
      d(var0, var1, var2, var3, var4, var4, var5);
   }

   public static void d(float var0, float var1, float var2, float var3, float var4, float var5, aCN var6) {
      a(var6.Ay());
      db.iW.adZ();
      db.iW.aen();
      db.iW.aW(770, 771);
      int var7 = (int)var0;
      int var8 = (int)var1;
      int var9 = (int)Math.floor(var2);
      int var10 = (int)Math.floor(var3);
      int var11 = (int)var4;
      int var12 = (int)var5;
      int var13 = var7 + (var9 >= 0 ? var11 : -var11);
      int var14 = var8 + (var10 >= 0 ? var12 : -var12);
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var7, var14, 0.0).endVertex();
      db.ja.A(var7 + var9, var14, 0.0).endVertex();
      db.ja.A(var7 + var9, var8, 0.0).endVertex();
      db.ja.A(var7, var8, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var13, var14, 0.0).endVertex();
      db.ja.A(var7, var14, 0.0).endVertex();
      db.ja.A(var7, var8 + var10, 0.0).endVertex();
      db.ja.A(var13, var8 + var10, 0.0).endVertex();
      db.ja.RH();
      db.iW.aea();
      db.iW.aem();
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, aCN var5, aCN var6) {
      db.iW.aen();
      net.badlion.clientcommon.util.W.a(var5.Ay());
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var0, var1 - var4, 0.0).endVertex();
      db.ja.A(var0 - var4, var1 - var4, 0.0).endVertex();
      db.ja.A(var0 - var4, var1 + var3 + var4, 0.0).endVertex();
      db.ja.A(var0, var1 + var3 + var4, 0.0).endVertex();
      db.ja.RH();
      net.badlion.clientcommon.util.W.a(var6.Ay());
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var0 + var2, var1 - var4, 0.0).endVertex();
      db.ja.A(var0 + var2, var1 + var3 + var4, 0.0).endVertex();
      db.ja.A(var0 + var2 + var4, var1 + var3 + var4, 0.0).endVertex();
      db.ja.A(var0 + var2 + var4, var1 - var4, 0.0).endVertex();
      db.ja.RH();
      net.badlion.clientcommon.util.W.a(var5.Ay());
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var0, var1, 0.0).endVertex();
      db.ja.A(var0 + var2, var1, 0.0).endVertex();
      db.ja.A(var0 + var2, var1 - var4, 0.0).endVertex();
      db.ja.A(var0, var1 - var4, 0.0).endVertex();
      db.ja.RH();
      net.badlion.clientcommon.util.W.a(var6.Ay());
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var0, var1 + var3, 0.0).endVertex();
      db.ja.A(var0, var1 + var3 + var4, 0.0).endVertex();
      db.ja.A(var0 + var2, var1 + var3 + var4, 0.0).endVertex();
      db.ja.A(var0 + var2, var1 + var3, 0.0).endVertex();
      db.ja.RH();
      db.iW.aem();
   }

   public static void e(float var0, float var1, float var2, float var3) {
      db.iW.aeq();
      db.iW.color(var0, var1, var2, var3);
   }

   public static void a(net.badlion.clientcommon.util.U var0) {
      db.iW.aeq();
      db.iW.color(var0.getRed() * 0.003921569F, var0.getGreen() * 0.003921569F, var0.getBlue() * 0.003921569F, var0.getAlpha() * 0.003921569F);
   }

   public static void bindHexColorRGBA(int var0) {
      float var1 = (var0 >> 16 & 0xFF) * 0.003921569F;
      float var2 = (var0 >> 8 & 0xFF) * 0.003921569F;
      float var3 = (var0 & 0xFF) * 0.003921569F;
      float var4 = (var0 >> 24 & 0xFF) * 0.003921569F;
      db.iW.aeq();
      db.iW.color(var1, var2, var3, var4);
   }

   public static void e(float var0, float var1, float var2, float var3, float var4, float var5, aCN var6) {
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aen();
      db.iW.adZ();
      float var7 = var6.bqZ();
      float var8 = var6.bra();
      float var9 = var6.brb();
      float var10 = var6.getAlpha();
      Wf var11 = db.ja;
      var11.a(4, Wf.a.POSITION_COLOR);
      var11.A(var0, var1, 0.0).B(var7, var8, var9, var10).endVertex();
      var11.A(var2, var3, 0.0).B(var7, var8, var9, var10).endVertex();
      var11.A(var4, var5, 0.0).B(var7, var8, var9, var10).endVertex();
      var11.RH();
      db.iW.aem();
   }
}
