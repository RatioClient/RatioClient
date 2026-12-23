package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.util.concurrent.atomic.AtomicInteger;

class auu implements Runnable {
   auu(auq var1, auv var2, AtomicInteger var3) {
      this.chL = var1;
      this.chM = var2;
      this.chQ = var3;
   }

   @Override
   public void run() {
      if (this.chM.chV.isFile()) {
         try (BufferedReader var1 = net.badlion.clientcommon.util.x.w(this.chM.chV)) {
            this.chM.o(auq.biA().parse(var1).getAsJsonObject());
         } catch (Throwable var14) {
            auq.vV().error("Failed to read session file");
         }
      }

      int var15 = this.chQ.decrementAndGet();
      if (var15 == 0) {
         auq.a(this.chL, true);
      }
   }
}
