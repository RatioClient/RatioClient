package net.badlion.a;
import mc.*;

class pU implements Runnable {
   pU(pT var1) {
      this.KP = var1;
   }

   @Override
   public void run() {
      pL.b(this.KP.KM).Rx().a(this.KP.KN.getUuid(), aHX.LEADER);
   }
}
