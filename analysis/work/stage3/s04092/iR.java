package net.badlion.a;
import mc.*;

import java.util.UUID;

class iR implements At.a {
   iR(iE var1, aCl var2) {
      this.Bx = var1;
      this.BA = var2;
   }

   @Override
   public void onClick() {
      db.jF.h(UUID.fromString(this.BA.getUuid()));
   }
}
