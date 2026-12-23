package net.badlion.a;
import mc.*;

final class aMw implements aMo<aMv> {
   public aMv A(String var1, aMb.a var2) {
      aMv var3 = new aMv();

      for (String var5 : aMp.a(aMp.cQr).parse(var1, var2)) {
         String[] var6 = var5.split(":");
         if (var6.length == 1) {
            var3.names.add(var6[0]);
         } else {
            var3.names.add(var6[1]);
         }
      }

      return var3;
   }
}
