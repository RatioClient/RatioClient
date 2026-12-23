package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class Rf implements Um<String> {
   public String format(@Nullable String var1) {
      if (var1 != null && !var1.equals("Unknown")) {
         if (var1.equals("Current")) {
            var1 = PP.aGA.translate("options.fullscreen.current");
         }

         return PP.aGA.c(PP.aGA.translate("options.fullscreen.resolution"), var1);
      } else {
         return PP.aGA.translate("options.fullscreen.unavailable");
      }
   }
}
