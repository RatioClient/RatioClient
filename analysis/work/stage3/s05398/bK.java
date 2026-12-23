package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class bK implements Iq.a {
   bK(bF var1) {
      this.cdg = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      int var3 = (int)var2;
      if (this.cdg.graphicModeSettings.jt() != var3) {
         this.cdg.graphicModeSettings.V(var3);
      }
   }
}
