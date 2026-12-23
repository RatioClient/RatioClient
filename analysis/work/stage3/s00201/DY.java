package net.badlion.a;
import mc.*;

class DY implements At.a {
   DY(DW var1, aGf var2) {
      this.adp = var1;
      this.ado = var2;
   }

   @Override
   public void onClick() {
      db.getInstance().eZ().d(this.ado);
   }
}
