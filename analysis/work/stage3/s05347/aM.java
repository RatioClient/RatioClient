package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class aM implements Iq.a {
   aM(aL var1) {
      this.cbB = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      aL.a(this.cbB).setValue(var2);
      if (!var1.Gr()) {
         aL.b(this.cbB);
      }
   }
}
