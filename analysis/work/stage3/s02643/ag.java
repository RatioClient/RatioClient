package net.badlion.a;
import mc.*;

import java.util.concurrent.CountDownLatch;

final class ag implements Runnable {
   ag(bot var1, bov var2, CountDownLatch var3) {
      this.ev = var1;
      this.ew = var2;
      this.eq = var3;
   }

   @Override
   public void run() {
      try {
         bgm var1 = this.ev.a(this.ew);

         try {
            synchronized (this.ev) {
               this.ev.a(var1, this.ew);
               cy.registerState(this.ew);
            }
         } catch (Exception var10) {
            ad.access$000().warn("Unable to load variant: " + this.ew.c() + " from " + this.ew, var10);
         }
      } catch (Exception var11) {
         ad.access$000().warn("Unable to load definition " + this.ew, var11);
      } finally {
         this.eq.countDown();
      }
   }
}
