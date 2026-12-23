package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.UI;
import net.badlion.a.Vt;
import net.badlion.a.Vw;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Xk;
import net.badlion.a.aCN;
import net.badlion.a.db;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3ic;
import org.lwjgl.opengl.GL11;

public class ci {
   private static final WJ bnJ = db.jd.dY("textures/entity/beacon_beam.png");

   public static void a(Xk var0, aCN var1, boolean var2, boolean var3, float var4) {
      a(var0.getX(), var0.getY(), var0.getZ(), 1.0, 1.0, 1.0, var1, var2, var3, var4);
   }

   public static void a(Xk var0, aCN var1, float var2, boolean var3, boolean var4, float var5) {
      a(var0.getX(), var0.getY(), var0.getZ(), 1.0, 1.0, 1.0, var1, var3, var2, var4, var5);
   }

   public static void a(UI var0, double var1, double var3, aCN var5, boolean var6, boolean var7, float var8) {
      a(var0, var1, var3, var5, 1.0F, var6, var7, var8);
   }

   public static void a(UI var0, double var1, double var3, aCN var5, float var6, boolean var7, boolean var8, float var9) {
      double var10 = var0.Xu() + (var0.lO() - var0.Xu()) * var9;
      double var12 = var0.Xv() + (var0.lP() - var0.Xv()) * var9;
      double var14 = var0.Xw() + (var0.lQ() - var0.Xw()) * var9;
      a(var10 - var1 / 2.0, var12, var14 - var1 / 2.0, var1, var3, var1, var5, var7, var6, var8, var9);
   }

   public static void a(Vector3ic var0, aCN var1, boolean var2, boolean var3, float var4) {
      a(var0.get(0), var0.get(1), var0.get(2), 1.0, 1.0, 1.0, var1, var2, var3, var4);
   }

   public static void a(Vector3ic var0, aCN var1, float var2, boolean var3, boolean var4, float var5) {
      a(var0.get(0), var0.get(1), var0.get(2), 1.0, 1.0, 1.0, var1, var3, var2, var4, var5);
   }

   public static void a(Vector3dc var0, aCN var1, boolean var2, boolean var3, float var4) {
      a(var0.get(0), var0.get(1), var0.get(2), 1.0, 1.0, 1.0, var1, var2, var3, var4);
   }

   public static void a(Xk var0, aCN var1, float var2, boolean var3, float var4) {
      a(var0.getX(), var0.getY(), var0.getZ(), 1.0, 1.0, 1.0, var1, false, var2, var3, var4);
   }

   public static void a(double var0, double var2, double var4, double var6, double var8, double var10, aCN var12, boolean var13, boolean var14, float var15) {
      a(var0, var2, var4, var6, var8, var10, var12, var13, 1.0F, var14, var15);
   }

