package net.badlion.a;
import mc.*;

class rS implements At.a {
   rS(rQ var1, rQ.a var2) {
      this.MH = var1;
      this.MI = var2;
   }

   @Override
   public void onClick() {
      rQ.f(this.MH).set(this.MI);
   }
}
