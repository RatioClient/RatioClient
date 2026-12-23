package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class apJ extends apI {
   public apJ() {
      super("SkyblockRiftTimeBar", ajW.BAR);
   }

   @Override
   public MutableBoolean aVg() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons().enableRiftTimerBar;
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons();
   }

   @Override
   protected float getValue() {
      int var1 = this.aVf();
      if (var1 == 0) {
         return 1.0F;
      } else {
         int var2 = this.aVe();
         return XG.v((float)var2 / var1, 0.0F, 1.0F);
      }
   }

   @Override
   protected WY g(ais var1) {
      return db.getInstance().getActiveModProfile().getSkyblockAddons().riftTimerBarColor;
   }
}
