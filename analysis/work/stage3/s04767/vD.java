package net.badlion.a;
import mc.*;

class vD implements At.a {
   vD(vC var1) {
      this.Qt = var1;
   }

   @Override
   public void onClick() {
      awE.c(awE.ckX);
      awE.bkM();
      vC.a(this.Qt).cl(String.valueOf(awE.ckX.getX()));
      vC.b(this.Qt).cl(String.valueOf(awE.ckX.getY()));
      vC.c(this.Qt).cl(String.valueOf(awE.ckX.getZ()));
   }
}
