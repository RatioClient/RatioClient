package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class V implements Iq.a {
   V(T var1) {
      this.caQ = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      T.a(this.caQ, var2);
      this.caQ.gk(false);
   }
}
