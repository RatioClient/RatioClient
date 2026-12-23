package net.badlion.a;
import mc.*;

import org.joml.Vector3fc;

public class Oh extends NN {
   private static final PM aDh = NJ.dk("money");

   public Oh(UP var1, aCU var2) {
      super(var1, var2);
      this.aCo.set(0.0F, 1.0F, 0.0F, 1.0F);
      this.aCl = 20;
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDh, this.aCn);
   }

   @Override
   public void a(Vector3fc var1) {
      super.a(var1);
      this.size *= 0.5F;
   }

   @Override
   public void tick() {
      super.tick();
      this.aCj.mul(0.995F);
      this.aCo.w = Math.max(0.0F, this.aCo.w - 1.0F / this.aCl);
   }
}
