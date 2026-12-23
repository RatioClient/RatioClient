package net.badlion.a;
import mc.*;

class hE implements At.a {
   hE(hm var1) {
      this.Ap = var1;
   }

   @Override
   public void onClick() {
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSmartDisconnect().booleanValue() && !hm.b(this.Ap)) {
         hm.c(this.Ap).setLabel(LC.b(WY.RED + "Confirm Disconnect"));
         hm.a(this.Ap, true);
      } else {
         db.getInstance().fI().zV();
         db.jg.cS();
      }
   }
}
