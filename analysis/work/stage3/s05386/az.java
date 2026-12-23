package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class az implements Iq.a {
   az(aw var1) {
      this.cbv = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      if (!var1.Gr()) {
         aw.a(this.cbv, false);
      } else {
         aw.a(this.cbv).setValue(var2);
         aw.a(this.cbv, true);
      }
   }
}
