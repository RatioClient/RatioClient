package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class So implements Um<Float> {
   public String b(@Nullable Float var1) {
      String var2;
      switch (var1.intValue()) {
         case 0:
            var2 = PP.aGA.translate("options.gamma.min");
            break;
         case 50:
            var2 = PP.aGA.translate("options.gamma.default");
            break;
         case 100:
            var2 = PP.aGA.translate("options.gamma.max");
            break;
         default:
            var2 = Integer.toString(var1.intValue());
      }

      return PP.aGA.c(PP.aGA.translate("options.gamma"), var2);
   }
}
