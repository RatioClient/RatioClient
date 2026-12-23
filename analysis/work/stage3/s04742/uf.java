package net.badlion.a;
import mc.*;

class uf implements At.a {
   uf(uc var1) {
      this.OJ = var1;
   }

   @Override
   public void onClick() {
      this.OJ.save();
      this.OJ.close();
   }
}
