package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;

public class Oz extends Oy {
   private static final PM aDv = NJ.dk("water_splash");

   public Oz() {
      super(0.3F, 0.3F, ThreadLocalRandom.current().nextFloat() * 0.1F + 0.8F, 30);
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDv, this.aCn);
   }

   @Override
   public void a(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      this.setSize(var2.nextFloat() * 0.1F + 0.1F);
      this.QM().set((var2.nextFloat() - 0.5F) * 0.04F, var2.nextFloat() * 0.03F + 0.02F, (var2.nextFloat() - 0.5F) * 0.04F);
      super.a(var1);
   }

   @Override
   public void tick() {
      this.aCP.x = Math.min(this.aCo.x + 0.04F, 1.0F);
      this.aCP.y = Math.min(this.aCo.y + 0.04F, 1.0F);
      this.aCP.z = Math.min(this.aCo.z + 0.04F, 1.0F);
      this.aCP.w = Math.max(this.aCo.w - 0.03F, 0.0F);
      this.aCj.mul(0.995F);
      this.aCj.add(0.0F, -0.003F, 0.0F);
      this.size = Math.max(0.0F, this.size - 0.005F);
      super.tick();
   }
}
