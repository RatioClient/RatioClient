package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class cX implements Iq.a {
   cX(cV var1) {
      this.ceK = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      cV.b(this.ceK).setValue(10.0F - var2);
   }
}
