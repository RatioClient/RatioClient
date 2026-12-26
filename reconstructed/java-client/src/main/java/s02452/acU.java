package net.badlion.a;
import mc.*;


class acU implements Runnable {
   private final acT aWK;
   private final acK aWI;
    final aaN aWJ;
   acU(acT var1, acK var2, aaN var3) {
      this.aWK = var1;
      this.aWI = var2;
      this.aWJ = var3;
   }

   @Override
   public void run() {
      Xl var1;
      for (int var2 = 0; (var1 = this.aWK.afA()) == null; var2++) {
         if (var2 > 15) {
            return;
         }

         try {
            Thread.sleep(500L);
         } catch (InterruptedException var4) {
         }
      }

      if (var1.ajo().equals(aaN.aTJ.atk())) {
         this.aWI.eM(true);
         if (this.aWJ.apB().isEnabled()) {
            db.minecraft.q(new acV(this));
         }
      } else {
         this.aWI.eM(false);
      }
   }
}
