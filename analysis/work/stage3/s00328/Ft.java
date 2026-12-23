package net.badlion.a;
import mc.*;

class Ft implements At.a {
   Ft(Fs var1, net.badlion.clientcommon.mods.render.bF var2) {
      this.agd = var1;
      this.agc = var2;
   }

   @Override
   public void onClick() {
      db.getInstance().fI().zW();
      db.getInstance().fI().e(new mF(this.agc));
   }
}
