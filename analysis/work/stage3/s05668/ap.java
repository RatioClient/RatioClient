package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.aCN;
import net.badlion.a.db;
import org.lwjgl.opengl.GL11;

public class ap {
   public static int bBl() {
      return db.minecraft.UH() / (2 * cb.bCT());
   }

   public static void a(float var0, float var1, float var2, U var3, float var4, boolean var5) {
      e(var1, var0, var2, var0 + var4, var3, var5);
   }

   public static void b(float var0, float var1, float var2, U var3, float var4, boolean var5) {
      e(var0, var1, var0 + var4, var2, var3, var5);
   }

   public static void a(float var0, float var1, float var2, float var3, U var4, float var5, boolean var6) {
      a(var1, var0 + var5, var2 - var5 + 1.0F, var4, var5, var6);
      a(var3 - var5 + 1.0F, var0 + var5, var2 - var5 + 1.0F, var4, var5, var6);
      b(var0, var1, var3 + 1.0F, var4, var5, var6);
      b(var2 - var5 + 1.0F, var1, var3 + 1.0F, var4, var5, var6);
   }

   public static void b(float var0, float var1, float var2, float var3, U var4, float var5, boolean var6) {
      a(var1 - var5 + 1.0F, var0 + 1.0F, var2, var4, var5, var6);
      a(var3, var0 + 1.0F, var2, var4, var5, var6);
      b(var0 - var5 + 1.0F, var1 - var5 + 1.0F, var3 + var5, var4, var5, var6);
      b(var2, var1 - var5 + 1.0F, var3 + var5, var4, var5, var6);
   }

   public static void d(float var0, float var1, float var2, float var3, aCN var4) {
      bBn();
      db.ja.a(7, Wf.a.POSITION_COLOR);
      aCN var5 = new aCN();
      var5.K(var4);
      float[] var6 = new float[3];
      var5.Ay().toHSB(var6);
      db.ja.A(var0, var3, 0.0).B(var5.bqZ(), var5.bra(), var5.brb(), var5.getAlpha()).endVertex();
      var5.Ay().fromHSB(var6[0] + 0.1F, 1.0F, 1.0F);
      db.ja.A(var2, var3, 0.0).B(var5.bqZ(), var5.bra(), var5.brb(), var5.getAlpha()).endVertex();
      var5.Ay().fromHSB(var6[0], 1.0F, 1.0F);
      db.ja.A(var2, var1, 0.0).B(var5.bqZ(), var5.bra(), var5.brb(), var5.getAlpha()).endVertex();
      var5.Ay().fromHSB(var6[0] + 0.2F, 1.0F, 1.0F);
      db.ja.A(var0, var1, 0.0).B(var5.bqZ(), var5.bra(), var5.brb(), var5.getAlpha()).endVertex();
      db.ja.RH();
      bBo();
   }

   public static void e(float var0, float var1, float var2, float var3, U var4, boolean var5) {
      db.iW.aes();
      if (var0 < var2) {
         float var6 = var0;
         var0 = var2;
         var2 = var6;
      }

      if (var1 < var3) {
         float var7 = var1;
         var1 = var3;
         var3 = var7;
      }

      db.iW.aen();
      if (!var5) {
         db.iW.adZ();
         db.iW.o(770, 771, 1, 0);
      } else {
         db.iW.adZ();
         db.iW.o(775, 769, 1, 0);
      }

      db.iW.color(var4.getRed() / 255.0F, var4.getGreen() / 255.0F, var4.getBlue() / 255.0F, var4.getAlpha() / 255.0F);
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(var0, var3, 0.0).endVertex();
      db.ja.A(var2, var3, 0.0).endVertex();
      db.ja.A(var2, var1, 0.0).endVertex();
      db.ja.A(var0, var1, 0.0).endVertex();
      db.ja.RH();
      db.iW.aem();
      db.iW.aea();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aet();
      db.iW.o(770, 771, 1, 0);
   }

   public static void a(float[] var0, float var1, U var2, boolean var3, boolean var4) {
      a(var0, var1, var2, var3, var4, true);
   }

