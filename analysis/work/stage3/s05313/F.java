package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class F implements Iq.a {
   F(D var1) {
      this.caj = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      int var3 = (int)var2;
      if (this.caj.graphicModeSettings.jt() != var3) {
         this.caj.graphicModeSettings.V(var3);
      }
   }
}
