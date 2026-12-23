package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableInt;

public class apF extends ajU {
   private static final amS[] bMc = new amS[]{
      new amS(db.minecraft.UW().b(Vl.DIAMOND_BOOTS)),
      new amS(db.minecraft.UW().b(Vl.CHAINMAIL_LEGGINGS)),
      new amS(db.minecraft.UW().b(Vl.DIAMOND_CHESTPLATE)),
      new amS(db.minecraft.UW().b(Vl.LEATHER_HELMET))
   };
   private final transient MutableInt[] bEJ = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

   public apF() {
      super("SkyblockAddonsSlayerIndicatorBar", ajW.CUSTOM, 150, 122);
      this.defaultBox.setPosition(l.BOTTOM_CENTER, 0.0761F, 0.9676F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.slayerIndicator.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.slayerIndicator.setValue(false);
      super.setDisabled();
   }

   @Override
   protected WY g(ais var1) {
      return WY.WHITE;
   }

   @Override
   protected void d(ais var1) {
      amS[] var2 = db.getInstance().fD().isOpen() ? bMc : ais.bhb.aFV();
      db.iW.aes();
      db.iW.r(2.0F, 2.0F, 1.0F);

      for (int var3 = 0; var3 < 4; var3++) {
         amS var4 = var2[3 - var3];
         if (var4 != null) {
            this.a(var4.BB(), 0, -1 + var3 * 16);
         }
      }

      db.iW.aet();
      net.badlion.clientcommon.util.aF.glTranslatef(32.0F, 8.0F, 0.0F);

      for (int var6 = 0; var6 < 4; var6++) {
         amS var7 = var2[3 - var6];
         if (var7 != null) {
            if (var1.fancyFont.isTrue()) {
               float var5 = 2.0F * (float)this.getScaleY();
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScaled(1.0 / this.getScaleX(), 1.0 / this.getScaleY(), 1.0);
               db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 2.0F * var5, -6.0F * var5, 11.0F * var5, var7.aOA(), var1.slayerIndicatorBarColor, true);
               net.badlion.clientcommon.util.aF.glPopMatrix();
            } else if (db.jn.Mm()) {
               net.badlion.clientcommon.util.aF.glPushMatrix(false);
               net.badlion.clientcommon.util.aF.glScalef(2.0F, 2.0F, 1.0F, false);
               db.jn.a(this.bEJ[var6], var7.aOA(), 1, 0, var1.slayerIndicatorBarColor, true);
               net.badlion.clientcommon.util.aF.glPopMatrix(false);
            } else {
               db.iW.aes();
               db.iW.r(2.0F, 2.0F, 1.0F);
               db.minecraft.UO().c(var7.aOA(), 1.0F, 0.0F, var1.slayerIndicatorBarColor.brc(), true);
               db.iW.aet();
            }
         }

         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 32.0F, 0.0F);
      }
   }

   @Override
   protected float e(ais var1) {
      return 150.0F;
   }

   @Override
   public String aDP() {
      return LC.b("Slayer Armor Progress Indicator");
   }
}
