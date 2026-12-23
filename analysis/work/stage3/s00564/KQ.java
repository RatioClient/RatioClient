package net.badlion.a;
import mc.*;

import com.mlomb.freetypejni.Library;
import java.util.concurrent.CountDownLatch;

class KQ implements Runnable {
   KQ(KN var1, MT var2, Object var3, CountDownLatch var4) {
      this.aqz = var1;
      this.aqA = var2;
      this.aqB = var3;
      this.eq = var4;
   }

   @Override
   public void run() {
      try {
         Library var1 = KN.LB();
         MN var2 = MN.a(var1, this.aqA.getPaths());
         if (var2 != null && !var2.Pw().isEmpty()) {
            MN var3 = null;
            if (!this.aqA.getBoldPaths().isEmpty()) {
               var3 = MN.a(var1, this.aqA.getBoldPaths());
            }

            MN var4 = null;
            if (!this.aqA.getItalicPaths().isEmpty()) {
               var4 = MN.a(var1, this.aqA.getItalicPaths());
            }

            MN var5 = null;
            if (!this.aqA.getBoldItalicPaths().isEmpty()) {
               var5 = MN.a(var1, this.aqA.getBoldItalicPaths());
            }

            MP var6 = new MP(var2, var3, var4, var5, this.aqA.getRenderLoadOptions());
            synchronized (this.aqB) {
               KN.a(this.aqz).put(this.aqA, var6);
               return;
            }
         }

         KN.LC().warn("Failed to load gui font " + this.aqA);
      } catch (Exception var14) {
         KN.LC().error("Could not load font {}", this.aqA, var14);
         return;
      } finally {
         this.eq.countDown();
      }
   }
}
