package net.badlion.a;
import mc.*;


class wb implements At.a {
    final vY QJ;
   wb(vY var1) {
      this.QJ = var1;
   }

   @Override
   public void onClick() {
      qp var1 = new qp(vY.a(this.QJ), LC.b("Enter File Name"), "", LC.b("Cancel"), LC.b("Confirm"), null, new wc(this));
      db.getInstance().fI().a(var1, true);
   }
}
