package net.badlion.a;
import mc.*;

class oo implements At.a {
   oo(on var1, gm var2, Ay var3) {
      this.HP = var1;
      this.HN = var2;
      this.HO = var3;
   }

   @Override
   public void onClick() {
      this.HN.reset();
      this.HO.bj(true);
   }
}
