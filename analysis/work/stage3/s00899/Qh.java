package net.badlion.a;
import mc.*;

import java.util.Objects;

public class Qh<V> extends Qg<V> {
   private final V[] values;
   private int valueIndex;

   public Qh(Qa var1, int var2, int var3, V[] var4, Um<V> var5, Ui<V> var6) {
      super(var1, var2, var3, var5, var6);
      this.values = (V[])var4;
   }

   public void cC(int var1) {
      this.valueIndex = Math.min(this.values.length - 1, Math.max(0, var1));
      super.bT((float)this.valueIndex / (this.values.length - 1));
   }

   @Override
   public void u(V var1) {
      if (var1 != null) {
         for (int var2 = 0; var2 < this.values.length; var2++) {
            if (Objects.equals(this.values[var2], var1)) {
               this.cC(var2);
               break;
            }
         }
      }
   }

   @Override
   public V TP() {
      return this.values[this.valueIndex];
   }

   @Override
   public void bT(float var1) {
      super.bT(var1);
   }

   @Override
   protected void bS(float var1) {
      this.valueIndex = Math.round(var1 * (this.values.length - 1));
   }
}
