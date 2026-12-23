package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;
import org.joml.Vector3dc;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;

public class axH {
   public static void c(axS var0) {
      if (!var0.isEnabled()) {
         var0.cnn = -1;
      } else if (var0.bmw() == ayx.ORDERED_LINES) {
         d(var0);
      } else {
         for (axR var2 : var0.bmu()) {
            a(var2, var0);
         }
      }
   }

   private static void a(axR var0, axS var1) {
      Vw var2 = db.minecraft.getRenderManager();
      Vt var3 = db.minecraft.UO();
      if (var3 != null && var2 != null) {
         if (var0.h(var1)) {
            if (var0.g(var1).bmb().isTrue()) {
               b(var0, var1);
            }

            if (var0.g(var1).bmd().isTrue()) {
               float var4 = db.minecraft.UR().ake();
               aCN var5 = var0.g(var1).getColor().brk();
               var5.dL(var5.getAlpha() / 3.0F);
               net.badlion.clientcommon.util.ci.a(var0.getX(), var0.getY(), var0.lg(), 1.0, 1.0, 1.0, var0.g(var1).getColor(), false, 4.0F, false, var4);
               net.badlion.clientcommon.util.ci.a(var0.getX(), var0.getY(), var0.lg(), 1.0, 1.0, 1.0, var5, true, true, var4);
            }

            if (var0.g(var1).bmk().isTrue()) {
               double var16 = var0.getX() - var2.acs() + 0.5;
               double var6 = var0.getY() - var2.act() + 0.5;
               double var8 = var0.lg() - var2.acu() + 0.5;
               double var10 = Math.sqrt(var16 * var16 + var6 * var6 + var8 * var8);
               String var12 = var0.getName() + " [" + (int)var10 + "m]";
               double var13 = db.minecraft.getGameSettings().agq() * 12.0;
               if (var10 > var13) {
                  var16 = var16 / var10 * var13;
                  var6 = var6 / var10 * var13;
                  var8 = var8 / var10 * var13;
                  var10 = var13;
               }

               List var15 = Collections.singletonList(new net.badlion.clientcommon.util.cB.a(var12, var0.g(var1).getTextColor()));
               net.badlion.clientcommon.util.cB.a(
                  var15,
                  var0.g(var1).iG().booleanValue(),
                  !var0.g(var1).Ic().isEnabled(),
                  var16,
                  var6 + (var0.g(var1).bmd().isTrue() ? 1.5 : 0.0),
                  var8,
                  ((float)var10 * 0.1F + 1.0F) * 0.0266F,
                  var0.g(var1).Ic()
               );
            }
         }
      }
   }

   private static void d(axS var0) {
      Vw var1 = db.minecraft.getRenderManager();
      UP var2 = db.minecraft.UP();
      if (!var0.bmu().isEmpty() && var1 != null && var2 != null) {
         if (var0.bmy() >= var0.bmu().size()) {
            var0.cnn = 0;
         }

         axR var3 = var0.bmu().get(var0.bmy());
         axR var4 = null;
         int var5 = var0.bmy();

         while (var4 == null) {
            if (++var5 >= var0.bmu().size()) {
               var5 = 0;
            }

            var4 = var0.bmu().get(var5);
            if (var4 == var3) {
               a(var3, var0);
               return;
            }

            if (!var4.isEnabled()) {
               var4 = null;
            }
         }

         if (!var3.h(var0)) {
            if (System.currentTimeMillis() - axJ.blC() > 10000L) {
               var0.cnn = var5;
            }
         } else {
            a(var3, var0);
            a(var4, var0);
            double var6 = var3.getX() - var1.acs();
            double var8 = var3.getY() - var1.act();
            double var10 = var3.lg() - var1.acu();
            double var12 = var4.getX() - var1.acs();
            double var14 = var4.getY() - var1.act();
            double var16 = var4.lg() - var1.acu();
            double var18 = var6 * var6 + var8 * var8 + var10 * var10;
            double var20 = var12 * var12 + var14 * var14 + var16 * var16;
            if (var20 < var18 && var20 < 49.0 && System.currentTimeMillis() - axJ.blC() > 5000L) {
               var0.cnn = var5;
            }

            float var22 = db.minecraft.UR().ake();
            double var23 = 0.0;
            double var25 = 0.0;
            double var27 = 0.0;
            switch (var0.bmv().bml()) {
               case FEET:
                  var23 = var2.WD() + (var2.lO() - var2.WD()) * var22;
                  var25 = var2.WE() + (var2.lP() - var2.WE()) * var22 + 0.2;
                  var27 = var2.WF() + (var2.lQ() - var2.WF()) * var22;
                  break;
               case CROSSHAR:
                  var23 = var2.WD() + (var2.lO() - var2.WD()) * var22;
                  var25 = var2.WE() + (var2.lP() - var2.WE()) * var22 + var2.Zq();
                  var27 = var2.WF() + (var2.lQ() - var2.WF()) * var22;
                  break;
               case WAYPOINT:
                  var23 = var3.getX() + 0.5;
                  var25 = var3.getY() + 0.5;
                  var27 = var3.lg() + 0.5;
            }

            net.badlion.clientcommon.util.ci.a(
               var23, var25, var27, var4.getX() + 0.5, var4.getY() + 0.5, var4.lg() + 0.5, var0.bmv().getColor(), 3.0F, true, false, var22
            );
         }
      }
   }

