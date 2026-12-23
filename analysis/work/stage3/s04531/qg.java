package net.badlion.a;
import mc.*;

class qg implements Runnable {
   qg(pY var1, String var2, String var3) {
      this.Lc = var1;
      this.Lf = var2;
      this.Lg = var3;
   }

   @Override
   public void run() {
      pY.a(this.Lc, this.Lf, this.Lg);
   }
}
