package net.badlion.a;
import mc.*;

class Eo implements At.a {
   Eo(En var1, Class var2, wF var3) {
      this.adC = var1;
      this.adB = var2;
      this.Rq = var3;
   }

   @Override
   public void onClick() {
      yQ var1 = db.getInstance().fI();
      wx var2 = (wx)var1.k(this.adB);
      var2.b(this.Rq);
   }
}
