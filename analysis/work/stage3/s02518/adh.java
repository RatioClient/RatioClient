package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

@aBN
public class adh extends adj {
   private final transient Map<String, adi> hoverMessageCache = new ConcurrentHashMap<>();
   private adn statsType;

   public adh() {
   }

   public adh(Pattern var1, adn var2) {
      super(var1);
      this.statsType = var2;
   }

   public adi fy(String var1) {
      if (this.hoverMessageCache.containsKey(var1)) {
         return this.hoverMessageCache.get(var1);
      } else {
         adi var2 = new adi(this.pattern, var1, this.statsType);
         this.hoverMessageCache.put(var1, var2);
         return var2;
      }
   }
}
