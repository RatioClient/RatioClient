package net.badlion.a;
import mc.*;

public class yZ extends yW {
   public yZ(long var1) {
      this(var1, 0L);
   }

   public yZ(long var1, long var3) {
      super(var1, var3);
   }

   @Override
   public boolean r(zu<?> var1) {
      this.a(var1, this.Ar());
      return super.r(var1);
   }

   private void a(zu<?> var1, float var2) {
      if (var1 instanceof zd) {
         ((zd)var1).setOpacity(var2);
      }

      for (zu var4 : var1.getChildren()) {
         this.a(var4, var2);
      }
   }

   @Override
   public void s(zu<?> var1) {
      this.u(var1);
      super.s(var1);
   }

   private void u(zu<?> var1) {
      if (var1 instanceof zd) {
         ((zd)var1).As();
      }

      for (zu var3 : var1.getChildren()) {
         this.u(var3);
      }
   }
}
