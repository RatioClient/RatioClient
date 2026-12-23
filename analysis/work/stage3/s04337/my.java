package net.badlion.a;
import mc.*;

class my implements CY.a {
   my(mx var1) {
      this.FK = var1;
   }

   @Override
   public boolean onMove(Da var1, Da var2, CY var3) {
      boolean var4 = this.FK.b(var1, var2);
      if (var4) {
         this.FK.sa();
      }

      return var4;
   }
}
