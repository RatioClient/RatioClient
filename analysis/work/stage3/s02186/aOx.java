package net.badlion.a;
import mc.*;

public class aOx extends aOq implements UQ {
   public aOx(xc var1) {
      super(var1);
   }

   @Override
   public Vg la() {
      return ((xc)this.bJe()).c.getBadlionItemStack();
   }

   @Override
   public UI ZA() {
      pr var1 = ((xc)this.bJe()).n();
      return var1 == null ? null : var1.getBadlionEntity();
   }
}
