package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class rL implements Function<Boolean, Boolean> {
   rL(rE var1, dO var2) {
      this.Mv = var1;
      this.Mx = var2;
   }

   public Boolean d(Boolean var1) {
      this.Mx.jj().setEnabled(var1);
      return var1;
   }
}
