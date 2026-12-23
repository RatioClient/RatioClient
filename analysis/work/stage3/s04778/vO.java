package net.badlion.a;
import mc.*;

class vO implements At.a {
   vO(vC var1) {
      this.Qt = var1;
   }

   @Override
   public void onClick() {
      vC.a(this.Qt, vC.g(this.Qt));
      vC.i(this.Qt).setLabel(LC.b("Format: {0}", awW.kU(vC.h(this.Qt))));
   }
}
