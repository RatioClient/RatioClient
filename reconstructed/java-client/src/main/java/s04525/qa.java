package net.badlion.a;
import mc.*;


class qa implements At.a {
    final pY Lc;
   qa(pY var1) {
      this.Lc = var1;
   }

   @Override
   public void onClick() {
      if (!pY.a(this.Lc) && !pY.b(this.Lc)) {
         pY.a(this.Lc, true);
         pY.c(this.Lc);
         db.getInstance().fo().a(pY.d(this.Lc), pY.e(this.Lc), new qb(this));
      }
   }
}
