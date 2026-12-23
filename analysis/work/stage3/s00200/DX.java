package net.badlion.a;
import mc.*;

class DX implements At.a {
   DX(DW var1, aGf var2) {
      this.adp = var1;
      this.ado = var2;
   }

   @Override
   public void onClick() {
      db.getInstance().eZ().c(this.ado);
   }
}
