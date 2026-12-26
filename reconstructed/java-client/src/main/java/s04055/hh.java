package net.badlion.a;
import mc.*;


class hh implements At.a {
   private final gQ Af;
    final gn Ah;
   hh(gQ var1, gn var2) {
      this.Af = var1;
      this.Ah = var2;
   }

   @Override
   public void onClick() {
      qk var1 = new qk(LC.b("Resetting Keybinds"), LC.b("Are you sure you want to reset your keybind?"), LC.b("Yes"), LC.b("No"), new hi(this));
      db.getInstance().fI().a(var1, true);
   }
}
