package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class afJ implements Function<Boolean, Boolean> {
   afJ(afH var1) {
      this.bbZ = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1
         && !db.getInstance().fC().ayv()
         && this.bbZ.isEnabled()
         && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()
         && db.minecraft.US() == null) {
         db.getInstance().fI().k(os.class);
         return true;
      } else {
         return false;
      }
   }
}
