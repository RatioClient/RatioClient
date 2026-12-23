package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class PU implements Um<V> {
   PU(PP var1) {
      this.aGD = var1;
   }

   @Override
   public String format(@Nullable V var1) {
      return var1 == null ? "" : var1.toString();
   }
}
