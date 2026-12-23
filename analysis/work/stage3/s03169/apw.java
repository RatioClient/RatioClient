package net.badlion.a;
import mc.*;

public class apw extends ajU {
   public apw() {
      super("SkyblockAddonsDefenceTextBar", ajW.TEXT);
      this.defaultBox.setPosition(l.BOTTOM_RIGHT, 0.4087F, 0.7345F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.showDefenceText.isTrue() && !asw.isInTheRift();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showDefenceText.setValue(false);
      super.setDisabled();
   }

   @Override
   protected String aHI() {
      return String.valueOf(ais.bhe.aEz());
   }

   @Override
   protected WY g(ais var1) {
      return var1.defenceTextBarColor;
   }

   @Override
   public String aDP() {
      return LC.b("Defence Number");
   }
}
