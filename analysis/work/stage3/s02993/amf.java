package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3d;

public class amf {
   private static final double[] bxe = new double[]{0.5, 0.2, 0.5};
   private static final aCN bxf = new aCN(-65536);
   private static final double bxg = 2.0;
   private static final double bxh = 1.0;
   private final amd bxb;
   private Vg bxi;

   public amf(amd var1) {
      this.bxb = var1;
      if (db.getInstance().fr().is1_14AndUp()) {
         bxe[1] = bxe[1] + 0.3;
      }
   }

   public void a(amh var1, float var2, List<int[]> var3) {
      Optional var4 = this.bxb.aMF();
      if (var4.isPresent() && ((alH)var4.get()).aLS()) {
         ais var5 = db.getInstance().getActiveModProfile().getSkyblockAddons();

         for (amq.a var7 : var1.aMX().aNd()) {
            double[] var8 = ((alH)var4.get()).J(var7.pos.x, var7.pos.y, var7.pos.z);
            net.badlion.clientcommon.util.ci.a(var8[0] + 0.5, var8[1] + 1.7, var8[2] + 0.5, var7.text, false, true, false, false, 1.0F, aCN.afV, var2);
         }

         if (var1.getIndex() > 0) {
            amh var14 = var1.aMW().aMh().get(var1.getIndex() - 1);
            if (!var14.aMV().isEmpty()) {
               Pair var17 = var14.aMV().get(var14.aMV().size() - 1);
               if (var17.getA() == aml.ITEM_DROP) {
                  this.a(var2, var3, (alH)var4.get(), var17, false, false);
               }
            }
         }

         if (!var1.aMU().isEmpty() && (this.bxb.aMA() || var5.secretRoutesNamesAtStart.isTrue() && var1.getIndex() == 0)) {
            int[] var15 = var1.aMU().get(0);
            double[] var18 = ((alH)var4.get()).J(var15[0] - 0.5, var15[1] + 2, var15[2] - 0.5);
            net.badlion.clientcommon.util.ci.a(var18[0], var18[1], var18[2], var1.aMW().aMm(), false, true, false, true, 1.0F, var5.secretRoutesNameColor, var2);
         }

         if (var5.secretRoutesPathType != amm.PARTICLES && var5.secretRoutesPathType != amm.NONE) {
            a(var1.aMU(), (alH)var4.get(), var5.secretRoutesPathType, bxf, var2);
         }

         ArrayList var16 = new ArrayList();

         for (Pair var22 : var1.aMV()) {
            if (var22.getA() == aml.PEARL) {
               var16.add(var22);
            }
         }

         for (Pair var23 : var1.aMV()) {
            if (var23.getA() != aml.PEARL) {
               var16.add(var23);
            }
         }

         HashSet var21 = new HashSet();
         HashSet var24 = new HashSet();
         HashSet var9 = new HashSet();
         ArrayList var10 = new ArrayList();
         ArrayList var11 = new ArrayList();

         for (Pair var13 : var16) {
            if (this.a(var3, (alH)var4.get(), var13, var10, var11)) {
               var21.add(var13);
            }

            if (!var9.add(((int[])var13.getB())[0] + "," + ((int[])var13.getB())[1] + "," + ((int[])var13.getB())[2])) {
               var24.add(var13);
            }
         }

         for (int var25 = var16.size() - 1; var25 >= 0; var25--) {
            Pair var26 = (Pair)var16.get(var25);
            this.a(var2, var3, (alH)var4.get(), var26, var21.contains(var26), var24.contains(var26));
         }
      }
   }

   private boolean a(List<int[]> var1, alH var2, Pair<aml, int[]> var3, List<int[]> var4, List<int[]> var5) {
      aml var6 = (aml)var3.getA();
      if (!var6.shouldRender()) {
         return false;
      } else {
         int[] var7 = (int[])var3.getB();
         int[] var8 = var2.h(var7);
         boolean var9 = var1.stream().anyMatch(var1x -> var1x[0] == var8[0] && var1x[1] == var8[1] && var1x[2] == var8[2]);
         ais var10 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         boolean var11 = var10.secretRoutesDisableHelpText.isFalse();
         if (var11) {
            for (int[] var13 : var5) {
               if (var13[0] == var8[1] && var13[1] == var8[1] && var13[2] == var8[2]) {
                  var11 = false;
                  break;
               }
            }
         }

         if (var11 && var6 == aml.BREAK_BLOCK) {
            for (int[] var17 : var4) {
               double var14 = Math.pow(var17[0] - var8[0], 2.0) + Math.pow(var17[1] - var8[1], 2.0) + Math.pow(var17[2] - var8[2], 2.0);
               if (var14 < 100.0) {
                  var11 = false;
                  break;
               }
            }

            if (var11) {
               var4.add(var8);
            }
         }

         if (!var9 && var11) {
            var5.add(var8);
            return true;
         } else {
            return false;
         }
      }
   }

