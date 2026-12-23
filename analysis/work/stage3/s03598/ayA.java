package net.badlion.a;
import mc.*;

final class ayA implements ET {
   @Override
   public boolean a(CharSequence var1) {
      try {
         Double.parseDouble(var1.toString());
         return true;
      } catch (Exception var3) {
         return false;
      }
   }

   @Override
   public boolean g(char var1) {
      return var1 == '.' || var1 == '-' || var1 == '+' || Character.isDigit(var1);
   }
}
