package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.mods.render.crosshair.Preset;

class CB implements At.a {
   CB(CA var1, net.badlion.clientcommon.util.cx var2, Preset var3) {
      this.abi = var1;
      this.Cd = var2;
      this.abh = var3;
   }

   @Override
   public void onClick() {
      if (this.Cd != null && (CA.a(this.abi) == null || !CA.a(this.abi).H(CA.b(this.abi), CA.c(this.abi)))) {
         this.Cd.update(this.abh);
         db.getInstance().fI().e(CA.d(this.abi));
      }
   }
}
