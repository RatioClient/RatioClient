package net.badlion.a;
import mc.*;

class pE implements At.a {
   pE(py var1, Go var2) {
      this.Kq = var1;
      this.Kr = var2;
   }

   @Override
   public void onClick() {
      this.Kq.close();
      yM var1 = db.getInstance().fI().d(new net.badlion.a.pr(this.Kr.EX(), true));
      var1.b(this.Kq);
   }
}
