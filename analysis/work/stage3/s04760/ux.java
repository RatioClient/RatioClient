package net.badlion.a;
import mc.*;

class ux implements At.a {
   ux(uw var1) {
      this.Pp = var1;
   }

   @Override
   public void onClick() {
      this.Pp.close(true);
   }
}
