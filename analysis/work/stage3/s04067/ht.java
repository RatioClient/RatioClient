package net.badlion.a;
import mc.*;

class ht implements At.a {
   ht(hm var1) {
      this.Ap = var1;
   }

   @Override
   public void onClick() {
      if (!db.minecraft.Vt()) {
         db.getInstance()
            .fI()
            .a(new qk(LC.b("LAN Server Unavailable"), LC.b("You must be in single player to open to LAN."), LC.b("OK"), null, qk.a.CONFIRM, null), true);
      } else if (db.minecraft.Vu()) {
         db.getInstance().fI().a(new qk(LC.b("LAN Server"), LC.b("This world is already open to LAN."), LC.b("OK"), null, qk.a.CONFIRM, null), true);
      } else if (aNF.isAvailable() && !aNF.bHw().bHv()) {
         db.getInstance()
            .fI()
            .a(new qk(LC.b("LAN Server"), LC.b("Can't open to LAN while world hosting is active!"), LC.b("OK"), null, qk.a.CONFIRM, null), true);
      } else {
         this.Ap.close();
         db.jg.cP();
      }
   }
}
