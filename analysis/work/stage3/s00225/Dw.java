package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;

public class Dw<T> extends Db<T, Dw<T>> {
   private final List<Dw.a<T>> values = new ArrayList<>();

   public Dw(T var1) {
      this((T)var1, null);
   }

   public Dw(T var1, net.badlion.clientcommon.util.cx<T> var2) {
      this((T)var1, var2, new Dx());
   }

   public Dw(T var1, net.badlion.clientcommon.util.cx<T> var2, Function<T, String> var3) {
      super((T)var1, (String)var3.apply(var1), var2, var3);
   }

   @Override
   public void init() {
      this.Dv();
      this.nk().a(this.Bd(), this.Bg(), this, Kj.a.WIDTH);
      this.nl().a(this.Bd(), this.Bh(), this, Kj.a.HEIGHT);
      int var1 = 0;

      for (Dw.a var3 : this.values) {
         Object var4 = var3.acK;
         DE var5 = new DE<>(var4, new Dy(this))
            .s(this.nk().Ky(), this.nl().Ky())
            .d(
               new zu[]{
                  ((Ah)((Ah)new Ah((String)this.YJ.apply(var4)).bT("dropdown-segment-text")).b(this.nl())).aH(6),
                  ((AO)((AO)new AO(var3.acL).bT("dropdown-segment-btn")).f(var3.acM)).aH(6)
               }
            );
         if (var1 == 0) {
            var5.bT("dropdown-segment-top");
         } else if (var1 == this.values.size() - 1) {
            var5.bT("dropdown-segment-bottom");
         }

         this.a(var5);
         var1++;
      }

      super.init();
   }

   public Dw<T> a(T var1, String var2, At.a var3) {
      this.values.add(new Dw.a<>((T)var1, var2, var3));
      return this;
   }

   public void clean() {
      this.values.clear();

      for (De var2 : this.Df()) {
         this.acp.x(var2);
      }

      this.Dv();
   }

   private static class a<T> {
      public T acK;
      public String acL;
      public At.a acM;

      public a(T var1, String var2, At.a var3) {
         this.acK = (T)var1;
         this.acL = var2;
         this.acM = var3;
      }
   }
}
