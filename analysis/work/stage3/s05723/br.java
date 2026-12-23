package net.badlion.clientcommon.util;
import mc.*;

import java.util.regex.Pattern;

public class br {
   private static final int MAX_NAME_LENGTH = 255;
   private static final char[] cHg = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '"', ':'};
   private static final Pattern cHh = Pattern.compile(".*\\.|(?:COM|CLOCK\\$|CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])(?:\\..*)?", 2);

   public static String mA(String var0) {
      for (char var4 : cHg) {
         var0 = var0.replace(var4, '_');
      }

      var0 = var0.replaceAll("[./\"]", "_");
      if (cHh.matcher(var0).matches()) {
         var0 = "_" + var0 + "_";
      }

      if (var0.length() > 255) {
         var0 = var0.substring(0, 255);
      }

      return var0;
   }
}
