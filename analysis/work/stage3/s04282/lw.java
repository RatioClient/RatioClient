package net.badlion.a;
import mc.*;

class lw implements At.a {
   lw(ls var1) {
      this.DN = var1;
   }

   @Override
   public void onClick() {
      db.getInstance()
         .getWrapper()
         .getActiveModProfile()
         .getBetterframesConfig()
         .getEditAlignment()
         .setValue(db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getEditAlignment().isFalse());
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getEditAlignment().isFalse() && ls.d(this.DN) != null) {
         this.DN.af(true);
      }

      ls.g(this.DN).cA(ls.e(this.DN).getEditAlignment().isTrue() ? LC.b("Hide alignment editor") : LC.b("Show alignment editor"));
   }
}
