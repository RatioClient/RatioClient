package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.common.base.Function;

class dd implements Function<Boolean, Boolean> {
   dd(db var1) {
      this.ceO = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && net.badlion.a.db.minecraft.US() == null) {
         db.a(this.ceO).setValue(!db.a(this.ceO).getValue());
         return true;
      } else {
         return false;
      }
   }
}
