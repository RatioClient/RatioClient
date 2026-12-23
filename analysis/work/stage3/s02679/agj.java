package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class agj implements Function<Boolean, Boolean> {
   agj(agf var1) {
      this.bdG = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         agf.b(this.bdG).setValue(!agf.b(this.bdG).getValue());
      }

      return var1;
   }
}
