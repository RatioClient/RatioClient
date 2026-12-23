package net.badlion.a;
import mc.*;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector4f;

public class NV extends NN {
   private static final PM aCX = NJ.dk("fire_boots");
   private final Vector4f aCY = new Vector4f();
   private final Vector4f aCZ = new Vector4f();

   public NV(UP var1, aCU var2, aCN var3) {
      super(var1, var2);
      this.aCo.set(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha() * 0.8F);
      this.aCl = 50;
      this.aCp = 15728880;
      ThreadLocalRandom var4 = ThreadLocalRandom.current();
      this.aCm = this.Vh = var4.nextFloat() * 2.0F * (float) Math.PI;
      float[] var5 = new float[3];
      Color.RGBtoHSB((int)(this.aCo.x * 255.0F), (int)(this.aCo.y * 255.0F), (int)(this.aCo.z * 255.0F), var5);
      int var6 = Color.HSBtoRGB(var5[0] - 0.13333F, var5[1], var5[2]);
      this.aCY.set(this.aCo.x, this.aCo.y, this.aCo.z, var3.getAlpha() * 0.8F);
      this.aCZ.set((var6 >> 16 & 0xFF) / 255.0F, (var6 >> 8 & 0xFF) / 255.0F, (var6 & 0xFF) / 255.0F, 0.0F);
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aCX, this.aCn);
   }

   @Override
   public void tick() {
      super.tick();
      this.aCj.x *= 0.95F;
      this.aCj.z *= 0.95F;
      if (this.aCM.brv() == aNH.BANDANA) {
         this.aCj.y += 5.0E-4F;
      } else {
         this.aCj.y += 0.001F;
      }

      float var1 = (float)this.aCk / this.aCl * 1.3F;
      this.aCY.lerp(this.aCZ, Math.min(1.0F, var1), this.aCo);
   }
}
