package net.badlion.a;
import mc.*;

public final class EO implements ET {
   public static final ET aff = new EO();

   private EO() {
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
      return var1 != 167 && var1 >= ' ' && var1 != 127;
   }
}
