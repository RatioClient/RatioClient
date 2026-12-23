package net.badlion.a;
import mc.*;

class wM implements At.a {
   wM(wG var1) {
      this.Rx = var1;
   }

   @Override
   public void onClick() {
      this.Rx.b(wF.NONE);
      if (this.Rx.Rm) {
         this.Rx.BI.Eg().cf("");
         this.Rx.Rm = false;
      }
   }
}
