package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class qR implements Function<Boolean, Boolean> {
   qR(qM var1, qM.a var2) {
      this.LJ = var1;
      this.LL = var2;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         qM.a(this.LJ).add(this.LL);
      } else {
         qM.a(this.LJ).remove(this.LL);
      }

      qM.b(this.LJ).bD(!qM.a(this.LJ).isEmpty());
      return var1;
   }
}
