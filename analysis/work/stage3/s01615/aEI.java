package net.badlion.a;
import mc.*;

import java.util.List;
import org.lwjgl.opengl.GL11;

public class aEI {
   public static float cxU = 1.62F;
   private final aCN backgroundColor = new aCN(1073741824);

   public void a(UP var1, float var2, aCU var3, int var4) {
      afa var5 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
      if (var5.awN() && db.getInstance().eY().v(var1) && !var1.lL()) {
         if (var5.awE() || !var1.WI().equals(db.minecraft.UP().WI())) {
            Xl var6 = var3.brL();
            if (var6 != null) {
               if (!var6.ajo().isEmpty()) {
                  double var7 = var1.Xu() + (var1.lO() - var1.Xu()) * var2 - db.minecraft.getRenderManager().acs();
                  double var9 = var1.Xv() + (var1.lP() - var1.Xv()) * var2 - db.minecraft.getRenderManager().act();
                  double var11 = var1.Xw() + (var1.lQ() - var1.Xw()) * var2 - db.minecraft.getRenderManager().acu();
                  aBS var13 = db.getInstance().fr();
                  double var14 = a(var9, var13, var1);
                  boolean var16 = var5.isBadlionFont();
                  boolean var17 = var5.awH();
                  if (!var16 && db.kG != null && db.kG.a(var1.Zo())) {
                     boolean var22 = net.badlion.clientcommon.util.h.cCx;
                     net.badlion.clientcommon.util.h.cCx = true;
                     int var23 = db.minecraft.UO().g(var6);
                     net.badlion.clientcommon.util.h.cCx = var22;
                     db.kG.a(var1.WI(), var1.Zo(), var6, var7, var14, var11, true, var23, -1, false, false, var4);
                  } else {
                     int var18 = db.minecraft.UO().g(var6);
                     int var19 = var18 / 2;
                     db.iW.aes();
                     a(var7, var14, var11, var13);
                     db.iW.adZ();
                     db.iW.n(770, 771, 1, 0);
                     db.iW.adW();
                     db.iW.dM(false);
                     db.iW.adX();
                     db.iW.aen();
                     db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                     if (var16) {
                        net.badlion.clientcommon.hooks.m.a(var1.WI(), var6);
                        db.iW.aet();
                     } else {
                        int var20 = var19 + 1;
                        aCN var21 = var5.isEnabled() ? var5.Ic() : this.backgroundColor;
                        db.iY.a(-var20 - 1, -1, var20 + 1, 8, var21);
                        db.iW.adZ();
                        LH.bC(0.125F);
                        LH.a(var1.WI(), -var19 - 1, var19 + 1, -1, 8);
                        LH.Mo();
                        db.iW.aem();
                        db.iW.adY();
                        db.iW.dM(true);
                        LH.a(var1.WI(), -var19 - 1, var19 + 1, -1, 8);
                        db.iW.aem();
                        db.minecraft.UO().dD(true);
                        db.minecraft.UO().a(var6, (float)(-var19), 0.0F, -1, var17, var4);
                        db.minecraft.UO().dD(false);
                        db.iW.aea();
                        db.iW.adV();
                        db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                        db.iW.aet();
                     }
                  }
               }
            }
         }
      }
   }

   public static double a(double var0, aBS var2, UP var3) {
      double var4 = 0.3;
      if (var3 == null) {
         return var4;
      } else {
         Wy var6 = var3.YV();
         Wx var7 = var6.dr(2);
         double var8;
         if (var2.is1_14AndUp()) {
            var8 = db.minecraft.getRenderManager().g(var3);
         } else {
            var8 = var3.f(db.minecraft.Vj());
         }

         if (var7 != null && var8 < 100.0) {
            var4 += 0.27;
         }

         List var10 = var3.equals(db.minecraft.UP()) ? db.getInstance().eY().bsd() : db.getInstance().eY().H(var3.WI());
         if (var10 != null) {
            for (aCU var12 : var10) {
               if (var12.brv() == aNH.HAT && var12.bru() == 45) {
                  var4 += 0.2;
                  break;
               }
            }
         }

         var4 = a(var3, var4);
         float var15 = 1.0F;
         if (ais.s(var3)) {
            var15 = ais.t(var3);
         }

         var4 += var0 + var3.getHeight() * var15 + 0.5;
         if (var2 == aBS.v1_7 && var3 == db.minecraft.UP()) {
            var4 -= cxU;
         }

         return var4;
      }
   }

   public static double a(UI var0, double var1) {
      byte var3 = 2;
      if (var0.equals(db.minecraft.UP())) {
         var3 = 7;
      }

      UI var4 = var0.kA().ea(var0.Wy() + var3);
      if (var4 != null && var4.WL() && var4.zM()) {
         double var5 = var4.lO() - var0.lO();
         double var7 = var4.lP() - var0.lP();
         double var9 = var4.lQ() - var0.lQ();
         if (var7 > 1.5 && var7 < 2.5 && var5 * var5 + var9 * var9 < 0.01) {
            var1 += 0.27;
         }
      }

      return var1;
   }

   public static void a(double var0, double var2, double var4, aBS var6) {
      float var7 = var6.is1_12AndUp() ? 0.025F : 0.02666667F;
      float var8 = db.minecraft.getRenderManager().acx();
      float var9 = db.minecraft.getRenderManager().acy();
      boolean var10 = db.minecraft.getGameSettings().ahf() == 2;
      if (var6.is1_15AndUp() && !var6.is1_17AndUp()) {
         db.iW.A(var8, 1.0F, 0.0F, 0.0F);
         if (var10) {
            db.iW.A(var9 - 180.0F, 0.0F, 1.0F, 0.0F);
         } else {
            db.iW.A(var9 + 180.0F, 0.0F, 1.0F, 0.0F);
         }
      }

      db.iW.z(var0, var2, var4);
      if (!var6.is1_15AndUp()) {
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
      }

      db.iW.A(-var9, 0.0F, 1.0F, 0.0F);
      db.iW.A(var8, 1.0F, 0.0F, 0.0F);
      db.iW.r(-var7, -var7, var7);
   }
}
