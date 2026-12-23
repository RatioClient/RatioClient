package net.badlion.a;
import mc.*;

public final class EU implements ET {
   public static final ET afg = new EU(-2147483648L, 2147483647L);
   public static final ET afh = new EU(Long.MIN_VALUE, Long.MAX_VALUE);
   public static final ET afi = new EU(0L, 2147483647L);
   public static final ET afj = new EU(0L, Long.MAX_VALUE);
   private final long afk;
   private final long afl;

   private EU(long var1, long var3) {
      this.afk = var1;
      this.afl = var3;
   }

   @Override
   public boolean a(CharSequence var1) {
      try {
         long var2 = Long.parseLong(var1.toString());
         return this.afk <= var2 && var2 <= this.afl;
      } catch (NumberFormatException var4) {
         return false;
      }
   }

   @Override
   public boolean g(char var1) {
      return '0' <= var1 && var1 <= '9' || this.afl < 0L && var1 == '-';
   }
}
