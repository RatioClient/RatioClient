package net.badlion.a;
import mc.*;

class Fp implements At.a {
   Fp(Fo var1, ayS var2) {
      this.aga = var1;
      this.afZ = var2;
   }

   @Override
   public void onClick() {
      this.afZ.gQ(true);
      ((mR)Fo.a(this.aga)).refresh();
      db.getInstance().fJ().a(new aHI().a(aHH.a.SUCCESS).lM(LC.b("Mods")).lN(LC.b("Successfully added mod group {0}", this.afZ.getName())).byS());
   }
}
