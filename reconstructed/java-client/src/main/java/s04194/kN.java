package net.badlion.a;
import mc.*;


class kN implements At.a {
    final kL Dm;
   private final aFS Dl;
   kN(kL var1, aFS var2) {
      this.Dm = var1;
      this.Dl = var2;
   }

   @Override
   public void onClick() {
      kL.a(this.Dm).bU("data-pack-view-menu-download-success");
      db.getInstance().fT().a(this.Dl.bxc(), new kO(this), new kP(this), false);
   }
}
