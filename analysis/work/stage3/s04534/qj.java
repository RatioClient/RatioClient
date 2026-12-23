package net.badlion.a;
import mc.*;

class qj implements Runnable {
   qj(qh var1, ye var2) {
      this.Ll = var1;
      this.Lm = var2;
   }

   @Override
   public void run() {
      try {
         String var1 = this.Lm.bC("altmainmenu");
         if (var1 != null && !var1.isEmpty()) {
            db.minecraft.dI(var1);
         }
      } catch (Exception var2) {
         qh.eR().catching(var2);
      }
   }
}
