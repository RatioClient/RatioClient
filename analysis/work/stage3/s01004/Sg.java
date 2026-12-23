package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class Sg implements Um<Integer> {
   public String i(@Nullable Integer var1) {
      switch (var1) {
         case 0:
            return PP.aGA.c(PP.aGA.translate("options.graphics"), PP.aGA.translate("options.graphics.fast"));
         case 1:
            return PP.aGA.c(PP.aGA.translate("options.graphics"), PP.aGA.translate("options.graphics.fancy"));
         case 2:
            return PP.aGA.c(PP.aGA.translate("options.graphics"), PP.aGA.translate("options.graphics.fabulous"));
         default:
            return PP.aGA.c(var1.toString());
      }
   }
}
