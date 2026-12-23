package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;

public class Oo extends NH {
   private static final PM aDc = NJ.dk("lightning_boots");

   public Oo(aCN var1) {
      super(false);
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      this.aCp = 15728880;
      this.aCl = var2.nextInt(1, 5);
      this.aCo.set(var1.bqZ(), var1.bra(), var1.brb(), var1.getAlpha());
      this.aCm = this.Vh = var2.nextFloat() * (float) Math.PI;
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
   public void a(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      float var4 = (var2.nextFloat() * 2.0F - 0.5F) * 0.2F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.size = var2.nextFloat() * 0.4F;
   }
}
