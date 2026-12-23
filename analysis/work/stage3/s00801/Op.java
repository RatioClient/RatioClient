package net.badlion.a;
import mc.*;

public class Op extends NN {
   private static final PM aDn = NJ.dk("skull_fire");

   public Op(UP var1, aCU var2) {
      super(var1, var2);
      this.aCo.set(1.0F, 1.0F, 1.0F, 1.0F);
      this.aCl = 20;
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDn, this.aCn);
   }

   @Override
   public void tick() {
      super.tick();
      this.aCj.mul(0.995F);
      this.aCj.add(0.0F, -0.001F, 0.0F);
      this.aCj.y = Math.max(this.aCj.y, -0.02F);
      this.size *= 0.95F;
   }
}
