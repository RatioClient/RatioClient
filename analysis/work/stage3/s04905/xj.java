package net.badlion.a;
import mc.*;

import java.util.Collection;
import java.util.LinkedHashSet;

class xj implements Runnable {
   xj(xa var1) {
      this.RV = var1;
   }

   @Override
   public void run() {
      try {
         if (xa.b(this.RV) == null) {
            xa.a(this.RV, new LinkedHashSet((Collection)xa.c(this.RV).get()));
         }
      } catch (Exception var3) {
         xa.qI().error("Failed to load get skin future", var3);
         xa.a(this.RV, new LinkedHashSet());
      }

      try {
         if (xa.d(this.RV) == null) {
            xa.a(this.RV, (aAn)xa.e(this.RV).get());
         }
      } catch (Exception var2) {
         xa.qI().error("Failed to load default skin future", var2);
      }

      db.jp.b(new xk(this), 0L);
   }
}
