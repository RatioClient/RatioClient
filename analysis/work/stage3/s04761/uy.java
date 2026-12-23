package net.badlion.a;
import mc.*;

class uy implements At.a {
   uy(uw var1) {
      this.Pp = var1;
   }

   @Override
   public void onClick() {
      uw.b(this.Pp).xd().remove(uw.a(this.Pp));
      uw.b(this.Pp).a(uw.a(this.Pp), "", true);
      this.Pp.close();
   }
}
