package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public class NP extends NH {
   protected static final PM aCO = NJ.dk("fire");
   protected final float Vi;
   protected final Vector4f aCP;

   public NP() {
      super(false);
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      this.Vi = var1.nextFloat() * 0.3F;
      this.Vh = var1.nextFloat() * 2.0F * (float) Math.PI;
      this.aCo.set(1.0F, var1.nextFloat() * 0.3F + 0.7F, 0.0F, 0.8F);
      this.aCP = this.aCo;
   }

   @Override
   public void bL(float var1) {
      NH.a(aCO, this.aCn);
      this.aCo.lerp(this.aCP, var1);
      super.bL(var1);
   }

   @Override
   public void a(Vector3fc var1) {
      this.b(var1);
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      this.l(var2.nextFloat() * 0.02F - 0.01F, var2.nextFloat() * 0.02F - 0.01F, var2.nextFloat() * 0.02F + 0.05F);
   }

   @Override
   public void tick() {
      this.aCP.y = Math.max(this.aCo.y - 0.04F, 0.0F);
      this.aCP.w = Math.max(this.aCo.w - 0.03F, 0.0F);
      this.size += 0.006F;
      this.aCj.mul(0.95F);
      super.tick();
      this.Vh = this.Vh + this.Vi;
      float var1 = (float) (Math.PI * 2);
      if (this.Vh >= var1) {
         this.Vh -= var1;
      }
   }
}
