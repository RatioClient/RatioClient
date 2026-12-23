package net.badlion.a;
import mc.*;

public class Dv<T extends Dv<?>> extends Ab<T> {
   private zc acI = zc.BOTTOM;

   public Dv() {
      this.Wg = false;
      this.a(new Kc[]{Kc.MOUSE_HOVER, Kc.MOUSE_SCROLL});
   }

   @Override
   public void f(float var1, float var2, float var3, float var4) {
      if (this.Wj) {
         super.f(var1, var2, var3, var4);
      } else {
         this.tO = false;
         this.Wd = null;
         if (this.VZ != null) {
            this.VZ.tO = false;
            this.VZ.Wd = null;
         }
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      return var3 ? false : this.H(var1, var2);
   }

   @Override
   public boolean aj(int var1) {
      super.aj(var1);
      int var2 = this.Bm();
      int var3 = this.Bn();
      return this.H(var2, var3);
   }

   public T ca(boolean var1) {
      if (!var1) {
         this.c(new yX(this.acI, 100L, 2));
         this.AY();
      }

      return super.bj(var1);
   }

   public void a(zc var1) {
      this.acI = var1;
   }
}
