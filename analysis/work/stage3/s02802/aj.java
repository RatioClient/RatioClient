package net.badlion.a;
import mc.*;

import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;

final class aj implements Runnable {
   aj(Entry var1, bot var2, dd var3, CountDownLatch var4) {
      this.em = var1;
      this.ev = var2;
      this.ey = var3;
      this.eq = var4;
   }

   @Override
   public void run() {
      jy var1 = (jy)this.em.getValue();

      try {
         bov var2 = new bov((String)this.em.getKey(), "inventory");
         bgl var3 = this.ev.h.get(var1);
         if (var3 == null || !var3.d()) {
            ad.access$000().warn("Missing model for: " + var1);
         } else if (this.ev.c(var3)) {
            synchronized (this.ey) {
               this.ey.a(var2, new bos(var3.g()));
            }
         } else {
            boq var16 = this.ev.a(var3, bor.a, false);
            synchronized (this.ey) {
               this.ey.a(var2, var16);
            }
         }
      } catch (Exception var14) {
         ad.access$000().error("Failed to load model {}", var1, var14);
      } finally {
         this.eq.countDown();
      }
   }
}
