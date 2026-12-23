package net.badlion.clientcommon.util;
import mc.*;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public final class m {
   public static boolean l(Date var0) {
      Calendar var1 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
      int var2 = var1.get(1);
      int var3 = var1.get(2);
      int var4 = var1.get(5);
      var1.clear();
      var1.set(var2, var3, var4);
      return var0.after(var1.getTime());
   }

   public static boolean bAi() {
      Calendar var0 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
      int var1 = var0.get(1);
      var0.clear();
      var0.set(var1, 11, 1);
      Date var2 = var0.getTime();
      var0.clear();
      var0.set(var1, 11, 25);
      Date var3 = var0.getTime();
      Date var4 = new Date();
      return var4.after(var2) && var4.before(var3);
   }
}
