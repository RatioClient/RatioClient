package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.Map.Entry;

class dL implements Function<Boolean, Boolean> {
   dL(dI var1, Entry var2) {
      this.oD = var1;
      this.oE = var2;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         for (String var5 : dI.a(this.oD)) {
            if (var5.equals(this.oE.getKey())) {
               db.ji.r((String)this.oE.getKey());
               return true;
            }
         }
      }

      return false;
   }
}
