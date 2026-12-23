package net.badlion.a;
import mc.*;

public class apC extends ajU {
   public apC() {
      super("SkyblockAddonsManaTextBar", ajW.TEXT);
      this.defaultBox.setPosition(l.BOTTOM_RIGHT, 0.1944F, 0.7345F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.showManaText.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showManaText.setValue(false);
      super.setDisabled();
   }

   @Override
   protected String aHI() {
      return ais.bhe.aEu() + "/" + ais.bhe.aEv();
   }

   @Override
   protected WY g(ais var1) {
      return var1.manaTextBarColor;
   }

   @Override
   public String aDP() {
      return LC.b("Mana Bar");
   }
}