   private static void b(axR var0, axS var1) {
      Yc var2 = db.minecraft.kA();
      if (var2 != null) {
         Vector3dc var3 = db.ja.afe();
         double var4 = var0.getX() - var3.x();
         double var6 = var0.getY() - var3.y() + (var0.g(var1).bmd().isTrue() ? 1 : 0);
         double var8 = var0.lg() - var3.z();
         db.iW.aev();
         int var10 = (int)(var2.anc() - var0.boF);
         var0.boF = var2.anc();
         if (var10 > 1) {
            var0.boE -= var10 / 40.0F;
            if (var0.boE < 0.0F) {
               var0.boE = 0.0F;
            }
         }

         var0.boE += 0.025F;
         if (var0.boE > 1.0F) {
            var0.boE = 1.0F;
         }

         float var11 = var0.boE;
         db.iW.i(516, 0.1F);
         int var12 = var0.g(var1).bmc().isFalse() ? 0 : -((int)Math.ceil(var0.getY() + (db.getInstance().fr().is1_18AndUp() ? 64 : 0)));
         int var13 = 255 - (int)Math.ceil(var6);
         if (var11 > 0.0F) {
            Wf var14 = db.ja;
            if (var0.g(var1).blT() == axJ.b.MATRIX) {
               db.minecraft.UM().q(axJ.cmO);
            } else {
               db.minecraft.UM().q(axJ.cmN);
            }

            if (!db.getInstance().fr().is1_17AndUp()) {
               GL11.glTexParameterf(3553, 10242, 10497.0F);
               GL11.glTexParameterf(3553, 10243, 10497.0F);
            }

            db.iW.adW();
            db.iW.aej();
            db.iW.aea();
            db.iW.dM(true);
            db.iW.n(770, 1, 1, 0);
            double var15 = (float)db.minecraft.kA().anc() + db.minecraft.UR().ake();
            double var17 = XG.x(-var15 * 0.2 - XG.w(-var15 * 0.1));
            double var19 = var15 * 0.025 * -1.5;
            double var21 = 0.5 + XG.cos(var19 + (Math.PI * 3.0 / 4.0)) * 0.2;
            double var23 = 0.5 + XG.sin(var19 + (Math.PI * 3.0 / 4.0)) * 0.2;
            double var25 = 0.5 + XG.cos(var19 + (Math.PI / 4)) * 0.2;
            double var27 = 0.5 + XG.sin(var19 + (Math.PI / 4)) * 0.2;
            double var29 = 0.5 + XG.cos(var19 + (Math.PI * 5.0 / 4.0)) * 0.2;
            double var31 = 0.5 + XG.sin(var19 + (Math.PI * 5.0 / 4.0)) * 0.2;
            double var33 = 0.5 + XG.cos(var19 + (Math.PI * 7.0 / 4.0)) * 0.2;
            double var35 = 0.5 + XG.sin(var19 + (Math.PI * 7.0 / 4.0)) * 0.2;
            double var41 = -1.0 + var17;
            double var43 = var13 * var11 * 2.5 + var41;
            db.iW.dg(7425);
            int var45 = 0;
            Vector4f[] var46 = I(var0.g(var1).getColor());
            if (var0.g(var1).blT() == axJ.b.BEACON) {
               var14.a(7, Wf.a.POSITION_TEX_COLOR);
               var14.A(var4 + var21, var6 + var12, var8 + var23).b(1.0, var43).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var21, var6 + var13, var8 + var23).b(1.0, var41).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var25, var6 + var13, var8 + var27).b(0.0, var41).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var25, var6 + var12, var8 + var27).b(0.0, var43).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var33, var6 + var12, var8 + var35).b(1.0, var43).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var33, var6 + var13, var8 + var35).b(1.0, var41).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var29, var6 + var13, var8 + var31).b(0.0, var41).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var29, var6 + var12, var8 + var31).b(0.0, var43).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var25, var6 + var12, var8 + var27).b(1.0, var43).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var25, var6 + var13, var8 + var27).b(1.0, var41).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var33, var6 + var13, var8 + var35).b(0.0, var41).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var33, var6 + var12, var8 + var35).b(0.0, var43).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var29, var6 + var12, var8 + var31).b(1.0, var43).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var29, var6 + var13, var8 + var31).b(1.0, var41).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var21, var6 + var13, var8 + var23).b(0.0, var41).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45++].w).endVertex();
               var14.A(var4 + var21, var6 + var12, var8 + var23).b(0.0, var43).B(var46[var45].x, var46[var45].y, var46[var45].z, var46[var45].w).endVertex();
               var14.RH();
               var45 = 0;
            }

            db.iW.adZ();
            db.iW.n(770, 771, 1, 0);
            db.iW.dM(false);
            double var37 = -1.0 + var17;
            double var39 = var13 * var11 + var37;
            var14.a(7, Wf.a.POSITION_TEX_COLOR);
            var14.A(var4 + 0.2, var6 + var12, var8 + 0.2).b(1.0, var39).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.2, var6 + var13, var8 + 0.2).b(1.0, var37).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.8, var6 + var13, var8 + 0.2).b(0.0, var37).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.8, var6 + var12, var8 + 0.2).b(0.0, var39).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.8, var6 + var12, var8 + 0.8).b(1.0, var39).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.8, var6 + var13, var8 + 0.8).b(1.0, var37).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.2, var6 + var13, var8 + 0.8).b(0.0, var37).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.2, var6 + var12, var8 + 0.8).b(0.0, var39).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.8, var6 + var12, var8 + 0.2).b(1.0, var39).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.8, var6 + var13, var8 + 0.2).b(1.0, var37).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.8, var6 + var13, var8 + 0.8).b(0.0, var37).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.8, var6 + var12, var8 + 0.8).b(0.0, var39).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.2, var6 + var12, var8 + 0.8).b(1.0, var39).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.2, var6 + var13, var8 + 0.8).b(1.0, var37).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.2, var6 + var13, var8 + 0.2).b(0.0, var37).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.A(var4 + 0.2, var6 + var12, var8 + 0.2).b(0.0, var39).B(var46[var45].x, var46[var45].y, var46[var45++].z, 0.125F).endVertex();
            var14.RH();
            db.iW.adV();
            db.iW.aem();
            db.iW.dM(true);
            db.iW.aei();
         }

         db.iW.aew();
      }
   }

   private static Vector4f[] I(aCN var0) {
      Vector4f[] var1 = new Vector4f[16];
      int var2 = 0;
      var1[var2++] = a(var0, 0.0, 0.0);
      var1[var2++] = a(var0, 0.0, 0.0);
      var1[var2++] = a(var0, 1.0, 0.0);
      var1[var2++] = a(var0, 1.0, 0.0);
      var1[var2++] = a(var0, 1.0, 1.0);
      var1[var2++] = a(var0, 1.0, 1.0);
      var1[var2++] = a(var0, 0.0, 1.0);
      var1[var2++] = a(var0, 0.0, 1.0);
      var1[var2++] = a(var0, 1.0, 0.0);
      var1[var2++] = a(var0, 1.0, 0.0);
      var1[var2++] = a(var0, 1.0, 1.0);
      var1[var2++] = a(var0, 1.0, 1.0);
      var1[var2++] = a(var0, 0.0, 1.0);
      var1[var2++] = a(var0, 0.0, 1.0);
      var1[var2++] = a(var0, 0.0, 0.0);
      var1[var2] = a(var0, 0.0, 0.0);
      return var1;
   }

   private static Vector4f a(aCN var0, double var1, double var3) {
      net.badlion.clientcommon.util.U var5;
      if (var0.brj()) {
         var5 = new net.badlion.clientcommon.util.U(net.badlion.clientcommon.util.W.a(var0.brd(), var1 * 10.0, var3 * 10.0));
      } else {
         var5 = var0.Ay();
      }

      return new Vector4f(var5.getRed() / 255.0F, var5.getGreen() / 255.0F, var5.getBlue() / 255.0F, var5.getAlpha() / 255.0F);
   }
}
