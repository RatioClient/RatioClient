package net.badlion.a;
import mc.*;

public final class ES implements ET {
   public static final ET aff = new ES();

   private ES() {
   }

   @Override
   public boolean a(CharSequence var1) {
      for (int var2 = 0; var2 < var1.length(); var2++) {
         if (!this.g(var1.charAt(var2))) {
            return false;
         }
      }

      return true;
   }

   @Override
   public boolean g(char var1) {
      return '0' <= var1 && var1 <= '9' || 'a' <= var1 && var1 <= 'f' || 'A' <= var1 && var1 <= 'F';
   }
}
