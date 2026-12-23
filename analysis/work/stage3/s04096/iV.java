package net.badlion.a;
import mc.*;

class iV implements At.a {
   iV(iE var1, aCl var2) {
      this.Bx = var1;
      this.BA = var2;
   }

   @Override
   public void onClick() {
      db.getInstance().eZ().cN(this.BA.getUuid());
   }
}
