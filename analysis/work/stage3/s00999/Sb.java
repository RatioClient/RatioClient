package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class Sb implements Um<Float> {
   public String b(@Nullable Float var1) {
      int var2 = var1.intValue();
      int var3 = RC.Ub();
      if (var2 == 0) {
         return PP.aGA.translate("options.off.composed", PP.aGA.translate("of.options.AA_LEVEL"));
      } else {
         String var4 = "";
         if (var2 == RC.Uc()[var3]) {
            var4 = "" + var2;
         } else {
            var4 = String.format("%s (%s)", var2, PP.aGA.translate("of.general.restart"));
         }

         return PP.aGA.c(PP.aGA.translate("of.options.AA_LEVEL"), var4);
      }
   }
}
