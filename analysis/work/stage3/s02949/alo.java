package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class alo<V> extends YN<alo<V>, V> {
   private static final Map<String, MutableBoolean> buS = new HashMap<>();
   private final List<YM> elements;
   private final YN buT;
   private final String label;
   private final Runnable buP;
   private MutableBoolean buN;

   public alo(String var1, String var2, Runnable var3) {
      this(var1, var2, var3, null);
   }

   public alo(String var1, String var2, Runnable var3, String var4) {
      this(var1, buS.computeIfAbsent(var2, var0 -> new MutableBoolean()), var3, var4);
   }

   public alo(String var1, MutableBoolean var2, Runnable var3) {
      this(var1, var2, var3, null);
   }

   public alo(String var1, MutableBoolean var2, Runnable var3, String var4) {
      super(var1, var4);
      this.buT = null;
      this.label = var1;
      this.buN = var2;
      this.elements = new ArrayList<>();
      this.buP = var3;
   }

   public alo(YN var1, String var2, Runnable var3) {
      this(var1, buS.computeIfAbsent(var2, var0 -> new MutableBoolean()), var3);
   }

   public alo(YN var1, MutableBoolean var2, Runnable var3) {
      super(var1.getName(), var1.getDescription());
      this.buT = var1;
      this.label = null;
      this.buN = var2;
      this.elements = new ArrayList<>();
      this.buP = var3;
   }

   @Override
   public zu<?> a(YR var1, Yq var2, float var3) {
      ArrayList var4 = new ArrayList();
      float var5;
      if (db.getInstance().fu().hl() == nd.CENTER) {
         var3 -= 16.0F;
         var5 = var3 - 16.0F;
      } else {
         var3 -= 12.0F;
         var5 = var3 - 12.0F;
      }

      for (YM var7 : this.elements) {
         var4.add(var7.a(var2, var3));
      }

      FH var9;
      if (this.buT != null) {
         var9 = (FH)this.buT.a(var1, var2, var3 - (this.buN == null ? 0 : 35));
      } else {
         var9 = new FH(var3 - (this.buN == null ? 0 : 35), this.label, new zt());
      }

      return new net.badlion.a.aln(var5, var9, this.buN, this.buP, var4);
   }

   public alo<V> b(YN<?, ?> var1) {
      if (var1 != null) {
         this.elements.add(var1);
      }

      return this;
   }

   public alo<V> hC(String var1) {
      this.elements.add(new YQ.c(var1));
      return this;
   }

   public alo<V> b(boolean var1, String var2, At.a var3) {
      return var1 ? this.c(var2, var3) : this;
   }

   public alo<V> c(String var1, At.a var2) {
      this.elements.add(new YQ.a(var1, var2));
      return this;
   }

   public alo<V> b(boolean var1, String var2, String var3, At.a var4) {
      return var1 ? this.c(var2, var3, var4) : this;
   }

   public alo<V> c(String var1, String var2, At.a var3) {
      this.elements.add(new YQ.a(var1, var2, var3));
      return this;
   }

   public alo<V> b(boolean var1, String var2, String var3, At.a var4, boolean var5) {
      return var1 ? this.b(var2, var3, var4, var5) : this;
   }

   public alo<V> b(String var1, String var2, At.a var3, boolean var4) {
      this.elements.add(new YQ.a(var1, var2, var3, var4));
      return this;
   }

   public alo<V> b(boolean var1, YN<?, ?>... var2) {
      return var1 ? this.b(var2) : this;
   }

   public alo<V> b(YN<?, ?>... var1) {
      for (YN var5 : var1) {
         if (var5 != null) {
            this.elements.add(var5);
         }
      }

      return this;
   }

   public alo<V> ae(List<YN<?, ?>> var1) {
      for (YN var3 : var1) {
         if (var3 != null) {
            this.elements.add(var3);
         }
      }

      return this;
   }

   @Deprecated
   public alo<V> a(boolean var1, String var2, zu<?> var3) {
      return var1 ? this.c(var2, var3) : this;
   }

   @Deprecated
   public alo<V> c(String var1, zu<?> var2) {
      this.elements.add(new YQ.d(var1, var2));
      return this;
   }

   @Deprecated
   public alo<V> L(zu<?> var1) {
      this.c("", var1);
      return this;
   }
}
