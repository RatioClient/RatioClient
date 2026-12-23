package net.badlion.clientcommon.util;
import mc.*;

class bH implements Runnable {
   bH(bF var1, Runnable var2) {
      this.cIs = var1;
      this.cIt = var2;
   }

   @Override
   public void run() {
      this.cIs.bCC();
      bF.a(this.cIs).set(System.currentTimeMillis());
      bF.b(this.cIs).set(false);
      this.cIt.run();
   }
}
