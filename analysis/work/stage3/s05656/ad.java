package net.badlion.clientcommon.util;
import mc.*;

import java.util.Locale;

public class ad {
   public static boolean ms(String var0) {
      try {
         int var1 = Integer.parseInt(var0);
         return var1 > 0;
      } catch (NumberFormatException var2) {
         return false;
      }
   }

   public static String mt(String var0) {
      return var0.substring(0, 1).toUpperCase(Locale.ROOT) + var0.substring(1).toLowerCase(Locale.ROOT);
   }
}
