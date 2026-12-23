package net.badlion.a;
import mc.*;

class Hl implements At.a {
   Hl(Hk var1, sr var2, UP var3) {
      this.aja = var1;
      this.aiY = var2;
      this.aiZ = var3;
   }

   @Override
   public void onClick() {
      this.aiY.ax(false);
      this.aiY.ay(false);
      this.aiY.wr().a(this.aiZ.WI(), !this.aiY.wr().w(this.aiZ.WI()));
   }
}
