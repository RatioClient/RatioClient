package net.badlion.a;
import mc.*;

import java.util.List;
import org.apache.commons.lang3.mutable.MutableInt;

public class eG {
   public static net.badlion.clientcommon.util.cl a(net.badlion.clientcommon.util.cl var0, MutableInt var1) {
      int var2 = var1.intValue() + 1;
      String var3 = var0.input;
      int var4 = var3.indexOf(32, var2);
      if (var4 == -1) {
         var4 = var3.length();
      }

      var1.setValue(var4);
      var0.startIndex = var2;
      var0.endIndex = var4;
      return var0;
   }

   public static String a(String var0, MutableInt var1) {
      int var2 = var1.intValue() + 1;
      int var3 = var0.indexOf(32, var2);
      if (var3 == -1) {
         var1.setValue(var0.length());
         return var0.substring(var2);
      } else {
         var1.setValue(var3);
         return var0.substring(var2, var3);
      }
   }

   public static void a(String var0, List<net.badlion.clientcommon.util.cl> var1) {
      int var2 = 0;

      int var3;
      while ((var3 = var0.indexOf(32, var2)) != -1) {
         var1.add(new net.badlion.clientcommon.util.cl(var0, var2, var3));
         var2 = var3 + 1;
      }

      var1.add(new net.badlion.clientcommon.util.cl(var0, var2, var0.length()));
   }
}
