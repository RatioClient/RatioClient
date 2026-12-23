package net.badlion.a;
import mc.*;

class lA implements At.a {
   lA(ls var1) {
      this.DN = var1;
   }

   @Override
   public void onClick() {
      if (!ls.h(this.DN).isRegistered()) {
         this.DN.p(ls.h(this.DN));
         this.DN.o(ls.h(this.DN));
         ls.b(this.DN).rE();
         ls.c(this.DN).getChildren().remove(ls.b(this.DN));
      } else {
         ls.h(this.DN).rE();
         this.DN.getElements().remove(ls.h(this.DN));
      }
   }
}
