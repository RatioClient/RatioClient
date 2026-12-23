package net.badlion.a;
import mc.*;

class tT implements At.a {
   tT(tO var1) {
      this.Op = var1;
   }

   @Override
   public void onClick() {
      tO.a(this.Op, tx.PLAYER);
   }
}
