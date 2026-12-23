package net.badlion.a;
import mc.*;

import java.util.UUID;

class iN implements At.a {
   iN(iE var1, UUID var2) {
      this.Bx = var1;
      this.Bz = var2;
   }

   @Override
   public void onClick() {
      db.jF.h(this.Bz);
   }
}
