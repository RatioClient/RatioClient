package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class IC implements Function<V, String> {
   public String apply(V var1) {
      return var1.toString();
   }
}
