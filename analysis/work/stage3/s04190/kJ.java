package net.badlion.a;
import mc.*;

import java.util.Collections;

class kJ implements Runnable {
   kJ(kB var1) {
      this.Dc = var1;
   }

   @Override
   public void run() {
      kB.qI().info("Searching packs...");

      try {
         aFV var1 = new aFV(kB.c(this.Dc), kB.b(this.Dc), kB.a(this.Dc), 1);
         String var2 = db.getInstance().getWrapper().searchDataPacks(db.iR.toJson(var1));
         aFW var3 = (aFW)db.iR.fromJson(var2, aFW.class);
         if (var3 == null || !var3.isSuccess()) {
            kB.a(this.Dc, Collections.emptyList());
            return;
         }

         kB.a(this.Dc, var3.bxk());
         db.getInstance().fT().resetCache();
         db.minecraft.q(new kK(this));
      } catch (Exception var4) {
         kB.qI().catching(var4);
      }
   }
}
