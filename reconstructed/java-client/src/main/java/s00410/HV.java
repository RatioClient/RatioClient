package net.badlion.a;
import mc.*;


class HV implements At.a {
    final HT ajX;
   HV(HT var1) {
      this.ajX = var1;
   }

   @Override
   public void onClick() {
      qk var1 = new qk(LC.b("Delete Skin"), LC.b("Are you sure you want to delete this skin?"), LC.b("Delete"), LC.b("Cancel"), qk.a.DELETE, new HW(this));
      db.getInstance().fI().a(var1, true);
   }
}
