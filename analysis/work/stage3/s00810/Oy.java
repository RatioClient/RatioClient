package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public class Oy extends NH {
   protected final float Vi;
   protected final Vector4f aCP;

   public Oy(float var1, float var2, float var3, int var4) {
      super(false);
      ThreadLocalRandom var5 = ThreadLocalRandom.current();
      this.Vi = var5.nextFloat() * 0.1F;
      this.Vh = var5.nextFloat() * 2.0F * (float) Math.PI;
      this.aCo.set(var1, var2, var3, 0.8F);
      this.aCP = new Vector4f(this.aCo);
      this.aCl = var4;
   }

   @Override
   public void bL(float var1) {
      this.aCo.lerp(this.aCP, var1);
      super.bL(var1);
   }

   @Override
   public void a(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      this.k(var1.x() + var2.nextFloat() * 0.02F, var1.y() + var2.nextFloat() * 0.02F + 0.2F, var1.z() + var2.nextFloat() * 0.02F);
   }

   @Override
   public void tick() {
      super.tick();
      this.Vh = this.Vh + this.Vi;
      float var1 = (float) (Math.PI * 2);
      if (this.Vh >= var1) {
         this.Vh -= var1;
      }
   }
}
