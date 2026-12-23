package net.badlion.a;
import mc.*;

class KY implements Runnable {
   KY(KV var1, boolean var2, boolean var3) {
      this.aqT = var1;
      this.aqV = var2;
      this.aqW = var3;
   }

   @Override
   public void run() {
      KV.a(this.aqT, this.aqV, this.aqW);
   }
}
