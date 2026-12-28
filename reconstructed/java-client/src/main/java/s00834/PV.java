package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class PV<V> implements Um<V> {
   private final PP aGD;
   private final String aGE;
   private final Object[] aGF;
   PV(PP var1, Object[] var2, String var3) {
      this.aGD = var1;
      this.aGF = var2;
      this.aGE = var3;
   }

   @Override
   public String format(@Nullable V var1) {
      return this.aGF != null && this.aGF.length != 0 && var1 != null ? this.aGE + var1 : this.aGE;
   }
}