   public static void a(
      double var0, double var2, double var4, double var6, double var8, double var10, aCN var12, boolean var13, float var14, boolean var15, float var16
   ) {
      db.iW.aen();
      db.iW.adT();
      db.iW.adZ();
      db.iW.n(770, 771, 1, 0);
      db.iW.ci(var14);
      db.iW.aes();
      bDd();
      if (!var15) {
         db.iW.adX();
         db.iW.dM(false);
      }

      Wf var17 = db.ja;
      var12.bind();
      var17.a(var13 ? 7 : 3, Wf.a.POSITION);
      if (var13) {
         if (var8 != 0.0) {
            var17.A(var0 - 0.01, var2 - 0.01, var4 - 0.01).endVertex();
            var17.A(var0 - 0.01, var2 - 0.01, var4 + 0.01 + var10).endVertex();
            var17.A(var0 - 0.01, var2 + 0.01 + var8, var4 + 0.01 + var10).endVertex();
            var17.A(var0 - 0.01, var2 + 0.01 + var8, var4 - 0.01).endVertex();
            var17.A(var0 - 0.01, var2 - 0.01, var4 + 0.01 + var10).endVertex();
            var17.A(var0 - 0.01, var2 - 0.01, var4 - 0.01).endVertex();
            var17.A(var0 + 0.01 + var6, var2 - 0.01, var4 - 0.01).endVertex();
            var17.A(var0 + 0.01 + var6, var2 - 0.01, var4 + 0.01 + var10).endVertex();
            var17.A(var0 - 0.01, var2 - 0.01, var4 - 0.01).endVertex();
            var17.A(var0 - 0.01, var2 + 0.01 + var8, var4 - 0.01).endVertex();
            var17.A(var0 + 0.01 + var6, var2 + 0.01 + var8, var4 - 0.01).endVertex();
            var17.A(var0 + 0.01 + var6, var2 - 0.01, var4 - 0.01).endVertex();
            var17.A(var0 + 0.01 + var6, var2 - 0.01, var4 + 0.01 + var10).endVertex();
            var17.A(var0 + 0.01 + var6, var2 - 0.01, var4 - 0.01).endVertex();
            var17.A(var0 + 0.01 + var6, var2 + 0.01 + var8, var4 - 0.01).endVertex();
            var17.A(var0 + 0.01 + var6, var2 + 0.01 + var8, var4 + 0.01 + var10).endVertex();
         }

         var17.A(var0 + 0.01 + var6, var2 + 0.01 + var8, var4 + 0.01 + var10).endVertex();
         var17.A(var0 + 0.01 + var6, var2 + 0.01 + var8, var4 - 0.01).endVertex();
         var17.A(var0 - 0.01, var2 + 0.01 + var8, var4 - 0.01).endVertex();
         var17.A(var0 - 0.01, var2 + 0.01 + var8, var4 + 0.01 + var10).endVertex();
         if (var8 != 0.0) {
            var17.A(var0 + 0.01 + var6, var2 - 0.01, var4 + 0.01 + var10).endVertex();
            var17.A(var0 + 0.01 + var6, var2 + 0.01 + var8, var4 + 0.01 + var10).endVertex();
            var17.A(var0 - 0.01, var2 + 0.01 + var8, var4 + 0.01 + var10).endVertex();
            var17.A(var0 - 0.01, var2 - 0.01, var4 + 0.01 + var10).endVertex();
         }
      } else {
         var17.A(var0 - 0.005, var2 - 0.005, var4 - 0.005).endVertex();
         var17.A(var0 - 0.005, var2 + 0.005 + var8, var4 - 0.005).endVertex();
         var17.A(var0 + 0.005 + var6, var2 + 0.005 + var8, var4 - 0.005).endVertex();
         var17.A(var0 + 0.005 + var6, var2 - 0.005, var4 - 0.005).endVertex();
         var17.A(var0 - 0.005, var2 - 0.005, var4 - 0.005).endVertex();
         var17.A(var0 + 0.005 + var6, var2 - 0.005, var4 - 0.005).endVertex();
         var17.A(var0 + 0.005 + var6, var2 + 0.005 + var8, var4 - 0.005).endVertex();
         var17.A(var0 + 0.005 + var6, var2 + 0.005 + var8, var4 + 0.005 + var10).endVertex();
         var17.A(var0 + 0.005 + var6, var2 - 0.005, var4 + 0.005 + var10).endVertex();
         var17.A(var0 + 0.005 + var6, var2 - 0.005, var4 - 0.005).endVertex();
         var17.A(var0 + 0.005 + var6, var2 - 0.005, var4 + 0.005 + var10).endVertex();
         var17.A(var0 + 0.005 + var6, var2 + 0.005 + var8, var4 + 0.005 + var10).endVertex();
         var17.A(var0 - 0.005, var2 + 0.005 + var8, var4 + 0.005 + var10).endVertex();
         var17.A(var0 - 0.005, var2 - 0.005, var4 + 0.005 + var10).endVertex();
         var17.A(var0 + 0.005 + var6, var2 - 0.005, var4 + 0.005 + var10).endVertex();
         var17.A(var0 - 0.005, var2 - 0.005, var4 + 0.005 + var10).endVertex();
         var17.A(var0 - 0.005, var2 + 0.005 + var8, var4 + 0.005 + var10).endVertex();
         var17.A(var0 - 0.005, var2 + 0.005 + var8, var4 - 0.005).endVertex();
         var17.A(var0 - 0.005, var2 - 0.005, var4 - 0.005).endVertex();
         var17.A(var0 - 0.005, var2 - 0.005, var4 + 0.005 + var10).endVertex();
      }

      var17.RH();
      if (!var15) {
         db.iW.adY();
         db.iW.dM(true);
      }

      db.iW.aet();
      db.iW.ci(1.0F);
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aea();
      db.iW.adT();
      db.iW.aem();
   }

