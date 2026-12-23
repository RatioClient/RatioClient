package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableDouble;

class Is implements Iq.a {
   Is(MutableDouble var1) {
      this.Oj = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      this.Oj.setValue(var2);
   }
}
