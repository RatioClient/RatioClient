package net.badlion.a;
import mc.*;

class kU implements At.a {
   kU(kL var1, aFS var2) {
      this.Dm = var1;
      this.Dl = var2;
   }

   @Override
   public void onClick() {
      db.getInstance().fT().a(this.Dl, new kV(this));
   }
}
