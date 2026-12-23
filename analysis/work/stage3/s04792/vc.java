package net.badlion.a;
import mc.*;

class vc implements At.a {
   vc(uT var1) {
      this.PZ = var1;
   }

   @Override
   public void onClick() {
      this.PZ.close();
      db.getInstance().fI().f(new uM());
   }
}
