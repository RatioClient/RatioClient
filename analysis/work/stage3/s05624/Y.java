package net.badlion.clientcommon.util;
import mc.*;

import java.util.Date;
import java.util.Objects;
import net.badlion.a.UP;
import net.badlion.a.db;

class Y implements Runnable {
   Y(X var1) {
      this.cEp = var1;
   }

   @Override
   public void run() {
      while (true) {
         label56: {
            synchronized (this.cEp) {
               if (X.a(this.cEp).size() <= 0) {
                  break label56;
               }
            }

            int var10 = X.b(this.cEp);
            if (var10 > 0) {
               try {
                  Thread.sleep(var10);
               } catch (InterruptedException var8) {
               }
            }

            UP var2 = db.minecraft.UP();
            if (var2 == null) {
               continue;
            }

            synchronized (this.cEp) {
               var2.dP(Objects.requireNonNull((X.a)X.a(this.cEp).poll()).command);
               X.a(this.cEp, new Date().getTime());
               X.c(this.cEp);
               continue;
            }
         }

         synchronized (this.cEp) {
            X.a(this.cEp, false);
            return;
         }
      }
   }
}
