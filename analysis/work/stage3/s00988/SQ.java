package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class SQ implements Um<Float> {
   public String b(@Nullable Float var1) {
      return var1 == 0.0F
         ? PP.aGA.c(PP.aGA.translate("of.options.AO_LEVEL"), PP.aGA.translate("options.off"))
         : PP.aGA.d(PP.aGA.translate("of.options.AO_LEVEL"), var1.intValue());
   }
}
