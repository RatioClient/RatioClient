package net.badlion.a;
import mc.*;

class FE implements At.a {
   FE(FC var1, aHf var2) {
      this.agq = var1;
      this.agp = var2;
   }

   @Override
   public void onClick() {
      FC.b(this.agq, this.agp);
      FC.a(this.agq);
   }
}
