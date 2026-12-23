package net.badlion.a;
import mc.*;

class sN implements At.a {
   sN(sA var1) {
      this.NK = var1;
   }

   @Override
   public void onClick() {
      if (db.getInstance().getWrapper().getActiveModProfile().getReplay().azn().running) {
         db.getInstance().getWrapper().getActiveModProfile().getReplay().azn().stop();
      }

      aig var1 = db.getInstance().fC().ayt().ayV();
      if (var1 == aig.PLAY) {
         db.getInstance().fC().ayn();
      } else {
         db.getInstance().fC().ayo();
      }
   }
}
