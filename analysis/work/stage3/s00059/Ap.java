package net.badlion.a;
import mc.*;

class Ap implements net.badlion.clientcommon.util.cx<VL> {
   Ap(Ak var1) {
      this.Yb = var1;
   }

   public void d(VL var1) {
      db.getInstance().fn().a(No.CLIENT_ADD_ACCOUNT_CLICKED, new Np().Qr());
      this.Yb.bX(false);
      this.Yb.Bl();
      db.getInstance().fI().a(new pY(this.Yb), true);
   }
}
