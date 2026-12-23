package net.badlion.a;
import mc.*;

final class aMs implements aMo<aMr> {
   public aMr y(String var1, aMb.a var2) {
      aMr var3 = new aMr();

      for (String var5 : aMp.a(aMp.cQr).parse(var1, var2)) {
         String var6 = var5;
         aMj var7 = null;
         if (var5.contains(":")) {
            String[] var8 = var5.split(":");
            var6 = var8[0];
            var7 = aMj.cNx.parse(var5.substring(var6.length() + 1), var2);
         }

         aMr.a(var3).add(new aMr.a(UM.a.byName(var6), var7, null));
      }

      return var3;
   }
}
