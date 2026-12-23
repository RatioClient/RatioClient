package net.badlion.a;
import mc.*;

class An implements net.badlion.clientcommon.util.cx<VL> {
   An(Ak var1, VL var2) {
      this.Yb = var1;
      this.Yc = var2;
   }

   public void d(VL var1) {
      if (db.getInstance().fo().lW(var1.getUsername())) {
         Ak.a(this.Yb).c(this.Yc.getPlayerUUID());
         this.Yb.i(this.Yc);
         this.Yb.bX(false);
         this.Yb.Bl();
      }
   }
}
