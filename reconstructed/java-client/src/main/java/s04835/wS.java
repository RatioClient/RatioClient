package net.badlion.a;
import mc.*;


class wS implements At.a {
    final wQ RF;
   wS(wQ var1) {
      this.RF = var1;
   }

   @Override
   public void onClick() {
      wQ.b(this.RF).execute(new wT(this));
   }
}
