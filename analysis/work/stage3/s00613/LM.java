package net.badlion.a;
import mc.*;

class LM implements Runnable {
   LM(LJ var1) {
      this.atq = var1;
   }

   @Override
   public void run() {
      yM var1 = db.getInstance().fI().r(iE.class);
      if (var1 != null) {
         iE var2 = (iE)var1;
         var2.pE();
         var2.pF();
         var2.pG();
      }
   }
}
