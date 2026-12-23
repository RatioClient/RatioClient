package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class rG implements Function<Boolean, Boolean> {
   rG(rE var1, eh var2) {
      this.Mv = var1;
      this.Mw = var2;
   }

   public Boolean d(Boolean var1) {
      this.Mw.jQ().setEnabled(var1);
      return var1;
   }
}
