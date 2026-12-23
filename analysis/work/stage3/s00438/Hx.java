package net.badlion.a;
import mc.*;

class Hx implements At.a {
   Hx(Hv var1) {
      this.ajp = var1;
   }

   @Override
   public void onClick() {
      db.jL.cBA.add(Hv.a(this.ajp));
      db.getInstance().fJ().a(new aHI().lM(LC.b("RP24")).lN(LC.b("Your download is starting")).a(aHH.a.INFO).byS());
   }
}
