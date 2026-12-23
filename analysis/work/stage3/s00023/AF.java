package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class AF implements Function<K, String> {
   public String apply(K var1) {
      return var1.toString();
   }
}
