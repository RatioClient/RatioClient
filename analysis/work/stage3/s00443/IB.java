package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

public class IB<V, T extends IB<V, ?>> extends zu<IB<V, T>> {
   private final Ah<?> alh;
   private final V[] values;
   private final Function<V, String> ali;
   private V YK;
   private net.badlion.clientcommon.util.cx<V> Ln;
   private int index;

   public IB(V var1, V[] var2) {
      this((V)var1, (V[])var2, null);
   }

   public IB(V var1, V[] var2, net.badlion.clientcommon.util.cx<V> var3) {
      this((V)var1, (V[])var2, var3, new IC());
   }

   public IB(V var1, V[] var2, net.badlion.clientcommon.util.cx<V> var3, Function<V, String> var4) {
      this.values = (V[])var2;
      this.ali = var4;
      this.YK = (V)var1;
      this.Ln = var3;
      this.index = this.k((V)var1);
      this.bT("lite-swipe")
         .d(
            new zu[]{
               new AC("lite-swipe", gP.uX).f(new ID(this)),
               ((Ab)new Ab().bT("lite-swipe-content-container"))
                  .d(new zu[]{this.alh = new Ah<Ah<?>>((String)var4.apply(var1)).bT("lite-swipe-content-text"), this.Gz()}),
               new AC("lite-swipe", gP.uY).f(new IE(this))
            }
         );
   }

   private zu<?> Gz() {
      zt var1 = new zt().bT("lite-swipe-index-anchor");

      for (int var2 = 0; var2 < this.values.length; var2++) {
         var1.y(((IH)((IH)new IH("").bT("lite-swipe-index-tab")).f(new IG(this, var2))).s(new IF(this, var2)));
      }

      return var1;
   }

   private void a(V var1, boolean var2) {
      this.YK = (V)var1;
      this.alh.ca((String)this.ali.apply(var1));
      if (this.Ln != null && var2) {
         this.Ln.update(this.YK);
      }
   }

   public int getIndex() {
      return this.index;
   }

   public T bt(int var1) {
      return this.j(var1, true);
   }

   public T j(int var1, boolean var2) {
      this.index = var1 % this.values.length;
      if (this.index < 0) {
         this.index = this.values.length + this.index;
      }

      this.a(this.values[this.index], var2);
      return (T)this;
   }

   public T GA() {
      return this.bt(this.index + 1);
   }

   public T GB() {
      return this.bt(this.index - 1);
   }

   public int k(V var1) {
      for (int var2 = 0; var2 < this.values.length; var2++) {
         if (var1.equals(this.values[var2])) {
            return var2;
         }
      }

      return -1;
   }

   public V GC() {
      return this.YK;
   }

   public T J(net.badlion.clientcommon.util.cx<V> var1) {
      this.Ln = var1;
      return (T)this;
   }

   public net.badlion.clientcommon.util.cx<V> Dw() {
      return this.Ln;
   }
}
