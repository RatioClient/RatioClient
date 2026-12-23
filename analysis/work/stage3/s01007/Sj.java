package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class Sj implements Um<Float> {
   public String b(@Nullable Float var1) {
      int var2 = var1.intValue();
      var2 = (int)(var2 / 10.0F) * 10;
      String var3 = var2 < 10
         ? PP.aGA.translate("options.vsync")
         : (var2 >= 260 ? PP.aGA.translate("options.framerateLimit.max") : PP.aGA.translate("options.framerate", var2));
      return PP.aGA.c(PP.aGA.translate("options.framerateLimit"), var3);
   }
}
