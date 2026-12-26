package net.badlion.a;
import mc.*;


class vq implements At.a {
    final uT PZ;
   vq(uT var1) {
      this.PZ = var1;
   }

   @Override
   public void onClick() {
      db.getInstance().fI().a(new qp(LC.b("Create New Profile"), LC.b("Profile Name:"), LC.b("Cancel"), LC.b("Create"), new vr(this)), true);
   }
}
