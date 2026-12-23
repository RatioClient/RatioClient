package net.badlion.a;
import mc.*;

import java.util.List;

class vX implements Runnable {
   vX(vP var1, List var2) {
      this.QB = var1;
      this.QD = var2;
   }

   @Override
   public void run() {
      for (vP.a var2 : this.QD) {
         if (!vP.a.b(var2) && vP.a.c(var2)) {
            vP.a.a(var2, awY.u(vP.a.a(var2)));
            vP.a.a(var2, false);
         }
      }
   }
}
