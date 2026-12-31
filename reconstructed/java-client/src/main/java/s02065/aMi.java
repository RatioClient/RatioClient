package net.badlion.a;
import mc.*;


final class aMi implements aMo<aMh> {
   public aMh parse(String var1, net.badlion.a.aMb.a var2) throws Exception {
      return this.l(var1, var2);
   }
   public aMh l(String var1, aMb.a var2) throws Exception {
      aMh var3 = new aMh();

      for (String var5 : aMp.a(aMp.cQr).parse(var1, var2)) {
         aMh.a(var3).add(new aMh.a(UK.a.byName(var5), null));
      }

      return var3;
   }
}
