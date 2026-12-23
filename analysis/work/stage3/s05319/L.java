package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.common.base.Function;

class L implements Function<Boolean, Boolean> {
   L(K var1) {
      this.caF = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && net.badlion.a.db.minecraft.US() == null) {
         K.a(this.caF).setValue(!K.a(this.caF).booleanValue());
         return true;
      } else {
         return false;
      }
   }
}
