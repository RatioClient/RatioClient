package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class PQ<V> implements Um<V> {
   private final PP aGD;
   PQ(PP var1) {
      this.aGD = var1;
   }

   @Override
   public String format(@Nullable V var1) {
      return var1 == null ? "" : var1.toString();
   }
}
