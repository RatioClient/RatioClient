package net.badlion.a;
import mc.*;

public class aDU extends aDz {
   private final aFm cwx = new aFm();

   public aDU(aCX var1) {
      super(var1);
      this.cvc = true;
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3) {
      if (super.a(var1, var2, var3)) {
         this.cwx.o(new aFm.a(var3, var1, true));
         this.cwx.o(new aFm.a(var3, var1, false));
         return true;
      } else {
         return false;
      }
   }

   @Override
   protected void b(aCZ var1, Wa var2, aCU var3) {
   }
}