   public static void a(double var0, double var2, double var4, String var6, boolean var7, boolean var8, boolean var9, boolean var10, aCN var11, float var12) {
      a(var0, var2, var4, var6, var7, var8, var9, var10, 1.0F, var12);
   }

   public static void a(double var0, double var2, double var4, String var6, boolean var7, boolean var8, boolean var9, float var10) {
      a(var0, var2, var4, var6, var7, var8, var9, true, 1.0F, var10);
   }

   public static void a(Vector3d var0, String var1, boolean var2, boolean var3, boolean var4, boolean var5, float var6) {
      a(var0.get(0), var0.get(1), var0.get(2), var1, var2, var3, var4, var5, 1.0F, var6);
   }

   public static void a(double var0, double var2, double var4, String var6, boolean var7, boolean var8, boolean var9, boolean var10, float var11) {
      a(var0, var2, var4, var6, var7, var8, var9, var10, 1.0F, var11);
   }

   public static void a(double var0, double var2, double var4, String var6, boolean var7, boolean var8, boolean var9, boolean var10, float var11, float var12) {
      a(var0, var2, var4, var6, var7, var8, var9, var10, var11, WY.RED.getModColor(), var12);
   }

   public static void a(
      double var0, double var2, double var4, String var6, boolean var7, boolean var8, boolean var9, boolean var10, float var11, aCN var12, float var13
   ) {
      db.iW.aes();
      UI var14 = db.minecraft.Vj();
      double var15 = var14.Xu() + (var14.lO() - var14.Xu()) * var13;
      double var17 = var14.Xv() + (var14.lP() - var14.Xv()) * var13;
      double var19 = var14.Xw() + (var14.lQ() - var14.Xw()) * var13;
      Vector3d var21 = new Vector3d(var15, var17, var19);
      if (var10) {
         double var22 = var21.distanceSquared(var0, var2, var4);
         if (var22 > 2500.0) {
            var11 *= 5.0F;
            double var24 = db.minecraft.UP() == var14 ? db.minecraft.UP().Zq() : 0.0;
            Vector3d var26 = new Vector3d(var0, var2, var4).sub(0.0, var24, 0.0).sub(var21).normalize(50.0).add(var21).add(0.0, var24, 0.0);
            var0 = var26.x();
            var2 = var26.y();
            var4 = var26.z();
         } else {
            var11 = (float)(var11 * Math.max(1.0, Math.sqrt(var22) / 10.0));
         }
      }

      bDd();
      db.iW.z(var0, var2, var4);
      if (!var9) {
         db.iW.adX();
         db.iW.dM(false);
      }

      if (!db.getInstance().fr().is1_17AndUp()) {
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
      }

      float var29 = 1.6F * var11;
      float var23 = var29 * 0.016666668F;
      Vw var30 = db.minecraft.getRenderManager();
      Vt var25 = db.minecraft.UO();
      float var31 = -var30.getPlayerViewY();
      float var27 = var30.getPlayerViewX();
      int var28 = db.minecraft.UO().cq(var6) / 2;
      db.iW.A(var31, 0.0F, 1.0F, 0.0F);
      db.iW.A(var27, 1.0F, 0.0F, 0.0F);
      db.iW.r(-var23, -var23, -var23);
      db.iW.adZ();
      db.iW.adW();
      db.iW.n(770, 771, 1, 0);
      if (var7) {
         db.badlionFontRenderer.a(-var28, -2.0F, var6, 10.0F, h.a.TITLE, var12);
      } else {
         var25.a(var6, -var28, 0, var12, var8, true);
      }

      if (!var9) {
         db.iW.adY();
         db.iW.dM(true);
      }

      db.iW.aea();
      db.iW.aet();
   }

   public static void a(Vector3dc var0, Vector3dc var1, aCN var2, float var3, boolean var4, float var5) {
      a(var0.x(), var0.y(), var0.z(), var1.x(), var1.y(), var1.z(), var2, var3, var4, false, var5);
   }

   public static void a(double var0, double var2, double var4, double var6, double var8, double var10, aCN var12, float var13, boolean var14, float var15) {
      a(var0, var2, var4, var6, var8, var10, var12, var13, var14, false, var15);
   }

   public static void a(Vector3dc var0, Vector3dc var1, aCN var2, float var3, boolean var4, boolean var5, float var6) {
      a(var0.x(), var0.y(), var0.z(), var1.x(), var1.y(), var1.z(), var2, var3, var4, var5, var6);
   }

