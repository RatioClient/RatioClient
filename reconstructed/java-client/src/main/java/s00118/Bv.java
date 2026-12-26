package net.badlion.a;
import mc.*;


class Bv implements At.a {
   private final Bu ZO;
    final net.badlion.clientcommon.util.cx ZN;
   Bv(Bu var1, net.badlion.clientcommon.util.cx var2) {
      this.ZO = var1;
      this.ZN = var2;
   }

   @Override
   public void onClick() {
      if (this.ZN != null) {
         qk var1 = new qk(
            LC.b("Delete Outfit"), LC.b("Are you sure you want to delete this outfit?"), LC.b("Delete"), LC.b("Cancel"), qk.a.DELETE, new Bw(this)
         );
         db.getInstance().fI().a(var1, true);
      }
   }
}
