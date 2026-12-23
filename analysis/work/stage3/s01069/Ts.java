package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class Ts implements Um<Integer> {
   public String i(@Nullable Integer var1) {
      String var2 = var1 == 0 ? "OFF" : "FXAA " + var1 + "x";
      return PP.aGA.c(PP.aGA.translate("of.options.shaders.ANTIALIASING"), var2);
   }
}
