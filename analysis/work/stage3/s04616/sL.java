package net.badlion.a;
import mc.*;

class sL implements At.a {
   sL(sA var1) {
      this.NK = var1;
   }

   @Override
   public void onClick() {
      for (He var2 : sA.e(this.NK)) {
         var2.FB();
      }

      sA.f(this.NK);
   }
}
