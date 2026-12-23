package net.badlion.a;
import mc.*;

public class apA extends apH {
   public apA() {
      super("SkyblockAddonsHealthUpdatesBar", ajW.TEXT);
      this.defaultBox.setPosition(l.BOTTOM_CENTER, 0.9133F, 0.6755F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.showHealthUpdates.isTrue() && super.f(var1);
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showHealthUpdates.setValue(false);
      super.setDisabled();
   }

   @Override
   protected String aHI() {
      Integer var1 = this.aEB();
      return var1 == null ? "" : (var1 > 0 ? "+" : "-") + Math.abs(var1);
   }

   @Override
   protected WY g(ais var1) {
      Integer var2 = this.aEB();
      if (var2 == null) {
         return var1.healthUpdatesBarColor;
      } else {
         return var2 > 0 ? WY.GREEN : WY.RED;
      }
   }

   private Integer aEB() {
      return db.getInstance().fD().isOpen() ? -30 : ais.bhe.aEB();
   }
}
