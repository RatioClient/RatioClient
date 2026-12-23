package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class RW implements Um<Boolean> {
   RW(RC var1, String var2) {
      this.aIN = var1;
      this.aIO = var2;
   }

   public String p(@Nullable Boolean var1) {
      return PP.aGA.c(PP.aGA.translate(this.aIO), PP.aGA.translate("options." + (var1 ? "on" : "off")));
   }
}
