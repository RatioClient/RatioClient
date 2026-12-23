package net.badlion.a;
import mc.*;

public class bY {
   private bY() {
   }

   public static <T extends Comparable<T>> amo<T> a(alz var0, String var1) {
      for (amo var3 : var0.a()) {
         if (var3.a().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public static <T> T b(alz var0, String var1) {
      amo var2 = a(var0, var1);
      if (var2 == null) {
         throw new IllegalArgumentException(var1 + " does not exist in " + var0);
      } else {
         return (T)var0.b(var2);
      }
   }

   public static boolean a(alz var0, alz var1) {
      if (var0 == var1) {
         return true;
      } else {
         afh var2 = var0.c();
         afh var3 = var1.c();
         return var2 == var3 && var2.c(var0) == var3.c(var1);
      }
   }
}
