package net.badlion.a;
import mc.*;

import java.util.Locale;

public interface UK {
   UK.a Yf();

   @aBN
   public static enum a {
      NONE,
      HORSE,
      MULE,
      LLAMA,
      DONKEY;

      public static UK.a byName(String var0) {
         return valueOf(var0.toUpperCase(Locale.ROOT));
      }
   }
}
