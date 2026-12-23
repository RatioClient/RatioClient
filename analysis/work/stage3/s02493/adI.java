package net.badlion.a;
import mc.*;

public class adI {
   public static void f(String var0, String var1, String var2) {
      f(g(var0, var1, var2));
   }

   public static void f(Xl var0) {
      UP var1 = db.minecraft.UP();
      db.minecraft.q(new adJ(var1, var0));
   }

   private static Xl g(String var0, String var1, String var2) {
      Xl var3 = net.badlion.clientcommon.util.ab.mp(var0);
      Xu var4 = var3.ajw();
      if (var1 != null && !var1.isEmpty()) {
         var4 = var4.c(UV.a.OPEN_URL, var1);
      }

      if (var2 != null && !var2.isEmpty()) {
         var4 = var4.c(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mp(var2));
      }

      var3.c(var4);
      return var3;
   }
}
