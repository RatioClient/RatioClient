package net.badlion.a;
import mc.*;

public class aNc implements aNe {
   @Override
   public void a(int var1, aMW var2) {
      String var3 = var2.cRW[0];
      String var4 = var2.cRW[1];
      if ("undef".equals(var3)) {
         var2.cRZ.remove(var4);
      } else {
         String var5 = var2.cRW.length == 2 ? null : var2.cRW[2];
         if (var5 != null) {
            try {
               Float.parseFloat(var5);
            } catch (Exception var7) {
               var5 = null;
            }
         }

         if (var5 != null) {
            var5 = var5.replace("(", "").replace(")", "");
         }

         var2.cRZ.put(var4, var5);
      }
   }
}
