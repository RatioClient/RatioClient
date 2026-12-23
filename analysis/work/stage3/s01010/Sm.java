package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class Sm implements Um<Integer> {
   public String i(@Nullable Integer var1) {
      switch (var1) {
         case 0:
            return PP.aGA.c(PP.aGA.translate("options.attackIndicator"), PP.aGA.translate("options.off"));
         case 1:
            return PP.aGA.c(PP.aGA.translate("options.attackIndicator"), PP.aGA.translate("options.attack.crosshair"));
         case 2:
            return PP.aGA.c(PP.aGA.translate("options.attackIndicator"), PP.aGA.translate("options.attack.hotbar"));
         default:
            return PP.aGA.c(var1.toString());
      }
   }
}
