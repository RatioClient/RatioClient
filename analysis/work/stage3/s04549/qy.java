package net.badlion.a;
import mc.*;

class qy implements At.a {
   qy(qt var1) {
      this.LB = var1;
   }

   @Override
   public void onClick() {
      qt.b(this.LB).a(Gw.a.FORWARD);
      qt.a(this.LB, false);
   }
}
