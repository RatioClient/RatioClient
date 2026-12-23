package net.badlion.a;
import mc.*;

class vK implements At.a {
   vK(vC var1) {
      this.Qt = var1;
   }

   @Override
   public void onClick() {
      awE.c(awE.ckY);
      awE.bkM();
      vC.d(this.Qt).cl(String.valueOf(awE.ckY.getX()));
      vC.e(this.Qt).cl(String.valueOf(awE.ckY.getY()));
      vC.f(this.Qt).cl(String.valueOf(awE.ckY.getZ()));
   }
}
