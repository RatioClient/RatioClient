package net.badlion.a;
import mc.*;

public class yX extends yW {
   private final zc UY;
   private final int UZ;

   public yX(zc var1, long var2) {
      this(var1, var2, 0);
   }

   public yX(zc var1, long var2, int var4) {
      super(var2);
      this.UY = var1;
      this.UZ = var4;
   }

   @Override
   public boolean r(zu<?> var1) {
      float var2 = var1.x - this.UZ;
      float var3 = var1.y - this.UZ;
      float var4 = var1.width + this.UZ * 2;
      float var5 = var1.height + this.UZ * 2;
      float var6 = this.Ar();
      switch (this.UY) {
         case BOTTOM:
            var1.f(var2, var3, var2 + var4, var3 + var5 * var6);
            break;
         case LEFT:
            var1.f(var2 + var4 * (1.0F - var6), var3, var2 + var4, var3 + var5);
            break;
         case RIGHT:
            var1.f(var2, var3, var2 + var4 * var6, var3 + var5);
            break;
         case TOP:
            var1.f(var2, var3 + var5 * (1.0F - var6), var2 + var4, var3 + var5);
            break;
         case CENTER:
            var1.f(
               var2 + var4 / 2.0F * (1.0F - var6),
               var3 + var5 / 2.0F * (1.0F - var6),
               var2 + var4 - var4 / 2.0F * (1.0F - var6),
               var3 + var5 - var5 / 2.0F * (1.0F - var6)
            );
      }

      return super.r(var1);
   }

   @Override
   public void s(zu<?> var1) {
      var1.nL();
      super.s(var1);
   }
}
