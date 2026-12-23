package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class dR implements Function<Boolean, Boolean> {
   dR(dQ var1) {
      this.oG = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && db.minecraft.US() == null && !db.getInstance().fC().ayv()) {
         db.getInstance().fI().h(pL.class);
         return true;
      } else {
         return false;
      }
   }
}
