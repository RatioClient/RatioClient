package net.badlion.a;
import mc.*;

import java.util.ArrayList;

class abm implements Runnable {
   abm(abk var1, String var2) {
      this.aUH = var1;
      this.aUI = var2;
   }

   @Override
   public void run() {
      ArrayList var1 = db.getInstance().fd().fK(this.aUI);
      if (var1.size() != 0) {
         this.aUH.a(var1, ((aeW)var1.get(0)).awA());
      }
   }
}
