package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public class aAe {
   private final Map<String, aAd> cpN = new HashMap<>();

   public aAd lp(String var1) {
      aAd var2 = this.cpN.get(var1);
      if (var2 == null) {
         this.cpN.put(var1, var2 = new aAd());
      }

      return var2;
   }

   public void reset() {
      this.cpN.clear();
   }

   public Map<String, aAd> boR() {
      return this.cpN;
   }
}
