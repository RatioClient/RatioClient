package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Set;
import java.util.concurrent.Phaser;

final class ON implements Runnable {
   ON(Vy var1, OJ var2, int var3, int var4, List var5, Set var6, Phaser var7) {
      this.aEc = var1;
      this.aEg = var2;
      this.aEh = var3;
      this.aEi = var4;
      this.aEd = var5;
      this.aEe = var6;
      this.ek = var7;
   }

   @Override
   public void run() {
      try {
         OK.b(this.aEc, this.aEg, this.aEh, this.aEi + 1, this.aEd, this.aEe, this.ek);
      } finally {
         this.ek.arriveAndDeregister();
      }
   }
}
