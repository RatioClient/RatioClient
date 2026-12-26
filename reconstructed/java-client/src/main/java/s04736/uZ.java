package net.badlion.a;
import mc.*;


class uZ implements At.a {
    final uT PZ;
    final HE Qa;
   uZ(uT var1, HE var2) {
      this.PZ = var1;
      this.Qa = var2;
   }

   @Override
   public void onClick() {
      db.getInstance()
         .fI()
         .a(
            new qk(
               LC.b("Delete Folder"),
               LC.b("Are you sure you would like to delete folder {0} and all of its contents?", this.Qa.FX().getName()),
               LC.b("Confirm"),
               LC.b("Cancel"),
               new va(this)
            ),
            true
         );
   }
}
