package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class vi implements Function<uT.a, String> {
   public String apply(net.badlion.a.uT.a var1) {
      return this.c(var1);
   }
   private final uT PZ;
   vi(uT var1) {
      this.PZ = var1;
   }

   public String c(uT.a var1) {
      return var1.getNiceName();
   }
}
