package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class pv implements Function<VJ.b, String> {
   public String apply(net.badlion.a.VJ.b var1) {
      return this.b(var1);
   }
   private final net.badlion.a.pr Ki;
   pv(net.badlion.a.pr var1) {
      this.Ki = var1;
   }

   public String b(VJ.b var1) {
      return var1.getMessage();
   }
}
