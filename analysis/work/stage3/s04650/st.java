package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class st implements Function<Boolean, Boolean> {
   st(sr var1) {
      this.Nn = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         sr.a(this.Nn).value = false;

         for (Hk var3 : sr.b(this.Nn)) {
            var3.ct(false);
         }
      }

      return true;
   }
}
