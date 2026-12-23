package net.badlion.a;
import mc.*;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;

public class Ok extends NH {
   private static final PM aCU = NJ.dk("bubble_boots");
   private static final PM aCV = NJ.dk("bubble_boots_pop");

   public Ok(aCN var1) {
      super(false);
      this.aCl = 30;
      this.aCo.set(var1.bqZ(), var1.bra(), var1.brb(), var1.getAlpha());
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float[] var3 = new float[3];
      Color.RGBtoHSB((int)(this.aCo.x * 255.0F), (int)(this.aCo.y * 255.0F), (int)(this.aCo.z * 255.0F), var3);
      int var4 = Color.HSBtoRGB(
         XG.v(var3[0] + var2.nextFloat() * 0.075F, 0.0F, 1.0F),
         XG.v(var3[1] - var2.nextFloat() * 0.3F, 0.0F, 1.0F),
         XG.v(var3[2] - var2.nextFloat() * 0.1F, 0.0F, 1.0F)
      );
      this.aCo.set((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, this.aCo.w);
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      if (this.aCk >= this.aCl - 2) {
         NH.a(aCV, this.aCn);
      } else {
         NH.a(aCU, this.aCn);
      }
   }

   @Override
   public void tick() {
      super.tick();
      this.aCj.mul(0.9F);
      if (this.aCk >= this.aCl - 2) {
         this.aCm = this.Vh = ThreadLocalRandom.current().nextFloat() * (float) Math.PI * 2.0F;
      }
   }

   @Override
   public void a(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      float var4 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.l((var2.nextFloat() * 2.0F - 1.0F) * 0.01F, 0.0F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F);
      this.size = var2.nextFloat() * 0.15F + 0.035F;
   }
}
