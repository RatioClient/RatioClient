package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class atU extends Ys {
   public atU() {
      super(LC.cW("Clan Wars"), LC.cW("Toggles the GommeHD Clan Wars overlay"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(118, 119);
      this.hasModOptions = false;
   }

   @Override
   public void init() {
      this.offsetX = -2;
      super.init();
   }

   @Override
   public void reset() {
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      super.onEvent(var1);
   }
}
