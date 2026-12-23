package net.badlion.a;
import mc.*;

class lx implements At.a {
   lx(ls var1) {
      this.DN = var1;
   }

   @Override
   public void onClick() {
      qk var1 = new qk(
         LC.b("Reset Mods"), LC.b("Are you sure you want to reset all your mods on screen?"), LC.b("Reset"), LC.b("Cancel"), qk.a.DELETE, new ly(this)
      );
      db.getInstance().fI().a(var1, true);
   }
}
