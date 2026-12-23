package net.badlion.a;
import mc.*;

class GI implements At.a {
   GI(GE var1) {
      this.aiv = var1;
   }

   @Override
   public void onClick() {
      this.aiv.bq(GE.a(this.aiv) - 1);
   }
}
