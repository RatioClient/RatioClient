package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public class Oj extends NN {
   private static final PM aDl = NJ.dk("moon_star_1");
   private static final PM aDm = NJ.dk("moon_star_2");
   private final PM aCH = ThreadLocalRandom.current().nextBoolean() ? aDl : aDm;

   public Oj(UP var1, aCU var2, Vector4f var3) {
      super(var1, var2);
      this.aCl = var2.brv() == aNH.WINGS ? 10 : 30;
      this.aCo.set(var3);
      this.aCp = 15728880;
      this.aCu = var2.brv() != aNH.HAT;
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(this.aCH, this.aCn);
   }

   @Override
   public void tick() {
      super.tick();
      this.aCj.x *= 0.95F;
      this.aCj.z *= 0.95F;
   }

   @Override
   public void a(Vector3fc var1) {
      super.a(var1);
      this.size *= 0.4F;
   }

   @Override
   protected void d(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      float var4 = (var2.nextFloat() * 2.0F - 1.0F) * 0.1F + 0.1F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.l((var2.nextFloat() * 2.0F - 1.0F) * 0.01F, var2.nextFloat() * 0.01F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F);
      this.size = var2.nextFloat() * 0.15F + 0.1F;
   }
}
