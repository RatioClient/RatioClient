package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class Hg implements Function<String, String> {
   public String apply(String var1) {
      return var1.isEmpty() ? LC.b("Default") : var1;
   }
}
