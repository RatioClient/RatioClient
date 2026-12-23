package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class bp implements Iq.a {
   bp(bn var1) {
      this.ccg = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      this.ccg.graphicModeSettings.js().setValue(var2);
   }
}
