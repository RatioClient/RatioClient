package net.badlion.a;
import mc.*;

class rp implements Runnable {
   rp(ri var1, YB var2) {
      this.Mc = var1;
      this.Me = var2;
   }

   @Override
   public void run() {
      db.getInstance().getWrapper().getModProfileManager().j(this.Me);
   }
}
