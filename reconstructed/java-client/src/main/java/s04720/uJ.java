package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class uJ implements Function<uT.a, String> {
   public String apply(net.badlion.a.uT.a var1) {
      return this.c(var1);
   }
   private final uB Pq;
   uJ(uB var1) {
      this.Pq = var1;
   }

   public String c(uT.a var1) {
      return var1.getNiceName();
   }
}
