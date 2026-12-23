package net.badlion.a;
import mc.*;

class lf implements At.a {
   lf(kW var1) {
      this.Dx = var1;
   }

   @Override
   public void onClick() {
      if (kW.qO() != null && kW.qO().Wq()) {
         boolean var1 = kW.a(this.Dx, kW.qO());
         if (var1) {
            db.getInstance().fJ().a(new aHI().a(aHH.a.SUCCESS).lM(LC.b("Data Packs")).lN(LC.b("File successfully saved!")).byS());
         }
      }
   }
}
