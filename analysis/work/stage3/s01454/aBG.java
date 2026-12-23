package net.badlion.a;
import mc.*;

import java.util.concurrent.ConcurrentLinkedQueue;

public class aBG implements Runnable {
   private ConcurrentLinkedQueue<net.badlion.clientcommon.util.aS> crO = new ConcurrentLinkedQueue<>();

   public void a(net.badlion.clientcommon.util.aS var1) {
      this.crO.add(var1);
   }

   @Override
   public void run() {
      Thread.currentThread().setName("STOC Worker Thread");

      try {
         while (true) {
            while (this.crO.size() > 0) {
               if (this.crO.size() > 0) {
                  net.badlion.clientcommon.util.aS var1 = this.crO.poll();
                  if (var1 != null) {
                     db.getInstance().getWrapper().sendServerToClientComparisonHash(var1.getHash(), var1.getIndex());
                  } else {
                     System.exit(0);
                  }
               }
            }

            synchronized (this) {
               this.wait(100L);
            }
         }
      } catch (InterruptedException var4) {
         System.exit(0);
      }
   }
}
