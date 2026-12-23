package net.badlion.a;
import mc.*;

class sY implements At.a {
   sY(sA var1, agf var2) {
      this.NK = var1;
      this.NJ = var2;
   }

   @Override
   public void onClick() {
      agC var1 = db.getInstance().fC().ayj().azl();
      if (var1.aAo().aAX().size() < 2 && var1.aAn().aAX().size() < 2) {
         qk var2 = new qk(LC.b("Replay Mod"), LC.b("At least 2 Position and Time keyframes required on current timeline"), LC.b("Ok"), null, null);
         db.getInstance().fI().a(var2, true);
      } else {
         if (db.getInstance().fC().ayt().ayV() == aig.PLAY) {
            db.getInstance().fC().ayn();
         }

         this.NJ.x(sA.a(this.NK).getLongValue());
      }
   }
}
