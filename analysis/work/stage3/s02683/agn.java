package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class agn implements Function<Boolean, Boolean> {
   agn(agf var1) {
      this.bdG = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         sA var2 = db.getInstance().fI().r(sA.class);
         if (var2 == null) {
            return false;
         } else {
            var2.wx();
            return true;
         }
      } else {
         return false;
      }
   }
}
