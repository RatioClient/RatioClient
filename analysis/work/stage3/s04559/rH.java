package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class rH implements Function<Boolean, Boolean> {
   rH(rE var1, eh var2) {
      this.Mv = var1;
      this.Mw = var2;
   }

   public Boolean d(Boolean var1) {
      this.Mw.jj().setEnabled(var1);
      return var1;
   }
}
