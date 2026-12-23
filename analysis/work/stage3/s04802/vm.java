package net.badlion.a;
import mc.*;

class vm implements CY.a {
   vm(uT var1) {
      this.PZ = var1;
   }

   @Override
   public boolean onMove(Da var1, Da var2, CY var3) {
      uT.a(this.PZ, var1, var2, var3);
      uT.e(this.PZ);
      return true;
   }
}
