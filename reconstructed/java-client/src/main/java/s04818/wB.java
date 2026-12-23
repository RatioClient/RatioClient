package net.badlion.a;
import mc.*;


class wB implements At.a {
   final wz Rp;
   final wF Rq;
   wB(wz var1, wF var2) {
      this.Rp = var1;
      this.Rq = var2;
   }

   @Override
   public void onClick() {
      if (this.Rp.BI.Eg().DU().isEmpty()) {
         this.Rp.Rm = false;
         this.Rp.b(this.Rq, null);
      }
   }
}
