package net.badlion.a;
import mc.*;

class tJ implements At.a {
   tJ(tI var1) {
      this.On = var1;
   }

   @Override
   public void onClick() {
      this.On.close();
   }
}
