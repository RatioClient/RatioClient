package net.badlion.a;
import mc.*;

class KS implements Runnable {
   KS(KR var1, MP var2) {
      this.aqE = var1;
      this.aqD = var2;
   }

   @Override
   public void run() {
      this.aqD.init();
      MP var1 = this.aqE.aqz.aqe.getAndSet(this.aqD);
      this.aqE.aqz.clearCache();
      if (var1 != null) {
         var1.release();
      }
   }
}
