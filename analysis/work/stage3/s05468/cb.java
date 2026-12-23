package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class cb implements Iq.a {
   cb(bY var1) {
      this.cdv = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      int var3 = (int)var2;
      if (this.cdv.graphicModeSettings.jt() != var3) {
         this.cdv.graphicModeSettings.V(var3);
      }
   }
}
