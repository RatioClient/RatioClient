package net.badlion.a;
import mc.*;

import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;

final class ai implements Runnable {
   ai(Entry var1, bot var2, dd var3, CountDownLatch var4) {
      this.em = var1;
      this.ev = var2;
      this.ey = var3;
      this.eq = var4;
   }

   @Override
   public void run() {
      bov var1 = (bov)this.em.getKey();

      try {
         box.a var2 = new box.a();
         int var3 = 0;

         for (bgm.c var5 : ((bgm.d)this.em.getValue()).b()) {
            bgl var6 = this.ev.h.get(var5.a());
            if (var6 != null && var6.d()) {
               var3++;
               var2.a(this.ev.a(var6, var5.b(), var5.c()), var5.d());
            } else {
               ad.access$000().warn("Missing model for: " + var1);
            }
         }

         if (var3 == 0) {
            ad.access$000().warn("No weighted models for: " + var1);
         } else if (var3 == 1) {
            synchronized (this.ey) {
               this.ey.a(var1, var2.b());
            }
         } else {
            synchronized (this.ey) {
               this.ey.a(var1, var2.a());
            }
         }
      } catch (Exception var16) {
         ad.access$000().error("Failed to load model {}", var1, var16);
      } finally {
         this.eq.countDown();
      }
   }
}
