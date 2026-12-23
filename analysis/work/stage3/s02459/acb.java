package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableDouble;

class acb implements Iq.a {
   acb(abW var1) {
      this.aVU = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      if (!var1.Gr()) {
         abW.b(this.aVU, false);
      } else {
         abW.c(this.aVU).setValue(var2);
         abW.b(this.aVU, true);
         this.aVU.a(new MutableDouble(var2));
      }
   }
}
