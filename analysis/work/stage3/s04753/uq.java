package net.badlion.a;
import mc.*;

class uq implements Iq.a {
   uq(un var1) {
      this.Pl = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      this.Pl.update();
   }
}
