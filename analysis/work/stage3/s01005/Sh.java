package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class Sh implements Um<Integer> {
   public String i(@Nullable Integer var1) {
      if (db.getInstance().fr().is1_19_3AndUp()) {
         return PP.aGA.c(PP.aGA.translate("options.ao"), PP.aGA.translate("options." + (var1 > 0 ? "on" : "off")));
      } else {
         switch (var1) {
            case 0:
               return PP.aGA.c(PP.aGA.translate("options.ao"), PP.aGA.translate("options.ao.off"));
            case 1:
               return PP.aGA.c(PP.aGA.translate("options.ao"), PP.aGA.translate("options.ao.min"));
            case 2:
               return PP.aGA.c(PP.aGA.translate("options.ao"), PP.aGA.translate("options.ao.max"));
            default:
               return PP.aGA.c(var1.toString());
         }
      }
   }
}
