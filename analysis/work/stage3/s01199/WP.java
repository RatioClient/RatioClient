package net.badlion.a;
import mc.*;

import java.util.regex.Pattern;

public class WP {
   public static final char[] aMS = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '"', ':'};
   private static final Pattern aMT = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");

   public static boolean i(char var0) {
      return var0 != 167 && var0 >= ' ' && var0 != 127;
   }

   public static String ex(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : var0.toCharArray()) {
         if (i(var5)) {
            var1.append(var5);
         }
      }

      return var1.toString();
   }

   public static String ey(String var0) {
      return aMT.matcher(var0).replaceAll("");
   }
}
