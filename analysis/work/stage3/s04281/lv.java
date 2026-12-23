package net.badlion.a;
import mc.*;

class lv implements At.a {
   lv(ls var1) {
      this.DN = var1;
   }

   @Override
   public void onClick() {
      db.getInstance()
         .getWrapper()
         .getActiveModProfile()
         .getBetterframesConfig()
         .getSnapFitting()
         .setValue(db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSnapFitting().isFalse());
      ls.f(this.DN).cA(ls.e(this.DN).getSnapFitting().isTrue() ? LC.b("Disable mod snapping") : LC.b("Enable mod snapping"));
   }
}
