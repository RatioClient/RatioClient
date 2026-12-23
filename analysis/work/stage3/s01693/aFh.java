package net.badlion.a;
import mc.*;

import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public class aFh extends NN {
   protected final Vector4f aCP;

   public aFh(UP var1, aCU var2) {
      super(var1, var2);
      this.aCr = new Vector3f(0.0F, 1.0F, 0.0F);
      this.aCo.set(0.1F, 1.0F, 0.2F, 1.0F);
      this.aCP = new Vector4f(this.aCo);
   }

   @Override
   public void a(Vector3fc var1) {
      super.a(var1);
      this.l(0.0F, -0.1F, 0.0F);
      this.setSize(0.2F);
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      this.aCo.lerp(this.aCP, var1);
      NH.a(NJ.dk("money"), this.aCn);
      this.Vh += 0.001F;
   }

   @Override
   public void tick() {
      super.tick();
      this.aCP.w = Math.max(this.aCo.w - 0.02F, 0.0F);
   }
}
