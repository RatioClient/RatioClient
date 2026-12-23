package net.badlion.clientcommon.util;
import mc.*;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Period;
import java.util.Date;
import java.util.Locale;
import net.badlion.a.LC;
import org.apache.commons.lang3.time.DateUtils;

public class ct {
   private static final long cJq = 60000L;
   private static final long cJr = 3600000L;
   private static final long cJs = 86400000L;
   private static final long cJt = 604800000L;
   private static final long cJu = 2629670400L;
   private static final long cJv = 31556044800L;
   private static final SimpleDateFormat cJw = new SimpleDateFormat("HH:mm");
   private static final SimpleDateFormat cJx = new SimpleDateFormat("hh:mm a");
   private static final SimpleDateFormat aWj = new SimpleDateFormat();

   public static String aO(long var0) {
      if (var0 >= 31556044800L) {
         long var9 = var0 / 31556044800L;
         return var9 > 1L ? LC.b("{0} years", var9) : LC.b("1 year");
      } else if (var0 >= 2629670400L) {
         long var8 = var0 / 2629670400L;
         return var8 > 1L ? LC.b("{0} months", var8) : LC.b("1 month");
      } else if (var0 >= 604800000L) {
         long var7 = var0 / 604800000L;
         return var7 != 1L ? LC.b("{0} weeks", var7) : LC.b("1 week");
      } else if (var0 >= 86400000L) {
         long var6 = var0 / 86400000L;
         return var6 != 1L ? LC.b("{0} days", var6) : LC.b("1 day");
      } else if (var0 >= 3600000L) {
         long var5 = var0 / 3600000L;
         return var5 != 1L ? LC.b("{0} hours", var5) : LC.b("1 hour");
      } else if (var0 >= 60000L) {
         long var4 = var0 / 60000L;
         return var4 != 1L ? LC.b("{0} minutes", var4) : LC.b("1 minute");
      } else if (var0 >= 1000L) {
         long var2 = var0 / 1000L;
         return var2 != 1L ? LC.b("{0} seconds", var2) : LC.b("1 second");
      } else {
         return LC.b("1 second");
      }
   }

   public static String aP(long var0) {
      Locale var2 = new Locale(System.getProperty("user.language"), System.getProperty("user.country"));
      DateFormat var3 = DateFormat.getTimeInstance(1, var2);
      SimpleDateFormat var4 = cJx;
      if (var3 instanceof SimpleDateFormat) {
         SimpleDateFormat var5 = (SimpleDateFormat)var3;
         String var6 = var5.toPattern();
         if (var6.indexOf(72) >= 0) {
            var4 = cJw;
         }
      }

      Date var7 = new Date(var0);
      if (DateUtils.isSameDay(var7, new Date())) {
         return LC.b("Today at {0}", var4.format(var7));
      } else {
         return DateUtils.isSameDay(var7, new Date(System.currentTimeMillis() - 86400000L)) ? LC.b("Yesterday at {0}", var4.format(var7)) : aWj.format(var7);
      }
   }

   public static String formatTime(long var0) {
      return a(var0, true);
   }

   public static String a(long var0, boolean var2) {
      if (var0 == 0L) {
         return "N/A";
      } else {
         var0 /= 1000L;
         long var3 = var0 / 86400L;
         long var5 = var0 / 3600L % 24L;
         long var7 = var0 / 60L % 60L;
         long var9 = var0 % 60L;
         StringBuilder var11 = new StringBuilder();
         boolean var12 = true;
         if (var3 > 0L) {
            var12 = false;
            var11.append(var3).append("d");
         }

         if (var5 > 0L) {
            if (!var12 && var2) {
               var11.append(' ');
            }

            var12 = false;
            var11.append(var5).append("h");
         }

         if (var7 > 0L) {
            if (!var12 && var2) {
               var11.append(' ');
            }

            var12 = false;
            var11.append(var7).append("m");
         }

         if (!var12 && var2) {
            var11.append(' ');
         }

         var11.append(var9).append("s");
         return var11.toString();
      }
   }

   public static String a(Period var0) {
      int var1 = var0.getYears();
      int var2 = var0.getMonths();
      int var3 = var0.getDays();
      StringBuilder var4 = new StringBuilder();
      if (var1 > 0) {
         var4.append(var1 > 1 ? LC.b("{0} years", var1) : LC.b("{0} year", var1));
      }

      if (var2 > 0) {
         if (var4.length() > 0) {
            var4.append(", ");
         }

         var4.append(var2 > 1 ? LC.b("{0} months", var2) : LC.b("{0} month", var2));
      }

      if (var3 > 0) {
         if (var4.length() > 0) {
            var4.append(", ");
         }

         var4.append(var3 > 1 ? LC.b("{0} days", var3) : LC.b("{0} day", var3));
      }

      if (var1 == 0 && var2 == 0 && var3 == 0) {
         var4.append(LC.b("Less than a day"));
      }

      return var4.toString();
   }
}
