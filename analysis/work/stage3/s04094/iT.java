package net.badlion.a;
import mc.*;

import java.util.UUID;

class iT implements At.a {
   iT(iE var1, aCl var2) {
      this.Bx = var1;
      this.BA = var2;
   }

   @Override
   public void onClick() {
      db.jF.a(UUID.fromString(this.BA.getUuid()), false, this.BA.bqj().getChannel());
   }
}
