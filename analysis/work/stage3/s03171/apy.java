package net.badlion.a;
import mc.*;

public class apy extends apH {
   public apy() {
      super("SkyblockAddonsHealthBar", ajW.BAR);
      this.defaultBox.setPosition(l.BOTTOM_CENTER, 0.4087F, 0.8112F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.showHealthBar.isTrue() && super.f(var1);
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showHealthBar.setValue(false);
      super.setDisabled();
   }

   @Override
   protected float getValue() {
      int var1 = ais.bhe.aEw();
      int var2 = ais.bhe.aEy();
      int var3 = ais.bhe.aEx();
      float var4 = (float)(var1 + var2) / var3;
      return Math.min(1.0F, var4);
   }

   @Override
   protected float aHH() {
      if (db.getInstance().getActiveModProfile().getSkyblockAddons().changeBarColorForAbsorption.isTrue()) {
         float var1 = (float)ais.bhe.aEy() / ais.bhe.aEx();
         return Math.min(1.0F, var1);
      } else {
         return 0.0F;
      }
   }

   @Override
   protected WY g(ais var1) {
      UP var2 = db.minecraft.UP();
      if (var1.changeBarColorForPotions.isTrue()) {
         Vu var3 = db.minecraft.Ve();
         if (var2.a(var3.acn())) {
            return WY.DARK_GREEN;
         }

         if (var2.a(var3.aco())) {
            return WY.DARK_GRAY;
         }
      }

      return var1.healthBarColor;
   }

   @Override
   protected WY h(ais var1) {
      return WY.GOLD;
   }
}
