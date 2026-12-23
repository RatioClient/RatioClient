package net.badlion.a;
import mc.*;

final class azS implements Runnable {
   azS(adM var1) {
      this.cpq = var1;
   }

   @Override
   public void run() {
      this.cpq.accept(new azT(this));
   }
}
