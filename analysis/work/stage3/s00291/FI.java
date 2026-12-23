package net.badlion.a;
import mc.*;

class FI implements Iq.a {
   FI(FH var1, Iq.a var2, Iv var3) {
      this.agG = var1;
      this.agE = var2;
      this.agF = var3;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      if (this.agE != null) {
         this.agE.slide(var1, var2);
      }

      if (this.agF.Gv() != null) {
         this.agF.Gv().ck(this.agG.a(var1));
      }
   }
}
