package net.badlion.a;
import mc.*;

class lu implements At.a {
   lu(ls var1) {
      this.DN = var1;
   }

   @Override
   public void onClick() {
      ls.a(this.DN, !ls.a(this.DN));
      if (ls.a(this.DN)) {
         ls.c(this.DN).y(ls.b(this.DN));
         ls.b(this.DN).k(this.DN);
      } else {
         ls.b(this.DN).rE();
         ls.c(this.DN).getChildren().remove(ls.b(this.DN));
      }

      ls.c(this.DN).Bl();
   }
}
