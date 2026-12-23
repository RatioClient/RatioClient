package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;

public class apx extends ajU {
   private transient int bMa;
   private transient int max;

   public apx() {
      super("Drill Fuel Bar", ajW.BAR);
      this.defaultBox.setPosition(l.MIDDLE_RIGHT, 0.4087F, 0.8112F);
   }

   @Override
   protected boolean f(ais var1) {
      return var1.aDb().isEnabled() && var1.aDb().aXW() == DwarvenMinesScoreboard.DrillDisplayMode.MOVEABLE_BAR;
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.aDb().b(DwarvenMinesScoreboard.DrillDisplayMode.PROGRESS_BAR);
      super.setDisabled();
   }

   @Override
   protected float getValue() {
      return (float)this.bMa / this.max;
   }

   @Override
   protected WY g(ais var1) {
      return WY.DARK_GREEN;
   }

   public void gx(int var1) {
      this.bMa = var1;
   }

   public void gy(int var1) {
      this.max = var1;
   }

   @Override
   public String aDP() {
      return LC.b("Drill Fuel Display");
   }
}
