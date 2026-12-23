package net.badlion.a;
import mc.*;

class xC implements At.a {
   xC(xB var1) {
      this.Sh = var1;
   }

   @Override
   public void onClick() {
      this.Sh.close();
      xB.a(this.Sh).update(false);
   }
}
