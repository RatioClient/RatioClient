package net.badlion.a;
import mc.*;

class qO implements At.a {
   qO(qM var1) {
      this.LJ = var1;
   }

   @Override
   public void onClick() {
      qM.a(this.LJ, true);
      this.LJ.close();
   }
}
