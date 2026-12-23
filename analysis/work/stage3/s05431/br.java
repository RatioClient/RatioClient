package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.MT;
import net.badlion.a.VZ;
import net.badlion.a.Vj;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.Wm;
import net.badlion.a.XG;
import net.badlion.a.XR;
import net.badlion.a.Xy;
import net.badlion.a.aCN;
import net.badlion.a.gI;
import org.lwjgl.opengl.GL11;

public class br {
   private transient int cch;
   private transient int cci;
   private transient long ccj;
   private transient double cck;
   private boolean ccl = true;
   private boolean ccm = true;
   private final Xy ccn;

   public br(Xy var1, int var2) {
      this.ccn = var1;
      this.cci = var1.ke();
      this.cch = var2;
   }

   private void a(int var1, int var2, double var3, double var5) {
      bs var7 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getPotionStatus();
      net.badlion.a.db.iW.aes();
      net.badlion.a.db.iW.y(2.0, 2.0, 2.0);
      net.badlion.a.db.iW.aen();
      float var8 = (int)(var1 * 0.5) + 6;
      float var9 = (int)(var2 * 0.5) + 6;
      net.badlion.a.db.iW.s(var8, var9, 0.0F);
      if (var3 > var5) {
         var3 = var5;
      }

      if (var3 <= 20.0 && this.cck != var3) {
         this.cck = var3;
         this.ccj = System.currentTimeMillis();
      }

      if (this.isStuck() || var3 <= 1.0) {
         var7.bfp().add(this);
      }

      float var10;
      if (this.ccn.akb()) {
         var10 = 1.0F;
      } else {
         var10 = (float)(1.0 - var3 / var5) * 360.0F;
      }

      aCN var11 = var7.bfk();
      Wf var12 = net.badlion.a.db.ja;
      GL11.glEnable(2848);
      if (var11.isEnabled()) {
         var12.a(6, Wf.a.POSITION_COLOR);

         for (byte var13 = 0; var13 <= 360; var13 += 10) {
            float var14 = (float)XG.dU(var13);
            float var15 = (float)XG.dV(var13);
            var12.A(var14 * 5.7, var15 * 5.7, 0.0).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
         }

         var12.RH();
      }

      if (net.badlion.a.db.getInstance().fr().is1_15AndUp() && !net.badlion.a.db.getInstance().fr().is1_17AndUp()) {
         net.badlion.clientcommon.util.aF.glPushMatrix(false);
         net.badlion.clientcommon.util.aF.identity(false);
      }

      this.a(var10, var7.bfl().doubleValue(), var7.bfj());
      if (net.badlion.a.db.getInstance().fr().is1_15AndUp() && !net.badlion.a.db.getInstance().fr().is1_17AndUp()) {
         net.badlion.clientcommon.util.aF.glPopMatrix(false);
      }

      GL11.glDisable(2848);
      net.badlion.a.db.iW.aem();
      net.badlion.a.db.iW.aet();
   }

   private boolean isStuck() {
      return net.badlion.a.db.minecraft.Vs() ? false : this.ccj + 500L - System.currentTimeMillis() <= 0L && this.cck == this.cch;
   }

   private void a(double var1, double var3, aCN var5) {
      float var6 = 360.0 >= var1 ? 1.0F : -1.0F;
      double var7 = Math.abs(360.0 - var1);
      var7 %= 360.0;
      var1 -= XG.w(var1 / 360.0);
      var1 = Math.toRadians(var1);
      var7 = Math.toRadians(var7);
      VZ var9 = net.badlion.a.db.jb;
      var9.p(var3);
      var9.m(3, false);
      double var10 = 0.0;
      boolean var12 = false;

      while (var10 <= Math.PI * 2 && !var12) {
         double var13 = Math.min(var10, var7);
         float var15 = (float)(5.7 * XG.sin(var1 + var6 * var13));
         float var16 = (float)(-5.7 * XG.cos(var1 + var6 * var13));
         var12 = var10 >= var7;
         var10 += Math.toRadians(10.0);
         var13 = Math.min(var10, var7);
         float var17 = (float)(5.7 * XG.sin(var1 + var6 * var13));
         float var18 = (float)(-5.7 * XG.cos(var1 + var6 * var13));
         var9.a(var15, var16, 0.0F, var17, var18, 0.0F, var5.bqZ(), var5.bra(), var5.brb(), var5.getAlpha());
      }

      var9.RH();
      var9.p(1.0);
   }

