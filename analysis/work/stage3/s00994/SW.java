package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class SW implements Um<V> {
   SW(ST var1, Um var2, String var3) {
      this.aJC = var1;
      this.aJF = var2;
      this.aJE = var3;
   }

   @Override
   public String format(@Nullable V var1) {
      return this.aJF != null ? this.aJF.format(var1) : this.aJE.toString() + ": " + var1;
   }
}
