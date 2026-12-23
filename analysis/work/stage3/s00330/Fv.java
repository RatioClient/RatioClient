package net.badlion.a;
import mc.*;

class Fv implements At.a {
   Fv(Fu var1) {
      this.agg = var1;
   }

   @Override
   public void onClick() {
      qk var1 = new qk(LC.b("Warning"), LC.b("Are you sure you want to remove this mod?"), LC.b("Confirm"), LC.b("Cancel"), new Fw(this));
      db.getInstance().fI().a(var1, true);
   }
}
