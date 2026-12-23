package net.badlion.a;
import mc.*;

class Fn implements At.a {
   Fn(Fm var1, Yq var2) {
      this.afX = var1;
      this.Gk = var2;
   }

   @Override
   public void onClick() {
      this.Gk.setModAdded(true);
      ((mR)Fm.a(this.afX)).refresh();
      db.getInstance().fJ().a(new aHI().a(aHH.a.SUCCESS).lM(LC.b("Mods")).lN(LC.b("Successfully added {0}", this.Gk.getDisplayName())).byS());
   }
}
