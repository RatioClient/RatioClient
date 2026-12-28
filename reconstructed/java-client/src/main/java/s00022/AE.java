package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

public class AE<K, T extends AE<?, ?>> extends AC<T> {
   static void a(AE var0, int var1, int var2) {
      var0.T(var1, var2);
   }

   static net.badlion.clientcommon.util.cx a(AE var0) {
      return var0.Pk;
   }

   private final K[] values;
   private final net.badlion.clientcommon.util.cx<K> Pk;
   private final Function<K, String> YD;
   private HJ Dw;
   private long PP = -1L;
   private boolean YE = false;

   public AE(String var1, K[] var2, net.badlion.clientcommon.util.cx<K> var3) {
      this("", var1, (K[])var2, var3);
   }

   public AE(gN var1, K[] var2, net.badlion.clientcommon.util.cx<K> var3) {
      this(var1.nz(), (K[])var2, var3);
   }

   public AE(String var1, String var2, K[] var3, net.badlion.clientcommon.util.cx<K> var4) {
      this(var1, var2, (K[])var3, var4, new AF());
   }

   public AE(String var1, gN var2, K[] var3, net.badlion.clientcommon.util.cx<K> var4) {
      this(var1, var2.nz(), (K[])var3, var4);
   }

   public AE(String var1, K[] var2, net.badlion.clientcommon.util.cx<K> var3, Function<K, String> var4) {
      this("", var1, (K[])var2, var3, var4);
   }

   public AE(gN var1, K[] var2, net.badlion.clientcommon.util.cx<K> var3, Function<K, String> var4) {
      this(var1.nz(), (K[])var2, var3, var4);
   }

   public AE(String var1, String var2, K[] var3, net.badlion.clientcommon.util.cx<K> var4, Function<K, String> var5) {
      this(var1, var2, (K[])var3, var4, var5, new String[0]);
   }

   public AE(String var1, gN var2, K[] var3, net.badlion.clientcommon.util.cx<K> var4, Function<K, String> var5) {
      this(var1, var2.nz(), (K[])var3, var4, var5);
   }

   public AE(String var1, String var2, K[] var3, net.badlion.clientcommon.util.cx<K> var4, Function<K, String> var5, String... var6) {
      super(var1, var2, var6);
      this.values = (K[])var3;
      this.Pk = var4;
      this.YD = var5;
   }

   public AE(String var1, gN var2, K[] var3, net.badlion.clientcommon.util.cx<K> var4, Function<K, String> var5, String... var6) {
      this(var1, var2.nz(), (K[])var3, var4, var5, var6);
   }

   public AE<?, ?> bG(boolean var1) {
      this.YE = var1;
      return this;
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 0 && this.H(var1, var2)) {
         this.T(var1, var2);
         return true;
      } else {
         return false;
      }
   }

   private void T(int var1, int var2) {
      long var3 = System.currentTimeMillis();
      if (this.Dw != null) {
         this.Dw.rE();
         this.Hv.getElements().remove(this.Dw);
         this.Dw = null;
         this.PP = var3;
      } else if (this.PP <= var3 - 100L) {
         this.PP = var3;
         this.Dw = new HJ(250, 400, new AG(this)).bT("right-click-right-margin").g(10, true).J(this);
         if (this.YE) {
            this.Dw.a(new Ku(this.x), new Ku(this.y + this.width + 10.0F));
         } else {
            this.Dw.a(new Ku(var1), new Ku(var2 + 10));
         }

         for (int var5 = 0; var5 < this.values.length; var5++) {
            Object var6 = this.values[var5];
            this.Dw.a(10, new AH(this, var6), new Ah((String)this.YD.apply((K)(var6))).bT("right-click-option-text"));
            if (var5 < this.values.length - 1) {
               this.Dw.FZ();
            }
         }

         this.Hv.p(this.Dw);
         this.Dw.k(this.Hv);
         this.Dw.Bl();
      }
   }

   public HJ Cb() {
      return this.Dw;
   }
}
