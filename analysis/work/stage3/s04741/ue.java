package net.badlion.a;
import mc.*;

class ue implements At.a {
   ue(uc var1) {
      this.OJ = var1;
   }

   @Override
   public void onClick() {
      ahU var1 = db.getInstance().fC().wr().aBO();
      agO var2 = this.OJ.value;
      var1.aBH().n(var2.getX(), var2.getY(), var2.lg());
      var1.aBH().d(var2.getPitch(), var2.getYaw());
      ahU.cS(var2.aAz());
      this.OJ.close();
   }
}
