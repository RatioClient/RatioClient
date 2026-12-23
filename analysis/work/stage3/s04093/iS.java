package net.badlion.a;
import mc.*;

import java.util.UUID;

class iS implements At.a {
   iS(iE var1, aCl var2) {
      this.Bx = var1;
      this.BA = var2;
   }

   @Override
   public void onClick() {
      db.jF.a(UUID.fromString(this.BA.getUuid()), true, this.BA.bqj().getChannel());
   }
}
