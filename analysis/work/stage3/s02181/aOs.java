package net.badlion.a;
import mc.*;

public class aOs extends aOq implements UN {
   private UI cTV;
   private UI cUb;

   public aOs(ur var1) {
      super(var1);
   }

   @Override
   public UI Zz() {
      UI var1 = this.cTV;
      if (var1 == null) {
         wn var2 = ((ur)this.bJe()).b;
         if (var2 != null) {
            return this.cTV = var2.getBadlionEntity();
         }
      }

      return var1;
   }

   @Override
   public UI Yk() {
      UI var1 = this.cUb;
      if (var1 == null) {
         pk var2 = ((ur)this.bJe()).c;
         if (var2 != null) {
            return this.cUb = var2.getBadlionEntity();
         }
      }

      return var1;
   }
}