   private void a(float var1, List<int[]> var2, alH var3, Pair<aml, int[]> var4, boolean var5, boolean var6) {
      aml var7 = (aml)var4.getA();
      if (var7.shouldRender()) {
         int[] var8 = (int[])var4.getB();
         int[] var9 = var3.h(var8);
         boolean var10 = var2.stream().anyMatch(var1x -> var1x[0] == var9[0] && var1x[1] == var9[1] && var1x[2] == var9[2]);
         double var11 = var9[0] + (var6 ? 0.1 : 0.0);
         double var13 = var9[1] + (var6 ? 0.1 : 0.0);
         double var15 = var9[2] + (var6 ? 0.1 : 0.0);
         double var17 = var6 ? 0.8 : 1.0;
         if (!var10 && var7 != aml.BREAK_BLOCK) {
            net.badlion.clientcommon.util.ci.a(var11, var13, var15, var17, var17, var17, var7.getColorAlpha(), true, 1.0F, true, var1);
         }

         net.badlion.clientcommon.util.ci.a(var11, var13, var15, var17, var17, var17, var10 ? var7.getColorAlpha() : var7.getColor(), false, 3.0F, false, var1);
         if (var5) {
            net.badlion.clientcommon.util.ci.a(var9[0] + 0.5, var9[1] + (var6 ? 0.3 : 0.5), var9[2] + 0.5, var7.getText(), false, true, false, var1);
         }

         if (var7 == aml.PEARL) {
            UP var19 = db.minecraft.UP();
            Vector3d var20 = new Vector3d(var19.lO(), var19.lP(), var19.lQ());
            Vector3d var21 = new Vector3d(var9[0] + 0.5, var9[1] + 0.5, var9[2] + 0.5);
            boolean var22 = var20.distanceSquared(var21) > 25.0;
            asq.a var23 = null;
            if (var22) {
               var23 = asq.a(new Vector3d(var9[0] + 0.5, var9[1] + 0.5, var9[2] + 0.5), true);
               if (var23.baJ() != null && var21.distanceSquared(var23.baJ()) > 4.0) {
                  var22 = false;
               }
            }

            if (var22) {
               Vector3d var24 = var23.baH().normalize(2.0);
               double var25 = db.minecraft.UP().bV(var1) + var24.x;
               double var27 = db.minecraft.UP().bW(var1) + db.minecraft.UP().Zq() + var24.y;
               double var29 = db.minecraft.UP().bX(var1) + var24.z;
               net.badlion.clientcommon.util.ci.a(var9[0] + 0.5, var9[1] + 0.5, var9[2] + 0.5, var25, var27, var29, var7.getColor(), 2.0F, false, var1);
               db.iW.aes();
               Vector3d var31 = net.badlion.clientcommon.util.bi.l(db.ja.afe());
               db.iW.b(var31.negate());
               db.iW.z(var25, var27, var29);
               db.iW.adX();
               db.iW.dM(false);
               Vw var32 = db.minecraft.getRenderManager();
               float var33 = -var32.getPlayerViewY();
               float var34 = var32.getPlayerViewX();
               db.iW.A(var33, 0.0F, 1.0F, 0.0F);
               db.iW.A(var34, 1.0F, 0.0F, 0.0F);
               db.iW.y(0.01, 0.01, 0.01);
               if (this.bxi == null) {
                  this.bxi = db.minecraft.UW().b(Vl.ENDER_PEARL);
               }

               db.minecraft.UV().a(this.bxi, -8, -8, false, true);
               db.iW.adY();
               db.iW.dM(true);
               db.iW.aet();
            }
         }
      }
   }

   public void i(amh var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (var2.secretRoutesPathType == amm.PARTICLES) {
         Optional var3 = this.bxb.aMF();
         if (var3.isPresent() && ((alH)var3.get()).aLS()) {
            int[] var4 = null;

            for (int[] var6 : var1.aMU()) {
               int[] var7 = ((alH)var3.get()).h(var6);
               if (var4 != null) {
                  amo.a(var4, var7, bxe, aOk.FLAME);
               }

               var4 = var7;
            }
         }
      }
   }

   public static void a(List<int[]> var0, alH var1, amm var2, aCN var3, float var4) {
      boolean var5 = var2 == amm.ARROW || var2 == amm.ARROW_DASHED;
      boolean var6 = var2 == amm.ARROW_DASHED || var2 == amm.LINE_DASHED;
      int[] var7 = null;
      double var8 = 3.0;
      double var10 = -System.currentTimeMillis() / 1000.0 % var8 + var8;
      boolean var12 = false;

      for (int[] var14 : var0) {
         if (var7 != null) {
            var10 -= Math.sqrt(Math.pow(var14[0] - var7[0], 2.0) + Math.pow(var14[1] - var7[1], 2.0) + Math.pow(var14[2] - var7[2], 2.0));
         }

         var7 = var14;
      }

      var10 = var10 % var8 + var8;
      if (var10 > 2.0 && var6) {
         var12 = true;
         var10 -= 2.0;
      }

      var7 = null;

      for (int[] var29 : var0) {
         int[] var15 = var29;
         if (var1 != null) {
            var15 = var1.h(var29);
         }

         if (var7 != null) {
            Vector3d var16 = new Vector3d(var7[0] + bxe[0], var7[1] + bxe[1], var7[2] + bxe[2]);
            Vector3d var17 = new Vector3d(var15[0] + bxe[0], var15[1] + bxe[1], var15[2] + bxe[2]);
            double var18 = var16.distance(var17);
            var10 += var18;

            while (var6 && var10 > (var12 ? 1.0 : 2.0)) {
               double var20 = var12 ? 1.0 : 2.0;
               double var22 = var10 - var20;
               Vector3d var24 = var17.sub(var16, new Vector3d());
               Vector3d var25 = var16.add(var24.normalize(var18 - var22, new Vector3d()), new Vector3d());
               var10 -= var10 - var22;
               if (!var12) {
                  net.badlion.clientcommon.util.ci.a(var16, var25, var3, 2.0F, true, var5, var4);
               }

               var12 = !var12;
               var16 = var25;
               var18 = var25.distance(var17);
            }

            if (!var12) {
               net.badlion.clientcommon.util.ci.a(var16, var17, var3, 2.0F, true, var5 && !var6, var4);
            }
         }

         var7 = var15;
      }
   }
}
