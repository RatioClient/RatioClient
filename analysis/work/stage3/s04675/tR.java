package net.badlion.a;
import mc.*;

class tR implements At.a {
   tR(tO var1) {
      this.Op = var1;
   }

   @Override
   public void onClick() {
      tO.a(this.Op, tx.ENVIRONMENT);
   }
}
