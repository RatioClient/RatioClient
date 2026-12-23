package net.badlion.a;
import mc.*;

class CC implements At.a {
   CC(CA var1) {
      this.abi = var1;
   }

   @Override
   public void onClick() {
      CA.e(this.abi).rE();
      CA.f(this.abi).getElements().remove(CA.e(this.abi));
      CA.a(this.abi, null);
   }
}
