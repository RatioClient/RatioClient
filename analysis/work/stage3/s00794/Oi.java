package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public class Oi extends NN {
   private static final PM aDi = NJ.dk("moon_smoke_1");
   private static final PM aDj = NJ.dk("moon_smoke_2");
   private static final Vector4f aDk = new Vector4f(0.3F, 0.3F, 0.45F, 0.6F);
   private final PM aCH = ThreadLocalRandom.current().nextBoolean() ? aDi : aDj;

   public Oi(UP var1, aCU var2) {
      super(var1, var2);
      this.aCl = var2.brv() == aNH.WINGS ? 10 : 60;
      this.aCo.set(aDk).w = 0.0F;
      this.Vh = (float)Math.toRadians(ThreadLocalRandom.current().nextFloat() * 40.0F - 20.0F);
      this.aCu = var2.brv() == aNH.HAT && ThreadLocalRandom.current().nextFloat() > 0.8F;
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
      this.aCj.y += 5.0E-6F;
      float var1 = this.Rg();
      if (var1 > 1.0) {
         Vector4f var2 = net.badlion.clientcommon.util.bi.bBT().set(aDk);
         var2.w = 0.0F;
         float var3 = this.Rh();
         this.aCo.lerp(var2, var3);
      } else {
         this.aCo.lerp(aDk, var1);
      }
   }

   private float Rg() {
      return this.aCk / (this.aCl / 10.0F);
   }

   private float Rh() {
      float var1 = this.aCk - (this.aCl - this.aCl / 2.0F);
      return Math.max(0.0F, var1 / (this.aCl / 2.0F));
   }

   @Override
   protected void d(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      float var4 = var2.nextFloat() * 0.1F + 0.1F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.l((var2.nextFloat() * 2.0F - 1.0F) * 0.005F, var2.nextFloat() * 0.01F, (var2.nextFloat() * 2.0F - 1.0F) * 0.005F);
      this.size = var2.nextFloat() * 0.15F + 0.1F;
   }
}
