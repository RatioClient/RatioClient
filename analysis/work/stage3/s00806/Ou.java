package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;

public class Ou extends Or {
   private static final PM aDq = NJ.dk("snowflake");

   public Ou(aNH var1) {
      super(var1);
      float var2 = 0.7F + ThreadLocalRandom.current().nextFloat() * 0.3F;
      this.aCo.set(var2, 1.0F, 1.0F, 1.0F);
      this.aCl = 30;
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDq, this.aCn);
   }

   @Override
   public void a(Vector3fc var1) {
      super.a(var1);
      this.size *= 0.8F;
   }

   @Override
   public void tick() {
      super.tick();
      this.aCj.mul(0.995F);
      this.aCj.add(0.0F, -0.001F, 0.0F);
      this.aCj.y = Math.max(this.aCj.y, -0.01F);
      if (this.aCk > 20) {
         this.aCo.w *= 0.9F;
      }
   }
}
