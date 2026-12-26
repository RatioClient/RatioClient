package net.badlion.a;
import mc.*;


class Ds implements At.a {
   final Dm acE;
    final IR Si;
   Ds(Dm var1, IR var2) {
      this.acE = var1;
      this.Si = var2;
   }

   @Override
   public void onClick() {
      qk var1 = new qk(
         LC.b("Delete Style"), LC.b("Are you sure you want to delete {0}?", this.Si.getName()), LC.b("Delete"), LC.b("Cancel"), qk.a.DELETE, new Dt(this)
      );
      db.getInstance().fI().d(var1);
   }
}
