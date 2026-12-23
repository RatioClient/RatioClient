package net.badlion.a;
import mc.*;

public class apG extends ajU {
   public apG() {
      super("SkyblockAddonsSpeedPercentageBar", ajW.TEXT);
      this.defaultBox.setPosition(l.BOTTOM_RIGHT, 0.1944F, 0.6755F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.showSpeedPercentage.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showSpeedPercentage.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Speed Percentage");
   }

   @Override
   protected String aHI() {
      int var1 = (int)(db.minecraft.UP().Zc() * 1000.0F);
      return var1 + "%";
   }

   @Override
   protected WY g(ais var1) {
      return var1.speedPercentageBarColor;
   }
}
