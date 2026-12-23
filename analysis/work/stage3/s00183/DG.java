package net.badlion.a;
import mc.*;

class DG implements At.a {
   DG(DF var1) {
      this.acS = var1;
   }

   @Override
   public void onClick() {
      DF.a(this.acS);
   }
}
