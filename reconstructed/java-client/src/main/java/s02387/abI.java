package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class abI implements Function<abF.b, String> {
   public String apply(net.badlion.a.abF.b var1) {
      return this.b(var1);
   }
   private final abF aUX;
   abI(abF var1) {
      this.aUX = var1;
   }

   public String b(abF.b var1) {
      return abF.b.access$100(var1);
   }
}
