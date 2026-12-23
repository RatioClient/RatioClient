package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class aV implements Iq.a {
   aV(aQ var1) {
      this.cbP = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      if (!var1.Gr() && this.cbP.beE()) {
         net.badlion.a.db.minecraft.Vg();
      }

      aQ.a(this.cbP).setValue(var2);
   }
}
