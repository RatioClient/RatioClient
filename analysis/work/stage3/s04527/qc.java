package net.badlion.a;
import mc.*;

class qc implements At.a {
   qc(pY var1) {
      this.Lc = var1;
   }

   @Override
   public void onClick() {
      if (!pY.b(this.Lc) && !pY.a(this.Lc)) {
         pY.b(this.Lc, true);
         pY.c(this.Lc);
         this.Lc.a(zp.a.INFO, LC.b("Processing login request... This may take a few moments."), null);
         db.getInstance().fo().S(new qd(this));
      }
   }
}
