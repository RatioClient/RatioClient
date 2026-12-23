package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public class Ov extends NN {
   private static final PM aDr = NJ.dk("sun_square");

   public Ov(UP var1, aCU var2) {
      super(var1, var2);
      this.aCl = var2.brv() == aNH.WINGS ? 10 : 20;
      this.aCo.set(1.0F, 1.0F, 0.3F + ThreadLocalRandom.current().nextFloat() * 0.4F, 1.0F);
      this.aCp = 15728880;
      this.aCu = var2.brv() != aNH.HAT;
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDr, this.aCn);
   }

   @Override
   public void tick() {
      super.tick();
      this.aCj.x *= 0.95F;
      this.aCj.z *= 0.95F;
      this.aCj.y += 5.0E-4F;
      Vector4f var1 = net.badlion.clientcommon.util.bi.bBT().set(this.aCo);
      var1.w = 0.0F;
      float var2 = this.aCl / 2.0F;
      float var3 = Math.max(0.0F, (this.aCk - var2) / (this.aCl - var2));
      this.aCo.lerp(var1, var3);
   }

   @Override
   protected void d(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      float var4 = var2.nextFloat() * 0.1F + 0.1F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.l((var2.nextFloat() * 2.0F - 1.0F) * 0.005F, var2.nextFloat() * 0.01F, (var2.nextFloat() * 2.0F - 1.0F) * 0.005F);
      this.size = var2.nextFloat() * 0.2F + 0.1F;
   }
}
