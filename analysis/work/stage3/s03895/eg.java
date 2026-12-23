package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.Map.Entry;

class eg implements Function<Boolean, Boolean> {
   eg(ed var1, Entry var2) {
      this.oJ = var1;
      this.oE = var2;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         for (String var5 : ed.a(this.oJ)) {
            if (var5.equals(this.oE.getKey())) {
               db.getInstance().eY().bsE().a(this.oJ.Z((String)this.oE.getKey()));
               return true;
            }
         }
      }

      return false;
   }
}
