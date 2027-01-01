package net.badlion.a;
import mc.*;


import net.badlion.clientcommon.util.Pair;

final class aMn implements aMo<aMm> {
   public aMm parse(String var1, net.badlion.a.aMb.a var2) throws Exception {
      return this.n(var1, var2);
   }
   public aMm n(String var1, aMb.a var2) throws Exception {
      aMm var3 = new aMm();

      for (String var5 : aMp.a(aMp.cQr).parse(var1, var2)) {
         boolean var6 = false;
         if (var5.contains("%")) {
            var5 = var5.replace("%", "");
            var6 = true;
         }

         aMj var7 = aMj.cNx.parse(var5, var2);
         aMm.a(var3).add(Pair.of(var7, var6));
      }

      return var3;
   }
}
