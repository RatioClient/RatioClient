package net.badlion.a;
import mc.*;

class jT implements At.a {
   jT(jS var1) {
      this.Ce = var1;
   }

   @Override
   public void onClick() {
      db.getInstance().fI().o(jS.class);
      db.getInstance().fI().a(new jL(this.Ce), true);
   }
}
