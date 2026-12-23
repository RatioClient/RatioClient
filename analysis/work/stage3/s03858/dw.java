package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public class dw {
   private final Map<String, Long> mP = new HashMap<>();

   public void b(String var1, long var2) {
      this.mP.merge(var1, var2, Long::sum);
   }

   public void c(String var1, long var2) {
      this.mP.merge(var1, -var2, Long::sum);
   }

   public Map<String, Long> gw() {
      Runtime var1 = Runtime.getRuntime();
      this.mP.put("heap", var1.totalMemory() - var1.freeMemory());
      return this.mP;
   }
}
