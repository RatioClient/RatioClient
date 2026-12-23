package net.badlion.a;
import mc.*;

public abstract class Oa extends NN {
   public Oa(UP var1, aCU var2) {
      super(var1, var2);
      this.aCo.set(1.0F);
      this.aCl = 20;
   }

   @Override
   public void tick() {
      super.tick();
      this.aCj.mul(0.995F);
      this.aCo.w = Math.max(0.0F, this.aCo.w - 1.0F / this.aCl);
   }
}