   public static void a(
      double var0, double var2, double var4, double var6, double var8, double var10, aCN var12, float var13, boolean var14, boolean var15, float var16
   ) {
      db.iW.adZ();
      db.iW.aen();
      db.iW.adT();
      db.iW.adZ();
      db.iW.n(770, 771, 1, 0);
      db.iW.aes();
      bDd();
      db.iW.ci(var13);
      if (!var14) {
         db.iW.adX();
         db.iW.dM(false);
      }

      Wf var17 = db.ja;
      var12.bind();
      var17.a(3, Wf.a.POSITION);
      var17.A(var0, var2, var4).endVertex();
      var17.A(var6, var8, var10).endVertex();
      var17.RH();
      if (var15) {
         a(var0, var2, var4, var6, var8, var10, var17);
      }

      if (!var14) {
         db.iW.adY();
         db.iW.dM(true);
      }

      db.iW.aet();
      db.iW.ci(1.0F);
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aea();
      db.iW.adT();
      db.iW.aem();
   }

   private static void a(double var0, double var2, double var4, double var6, double var8, double var10, Wf var12) {
      Vector3d var13 = new Vector3d(var0, var2, var4);
      Vector3d var14 = new Vector3d(var6, var8, var10);
      double var15 = 0.3;
      double var17 = 0.2;
      Vector3d var19 = var14.sub(var13, new Vector3d()).normalize(var15);
      Vector3d var20 = var19.cross(var19.rotateAxis(Math.PI / 2, 1.0, 1.0, 1.0, new Vector3d()), new Vector3d()).normalize(var17 / 2.0);
      Vector3d var21 = var20.cross(var19, new Vector3d()).normalize(var17 / 2.0);
      Vector3d var22 = var14.sub(var19, new Vector3d());
      Vector3d var23 = var22.add(var20, new Vector3d());
      Vector3d var24 = var22.sub(var20, new Vector3d());
      Vector3d var25 = var22.add(var21, new Vector3d());
      Vector3d var26 = var22.sub(var21, new Vector3d());
      db.iW.aej();
      var12.a(4, Wf.a.POSITION);
      var12.A(var14.x(), var14.y(), var14.z()).endVertex();
      var12.A(var23.x(), var23.y(), var23.z()).endVertex();
      var12.A(var24.x(), var24.y(), var24.z()).endVertex();
      var12.A(var14.x(), var14.y(), var14.z()).endVertex();
      var12.A(var25.x(), var25.y(), var25.z()).endVertex();
      var12.A(var26.x(), var26.y(), var26.z()).endVertex();
      var12.RH();
      db.iW.aei();
   }

   public static void b(Xk var0, aCN var1, boolean var2, boolean var3, float var4) {
      a(var0.getX(), var3 ? 0.0 : var0.getY(), var0.getZ(), var1, var2, var4);
   }

   public static void a(Vector3d var0, aCN var1, boolean var2, boolean var3, float var4) {
      a(var0.get(0), var3 ? 0.0 : var0.get(1), var0.get(2), var1, var2, var4);
   }

