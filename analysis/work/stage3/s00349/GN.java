package net.badlion.a;
import mc.*;

class GN implements Runnable {
   GN(GM var1) {
      this.aiy = var1;
   }

   @Override
   public void run() {
      db.getInstance().fl().Rx().a(this.aiy.aiw, true);
   }
}
