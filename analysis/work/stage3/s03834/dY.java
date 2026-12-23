package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class dY implements Function<Boolean, Boolean> {
   dY(dX var1) {
      this.oH = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && db.minecraft.US() == null && !db.getInstance().fC().ayv()) {
         db.getInstance().fI().h(vP.class);
         return true;
      } else {
         return false;
      }
   }
}
