package net.badlion.a;
import mc.*;

public abstract class aag extends Ys {
   public aag() {
      super(LC.cW("AntiXray"), "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void setForceDisabled(boolean var1) {
      super.setForceDisabled(var1);
      this.set(!var1);
   }

   protected abstract void set(boolean var1);
}
