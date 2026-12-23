package net.badlion.a;
import mc.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class apv extends ajU {
   public apv() {
      super("SkyblockAddonsDefencePercentageBar", ajW.TEXT);
      this.defaultBox.setPosition(l.BOTTOM_RIGHT, 0.4087F, 0.6755F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.showDefencePercentage.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showDefencePercentage.setValue(false);
      super.setDisabled();
   }

   @Override
   protected String aHI() {
      double var1 = ais.bhe.aEz();
      double var3 = var1 / 100.0 / (var1 / 100.0 + 1.0) * 100.0;
      BigDecimal var5 = new BigDecimal(var3).setScale(1, RoundingMode.HALF_UP);
      return var5 + "%";
   }

   @Override
   protected WY g(ais var1) {
      return var1.defencePercentageBarColor;
   }

   @Override
   public String aDP() {
      return LC.b("Defence Percentage");
   }
}
