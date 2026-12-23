package net.badlion.a;
import mc.*;

class cB implements Runnable {
   cB(cz var1, amy var2, boolean var3) {
      this.hZ = var1;
      this.ia = var2;
      this.ib = var3;
   }

   @Override
   public void run() {
      this.ia.recheckGapsInternal(this.ib);
   }
}
