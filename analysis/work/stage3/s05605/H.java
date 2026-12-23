package net.badlion.clientcommon.util;
import mc.*;

import java.util.Arrays;

public abstract class H<V> {
   private V[] values;
   private int position;

   public H(int var1) {
      Object[] var2 = new Object[var1];

      while (var1-- != 0) {
         var2[var1] = this.bAI();
      }

      this.values = (V[])var2;
   }

   public H() {
      this(256);
   }

   public final V bAH() {
      Object[] var1 = this.values;
      int var2 = this.position++;
      if (var1.length == var2) {
         this.values = (V[])(var1 = Arrays.copyOf(var1, var2 + 16));
      }

      Object var3 = var1[var2];
      if (var3 == null) {
         var1[var2] = var3 = this.bAI();
      }

      return (V)var3;
   }

   public final void reset() {
      this.position = 0;
   }

   protected abstract V bAI();
}
