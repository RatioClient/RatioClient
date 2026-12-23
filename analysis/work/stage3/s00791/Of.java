package net.badlion.a;
import mc.*;

import org.joml.Vector3fc;
import org.joml.Vector4f;

public class Of extends NN {
   private static final PM aDf = NJ.dk("heart_double_dot");

   public Of(UP var1, aCU var2, Vector4f var3) {
      super(var1, var2);
      this.aCo.set(var3);
      this.aCl = 20;
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDf, this.aCn);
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
