package net.badlion.a;
import mc.*;


import java.util.Map;

final class aMq implements aMo<aMx> {
   public aMx parse(String var1, net.badlion.a.aMb.a var2) throws Exception {
      return this.x(var1, var2);
   }
   private final aMo<Map<String, String>> cQi = aMp.b(aMp.cQr, aMp.cQr);

   public aMx x(String var1, aMb.a var2) throws Exception {
      return new aMx(this.cQi.parse("nbt.", var2));
   }
}
