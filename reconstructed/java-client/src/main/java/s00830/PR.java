package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class PR<V> implements Um<V> {
   private final PP aGD;
   private final String aGE;
   PR(PP var1, String var2) {
      this.aGD = var1;
      this.aGE = var2;
   }

   @Override
   public String format(@Nullable V var1) {
      return var1 == null ? this.aGE : this.aGE + var1;
   }
}
