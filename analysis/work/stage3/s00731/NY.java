package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;

public class NY extends NN {
   private static final PM aDb = NJ.dk("lightning_boots_cloud");

   public NY(UP var1, aCU var2) {
      super(var1, var2);
      this.aCl = 30;
      this.aCo.set(0.4F, 0.4F, 0.4F, 0.6F);
      ThreadLocalRandom var3 = ThreadLocalRandom.current();
      this.aCm = this.Vh = var3.nextFloat() * (float) Math.PI;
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
}