   public static void a(float[] var0, float var1, U var2, boolean var3, boolean var4, boolean var5) {
      db.iW.aes();
      db.iW.aen();
      if (!var4) {
         db.iW.aW(770, 771);
      }

      if (var3) {
         GL11.glEnable(2848);
      } else {
         GL11.glDisable(2848);
      }

      db.iW.ci(var1);
      db.iW.color(var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, var2.getAlpha() / 255.0F);
      db.ja.a(var5 ? 3 : 1, Wf.a.POSITION);

      for (byte var6 = 0; var6 < var0.length; var6 += 2) {
         db.ja.A(var0[var6], var0[var6 + 1], 0.0).endVertex();
      }

      db.ja.RH();
      db.iW.ci(1.0F);
      db.iW.aem();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aet();
   }

   public static void a(float[] var0, float var1, aCN var2) {
      bBn();
      GL11.glEnable(2848);
      db.iW.ci(var1);
      aCN var3 = new aCN();
      var3.K(var2);
      float[] var4 = new float[3];
      var3.Ay().toHSB(var4);
      db.ja.a(1, Wf.a.POSITION_COLOR);

      for (byte var5 = 0; var5 < var0.length; var5 += 2) {
         db.ja.A(var0[var5], var0[var5 + 1], 0.0).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var3.Ay().fromHSB(var4[0] + var5 / 50.0F, 1.0F, 1.0F);
      }

      db.ja.RH();
      db.iW.ci(1.0F);
      GL11.glDisable(2848);
      bBo();
   }

   public static void b(float[] var0, float var1, aCN var2) {
      bBn();
      GL11.glEnable(2848);
      db.iW.ci(var1);
      aCN var3 = new aCN();
      var3.K(var2);
      float[] var4 = new float[3];
      var3.Ay().toHSB(var4);
      db.ja.a(3, Wf.a.POSITION_COLOR);

      for (byte var5 = 0; var5 < var0.length; var5 += 2) {
         db.ja.A(var0[var5], var0[var5 + 1], 0.0).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var3.Ay().fromHSB(var4[0] + var5 / 50.0F, 1.0F, 1.0F);
      }

      db.ja.RH();
      if (var1 - 1.0F > 0.0F) {
         if (!db.getInstance().fr().is1_17AndUp()) {
            GL11.glPointSize(var1);
            GL11.glEnable(2832);
            GL11.glHint(3153, 4354);
         }

         db.ja.a(0, Wf.a.POSITION_COLOR);

         for (byte var6 = 0; var6 < var0.length; var6 += 2) {
            db.ja.A(var0[var6], var0[var6 + 1], 0.0).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
            var3.Ay().fromHSB(var4[0] + var6 / 50.0F, 1.0F, 1.0F);
         }

         db.ja.RH();
         if (!db.getInstance().fr().is1_17AndUp()) {
            GL11.glDisable(2832);
         }
      }

      db.iW.ci(1.0F);
      GL11.glDisable(2848);
      bBo();
   }

   public static void b(float[] var0, float var1, U var2, boolean var3, boolean var4) {
      db.iW.aes();
      db.iW.aen();
      if (!var4) {
         db.iW.aW(770, 771);
      }

      if (var3) {
         GL11.glEnable(2848);
      } else {
         GL11.glDisable(2848);
      }

      if (!db.getInstance().fr().is1_17AndUp()) {
         GL11.glPointSize(var1);
         GL11.glEnable(2832);
         GL11.glHint(3153, 4354);
      }

      db.iW.color(var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, var2.getAlpha() / 255.0F);

      for (byte var5 = 0; var5 < var0.length; var5 += 2) {
         db.ja.a(0, Wf.a.POSITION);
         db.ja.A(var0[var5], var0[var5 + 1], 0.0).endVertex();
         db.ja.RH();
      }

      db.iW.aem();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aet();
      if (!db.getInstance().fr().is1_17AndUp()) {
         GL11.glDisable(2832);
      }
   }

   public static double[] bBm() {
      return new double[]{cb.bCV(), cb.bCX()};
   }

   public static void f(float var0, float var1, float var2, float var3, U var4, boolean var5) {
      db.iW.aen();
      if (!var5) {
         db.iW.adZ();
         db.iW.o(770, 771, 1, 0);
      } else {
         db.iW.adZ();
         db.iW.o(774, 775, 1, 0);
      }

      db.iW.color(var4.getRed() / 255.0F, var4.getGreen() / 255.0F, var4.getBlue() / 255.0F, var4.getAlpha() / 255.0F);
      db.ja.a(2, Wf.a.POSITION);
      db.ja.A(var0, var1, 0.0).endVertex();
      db.ja.A(var2, var3, 0.0).endVertex();
      db.ja.RH();
      db.iW.aem();
      db.iW.aea();
      db.iW.o(770, 771, 1, 0);
   }

