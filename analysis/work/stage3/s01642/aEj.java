package net.badlion.a;
import mc.*;

class aEj implements Runnable {
   aEj(aEi var1) {
      this.cxt = var1;
   }

   @Override
   public void run() {
      aEh.b(this.cxt.cxs).remove(this.cxt.eD);
   }
}
