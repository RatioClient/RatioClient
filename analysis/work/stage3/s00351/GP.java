package net.badlion.a;
import mc.*;

class GP implements Runnable {
   GP(GO var1) {
      this.aiz = var1;
   }

   @Override
   public void run() {
      db.getInstance().fl().Rx().a(this.aiz.aiw, false);
   }
}
