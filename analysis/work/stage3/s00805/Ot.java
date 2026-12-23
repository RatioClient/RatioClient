package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;

public class Ot extends Or {
   private static final PM aDp = NJ.dk("snow");

   public Ot(aNH var1) {
      super(var1);
      float var2 = 0.5F + ThreadLocalRandom.current().nextFloat() * 0.5F;
      this.aCo.set(var2, Math.min(var2 * 2.0F, 1.0F), 1.0F, 1.0F);
      this.aCl = 40;
      this.aCm = this.Vh = (float)(ThreadLocalRandom.current().nextInt(0, 4) * Math.PI / 2.0);
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDp, this.aCn);
   }

   @Override
   public void tick() {
      super.tick();
      this.aCj.mul(0.995F);
      this.aCj.add(0.0F, -0.001F, 0.0F);
      this.aCj.y = Math.max(this.aCj.y, -0.005F);
      if (this.aCk > 10) {
         this.aCo.w *= 0.95F;
      }
   }
}
