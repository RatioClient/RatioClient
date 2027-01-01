package net.badlion.a;
import mc.*;


import java.util.Map;

final class aNo implements aMo<aNn> {
   public aNn parse(String var1, net.badlion.a.aMb.a var2) throws Exception {
      return this.F(var1, var2);
   }
   public aNn F(String var1, aMb.a var2)  throws Exception {
      Map var3 = var2.getProperties();
      aNn var4 = new aNn();
      boolean var5 = false;

      for (String var7 : (Iterable<String>) var3.keySet()) {
         if ("sliders".equals(var7)) {
            var5 = true;
            var4.cSX.addAll(aMp.a(aMp.cQr).parse((String)var3.get(var7), var2));
         } else if (var7.startsWith("profile.")) {
            var5 = true;
            String[] var8 = var7.split("\\.");
            String var9 = var8[1];
            var4.cSY.put(var9, aMp.a(aNp.cNx).parse((String)var3.get(var7), var2));
         } else if (var7.equals("screen")) {
            var5 = true;
            var4.cSV.Ea.addAll(aMp.a(aNs.cNx).parse((String)var3.get(var7), var2));
         } else if (var7.equals("screen.columns")) {
            var5 = true;
            var4.cSV.cTa = Integer.parseInt((String)var3.get(var7));
         } else if (var7.startsWith("screen.")) {
            var5 = true;
            String var11 = var7.substring(var7.indexOf(".") + 1);
            boolean var12 = false;
            if (var7.endsWith("columns")) {
               var11 = var11.substring(0, var11.indexOf("."));
               var12 = true;
            }

            aNr var10 = var4.cSW.get(var11);
            if (var10 == null) {
               var4.cSW.put(var11, var10 = new aNr(var11));
            }

            if (var12) {
               var10.cTa = Integer.parseInt((String)var3.get(var7));
            } else {
               var10.Ea.addAll(aMp.a(aNs.cNx).parse((String)var3.get(var7), var2));
            }
         }
      }

      return !var5 ? null : var4;
   }
}
