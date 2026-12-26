package net.badlion.a;
import mc.*;


class Do implements At.a {
    final Dm acE;
   private final IR Si;
   Do(Dm var1, IR var2) {
      this.acE = var1;
      this.Si = var2;
   }

   @Override
   public void onClick() {
      xB var1 = new xB(this.Si, new Dp(this));
      db.getInstance().fI().d(var1);
   }
}
