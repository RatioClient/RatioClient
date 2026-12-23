package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class bb implements Iq.a {
   bb(aZ var1) {
      this.cbU = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      aZ.cbS.forEach(var1x -> net.badlion.clientcommon.util.E.a(var1x, "BlurDir", var2, 0.0F));
      aZ.a(this.cbU).setValue(var2);
   }
}
