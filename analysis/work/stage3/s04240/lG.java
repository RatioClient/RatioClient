package net.badlion.a;
import mc.*;

class lG implements At.a {
   lG(lF var1, dF var2) {
      this.DV = var1;
      this.DU = var2;
   }

   @Override
   public void onClick() {
      this.DU.getSnapFitting().setValue(this.DU.getSnapFitting().isFalse());
   }
}
