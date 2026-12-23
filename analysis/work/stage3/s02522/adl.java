package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

@aBN
public class adl extends adj {
   private final transient Map<String, net.badlion.a.adm> statsMessageCache = new ConcurrentHashMap<>();
   private adn statsType;
   private List<adh> hoverMessages;

   public adl() {
   }

   public adl(Pattern var1, acz var2, adn var3) {
      super(var1, var2);
      this.statsType = var3;
   }

   public net.badlion.a.adm fA(String var1) {
      if (this.statsMessageCache.containsKey(var1)) {
         return this.statsMessageCache.get(var1);
      } else {
         net.badlion.a.adm var2 = new net.badlion.a.adm(this.pattern, var1, this.statsType);
         this.statsMessageCache.put(var1, var2);
         return var2;
      }
   }

   public void a(String var1, adF var2) {
      if (var1 != null && this.hoverMessages != null) {
         String[] var3 = var1.split("\n");
         ArrayList var4 = new ArrayList(var3.length);

         for (String var8 : var3) {
            var4.add(var8.trim());
         }

         for (String var11 : var4) {
            for (adh var13 : this.hoverMessages) {
               adi var9 = var13.fy(var11);
               if (var9.matches()) {
                  var9.c(var2);
               }
            }
         }
      }
   }
}
