package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;

public class Ox extends Oy {
   private static final PM aDu = NJ.dk("water_drop");

   public Ox() {
      super(0.4F, 0.4F, ThreadLocalRandom.current().nextFloat() * 0.3F + 0.7F, 50);
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDu, this.aCn);
   }

   @Override
   public void a(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      this.setSize(var2.nextFloat() * 0.05F + 0.05F);
      this.QM().set((var2.nextFloat() - 0.5F) * 0.04F, var2.nextFloat() * 0.05F + 0.03F, (var2.nextFloat() - 0.5F) * 0.04F);
      super.a(var1);
   }

   @Override
   public void tick() {
      this.aCP.w = Math.max(this.aCo.w - 0.02F, 0.0F);
      this.aCj.mul(0.995F);
      this.aCj.add(0.0F, -0.004F, 0.0F);
      super.tick();
   }
}
