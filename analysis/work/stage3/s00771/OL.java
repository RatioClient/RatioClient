package net.badlion.a;
import mc.*;

final class OL implements Runnable {
   OL(Runnable var1) {
      this.aEb = var1;
   }

   @Override
   public void run() {
      if (OK.RC().tryLock()) {
         try {
            db.minecraft.UZ().acH();
            db.minecraft.q(this.aEb);
            OK.RC().unlock();
         } finally {
            OK.RC().unlock();
         }
      }
   }
}
