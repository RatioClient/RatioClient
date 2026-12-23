package net.badlion.a;
import mc.*;

class LP implements Runnable {
   LP(LJ var1, yM var2, boolean var3, boolean var4, boolean var5) {
      this.atq = var1;
      this.atr = var2;
      this.att = var3;
      this.atu = var4;
      this.atv = var5;
   }

   @Override
   public void run() {
      iE var1 = (iE)this.atr;
      if (this.att) {
         var1.b(this.atu ? gL.a.START : null);
      }

      if (this.atv) {
         var1.pE();
      }
   }
}
