package net.badlion.a;
import mc.*;


class uX implements At.a {
    final uT PZ;
   uX(uT var1) {
      this.PZ = var1;
   }

   @Override
   public void onClick() {
      db.getInstance().fI().a(new qp(LC.b("Create New Folder"), LC.b("Folder Name:"), LC.b("Cancel"), LC.b("Create"), null, new uY(this)), true);
   }
}
