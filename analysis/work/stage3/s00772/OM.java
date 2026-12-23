package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Phaser;

final class OM implements Runnable {
   OM(Vy var1, File var2, List var3, Set var4, OJ var5, Phaser var6) {
      this.aEc = var1;
      this.acT = var2;
      this.aEd = var3;
      this.aEe = var4;
      this.aEf = var5;
      this.ek = var6;
   }

   @Override
   public void run() {
      try {
         WK var1 = db.jd.a(this.aEc, this.acT);
         if (var1 != null) {
            try {
               var1.aiB();
               synchronized (this.aEd) {
                  this.aEd.add(var1);
               }
            } catch (Exception var9) {
               OK.eR().info("An error occurred while trying to load resource pack " + this.acT.getName() + ". " + var9.getMessage());
               return;
            }

            this.aEe.add(this.acT.getName());
            this.aEf.b(var1);
         }
      } finally {
         this.ek.arriveAndDeregister();
      }
   }
}
