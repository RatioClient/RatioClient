package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class Dc implements Function<T, String> {
   public String apply(T var1) {
      return var1.toString();
   }
}
