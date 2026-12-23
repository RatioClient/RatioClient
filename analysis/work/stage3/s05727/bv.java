package net.badlion.clientcommon.util;
import mc.*;

import com.google.common.annotations.VisibleForTesting;
import java.util.NavigableMap;
import java.util.Optional;
import java.util.Map.Entry;

public class bv {
   private static final NavigableMap<Long, String> cHi = new bw();

   @VisibleForTesting
   public static String aJ(long var0) {
      if (var0 < 0L) {
         return "-" + aJ(-var0);
      } else if (var0 >= 10000000000000L) {
         return var0 / 1000000000000L + "T";
      } else if (var0 >= 1000000000000L) {
         return var0 % 1000000000000L >= 100000000000L
            ? var0 / 1000000000000L + "." + var0 % 1000000000000L / 100000000000L + "T"
            : var0 / 1000000000000L + "T";
      } else if (var0 >= 10000000000L) {
         return var0 / 1000000000L + "B";
      } else if (var0 >= 1000000000L) {
         return var0 % 1000000000L >= 100000000L ? var0 / 1000000000L + "." + var0 % 1000000000L / 100000000L + "B" : var0 / 1000000000L + "B";
      } else if (var0 >= 10000000L) {
         return var0 / 1000000L + "M";
      } else if (var0 >= 1000000L) {
         return var0 % 1000000L >= 100000L ? var0 / 1000000L + "." + var0 % 1000000L / 100000L + "M" : var0 / 1000000L + "M";
      } else if (var0 >= 10000L) {
         return var0 / 1000L + "k";
      } else if (var0 >= 1000L) {
         return var0 % 1000L >= 100L ? var0 / 1000L + "." + var0 % 1000L / 100L + "k" : var0 / 1000L + "k";
      } else {
         return Long.toString(var0);
      }
   }

   @VisibleForTesting
   public static String ax(double var0) {
      if (var0 < 0.0) {
         return "-" + ax(-var0);
      } else if (var0 < 10.0) {
         return af(var0);
      } else if (var0 < 100.0) {
         long var2 = (int)(var0 * 10.0);
         return var2 % 10L == 0L ? Long.toString((long)var0) : var2 / 10L + "." + var2 % 10L;
      } else {
         return aJ((long)var0);
      }
   }

   public static String aK(long var0) {
      if (var0 == Long.MIN_VALUE) {
         return aK(-9223372036854775807L);
      } else if (var0 < 0L) {
         return "-" + aK(-var0);
      } else if (var0 < 1000L) {
         return String.valueOf(var0);
      } else {
         Entry var2 = cHi.floorEntry(var0);
         long var3 = (Long)var2.getKey();
         String var5 = (String)var2.getValue();
         double var6 = (double)var0 / var3;
         int var8 = 2 - (int)Math.log10(var6);
         return String.format("%." + var8 + "f", var6) + var5;
      }
   }

   public static String aL(long var0) {
      if (var0 == Long.MIN_VALUE) {
         return aL(-9223372036854775807L);
      } else if (var0 < 0L) {
         return "-" + aL(-var0);
      } else if (var0 < 1000L) {
         return String.valueOf(var0);
      } else {
         Entry var2 = cHi.floorEntry(var0);
         Long var3 = (Long)var2.getKey();
         String var4 = (String)var2.getValue();
         double var5 = var0 / (var3.longValue() / 10.0);
         boolean var7 = var5 < 100.0 && var5 / 10.0 != var5 / 10.0;
         if (var7) {
            var5 /= 10.0;
         } else {
            var5 /= 10.0;
         }

         String var8 = String.format("%.2f", var5);
         return var8 + var4;
      }
   }

   @VisibleForTesting
   public static String af(double var0) {
      if (var0 < 0.0) {
         return "-" + af(-var0);
      } else {
         long var2 = (int)(var0 * 100.0);
         if (var2 % 100L == 0L) {
            return Long.toString(var2 / 100L);
         } else {
            return var2 % 10L == 0L ? var2 / 100L + "." + var2 / 10L % 10L : var2 / 100L + "." + var2 % 100L;
         }
      }
   }

   public static Optional<Integer> mB(String var0) {
      var0 = var0.replace(",", "");

      try {
         return Optional.of(Integer.parseInt(var0));
      } catch (NumberFormatException var2) {
         return Optional.empty();
      }
   }

   public static Optional<Long> mC(String var0) {
      var0 = var0.replace(",", "");

      try {
         return Optional.of(Long.parseLong(var0));
      } catch (NumberFormatException var2) {
         return Optional.empty();
      }
   }

   public static Optional<Double> mD(String var0) {
      var0 = var0.replace(",", "");

      try {
         return Optional.of(Double.parseDouble(var0));
      } catch (NumberFormatException var2) {
         return Optional.empty();
      }
   }

   public static String aM(long var0) {
      return String.format("%,d", var0);
   }

   public static String ay(double var0) {
      return String.format("%,f", var0);
   }
}
