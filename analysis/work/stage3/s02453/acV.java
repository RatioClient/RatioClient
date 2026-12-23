package net.badlion.a;
import mc.*;

class acV implements Runnable {
   acV(acU var1) {
      this.aWL = var1;
   }

   @Override
   public void run() {
      this.aWL.aWJ.login();
   }
}
