package net.badlion.a;
import mc.*;

public class apB extends ajU {
   public apB() {
      super("SkyblockAddonsManaBar", ajW.BAR);
      this.defaultBox.setPosition(l.BOTTOM_RIGHT, 0.4087F, 0.888F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.showManaBar.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showManaBar.setValue(false);
      super.setDisabled();
   }

   @Override
   protected float getValue() {
      return (float)ais.bhe.aEu() / ais.bhe.aEv();
   }

   @Override
   protected WY g(ais var1) {
      return var1.manaBarColor;
   }

   @Override
   public String aDP() {
      return LC.b("Mana Bar");
   }
}
