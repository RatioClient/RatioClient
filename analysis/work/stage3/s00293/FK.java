package net.badlion.a;
import mc.*;

class FK implements Iq.a {
   FK(FH var1, Iq.a var2) {
      this.agG = var1;
      this.agE = var2;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      if (this.agE != null) {
         this.agE.slide(var1, var2);
      }

      if (FH.a(this.agG) != null) {
         FH.a(this.agG).ca(this.agG.a(var1));
      }
   }
}
