package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

@aBN
public class adj {
   private final transient Map<String, adk> messageCache = new ConcurrentHashMap<>();
   protected Pattern pattern;
   private acz hideFor;

   public adj() {
   }

   public adj(Pattern var1) {
      this(var1, acz.HIDDEN);
   }

   public adj(Pattern var1, acz var2) {
      this.pattern = var1;
      this.hideFor = var2;
   }

   public Pattern getPattern() {
      return this.pattern;
   }

   public adk fz(String var1) {
      if (this.messageCache.containsKey(var1)) {
         return this.messageCache.get(var1);
      } else {
         adk var2 = new adk(this.pattern, var1);
         this.messageCache.put(var1, var2);
         return var2;
      }
   }

   public boolean c(acz var1) {
      return this.hideFor.compareTo(var1) <= 0;
   }
}
