package net.badlion.a;
import mc.*;

class qr implements At.a {
   qr(qp var1, net.badlion.clientcommon.util.cx var2) {
      this.Lt = var1;
      this.Lu = var2;
   }

   @Override
   public void onClick() {
      this.Lu.update(qp.a(this.Lt));
      this.Lt.close();
   }
}
