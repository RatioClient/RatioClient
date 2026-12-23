package net.badlion.a;
import mc.*;

class kR implements At.a {
   kR(kL var1, aFS var2) {
      this.Dm = var1;
      this.Dl = var2;
   }

   @Override
   public void onClick() {
      kL.b(this.Dm).bU("data-pack-view-menu-download-success");
      db.getInstance().fT().a(this.Dl.bxb(), new kS(this), new kT(this), true);
   }
}
