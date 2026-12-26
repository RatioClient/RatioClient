package net.badlion.a;
import mc.*;


class mN implements At.a {
    final mF FX;
    final aud FY;
   mN(mF var1, aud var2) {
      this.FX = var1;
      this.FY = var2;
   }

   @Override
   public void onClick() {
      qk var1 = new qk(LC.b("Delete text row"), LC.b("Are you sure you want to delete this row?"), LC.b("Delete"), LC.b("Cancel"), qk.a.DELETE, new mO(this));
      db.getInstance().fI().a(var1, true);
   }
}
