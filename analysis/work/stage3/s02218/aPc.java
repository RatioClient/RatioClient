package net.badlion.a;
import mc.*;

import com.google.common.base.Predicate;
import java.util.Collection;

public class aPc implements Vx {
   private final bni cUQ;

   public aPc(bni var1) {
      this.cUQ = var1;
   }

   @Override
   public WI o(WJ var1) {
      try {
         return new aQk(this.cUQ.a(((aQl)var1).getResourceLocation()));
      } catch (Exception var3) {
         return null;
      }
   }

   @Override
   public Collection<WJ> a(String var1, Predicate<String> var2) {
      return null;
   }
}
