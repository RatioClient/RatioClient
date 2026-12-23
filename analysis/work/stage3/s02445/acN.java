package net.badlion.a;
import mc.*;

class acN implements Runnable {
   acN(acK var1) {
      this.aWB = var1;
   }

   @Override
   public void run() {
      acK.b(this.aWB);
   }
}
