package net.badlion.a;
import mc.*;

class cA implements Runnable {
   cA(cz var1, adm var2, ads var3, cj var4) {
      this.hZ = var1;
      this.hW = var2;
      this.hX = var3;
      this.hY = var4;
   }

   @Override
   public void run() {
      this.hW.checkLightForInternal(this.hX, this.hY);
   }
}
