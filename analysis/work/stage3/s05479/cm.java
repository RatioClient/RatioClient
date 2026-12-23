package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class cm implements Iq.a {
   cm(ci var1) {
      this.cdE = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      int var3 = (int)var2;
      if (this.cdE.graphicModeSettings.jt() != var3) {
         this.cdE.graphicModeSettings.V(var3);
      }
   }
}
