package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class Ze<V> extends YN<Ze<V>, V> {
   private final V[] values;
   private final net.badlion.clientcommon.util.cx<V> Ln;
   private final Function<V, String> ali;
   private final V aFB;
   private MutableBoolean aSn;
   private boolean aSo = false;
   private Float aSp = null;

   public Ze(String var1, V var2, V[] var3, net.badlion.clientcommon.util.cx<V> var4) {
      this(var1, (V)var2, (V[])var3, var4, new Zf());
   }

   public Ze(String var1, V var2, V[] var3, net.badlion.clientcommon.util.cx<V> var4, String var5) {
      this(var1, (V)var2, (V[])var3, var4, new Zg(), var5);
   }

   public Ze(String var1, V var2, V[] var3, net.badlion.clientcommon.util.cx<V> var4, Function<V, String> var5) {
      this(var1, (V)var2, (V[])var3, var4, var5, null);
   }

   public Ze(String var1, V var2, V[] var3, net.badlion.clientcommon.util.cx<V> var4, Function<V, String> var5, String var6) {
      super(var1, var6);
      this.values = (V[])var3;
      this.Ln = var4;
      this.aFB = (V)var2;
      this.ali = var5;
   }

   public Function<V, String> aoB() {
      return this.ali;
   }

   public net.badlion.clientcommon.util.cx<V> Dw() {
      return this.Ln;
   }

   public V TK() {
      return this.aFB;
   }

   public V[] getValues() {
      return this.values;
   }

   @Override
   public zu<FH> a(YR var1, Yq var2, float var3) {
      return var1.a(this, var2, var3);
   }

   public Ze<V> N(MutableBoolean var1) {
      this.aSn = var1;
      return this;
   }

   public MutableBoolean aoC() {
      return this.aSn;
   }

   public Ze<V> aoD() {
      this.aSo = true;
      return this;
   }

   public boolean aoE() {
      return this.aSo;
   }

   public Float aoF() {
      return this.aSp;
   }

   public Ze<V> cE(float var1) {
      this.aSp = var1;
      return this;
   }
}
