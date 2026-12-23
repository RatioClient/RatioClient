package net.badlion.a;
import mc.*;

import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class Wl {
   private final aBi aMx = new aBi();
   private net.badlion.clientcommon.util.bp aMy;

   public final aBi afo() {
      return this.aMx;
   }

   public abstract WJ afp();

   public Wp dm(int var1) {
      return null;
   }

   public Wp afq() {
      return null;
   }

   public Wp afr() {
      return null;
   }

   public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, MutableBoolean var8);

   public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, MutableBoolean var8, List<String> var9);

   public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9);

   public abstract void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, List<String> var10);

   public abstract void b(int var1, int var2, float var3, float var4, int var5, int var6, float var7, float var8);

   public abstract void f(int var1, int var2, int var3, int var4, int var5);

   public abstract void a(int var1, int var2, int var3, int var4, aCN var5);

   public abstract void b(int var1, int var2, float var3, float var4, int var5, int var6, int var7, int var8, float var9, float var10);

   public abstract void drawScaledCustomSizeModalRect(
      double var1, double var3, float var5, float var6, double var7, double var9, double var11, double var13, float var15, float var16
   );

   public void b(int var1, int var2, int var3, int var4, aCN var5) {
      if (var5.isEnabled()) {
         this.a(var1, var2, var3, var2 + 1, var5);
         this.a(var1, var2, var1 + 1, var4, var5);
         this.a(var1, var4 - 1, var3, var4, var5);
         this.a(var3 - 1, var2, var3, var4, var5);
      }
   }

   public void e(float var1, float var2, float var3, float var4, float var5, aCN var6) {
      if (var6.isEnabled()) {
         this.a((double)(var1 + 1.0F), (double)(var2 - var5), (double)(var3 - 1.0F), (double)(var2 + 1.0F), var6);
         this.a((double)(var1 - var5), (double)(var2 - var5), (double)(var1 + 1.0F), (double)(var4 + var5), var6);
         this.a((double)(var1 + 1.0F), (double)(var4 - 1.0F), (double)(var3 - 1.0F), (double)(var4 + var5), var6);
         this.a((double)(var3 - 1.0F), (double)(var2 - var5), (double)(var3 + var5), (double)(var4 + var5), var6);
      }
   }

   public void h(int var1, int var2, int var3, int var4, int var5, int var6) {
      float var7 = (var5 >> 24 & 0xFF) / 255.0F;
      float var8 = (var5 >> 16 & 0xFF) / 255.0F;
      float var9 = (var5 >> 8 & 0xFF) / 255.0F;
      float var10 = (var5 & 0xFF) / 255.0F;
      float var11 = (var6 >> 24 & 0xFF) / 255.0F;
      float var12 = (var6 >> 16 & 0xFF) / 255.0F;
      float var13 = (var6 >> 8 & 0xFF) / 255.0F;
      float var14 = (var6 & 0xFF) / 255.0F;
      db.iW.aen();
      db.iW.adZ();
      db.iW.adS();
      db.iW.n(770, 771, 1, 0);
      db.iW.dg(7425);
      Wf var15 = db.ja;
      var15.a(7, Wf.a.POSITION_COLOR);
      var15.A(var3, var2, 0.0).B(var12, var13, var14, var11).endVertex();
      var15.A(var1, var2, 0.0).B(var8, var9, var10, var7).endVertex();
      var15.A(var1, var4, 0.0).B(var8, var9, var10, var7).endVertex();
      var15.A(var3, var4, 0.0).B(var12, var13, var14, var11).endVertex();
      var15.RH();
      db.iW.dg(7424);
      db.iW.aea();
      db.iW.adT();
      db.iW.aem();
   }

   public void i(int var1, int var2, int var3, int var4, int var5, int var6) {
      float var7 = (var5 >> 24 & 0xFF) / 255.0F;
      float var8 = (var5 >> 16 & 0xFF) / 255.0F;
      float var9 = (var5 >> 8 & 0xFF) / 255.0F;
      float var10 = (var5 & 0xFF) / 255.0F;
      float var11 = (var6 >> 24 & 0xFF) / 255.0F;
      float var12 = (var6 >> 16 & 0xFF) / 255.0F;
      float var13 = (var6 >> 8 & 0xFF) / 255.0F;
      float var14 = (var6 & 0xFF) / 255.0F;
      db.iW.aen();
      db.iW.adZ();
      db.iW.adS();
      db.iW.n(770, 771, 1, 0);
      db.iW.dg(7425);
      Wf var15 = db.ja;
      var15.a(7, Wf.a.POSITION_COLOR);
      var15.A(var3, var2, 0.0).B(var8, var9, var10, var7).endVertex();
      var15.A(var1, var2, 0.0).B(var8, var9, var10, var7).endVertex();
      var15.A(var1, var4, 0.0).B(var12, var13, var14, var11).endVertex();
      var15.A(var3, var4, 0.0).B(var12, var13, var14, var11).endVertex();
      var15.RH();
      db.iW.dg(7424);
      db.iW.aea();
      db.iW.adT();
      db.iW.aem();
   }

   public void j(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.a(var1, var2, var3, var4, var5, var6, var5, var6);
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      db.iW.aen();
      db.iW.adZ();
      db.iW.adS();
      db.iW.n(770, 771, 1, 0);
      db.iW.dg(7425);
      Wf var9 = db.ja;
      var9.a(7, Wf.a.POSITION_COLOR);
      var9.A(var3, var2, 0.0).B((var6 >> 16 & 0xFF) / 255.0F, (var6 >> 8 & 0xFF) / 255.0F, (var6 & 0xFF) / 255.0F, (var6 >> 24 & 0xFF) / 255.0F).endVertex();
      var9.A(var1, var2, 0.0).B((var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 & 0xFF) / 255.0F, (var5 >> 24 & 0xFF) / 255.0F).endVertex();
      var9.A(var1, var4, 0.0).B((var7 >> 16 & 0xFF) / 255.0F, (var7 >> 8 & 0xFF) / 255.0F, (var7 & 0xFF) / 255.0F, (var7 >> 24 & 0xFF) / 255.0F).endVertex();
      var9.A(var3, var4, 0.0).B((var8 >> 16 & 0xFF) / 255.0F, (var8 >> 8 & 0xFF) / 255.0F, (var8 & 0xFF) / 255.0F, (var8 >> 24 & 0xFF) / 255.0F).endVertex();
      var9.RH();
      db.iW.dg(7424);
      db.iW.aea();
      db.iW.adT();
      db.iW.aem();
   }

   public void a(double var1, double var3, float var5, float var6, float var7, float var8, float var9, float var10) {
      float var11 = 1.0F / var9;
      float var12 = 1.0F / var10;
      Wf var13 = db.ja;
      var13.a(7, Wf.a.POSITION_TEX);
      var13.A(var1, var3 + var8, 0.0).b(var5 * var11, (var6 + var8) * var12).endVertex();
      var13.A(var1 + var7, var3 + var8, 0.0).b((var5 + var7) * var11, (var6 + var8) * var12).endVertex();
      var13.A(var1 + var7, var3, 0.0).b((var5 + var7) * var11, var6 * var12).endVertex();
      var13.A(var1, var3, 0.0).b(var5 * var11, var6 * var12).endVertex();
      var13.RH();
   }

   public void a(double var1, double var3, float var5, float var6, float var7, float var8, float var9, float var10, aCN var11, int var12) {
      float var13 = 1.0F / var9;
      float var14 = 1.0F / var10;
      Wf var15 = db.ja;
      var15.a(7, Wf.a.POSITION_TEX_COLOR_LIGHTMAP);
      a(var1, var3 + var8, 0.0, var5 * var13, (var6 + var8) * var14, var11, var12);
      a(var1 + var7, var3 + var8, 0.0, (var5 + var7) * var13, (var6 + var8) * var14, var11, var12);
      a(var1 + var7, var3, 0.0, (var5 + var7) * var13, var6 * var14, var11, var12);
      a(var1, var3, 0.0, var5 * var13, var6 * var14, var11, var12);
      var15.RH();
   }

   private static void a(double var0, double var2, double var4, double var6, double var8, aCN var10, int var11) {
      int var12 = var10.Ay().getAlpha();
      int var13 = net.badlion.clientcommon.util.W.getChromaColor(var10.brd(), var0, var2, var4, net.badlion.clientcommon.util.W.O(var10));
      db.ja
         .A(var0, var2, var4)
         .b(var6, var8)
         .p(
            net.badlion.clientcommon.util.W.getRed(var13),
            net.badlion.clientcommon.util.W.getGreen(var13),
            net.badlion.clientcommon.util.W.getBlue(var13),
            var12
         )
         .dk(var11)
         .endVertex();
   }

   public void a(double var1, double var3, float var5, float var6, float var7, float var8, float var9, float var10, int var11, int var12) {
      int var13 = net.badlion.clientcommon.util.W.getRed(var12);
      int var14 = net.badlion.clientcommon.util.W.getGreen(var12);
      int var15 = net.badlion.clientcommon.util.W.getBlue(var12);
      int var16 = net.badlion.clientcommon.util.W.getAlpha(var12);
      float var17 = 1.0F / var9;
      float var18 = 1.0F / var10;
      Wf var19 = db.ja;
      var19.a(7, Wf.a.POSITION_TEX_COLOR_LIGHTMAP);
      var19.A(var1, var3 + var8, 0.0).b(var5 * var17, (var6 + var8) * var18).p(var13, var14, var15, var16).dk(var11).endVertex();
      var19.A(var1 + var7, var3 + var8, 0.0).b((var5 + var7) * var17, (var6 + var8) * var18).p(var13, var14, var15, var16).dk(var11).endVertex();
      var19.A(var1 + var7, var3, 0.0).b((var5 + var7) * var17, var6 * var18).p(var13, var14, var15, var16).dk(var11).endVertex();
      var19.A(var1, var3, 0.0).b(var5 * var17, var6 * var18).p(var13, var14, var15, var16).dk(var11).endVertex();
      var19.RH();
   }

   public void c(int var1, int var2, float var3, float var4, int var5, int var6, float var7, float var8) {
      float var9 = 1.0F / var7;
      float var10 = 1.0F / var8;
      Wf var11 = db.ja;
      var11.a(7, Wf.a.POSITION_TEX);
      var11.A(var1, var2 + var6, 0.0).b(var3 * var9, (var4 + var6) * var10).endVertex();
      var11.A(var1 + var5, var2 + var6, 0.0).b((var3 + var5) * var9, (var4 + var6) * var10).endVertex();
      var11.A(var1 + var5, var2, 0.0).b((var3 + var5) * var9, var4 * var10).endVertex();
      var11.A(var1, var2, 0.0).b(var3 * var9, var4 * var10).endVertex();
      var11.RH();
   }

   public void c(int var1, int var2, float var3, float var4, int var5, int var6, int var7, int var8, float var9, float var10) {
      float var11 = 1.0F / var9;
      float var12 = 1.0F / var10;
      Wf var13 = db.ja;
      var13.a(7, Wf.a.POSITION_TEX);
      var13.A(var1, var2 + var8, 0.0).b(var3 * var11, (double)var6 * var12).endVertex();
      var13.A(var1 + var7, var2 + var8, 0.0).b(var5 * var11, var6 * var12).endVertex();
      var13.A(var1 + var7, var2, 0.0).b(var5 * var11, var4 * var12).endVertex();
      var13.A(var1, var2, 0.0).b(var3 * var11, var4 * var12).endVertex();
      var13.RH();
   }

   public void a(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
      double var17 = 1.0 / var13;
      double var19 = 1.0 / var15;
      Wf var21 = db.ja;
      var21.a(7, Wf.a.POSITION_TEX);
      var21.A(var1, var3 + var11, 0.0).b(var5 * var17, (var7 + var11) * var19).endVertex();
      var21.A(var1 + var9, var3 + var11, 0.0).b((var5 + var9) * var17, (var7 + var11) * var19).endVertex();
      var21.A(var1 + var9, var3, 0.0).b((var5 + var9) * var17, var7 * var19).endVertex();
      var21.A(var1, var3, 0.0).b(var5 * var17, var7 * var19).endVertex();
      var21.RH();
   }

   public void a(double var1, double var3, double var5, double var7, int var9) {
      if (var1 < var5) {
         double var10 = var1;
         var1 = var5;
         var5 = var10;
      }

      if (var3 < var7) {
         double var15 = var3;
         var3 = var7;
         var7 = var15;
      }

      float var16 = (var9 >> 24 & 0xFF) / 255.0F;
      float var11 = (var9 >> 16 & 0xFF) / 255.0F;
      float var12 = (var9 >> 8 & 0xFF) / 255.0F;
      float var13 = (var9 & 0xFF) / 255.0F;
      Wf var14 = db.ja;
      db.iW.adZ();
      db.iW.aen();
      db.iW.n(770, 771, 1, 0);
      var14.a(7, Wf.a.POSITION_COLOR);
      var14.A(var1, var7, 0.0).B(var11, var12, var13, var16).endVertex();
      var14.A(var5, var7, 0.0).B(var11, var12, var13, var16).endVertex();
      var14.A(var5, var3, 0.0).B(var11, var12, var13, var16).endVertex();
      var14.A(var1, var3, 0.0).B(var11, var12, var13, var16).endVertex();
      var14.RH();
      db.iW.aem();
      db.iW.aea();
   }

   public void a(double var1, double var3, double var5, double var7, aCN var9) {
      if (var9.bqU() != aCN.a.CHROMA && var9.bqU() != aCN.a.GRADIENT) {
         this.a(var1, var3, var5, var7, var9.brc());
      } else {
         if (var1 < var5) {
            double var10 = var1;
            var1 = var5;
            var5 = var10;
         }

         if (var3 < var7) {
            double var31 = var3;
            var3 = var7;
            var7 = var31;
         }

         int var11;
         int var12;
         int var13;
         int var32;
         if (var9.bqU() == aCN.a.GRADIENT) {
            var32 = var9.a(aCN.b.TOP_LEFT, (float)var1, (float)var3, (float)var5 - (float)var1, (float)var7 - (float)var3);
            var11 = var9.a(aCN.b.TOP_RIGHT, (float)var1, (float)var3, (float)var5 - (float)var1, (float)var7 - (float)var3);
            var12 = var9.a(aCN.b.BOTTOM_RIGHT, (float)var1, (float)var3, (float)var5 - (float)var1, (float)var7 - (float)var3);
            var13 = var9.a(aCN.b.BOTTOM_LEFT, (float)var1, (float)var3, (float)var5 - (float)var1, (float)var7 - (float)var3);
         } else {
            var32 = net.badlion.clientcommon.util.W.a(var9.brd(), var1, var3);
            var11 = net.badlion.clientcommon.util.W.a(var9.brd(), var5, var3);
            var12 = net.badlion.clientcommon.util.W.a(var9.brd(), var5, var7);
            var13 = net.badlion.clientcommon.util.W.a(var9.brd(), var1, var7);
         }

         float var14 = (var32 >> 24 & 0xFF) / 255.0F;
         float var15 = (var32 >> 16 & 0xFF) / 255.0F;
         float var16 = (var32 >> 8 & 0xFF) / 255.0F;
         float var17 = (var32 & 0xFF) / 255.0F;
         float var18 = (var11 >> 24 & 0xFF) / 255.0F;
         float var19 = (var11 >> 16 & 0xFF) / 255.0F;
         float var20 = (var11 >> 8 & 0xFF) / 255.0F;
         float var21 = (var11 & 0xFF) / 255.0F;
         float var22 = (var12 >> 24 & 0xFF) / 255.0F;
         float var23 = (var12 >> 16 & 0xFF) / 255.0F;
         float var24 = (var12 >> 8 & 0xFF) / 255.0F;
         float var25 = (var12 & 0xFF) / 255.0F;
         float var26 = (var13 >> 24 & 0xFF) / 255.0F;
         float var27 = (var13 >> 16 & 0xFF) / 255.0F;
         float var28 = (var13 >> 8 & 0xFF) / 255.0F;
         float var29 = (var13 & 0xFF) / 255.0F;
         db.iW.aen();
         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         db.iW.dg(7425);
         Wf var30 = db.ja;
         var30.a(7, Wf.a.POSITION_COLOR);
         var30.A(var5, var3, 0.0).B(var19, var20, var21, var18).endVertex();
         var30.A(var1, var3, 0.0).B(var15, var16, var17, var14).endVertex();
         var30.A(var1, var7, 0.0).B(var27, var28, var29, var26).endVertex();
         var30.A(var5, var7, 0.0).B(var23, var24, var25, var22).endVertex();
         var30.RH();
         db.iW.dg(7424);
         db.iW.aea();
         db.iW.aem();
      }
   }

   public net.badlion.clientcommon.util.bp afs() {
      if (this.aMy == null) {
         this.aMy = new net.badlion.clientcommon.util.bp();
      }

      return this.aMy;
   }
}
