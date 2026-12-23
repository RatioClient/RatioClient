package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class RX implements Um<Integer> {
   RX(RC var1, String var2) {
      this.aIN = var1;
      this.aIO = var2;
   }

   public String i(@Nullable Integer var1) {
      String var2;
      switch (var1) {
         case 1:
            var2 = PP.aGA.translate("options.graphics.fast");
            break;
         case 2:
            var2 = PP.aGA.translate("options.graphics.fancy");
            break;
         default:
            var2 = PP.aGA.translate("options.off");
      }

      return PP.aGA.c(PP.aGA.translate(this.aIO), var2);
   }
}
