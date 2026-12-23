package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class yS implements Function<Boolean, Boolean> {
   yS(yQ var1, Class var2) {
      this.UT = var1;
      this.UU = var2;
   }

   public Boolean d(Boolean var1) {
      return var1 ? this.UT.h(this.UU) : false;
   }
}
