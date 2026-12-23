package net.badlion.a;
import mc.*;

class CD implements At.a {
   CD(CA var1) {
      this.abi = var1;
   }

   @Override
   public void onClick() {
      CA.g(this.abi);
   }
}
