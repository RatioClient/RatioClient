package net.badlion.clientcommon.mods.misc.replay.effects.impl;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.agS;
import net.badlion.a.db;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.mods.render.T;

@aBP
public class Saturation extends agS {
   private transient boolean changedState = false;

   public Saturation(long var1, long var3) {
      super(var1, var3);
   }

   @Override
   public zu<?> getSettings(boolean var1) {
      return new zt().bT("replay-effects-effect-entry");
   }

   @Override
   public void applyEffect(long var1) {
      T var3 = db.getInstance().getWrapper().getActiveModProfile().getColorSaturation();
      if (var1 >= this.start.longValue()) {
         if (var1 > this.end.longValue()) {
            var3.setEnabled(false);
         } else {
            if (!this.changedState) {
               this.changedState = true;
               var3.setEnabled(true);
            }
         }
      }
   }
}
