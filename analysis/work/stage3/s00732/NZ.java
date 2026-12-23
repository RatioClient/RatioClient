package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;

public class NZ extends NN {
   private static final PM aDc = NJ.dk("lightning_boots");

   public NZ(UP var1, aCU var2, aCN var3) {
      super(var1, var2);
      ThreadLocalRandom var4 = ThreadLocalRandom.current();
      this.aCp = 15728880;
      this.aCl = var4.nextInt(1, 5);
      this.aCo.set(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha());
      this.aCm = this.Vh = var4.nextFloat() * (float) Math.PI;
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDc, this.aCn);
   }

   @Override
   public void tick() {
      super.tick();
      this.aCo.w *= 0.75F;
   }

   @Override
   protected void e(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      float var4 = (var2.nextFloat() * 2.0F - 0.5F) * 0.25F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.size = var2.nextFloat() * 0.4F;
   }
}
