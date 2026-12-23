package net.badlion.a;
import mc.*;

class eW implements Runnable {
   eW(eV var1, UI var2) {
      this.qM = var1;
      this.qL = var2;
   }

   @Override
   public void run() {
      aLV.ao(this.qL);
   }
}
