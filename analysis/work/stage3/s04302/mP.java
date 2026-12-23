package net.badlion.a;
import mc.*;

class mP implements CY.a {
   mP(mF var1, aud var2) {
      this.FX = var1;
      this.FY = var2;
   }

   @Override
   public boolean onMove(Da var1, Da var2, CY var3) {
      return mF.a(this.FX, this.FY, var1, var2, var3);
   }
}
