package net.badlion.a;
import mc.*;

class nC implements At.a {
   nC(nB var1) {
      this.Hi = var1;
   }

   @Override
   public void onClick() {
      this.Hi.close(true);
   }
}
