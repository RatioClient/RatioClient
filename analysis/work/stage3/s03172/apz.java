package net.badlion.a;
import mc.*;

public class apz extends apH {
   public apz() {
      super("SkyblockAddonsHealthTextBar", ajW.TEXT);
      this.defaultBox.setPosition(l.BOTTOM_CENTER, 0.9133F, 0.7345F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.showHealthText.isTrue() && super.f(var1);
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showHealthText.setValue(false);
      super.setDisabled();
   }

   @Override
   protected String aHI() {
      UP var1 = db.minecraft.UP();
      if (asw.isInTheRift()) {
         return (int)var1.Xs() + "/" + (int)var1.YB();
      } else {
         int var2 = ais.bhe.aEw() + ais.bhe.aEy();
         return var2 + "/" + ais.bhe.aEx();
      }
   }

   @Override
   protected WY g(ais var1) {
      return var1.healthTextBarColor;
   }

   @Override
   public String aDP() {
      return LC.b("Health Number");
   }
}
