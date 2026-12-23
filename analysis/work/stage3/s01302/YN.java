package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.tuple.Pair;

public abstract class YN<T extends YN<T, V>, V> implements YM {
   protected final String name;
   protected final String description;
   private String fieldName = "";
   private boolean aSb;
   private net.badlion.clientcommon.util.cx<V> Fb;

   public YN(String var1, String var2) {
      this.name = var1;
      this.description = var2;
   }

   private YR aou() {
      return (YR)(db.eX() ? new YS() : new YY());
   }

   public YN(String var1) {
      this(var1, null);
   }

   public String getName() {
      return this.name;
   }

   public String getDescription() {
      return this.description;
   }

   public String getFieldName() {
      return this.fieldName;
   }

   public abstract zu<?> a(YR var1, Yq var2, float var3);

   public T aov() {
      this.aSb = true;
      return (T)this;
   }

   public T K(net.badlion.clientcommon.util.cx<V> var1) {
      this.Fb = var1;
      return (T)this;
   }

   public T ff(String var1) {
      this.fieldName = var1;
      return (T)this;
   }

   public boolean EG() {
      return this.aSb;
   }

   public net.badlion.clientcommon.util.cx<V> aow() {
      return this.Fb;
   }

   @Override
   public Pair<String, zu<?>> a(Yq var1, float var2) {
      return Pair.of(this.name, this.a(this.aou(), var1, var2));
   }
}
