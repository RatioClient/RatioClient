package net.badlion.a;
import mc.*;

class uA implements At.a {
   uA(uw var1) {
      this.Pp = var1;
   }

   @Override
   public void onClick() {
      String var1 = uw.a(this.Pp);
      String var2 = uw.c(this.Pp).Eg().DU();
      if (!var1.equals(var2)) {
         uw.b(this.Pp).xd().put(var2, uw.b(this.Pp).xd().get(var1));
         uw.b(this.Pp).xd().remove(var1);
         uw.b(this.Pp).a(var1, var2, false);
      }

      this.Pp.close();
   }
}
