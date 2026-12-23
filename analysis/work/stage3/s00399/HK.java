package net.badlion.a;
import mc.*;

class HK implements At.a {
   HK(HJ var1, At.a var2) {
      this.ajP = var1;
      this.ajO = var2;
   }

   @Override
   public void onClick() {
      if (this.ajO != null) {
         HJ.a(this.ajP).onClick();
         this.ajO.onClick();
      }
   }
}
