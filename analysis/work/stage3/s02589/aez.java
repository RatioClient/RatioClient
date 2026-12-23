package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class aez {
   private final Map<adV, aey> map = new HashMap<>();
   private final List<adV> aZE = new ArrayList<>();
   private boolean aZF;

   public void eO(boolean var1) {
      this.map.values().forEach(var1x -> var1x.eO(var1));
   }

   public void eP(boolean var1) {
      this.aZF = var1;
   }

   public boolean auJ() {
      return this.aZF;
   }

   public aey c(adV var1) {
      return this.map.computeIfAbsent(var1, aey::new);
   }

   public void a(int var1, aev var2) {
      this.map.values().forEach(var2x -> var2x.a(var1, var2));
   }

   public void b(int var1, aev var2) {
      this.map.values().forEach(var2x -> var2x.b(var1, var2));
   }

   public void avu() {
      for (aey var2 : this.map.values()) {
         if (!var2.avt()) {
            this.aZE.add(var2.auV());
         } else {
            var2.avu();
         }
      }

      this.aZE.forEach(var1 -> this.map.remove(var1).delete());
      this.aZE.clear();
   }

   public void delete() {
      this.map.values().forEach(aey::delete);
      this.map.clear();
   }
}
