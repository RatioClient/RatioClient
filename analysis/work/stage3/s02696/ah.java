package net.badlion.a;
import mc.*;

import java.util.concurrent.Phaser;

final class ah implements Runnable {
   ah(bot var1, bgl var2, jy var3, Phaser var4) {
      this.ev = var1;
      this.ex = var2;
      this.es = var3;
      this.ek = var4;
   }

   @Override
   public void run() {
      try {
         bgl var1 = this.ev.d(this.ex);
         if (var1 != null) {
            var1.b = this.es.toString();
         }

         this.ev.h.put(this.es, var1);
      } finally {
         this.ek.arriveAndDeregister();
      }
   }
}
