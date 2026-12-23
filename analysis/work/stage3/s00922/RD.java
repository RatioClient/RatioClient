package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class RD implements Um<Float> {
   public String b(@Nullable Float var1) {
      int var2 = var1.intValue();
      return var2 == 0
         ? PP.aGA.translate("options.off.composed", PP.aGA.translate("options.mipmapLevels"))
         : PP.aGA.c(PP.aGA.translate("options.mipmapLevels"), var2 == 4 ? PP.aGA.translate("of.general.max") : var2);
   }
}
