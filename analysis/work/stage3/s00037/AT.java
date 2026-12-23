package net.badlion.a;
import mc.*;

public class AT extends Ah<AT> {
   private final aCl YR;

   public AT(aCl var1) {
      super(var1.getMessage());
      this.YR = var1;
      if (this.YR.bqj().bpZ() == aBZ.BLC) {
         this.c(Kc.MOUSE_CLICK);
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 1 && this.H(var1, var2)) {
         ((iE)this.Hv).a(this.YR, true, var1, var2);
         return true;
      } else {
         return false;
      }
   }
}