   public static void a(float var0, float var1, float var2, float var3, U var4, boolean var5, float var6) {
      db.iW.aen();
      if (!var5) {
         db.iW.adZ();
         db.iW.o(770, 771, 1, 0);
      } else {
         db.iW.adZ();
         db.iW.o(774, 775, 1, 0);
      }

      db.iW.color(var4.getRed() / 255.0F, var4.getGreen() / 255.0F, var4.getBlue() / 255.0F, var4.getAlpha() / 255.0F);
      db.ja.a(db.getInstance().fr().is1_17AndUp() ? 7 : 6, Wf.a.POSITION);
      float var7 = var6 / 2.0F;
      db.ja.A(var0, var1 + var7, 0.0).endVertex();
      db.ja.A(var2, var3 + var7, 0.0).endVertex();
      db.ja.A(var2, var3 - var7, 0.0).endVertex();
      db.ja.A(var0, var1 - var7, 0.0).endVertex();
      db.ja.RH();
      db.iW.aem();
      db.iW.aea();
      db.iW.o(770, 771, 1, 0);
   }

   public static void e(float var0, float var1, float var2, float var3, aCN var4) {
      bBn();
      GL11.glEnable(2881);
      aCN var5 = new aCN();
      var5.K(var4);
      float[] var6 = new float[3];
      var5.Ay().toHSB(var6);
      db.ja.a(8, Wf.a.POSITION_COLOR);

      for (int var7 = 0; var7 < 361; var7++) {
         var5.Ay().fromHSB(var6[0] + var7 / 360.0F, 1.0F, 1.0F);
         db.ja.A(var0 + (float)XG.dV(var7) * var2, var1 + (float)XG.dU(var7) * var2, 0.0).B(var5.bqZ(), var5.bra(), var5.brb(), var5.getAlpha()).endVertex();
         db.ja
            .A(var0 + (float)XG.dV(var7) * (var2 - var3), var1 + (float)XG.dU(var7) * (var2 - var3), 0.0)
            .B(var5.bqZ(), var5.bra(), var5.brb(), var5.getAlpha())
            .endVertex();
      }

      db.ja.RH();
      GL11.glDisable(2881);
      bBo();
   }

   public static void b(float var0, float var1, float var2, float var3, U var4, boolean var5, boolean var6) {
      db.iW.aen();
      if (!var6) {
         db.iW.adZ();
         db.iW.aW(770, 771);
      } else {
         db.iW.o(774, 775, 1, 0);
      }

      if (!var6 && var5) {
         GL11.glEnable(2848);
      } else {
         GL11.glDisable(2848);
      }

      GL11.glEnable(2848);
      db.iW.ci(var3);
      db.iW.color(var4.getRed() / 255.0F, var4.getGreen() / 255.0F, var4.getBlue() / 255.0F, var4.getAlpha() / 255.0F);
      db.ja.a(2, Wf.a.POSITION);

      for (int var7 = 0; var7 < 360; var7++) {
         db.ja.A(var0 + (float)XG.dV(var7) * var2, var1 + (float)XG.dU(var7) * var2, 0.0).endVertex();
      }

      db.ja.RH();
      if (!var6) {
         db.iW.aea();
      }

      db.iW.aem();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.ci(2.0F);
      db.iW.o(770, 771, 1, 0);
   }

   public static boolean l(int var0, int var1, int var2, int var3, int var4, int var5) {
      return var0 >= var2 && var0 < var2 + var4 && var1 >= var3 && var1 <= var3 + var5;
   }

   public static boolean b(int var0, int var1, double var2, double var4, double var6, double var8) {
      return var0 > var2 && var0 < var2 + var6 && var1 > var4 && var1 < var4 + var8;
   }

   public static void bBn() {
      db.iW.aen();
      db.iW.adZ();
      db.iW.dg(7425);
      db.iW.aW(770, 771);
   }

   public static void bBo() {
      db.iW.aem();
      db.iW.aea();
      db.iW.dg(7424);
   }
}
