package net.badlion.a;
import mc.*;

class FM implements net.badlion.clientcommon.util.cx<Boolean> {
   FM(FH var1, Aq var2, zu var3) {
      this.agG = var1;
      this.agH = var2;
      this.agI = var3;
   }

   public void f(Boolean var1) {
      if (this.agH != null) {
         this.agH.onClick();
      } else {
         if (this.agI instanceof Aw) {
            ((Aw)this.agI).onClick();
         } else if (this.agI instanceof IB) {
            ((IB)this.agI).GA();
         } else if (this.agI instanceof AY) {
            ((AY)this.agI).bI(false);
         }
      }
   }
}
