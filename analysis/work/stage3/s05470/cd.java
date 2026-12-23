package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.common.base.Function;

class cd implements Function<bY.b, String> {
   cd(bY var1) {
      this.cdv = var1;
   }

   public String b(bY.b var1) {
      return var1.getDisplay();
   }
}
