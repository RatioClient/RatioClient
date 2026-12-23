package net.badlion.a;
import mc.*;

import java.util.Locale;

public interface UM {
   UM.a Yi();

   int Yj();

   @aBN
   public static enum a {
      NONE,
      ARMORER,
      BUTCHER,
      CARTOGRAPHER,
      CLERIC,
      FARMER,
      FISHERMAN,
      FLETCHER,
      LEATHERWORKER,
      LIBRARIAN,
      MASON,
      NITWIT,
      SHEPHERD,
      TOOLSMITH,
      WEAPONSMITH;

      public static UM.a byName(String var0) {
         if (var0.contains(":")) {
            var0 = var0.split(":")[1];
         }

         return valueOf(var0.toUpperCase(Locale.ROOT));
      }
   }
}
