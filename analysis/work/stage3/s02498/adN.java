package net.badlion.a;
import mc.*;

import java.util.Calendar;
import java.util.Date;
import org.apache.commons.lang3.time.DateUtils;

public class adN {
   private static final int aWV = 146097;
   private static final long aWW = 719528L;

   public static Date aup() {
      Date var0 = new Date();
      return new Date(var0.getYear(), var0.getMonth(), var0.getDate());
   }

   public static int b(Date var0, Date var1) {
      Calendar var2 = DateUtils.toCalendar(var0);
      var2.set(14, 0);
      var2.set(13, 0);
      var2.set(12, 0);
      var2.set(11, 0);
      Calendar var3 = DateUtils.toCalendar(var1);
      var3.set(14, 999);
      var3.set(13, 59);
      var3.set(12, 59);
      var3.set(11, 23);
      long var4 = var3.getTimeInMillis() - var2.getTimeInMillis();
      return (int)Math.ceil(var4 / 8.64E7);
   }

   public static Date a(Date var0, long var1) {
      return var1 == Long.MIN_VALUE ? b(b(var0, Long.MAX_VALUE), 1L) : b(var0, -var1);
   }

   public static Date b(Date var0, long var1) {
      if (var1 == 0L) {
         return var0;
      } else {
         long var3 = addExact(i(var0), var1);
         return u(var3);
      }
   }

   public static Date t(long var0) {
      return new Date(var0 * 1000L);
   }

   public static Date a(Date var0, int var1) {
      int var2 = var0.getDay();
      return var2 == var1 ? var0 : b(var0, (long)(var1 - var2));
   }

   public static Date b(Date var0, int var1) {
      return var0.getDate() == var1 ? var0 : new Date(var0.getYear(), var0.getMonth(), var1);
   }

   public static Date c(Date var0, int var1) {
      int var2 = g(var0);
      if (var2 == var1) {
         return var0;
      } else {
         int var3 = var0.getYear();
         boolean var4 = isLeapYear(var3);
         if (var1 == 366 && !var4) {
            throw new IllegalArgumentException("Invalid date 'DayOfYear 366' as '" + var3 + "' is not a leap year");
         } else {
            int var5 = (var1 - 1) / 31 + 1;
            int var6 = var5 + o(var5, var4) - 1;
            if (var1 > var6) {
               var5++;
            }

            int var7 = var1 - p(var5, var4) + 1;
            return new Date(var3, var5, var7);
         }
      }
   }

   public static int e(Date var0) {
      switch (var0.getMonth()) {
         case 2:
            return isLeapYear(var0.getYear()) ? 29 : 28;
         case 3:
         case 5:
         case 7:
         case 8:
         case 10:
         default:
            return 31;
         case 4:
         case 6:
         case 9:
         case 11:
            return 30;
      }
   }

   public static int f(Date var0) {
      return isLeapYear(var0.getYear()) ? 366 : 365;
   }

   private static int o(int var0, boolean var1) {
      switch (var0) {
         case 2:
            return var1 ? 29 : 28;
         case 3:
         case 5:
         case 7:
         case 8:
         case 10:
         default:
            return 31;
         case 4:
         case 6:
         case 9:
         case 11:
            return 30;
      }
   }

   private static int g(Date var0) {
      return h(var0) + var0.getDate() - 1;
   }

   private static int h(Date var0) {
      int var1 = 1;

      for (int var2 = 1; var2 < var0.getMonth(); var2++) {
         var1 += e(var0);
      }

      return var1;
   }

   private static int p(int var0, boolean var1) {
      int var2 = 1;

      for (int var3 = 1; var3 < var0; var3++) {
         var2 += o(var0, var1);
      }

      return var2;
   }

   private static long i(Date var0) {
      long var1 = var0.getYear();
      long var3 = var0.getMonth();
      long var5 = 0L;
      var5 += 365L * var1;
      if (var1 >= 0L) {
         var5 += (var1 + 3L) / 4L - (var1 + 99L) / 100L + (var1 + 399L) / 400L;
      } else {
         var5 -= var1 / -4L - var1 / -100L + var1 / -400L;
      }

      var5 += (367L * var3 - 362L) / 12L;
      var5 += var0.getDate() - 1;
      if (var3 > 2L) {
         var5--;
         if (!isLeapYear(var0.getYear())) {
            var5--;
         }
      }

      return var5 - 719528L;
   }

   private static Date u(long var0) {
      long var2 = var0 + 719528L;
      var2 -= 60L;
      long var4 = 0L;
      if (var2 < 0L) {
         long var6 = (var2 + 1L) / 146097L - 1L;
         var4 = var6 * 400L;
         var2 += -var6 * 146097L;
      }

      long var15 = (400L * var2 + 591L) / 146097L;
      long var8 = var2 - (365L * var15 + var15 / 4L - var15 / 100L + var15 / 400L);
      if (var8 < 0L) {
         var15--;
         var8 = var2 - (365L * var15 + var15 / 4L - var15 / 100L + var15 / 400L);
      }

      var15 += var4;
      int var10 = (int)var8;
      int var11 = (var10 * 5 + 2) / 153;
      int var12 = (var11 + 2) % 12 + 1;
      int var13 = var10 - (var11 * 306 + 5) / 10 + 1;
      var15 += var11 / 10;
      if (var15 >= -999999999L && var15 <= 999999999L) {
         return new Date((int)var15, var12, var13);
      } else {
         throw new IllegalArgumentException("Invalid year : " + var15);
      }
   }

   private static boolean isLeapYear(long var0) {
      return (var0 & 3L) == 0L && (var0 % 100L != 0L || var0 % 400L == 0L);
   }

   private static long addExact(long var0, long var2) {
      long var4 = var0 + var2;
      if (((var0 ^ var4) & (var2 ^ var4)) < 0L) {
         throw new ArithmeticException("long overflow");
      } else {
         return var4;
      }
   }
}
