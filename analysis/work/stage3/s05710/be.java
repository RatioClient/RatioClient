package net.badlion.clientcommon.util;
import mc.*;

import java.util.List;

public class be {
   public static <T> T d(List<T> var0, int var1) {
      int var2 = var0.size();
      Object var3 = var0.get(var1);
      var0.set(var1, var0.get(var2 - 1));
      var0.remove(var2 - 1);
      return (T)var3;
   }

   public static <T> void a(List<T> var0, int var1, int var2, T var3) {
      if (var2 == 0) {
         var0.set(var1, var3);
      } else {
         var0.add(var1 + var2, var3);
      }
   }
}
