package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

final class aMG implements Function<Map<Integer, Set<String>>, Map<Integer, Set<String>>> {
   public Map<Integer, Set<String>> apply(Map<Integer, Set<String>> var1) {
      for (Integer var3 : var1.keySet()) {
         Set var4 = (Set)var1.get(var3);
         HashSet var5 = new HashSet();

         for (String var7 : var4) {
            StringBuilder var8 = new StringBuilder();

            for (char var12 : var7.toCharArray()) {
               if (var8.length() != 0 && Character.isUpperCase(var12)) {
                  var8.append("_");
               }

               var8.append(Character.toLowerCase(var12));
            }

            var5.add(var8.toString());
         }

         var1.put(var3, var5);
      }

      return var1;
   }
}
