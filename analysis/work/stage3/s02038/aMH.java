package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import net.badlion.clientcommon.util.Pair;

class aMH implements net.badlion.clientcommon.util.co<Map<Integer, aMj>> {
   aMH(aMF var1) {
      this.cRj = var1;
   }

   public Map<Integer, aMj> get() {
      Map var1 = (Map)aMF.a(this.cRj).get();
      Map var2 = (Map)aMF.b(this.cRj).get();
      if (var1 != null && !var1.isEmpty() && var2 != null && !var2.isEmpty()) {
         HashMap var3 = new HashMap();

         for (Integer var5 : var1.keySet()) {
            Integer var6 = (Integer)var1.get(var5);
            Integer var7 = (Integer)var2.get(var5);
            if (var6 != null && var7 != null) {
               aMj var8 = (aMj)var3.get(var5);
               if (var8 == null) {
                  var3.put(var5, new aMj(var6, var7));
               } else {
                  var8.ranges.add(Pair.of(var6, var7));
               }
            }
         }

         return var3.isEmpty() ? null : var3;
      } else {
         return null;
      }
   }
}
