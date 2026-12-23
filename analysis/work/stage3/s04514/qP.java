package net.badlion.a;
import mc.*;

class qP implements At.a {
   qP(qM var1) {
      this.LJ = var1;
   }

   @Override
   public void onClick() {
      qM.a(this.LJ, false);
      this.LJ.close();
   }
}
