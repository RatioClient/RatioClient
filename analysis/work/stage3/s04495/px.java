package net.badlion.a;
import mc.*;

class px implements At.a {
   px(net.badlion.a.pr var1, VJ var2) {
      this.Ki = var1;
      this.Kj = var2;
   }

   @Override
   public void onClick() {
      if (!net.badlion.a.pr.a(this.Ki).isEmpty()) {
         if (!net.badlion.a.pr.b(this.Ki)) {
            db.jf.c(net.badlion.a.pr.c(this.Ki), net.badlion.a.pr.a(this.Ki), false);
         } else {
            db.jf.a(this.Kj, net.badlion.a.pr.c(this.Ki), net.badlion.a.pr.a(this.Ki), net.badlion.a.pr.d(this.Ki));
         }

         this.Ki.close(true);
      }
   }
}
