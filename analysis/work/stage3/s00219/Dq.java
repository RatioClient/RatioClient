package net.badlion.a;
import mc.*;

class Dq implements At.a {
   Dq(Dm var1, IR var2) {
      this.acE = var1;
      this.Si = var2;
   }

   @Override
   public void onClick() {
      qk var1 = new qk(
         LC.b("Reset Style"),
         LC.b("Are you sure you want to reset {0} to defaults?", this.Si.getName()),
         LC.b("Reset"),
         LC.b("Cancel"),
         qk.a.CONFIRM,
         new Dr(this)
      );
      db.getInstance().fI().d(var1);
   }
}
