package net.badlion.a;
import mc.*;

public abstract class tN extends yM {
   protected zu<?> EY;

   protected tN() {
      this.aK(false);
      this.aG(false);
      this.aH(false);
      this.aM(false);
      this.aI(false);
      this.aJ(false);
      this.aP(true);
   }

   protected abstract zu<?> wH();

   @Override
   public void close(boolean var1) {
      super.close(var1);
      if (!(this instanceof tO) && !db.getInstance().fI().q(tI.class)) {
         db.getInstance().fI().k(tO.class);
      }
   }
}
