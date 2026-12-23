package net.badlion.a;
import mc.*;

import java.util.concurrent.ConcurrentLinkedQueue;

public class aBv implements Runnable {
   private ConcurrentLinkedQueue<net.badlion.clientcommon.util.aS> crE = new ConcurrentLinkedQueue<>();

   public void a(net.badlion.clientcommon.util.aS var1) {
      this.crE.add(var1);
   }

   @Override
   public void run() {
      Thread.currentThread().setName("CTOS Worker Thread");

      try {
         while (true) {
            while (this.crE.size() > 0) {
               if (this.crE.size() > 0) {
                  net.badlion.clientcommon.util.aS var1 = this.crE.poll();
                  if (var1 != null) {
                     db.getInstance().getWrapper().sendClientToServerComparisonHash(var1.getHash(), var1.getIndex());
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
