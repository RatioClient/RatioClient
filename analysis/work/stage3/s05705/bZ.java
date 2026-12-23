package net.badlion.clientcommon.util;
import mc.*;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class bZ {
   public static final Pattern cJb = Pattern.compile(
      "(?<=[^\\w\\.§]|^)(?<color>(?:§[0-9a-fmnor])*)(?<numeral>[IVXLCDM]+)(?<secondColor>(?:§[0-9a-fmnor])*)(?=[^\\w\\.§]|$)"
   );
   private static final Map<bZ.a, bZ.a> cJc = new EnumMap<>(bZ.a.class);
   private static final Map<Character, Integer> cJd = new LinkedHashMap<>();

   public static int mE(String var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < var0.length(); var2++) {
         if (var2 + 1 != var0.length() && cJd.get(var0.charAt(var2)) < cJd.get(var0.charAt(var2 + 1))) {
            var1 -= cJd.get(var0.charAt(var2));
         } else {
            var1 += cJd.get(var0.charAt(var2));
         }
      }

      return var1;
   }

   public static String parseString(String var0) {
      Matcher var1 = cJb.matcher(var0);
      StringBuffer var2 = new StringBuffer();

      while (var1.find()) {
         String[] var3 = new String[]{"", ""};
         int var4 = var1.groupCount();
         if (var4 >= 2) {
            var3[0] = var1.group("color");
            if (var4 == 3) {
               var3[1] = var1.group("secondColor");
            }
         }

         String var5 = var1.group("numeral");
         int var6 = mF(var5);
         var1.appendReplacement(var2, var3[0] + (var6 == -1 ? var5 : String.valueOf(var6)) + var3[1]);
      }

      var1.appendTail(var2);
      return var2.toString();
   }

   public static int mF(String var0) {
      if (var0.isEmpty()) {
         return -1;
      } else {
         String[] var1 = var0.split("");
         bZ.a var2 = null;
         int var3 = 0;
         int var4 = 0;

         for (int var5 = 0; var5 < var1.length; var5++) {
            String var6 = var1[var5];
            bZ.a var7 = bZ.a.forNumeral(var6);
            if (var7 == null) {
               return -1;
            }

            if (var7 == var2) {
               if (++var4 >= 3) {
                  return -1;
               }
            } else {
               var4 = 0;
            }

            if (var5 < var1.length - 1) {
               bZ.a var8 = bZ.a.forNumeral(var1[var5 + 1]);
               if (var8 == null) {
                  return -1;
               }

               if (var8.value > var7.value) {
                  if (var7 == bZ.a.V || var7 == bZ.a.L || var7 == bZ.a.D) {
                     return -1;
                  }

                  if (var8.value / var7.value > 10) {
                     return -1;
                  }

                  var3 -= var7.value;
                  var2 = var7;
                  continue;
               }
            }

            var3 += var7.value;
            var2 = var7;
         }

         return var3;
      }
   }

   public static String iD(int var0) {
      if (var0 == 0) {
         return "0";
      } else {
         bZ.a[] var1 = bZ.a.values();
         StringBuilder var2 = new StringBuilder();

         for (int var3 = var1.length - 1; var3 > -1; var3--) {
            bZ.a var4 = var1[var3];
            int var5 = var0 / var4.value;

            for (int var6 = 0; var6 < var5; var6++) {
               var2.append(var4.literal);
               var0 -= var4.value;
            }

            bZ.a var8 = cJc.get(var4);
            if (var8 != null) {
               int var7 = var4.value - var8.value;
               if (var0 >= var7) {
                  var2.append(var8.literal).append(var4.literal);
                  var0 -= var7;
               }
            }
         }

         return var2.toString();
      }
   }

   static {
      cJd.put('I', 1);
      cJd.put('V', 5);
      cJd.put('X', 10);
      cJd.put('L', 50);
      cJd.put('C', 100);
      cJd.put('D', 500);
      cJd.put('M', 1000);
      cJc.put(bZ.a.M, bZ.a.C);
      cJc.put(bZ.a.D, bZ.a.C);
      cJc.put(bZ.a.C, bZ.a.X);
      cJc.put(bZ.a.L, bZ.a.X);
      cJc.put(bZ.a.X, bZ.a.I);
      cJc.put(bZ.a.V, bZ.a.I);
   }

   public static enum a {
      I("I", 1),
      V("V", 5),
      X("X", 10),
      L("L", 50),
      C("C", 100),
      D("D", 500),
      M("M", 1000);

      public final String literal;
      public final int value;

      public static bZ.a forNumeral(String var0) {
         return Arrays.stream(values()).filter(var1 -> var1.literal.equals(var0)).findFirst().orElse(null);
      }

      public static Optional<Integer> getValueForNumeral(String var0) {
         bZ.a var1 = forNumeral(var0);
         return var1 == null ? Optional.empty() : Optional.of(var1.value);
      }

      private a(String var3, int var4) {
         this.literal = var3;
         this.value = var4;
      }
   }
}
