package net.badlion.clientcommon.util;
import mc.*;

class f implements Runnable {
   f(net.badlion.clientcommon.util.b var1) {
      this.cCk = var1;
   }

   @Override
   public void run() {
      this.cCk.cancelLoginMicrosoftProfile();
   }
}
