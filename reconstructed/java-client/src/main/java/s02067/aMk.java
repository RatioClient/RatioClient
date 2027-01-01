package net.badlion.a;
import mc.*;


import net.badlion.clientcommon.util.Pair;

final class aMk implements aMo<aMj> {
   public aMj parse(String var1, net.badlion.a.aMb.a var2) throws Exception {
      return this.m(var1, var2);
   }
   public aMj m(String var1, aMb.a var2)  throws Exception {
      aMj var3 = new aMj();

      for (String var7 : var1.split(", +|, |,|\\s+")) {
         String[] var8 = aMj.wG().matcher(var7).replaceAll("$1&$2").split("&");
         if (var8.length == 2) {
            String var9 = var8[0];
            var9 = net.badlion.clientcommon.util.cm.a(var9, '(');
            var9 = net.badlion.clientcommon.util.cm.a(var9, ')');
            String var10 = var8[1];
            var10 = net.badlion.clientcommon.util.cm.a(var10, '(');
            var10 = net.badlion.clientcommon.util.cm.a(var10, ')');
            int var11 = Integer.parseInt(var9);
            int var12 = Integer.parseInt(var10);
            var3.ranges.add(Pair.of(var11, var12));
         } else {
            var7 = net.badlion.clientcommon.util.cm.a(var7, '(');
            var7 = net.badlion.clientcommon.util.cm.a(var7, ')');
            if (var7.endsWith("-")) {
               var7 = var7.substring(0, var7.length() - 1);
               int var18 = Integer.parseInt(var7);
               var3.ranges.add(Pair.of(var18, Integer.MAX_VALUE));
            } else {
               int var19 = Integer.parseInt(var7);
               var3.ranges.add(Pair.of(var19, var19));
            }
         }
      }

      return var3;
   }
}
