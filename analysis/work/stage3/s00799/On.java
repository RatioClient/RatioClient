package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;

public class On extends NH {
   private static final PM aDb = NJ.dk("lightning_boots_cloud");

   public On() {
      super(false);
      this.aCl = 30;
      this.aCo.set(0.4F, 0.4F, 0.4F, 0.6F);
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      this.aCm = this.Vh = var1.nextFloat() * (float) Math.PI;
      this.size = 2.0F;
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDb, this.aCn);
   }

   @Override
   public void tick() {
      super.tick();
      this.aCo.w = 0.6F - (float)this.aCk / this.aCl * 0.6F;
   }

   @Override
   public void a(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.15F;
      float var4 = (var2.nextFloat() * 2.0F - 1.0F) * 0.15F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.15F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.l((var2.nextFloat() * 2.0F - 1.0F) * 0.01F, 0.0F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F);
      this.size = var2.nextFloat() * 0.15F + 0.1F;
   }
}
