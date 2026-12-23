package net.badlion.a;
import mc.*;

class OI implements Runnable {
   OI(OG var1) {
      this.aDX = var1;
   }

   @Override
   public void run() {
      this.aDX.Rz();
   }
}
