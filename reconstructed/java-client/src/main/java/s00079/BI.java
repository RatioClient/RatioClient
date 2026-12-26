package net.badlion.a;
import mc.*;


class BI implements At.a {
   private final BH ZZ;
    final net.badlion.clientcommon.util.cx ZN;
   BI(BH var1, net.badlion.clientcommon.util.cx var2) {
      this.ZZ = var1;
      this.ZN = var2;
   }

   @Override
   public void onClick() {
      if (this.ZN != null) {
         qk var1 = new qk(
            LC.b("Delete Outfit"), LC.b("Are you sure you want to delete this outfit?"), LC.b("Delete"), LC.b("Cancel"), qk.a.DELETE, new BJ(this)
         );
         db.getInstance().fI().a(var1, true);
      }
   }
}
