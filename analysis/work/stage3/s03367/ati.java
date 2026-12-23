package net.badlion.a;
import mc.*;

class ati implements Iq.a {
   ati(atg var1) {
      this.bYG = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      atg.a(this.bYG).setValue(var2);
      atg.a(this.bYG, true);
   }
}
