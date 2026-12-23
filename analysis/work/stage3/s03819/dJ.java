package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class dJ implements Function<Boolean, Boolean> {
   dJ(dI var1) {
      this.oD = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && db.minecraft.US() == null && !db.getInstance().fC().ayv()) {
         db.getInstance().fI().h(kv.class);
         return true;
      } else {
         return false;
      }
   }
}