   public void a(Wm var1, int var2, int var3, aCN var4, boolean var5) {
      if (this.ccn != null && this.ccm) {
         Vj var6 = net.badlion.a.db.minecraft.Ve().cV(this.bfg().ajY());
         net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         net.badlion.a.db.iW.adZ();
         net.badlion.a.db.iW.n(770, 771, 1, 0);
         if (this.cch > this.cci) {
            this.cci = this.cch;
         }

         if (net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfq().isTrue()) {
            boolean var7 = net.badlion.a.db.getInstance().fD().isOpen();
            this.a(var2, var3, var7 ? this.cci - 1 : this.cch, this.cci);
         }

         net.badlion.a.db.iW.y(0.5, 0.5, 0.5);
         byte var16 = 0;
         String var8 = this.bfd();
         if (this.ccl && !var8.isEmpty()) {
            int var9;
            if (!var5) {
               var9 = net.badlion.a.db.minecraft.UO().cq(var8);
            } else {
               var9 = (int)net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 12.0F, var8);
            }

            int var10 = 25 - var9 / 2 + var2 * 2;
            boolean var11 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().getGraphicModeSettings().jp().isTrue();
            if (!var5) {
               net.badlion.a.db.minecraft.UO().a(var8, var10, (int)(var3 * 0.5 * 4.0) + 32, var4, var11, false);
            } else {
               var10 += 2;
               float var12 = 2.0F * (float)net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().getScaleY() * 0.9F;
               net.badlion.a.db.iW.aes();
               net.badlion.a.db.iW.s(var10, (float)(var3 * 0.5 * 4.0 + 29.0), 0.0F);
               net.badlion.a.db.iW.r(1.0F / var12, 1.0F / var12, 1.0F);
               net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, 10.0F * var12, var8, var4, var11);
               net.badlion.a.db.iW.aet();
            }
         } else {
            var16 += 3;
         }

         net.badlion.a.db.iW.y(2.0, 2.0, 2.0);
         double var17 = 0.6;
         if (net.badlion.a.db.getInstance().fr().is1_17AndUp()) {
            var17 -= 0.12;
         }

         net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         net.badlion.a.db.iW.aes();
         net.badlion.a.db.iW.y(var17, var17, var17);
         if (net.badlion.a.db.getInstance().fr().is1_14AndUp()) {
            if (net.badlion.a.db.getInstance().fr().is1_21_6AndUp()) {
               net.badlion.a.db.minecraft.UM().q(bs.ccq);
            } else {
               net.badlion.a.db.minecraft.UM().q(bs.ccp);
            }

            float[] var19 = var6.abr();
            double var21 = 1.0 / var17 * 2.0;
            int var14 = (int)((var2 * 0.5 + 6.0) * var21);
            int var15 = (int)((var3 * 0.5 + 6.0) * var21) - 8;
            var1.a(var14 - 9, var14 + 9, var15 - 9, var15 + 9, 0, var19[0], var19[1], var19[2], var19[3]);
         } else {
            boolean var22 = false;
            WJ var20;
            if (!var6.abp()) {
               var22 = true;
               var20 = bs.ccr.get(var6.getName().split("\\.")[1]);
               if (var20 == null) {
                  var20 = bs.cco;
               }
            } else {
               var20 = bs.cco;
            }

            net.badlion.a.db.minecraft.UM().q(var20);
            if (!var22) {
               int var13 = var6.abq();
               var1.k((int)((var2 + 7) / var17), (int)((var3 + 4 + var16) / var17), var13 % 8 * 18, 198 + var13 / 8 * 18, 18, 18);
            } else {
               gI.b((int)((var2 + 3) / var17), (int)((var3 + var16) / var17), 0.0F, 0.0F, 30.0F, 30.0F);
            }
         }

         net.badlion.a.db.iW.aet();
      }

      net.badlion.a.db.iW.aea();
   }

   public String bfd() {
      String var1;
      if (net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfo().isTrue()) {
         if (this.ccn.akb()) {
            return "****";
         }

         int var2 = this.cch / 20 / 60;
         int var3 = this.cch / 20 % 60;
         StringBuilder var4 = new StringBuilder();
         if (var2 > 0) {
            var4.append(var2).append("m");
         }

         if (var3 > 0) {
            var4.append(var3).append("s");
         }

         var1 = var4.toString();
      } else {
         if (this.ccn.akb()) {
            return "**:**";
         }

         int var5 = XG.cx(this.cch);
         int var6 = var5 / 20;
         int var8 = var6 / 60;
         var6 %= 60;
         var1 = var6 < 10 ? var8 + ":0" + var6 : var8 + ":" + var6;
      }

      return XR.t(var1, this.cch);
   }

   public void go(boolean var1) {
      this.ccl = var1;
   }

   public void gp(boolean var1) {
      this.ccm = var1;
   }

   public void gT(int var1) {
      this.cci = var1;
   }

   public int bfe() {
      return this.cci;
   }

   public void gU(int var1) {
      this.cch = var1;
   }

   public int bff() {
      return this.cch;
   }

   public Xy bfg() {
      return this.ccn;
   }
}
