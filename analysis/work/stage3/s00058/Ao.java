package net.badlion.a;
import mc.*;

class Ao implements At.a {
   Ao(Ak var1, VL var2) {
      this.Yb = var1;
      this.Yc = var2;
   }

   @Override
   public void onClick() {
      this.Yb.bX(false);
      this.Yb.Bl();
      Ak.a(this.Yb, this.Yc);
   }
}
