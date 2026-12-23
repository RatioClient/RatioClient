package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.common.base.Function;

class cY implements Function<Boolean, Boolean> {
   cY(cV var1) {
      this.ceK = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && net.badlion.a.db.minecraft.US() == null) {
         cV.a(this.ceK, 0.0);
         cV.b(this.ceK, 0.0);
         cV.a(this.ceK, "0 m/s");
         return true;
      } else {
         return false;
      }
   }
}
