package net.badlion.a;
import mc.*;

class sM implements At.a {
   sM(sA var1) {
      this.NK = var1;
   }

   @Override
   public void onClick() {
      for (He var2 : sA.e(this.NK)) {
         var2.FA();
      }

      sA.f(this.NK);
   }
}
