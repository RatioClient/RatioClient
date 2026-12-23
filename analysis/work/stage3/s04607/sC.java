package net.badlion.a;
import mc.*;

class sC implements At.a {
   sC(sA var1) {
      this.NK = var1;
   }

   @Override
   public void onClick() {
      agC var1 = db.getInstance().fC().ayj().azl();
      agC.a var2 = var1.aAq();
      if (var2 != agC.a.OK) {
         qk var3 = new qk(LC.b("Can not render video"), sA.a(this.NK, var2), null, LC.b("Ok"), new sD(this));
         db.getInstance().fI().a(var3, true);
      } else {
         db.getInstance().fI().a(new sZ(), true);
      }
   }
}
