package net.badlion.a;
import mc.*;

class avO implements Runnable {
   avO(avM var1) {
      this.ciS = var1;
   }

   @Override
   public void run() {
      try {
         avM.b(this.ciS);
      } catch (Exception var5) {
         avM.LC().error("Failed to update LightOverlay block information", var5);
      } finally {
         avM.c(this.ciS).set(false);
      }
   }
}
