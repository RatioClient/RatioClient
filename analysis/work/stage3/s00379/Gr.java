package net.badlion.a;
import mc.*;

class Gr implements At.a {
   Gr(Gp var1, At.a var2) {
      this.ahY = var1;
      this.ahZ = var2;
   }

   @Override
   public void onClick() {
      this.ahZ.onClick();
      Gp.b(this.ahY);
   }
}
