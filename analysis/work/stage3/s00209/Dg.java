package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

public class Dg<T> extends Db<T, Dg<T>> {
   private T[] values;

   public Dg(T var1, T[] var2) {
      this((T)var1, (T[])var2, null);
   }

   public Dg(T var1, T[] var2, net.badlion.clientcommon.util.cx<T> var3) {
      this((T)var1, (T[])var2, var3, new Dh());
   }

   public Dg(T var1, T[] var2, net.badlion.clientcommon.util.cx<T> var3, Function<T, String> var4) {
      this((String)var4.apply(var1), (T)var1, (T[])var2, var3, var4);
   }

   public Dg(T var1, T[] var2, net.badlion.clientcommon.util.cx<T> var3, Function<T, String> var4, boolean var5) {
      this((String)var4.apply(var1), (T)var1, (T[])var2, var3, var4, var5);
   }

   public Dg(String var1, T var2, T[] var3, net.badlion.clientcommon.util.cx<T> var4, Function<T, String> var5) {
      this(var1, (T)var2, (T[])var3, var4, var5, false);
   }

   public Dg(String var1, T var2, T[] var3, net.badlion.clientcommon.util.cx<T> var4, Function<T, String> var5, boolean var6) {
      super((T)var2, var1, var4, var5, var6);
      this.values = (T[])var3;
      this.acp.bT("lite-dropdown-sub");
      this.aco.bT("lite-dropdown-title");
   }

   @Override
   public void init() {
      this.Dv();
      this.nk().a(this.Bd(), this.Bg(), this, Kj.a.WIDTH);
      this.nl().a(this.Bd(), this.Bh(), this, Kj.a.HEIGHT);
      this.DB();
      super.init();
   }

   @Override
   public void bX(boolean var1) {
      super.bX(var1);
      if (var1) {
         this.bT("lite-dropdown-open");
      } else {
         this.bU("lite-dropdown-open");
      }
   }

   public void b(T[] var1) {
      this.values = (T[])var1;
      this.Dv();
      this.DB();
      this.Bl();
   }

   protected De<T, ?> j(T var1) {
      return (De<T, ?>)new DC<>(var1, new Di(this)).s(this.nk().Ky(), this.nl().Ky());
   }

   private void DB() {
      int var1 = 0;

      for (Object var5 : this.values) {
         De var6 = this.j((T)var5);
         if (var5 instanceof Df && !this.act) {
            var6.y(((Ae)new Ae(((Df)var5).getTexture()).bT("lite-dropdown-segment-icon")).bx(true).a(Ae.a.BOTH));
         }

         var6.y(((Ah)((Ah)new Ah((String)this.YJ.apply(var5)).bT("lite-dropdown-segment-text")).b(this.nl())).aH(6));
         if (var1 == this.values.length - 1) {
            var6.bT("lite-dropdown-segment-bottom");
         }

         this.a(var6);
         var1++;
      }
   }
}
