package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public class NS extends NH {
   protected final float Vi = ThreadLocalRandom.current().nextFloat() * 0.3F;
   protected final Vector4f aCP;

   public NS() {
      super(false);
      this.Vh = ThreadLocalRandom.current().nextFloat() * 2.0F * (float) Math.PI;
      this.aCo.set(1.0F, ThreadLocalRandom.current().nextFloat() * 0.3F + 0.7F, 0.0F, 0.8F);
      this.aCP = this.aCo;
      this.aCl = 30;
   }

   @Override
   public void bL(float var1) {
      this.aCo.lerp(this.aCP, var1);
      super.bL(var1);
      NH.a(NP.aCO, this.aCn);
   }

   @Override
   public void a(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      this.b(var1);
      this.setSize(var2.nextFloat() * 0.05F + 0.05F);
      this.l((var2.nextFloat() - 0.5F) * 0.03F, (var2.nextFloat() - 0.5F) * 0.03F, (var2.nextFloat() - 0.5F) * 0.03F);
   }

   @Override
   public void tick() {
      this.aCP.y = Math.max(this.aCo.y - 0.02F, 0.0F);
      this.aCP.w = Math.max(this.aCo.w - 0.035F, 0.0F);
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
