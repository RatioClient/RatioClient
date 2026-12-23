package net.badlion.a;
import mc.*;

import java.util.EnumSet;
import java.util.Set;

public class aNz {
   private final Set<aNy> cTi = EnumSet.noneOf(aNy.class);

   public boolean a(aNy var1) {
      return this.cTi.contains(var1);
   }

   public void b(aNy var1) {
      this.cTi.add(var1);
   }

   public void c(aNy var1) {
      this.cTi.remove(var1);
   }

   public void clear() {
      this.cTi.clear();
   }
}
