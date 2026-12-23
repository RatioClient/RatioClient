package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

public class Dz<T> extends Db<T, Dz<T>> {
   private T[] values;

   public Dz(T var1, T[] var2) {
      this((T)var1, (T[])var2, null);
   }

   public Dz(T var1, T[] var2, net.badlion.clientcommon.util.cx<T> var3) {
      this((T)var1, (T[])var2, var3, new DA());
   }

   public Dz(T var1, T[] var2, net.badlion.clientcommon.util.cx<T> var3, Function<T, String> var4) {
      super((T)var1, (String)var4.apply(var1), var3, var4);
      this.values = (T[])var2;
   }

   @Override
   public void init() {
      this.Dv();
      this.nk().a(this.Bd(), this.Bg(), this, Kj.a.WIDTH);
      this.nl().a(this.Bd(), this.Bh(), this, Kj.a.HEIGHT);
      this.DB();
      super.init();
   }

   public void b(T[] var1) {
      this.values = (T[])var1;
      this.Dv();
      this.DB();
      this.Bl();
   }

   private void DB() {
      int var1 = 0;

      for (Object var5 : this.values) {
         DE var6 = new DE<>(var5, new DB(this)).s(this.nk().Ky(), this.nl().Ky());
         if (var5 instanceof Df) {
            var6.y(((Ae)new Ae(((Df)var5).getTexture()).bT("dropdown-segment-icon")).bx(true).a(Ae.a.BOTH));
         }

         var6.y(((Ah)((Ah)new Ah((String)this.YJ.apply(var5)).bT("dropdown-segment-text")).b(this.nl())).aH(6));
         if (var1 == 0) {
            var6.bT("dropdown-segment-top");
         } else if (var1 == this.values.length - 1) {
            var6.bT("dropdown-segment-bottom");
         }

         this.a(var6);
         var1++;
      }
   }
}
