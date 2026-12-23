package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class bL implements Iq.a {
   bL(bF var1) {
      this.cdg = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      this.cdg.graphicModeSettings.js().setValue(var2);
   }
}
