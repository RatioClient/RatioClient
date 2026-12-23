package net.badlion.a;
import mc.*;

import org.joml.Vector4f;

public class Og extends NN {
   private static final PM aDg = NJ.dk("heart_pixel");

   public Og(UP var1, aCU var2, Vector4f var3) {
      super(var1, var2);
      this.aCo.set(var3);
      this.aCl = 20;
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDg, this.aCn);
   }

   @Override
   public void tick() {
      super.tick();
      this.aCj.mul(0.995F);
      this.aCo.w = Math.max(0.0F, this.aCo.w - 1.0F / this.aCl);
   }
}
