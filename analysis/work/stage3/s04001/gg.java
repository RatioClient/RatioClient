package net.badlion.a;
import mc.*;

final class gg implements gc.b {
   @Override
   public int render(String var1, String var2, eh var3, gc.a var4) {
      int var5 = 0;
      if (var1 != null) {
         if (var3.jj().isEnabled()) {
            var5 += var4.a("(", var5, var3.jj());
         }

         var5 += var4.a(var1, var5, var3.jJ());
         if (var3.jj().isEnabled()) {
            var5 += var4.a(")", var5, var3.jj());
         }

         var5 += var4.a(" ", var5, var3.jj());
      }

      return var5 + var4.a(var2, var5, var3.jK());
   }

   @Override
   public String getText(String var1, String var2) {
      return "(" + var1 + ") " + var2;
   }
}
