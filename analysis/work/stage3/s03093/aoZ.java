package net.badlion.a;
import mc.*;

public class aoZ extends apa {
   public aoZ() {
      super("game.neutral.swim.splash", "entity.generic.splash");
   }

   @Override
   protected boolean isEnabled() {
      return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().muteFishHat.isTrue();
   }

   @Override
   public boolean o(UP var1) {
      return "FISH_HAT".equals(asp.ad(var1.cI(4)));
   }
}
