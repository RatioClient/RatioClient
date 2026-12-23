package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Iq;

class ai implements Iq.a {
   ai(Z var1) {
      this.cba = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      Z.d(this.cba).setValue(var2);
      Z.e(this.cba).update(null);
   }
}
