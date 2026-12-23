package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableDouble;

class tC implements Iq.a {
   tC(ty var1, MutableDouble var2, Ah var3) {
      this.Oi = var1;
      this.Oj = var2;
      this.Ok = var3;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      this.Oj.setValue(var2);
      this.Ok.ca(String.valueOf(var2));
   }
}
