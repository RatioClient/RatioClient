package net.badlion.a;
import mc.*;

class gR implements At.a {
   gR(gQ var1, Class var2) {
      this.Af = var1;
      this.Ae = var2;
   }

   @Override
   public void onClick() {
      this.Af.close(this.Ae != null);
   }
}
