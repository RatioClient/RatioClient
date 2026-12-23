package net.badlion.a;
import mc.*;

class tt implements At.a {
   tt(ts var1) {
      this.Od = var1;
   }

   @Override
   public void onClick() {
      this.Od.close();
      db.getInstance().fI().f(new tv(ts.a(this.Od).wy().getLongValue(), (long)(ts.a(this.Od).wy().Gp() * 1000.0F)));
   }
}
