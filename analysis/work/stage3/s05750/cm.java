package net.badlion.clientcommon.util;
import mc.*;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.WY;

public class cm {
   private static final Pattern cJl = Pattern.compile("(?im)&([0-9A-FK-OR])");
   private static final Pattern cJm = Pattern.compile("\\{}");

   public static String q(String var0, Object... var1) {
      return b(var0, true, var1);
   }

   public static String b(String var0, boolean var1, Object... var2) {
      if (var1) {
         var0 = format(var0);
      }

      if (var2 == null) {
         return var0;
      } else {
         for (Object var6 : var2) {
            if (var6 != null) {
               String var7 = Matcher.quoteReplacement(format(var6.toString()));
               var0 = cJm.matcher(var0).replaceFirst(var7);
            }
         }

         return var0;
      }
   }

   public static String format(String var0) {
      return var0.contains("&") ? cJl.matcher(var0).replaceAll("§$1") : var0;
   }

   public static int a(CharSequence var0, List<String> var1, boolean var2) {
      for (int var3 = 0; var3 < var1.size(); var3++) {
         String var4 = (String)var1.get(var3);
         if (!var2) {
            var4 = WY.getTextWithoutFormattingCodes(var4);
         }

         if (var4.startsWith(var0.toString())) {
            return var3;
         }
      }

      return -1;
   }

   public static String O(double var0) {
      long var2 = Math.round(var0 * 100.0);
      long var4 = var2 % 100L;
      if (var4 == 0L) {
         return var2 / 100L + ".00";
      } else if (var4 % 10L == 0L) {
         return var2 / 100L + "." + var4 / 10L;
      } else {
         return var4 < 10L ? var2 / 100L + ".0" + var4 : var2 / 100L + "." + var4;
      }
   }

   public static String format(double var0) {
      boolean var2 = var0 < 0.0;
      var0 = Math.abs(var0);
      long var3 = Math.round(var0 * 100.0);
      long var5 = var3 % 100L;
      if (var5 == 0L) {
         return (var2 ? "-" : "") + var3 / 100L;
      } else if (var5 % 10L == 0L) {
         return (var2 ? "-" : "") + var3 / 100L + "." + var5 / 10L;
      } else {
         return var5 < 10L ? (var2 ? "-" : "") + var3 / 100L + ".0" + var5 : (var2 ? "-" : "") + var3 / 100L + "." + var5;
      }
   }

   public static String a(String var0, char var1) {
      while (var0.charAt(0) == var1) {
         var0 = var0.substring(1);
      }

      while (var0.charAt(var0.length() - 1) == var1) {
         var0 = var0.substring(0, var0.length() - 1);
      }

      return var0;
   }

   public static String mH(String var0) {
      if (var0.startsWith("{") && var0.endsWith("}") || var0.startsWith("[{") && var0.endsWith("}]")) {
         StringBuilder var1 = new StringBuilder();
         String var2 = "\"text\":\"";

         int var3;
         while ((var3 = var0.indexOf(var2)) != -1) {
            var0 = var0.substring(var3 + var2.length());

            for (int var4 = 0; var4 < var0.length(); var4++) {
               char var5 = var0.charAt(var4);
               if (var5 == '\\' && var4 != var0.length() - 1) {
                  char var6 = var0.charAt(++var4);
                  if (var6 != '"' && var6 != '\'' && var6 != '\\') {
                     var1.append(var5);
                  }

                  var1.append(var6);
               } else {
                  if (var5 == '"') {
                     break;
                  }

                  var1.append(var5);
               }
            }
         }

         return var1.toString();
      } else {
         return null;
      }
   }

   public static String toTitleCase(String var0) {
      String[] var1 = var0.split(" ");
      StringBuilder var2 = new StringBuilder();

      for (String var6 : var1) {
         var2.append(Character.toUpperCase(var6.charAt(0))).append(var6.substring(1)).append(" ");
      }

      return var2.toString().trim();
   }
}
