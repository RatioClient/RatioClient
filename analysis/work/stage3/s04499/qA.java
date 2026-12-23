package net.badlion.a;
import mc.*;

class qA implements At.a {
   qA(qt var1, int var2) {
      this.LB = var1;
      this.LC = var2;
   }

   @Override
   public void onClick() {
      qt.b(this.LB).setIndex(this.LC);
      qt.a(this.LB, false);
   }
}