   public static void a(double var0, double var2, double var4, aCN var6, boolean var7, float var8) {
      db.iW.aes();
      bDd();
      if (!var7) {
         db.iW.adX();
         db.iW.dM(false);
      }

      db.iW.adT();
      db.iW.adZ();
      db.iW.aW(770, 771);
      int var9 = 255 - (int)Math.ceil(var2);
      double var10 = (float)db.minecraft.kA().anc() + db.minecraft.UR().ake();
      double var12 = XG.x(-var10 * 0.2 - XG.w(-var10 * 0.1));
      double var14 = -1.0 + var12;
      double var16 = var9 + var14;
      db.minecraft.UM().q(bnJ);
      db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
      db.ja.A(var0 + 0.2, var2 + 1.0, var4 + 0.2).b(1.0, var16).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.2, var2 + 1.0 + var9, var4 + 0.2).b(1.0, var14).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.8, var2 + 1.0 + var9, var4 + 0.2).b(0.0, var14).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.8, var2 + 1.0, var4 + 0.2).b(0.0, var16).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.8, var2 + 1.0, var4 + 0.8).b(1.0, var16).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.8, var2 + 1.0 + var9, var4 + 0.8).b(1.0, var14).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.2, var2 + 1.0 + var9, var4 + 0.8).b(0.0, var14).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.2, var2 + 1.0, var4 + 0.8).b(0.0, var16).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.8, var2 + 1.0, var4 + 0.2).b(1.0, var16).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.8, var2 + 1.0 + var9, var4 + 0.2).b(1.0, var14).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.8, var2 + 1.0 + var9, var4 + 0.8).b(0.0, var14).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.8, var2 + 1.0, var4 + 0.8).b(0.0, var16).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.2, var2 + 1.0, var4 + 0.8).b(1.0, var16).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.2, var2 + 1.0 + var9, var4 + 0.8).b(1.0, var14).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.2, var2 + 1.0 + var9, var4 + 0.2).b(0.0, var14).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.A(var0 + 0.2, var2 + 1.0, var4 + 0.2).b(0.0, var16).B(var6.bqZ(), var6.bra(), var6.brb(), var6.getAlpha()).endVertex();
      db.ja.RH();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aea();
      db.iW.adT();
      db.iW.aem();
      if (!var7) {
         db.iW.adY();
         db.iW.dM(true);
      }

      db.iW.aet();
   }

   public static void a(double var0, double var2, double var4, float var6, float var7, float var8) {
      db.iW.aes();
      db.iW.dM(false);
      db.iW.adY();
      db.iW.adZ();
      db.iW.dd(515);
      db.iW.aej();
      db.iW.n(770, 771, 1, 0);
      db.iW.adT();
      db.iW.aen();
      bDd();
      Wf var9 = db.ja;
      db.ja.a(8, Wf.a.POSITION);
      float var10 = 0.0F;

      for (float var11 = 0.1F; var10 < Math.PI * 2; var10 += var11) {
         float var12 = var6 * (float)XG.cos(var10);
         float var13 = var6 * (float)XG.sin(var10);
         var9.A(var0 + var12, var2 + var7, var4 + var13).endVertex();
         var9.A(var0 + var12, var2 + 0.0, var4 + var13).endVertex();
      }

      var9.A(var0 + var6, var2 + var7, var4).endVertex();
      var9.A(var0 + var6, var2 + 0.0, var4).endVertex();
      var9.RH();
      db.iW.aei();
      db.iW.aem();
      db.iW.adY();
      db.iW.dM(true);
      db.iW.aea();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aet();
   }

   public static void a(double var0, double var2, double var4, float var6, aCN var7, boolean var8, float var9) {
      db.iW.aes();
      db.iW.aen();
      db.iW.adT();
      db.iW.adZ();
      db.iW.n(770, 771, 1, 0);
      var7.bind();
      if (!var8) {
         db.iW.adX();
         db.iW.dM(false);
      }

      bDd();
      Wf var10 = db.ja;
      db.ja.a(8, Wf.a.POSITION);
      float var11 = 0.0F;
      float var12 = 0.1F;

      while (var11 < Math.PI) {
         float var13 = (float)Math.min(Math.PI, (double)(var11 + var12));
         float var14 = (float)(-XG.cos(var13 + (Math.PI / 2)));
         float var15 = (float)(-XG.cos(var11 + (Math.PI / 2)));
         float var16 = (float)(-XG.cos(var13 + (Math.PI / 2)));
         float var17 = (float)(-XG.cos(var11 + (Math.PI / 2)));
         float var18 = var6 * (float)(-XG.cos(var11));
         float var19 = var6 * (float)(-XG.cos(var13));

         for (float var20 = 0.0F; var20 < Math.PI * 2; var20 += var12) {
            float var21 = var6 * (float)XG.cos(var20);
            float var22 = var6 * (float)XG.sin(var20);
            var10.A(var0 + var21 * var14, var2 + var19, var4 + var22 * var16).endVertex();
            var10.A(var0 + var21 * var15, var2 + var18, var4 + var22 * var17).endVertex();
         }

         var10.A(var0 + var6 * var14, var2 + var19, var4).endVertex();
         var10.A(var0 + var6 * var15, var2 + var18, var4).endVertex();
         var11 = var13;
      }

      var10.RH();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (!var8) {
         db.iW.adY();
         db.iW.dM(true);
      }

      db.iW.aea();
      db.iW.aem();
      db.iW.aet();
   }

   private static void bDd() {
      db.iW.b(db.ja.afe().negate(new Vector3d()));
   }
}
