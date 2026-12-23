package net.badlion.a;
import mc.*;

class jv implements At.a {
   jv(jn var1, aNG var2) {
      this.BR = var1;
      this.BU = var2;
   }

   @Override
   public void onClick() {
      if (this.BR.BL != this.BU) {
         this.BR.BL = this.BU;
         this.BR.pS();
         this.BR.pY();
         this.BR.pZ();
      }
   }
}
