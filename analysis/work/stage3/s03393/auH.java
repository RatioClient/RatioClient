package net.badlion.a;
import mc.*;

class auH implements Iq.a {
   auH(auG var1) {
      this.cie = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      int var3 = (int)var2;
      if (auG.a(this.cie).jt() != var3) {
         auG.a(this.cie).V(var3);
      }
   }
}
