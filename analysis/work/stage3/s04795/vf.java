package net.badlion.a;
import mc.*;

class vf implements At.a {
   vf(uT var1) {
      this.PZ = var1;
   }

   @Override
   public void onClick() {
      this.PZ.close(true);
      if (!this.PZ.PU) {
         this.PZ.xa();
      }
   }
}
