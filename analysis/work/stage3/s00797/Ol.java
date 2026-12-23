package net.badlion.a;
import mc.*;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public class Ol extends NH {
   private static final PM aCX = NJ.dk("fire_boots");
   private final Vector4f aCY = new Vector4f();
   private final Vector4f aCZ = new Vector4f();

   public Ol(aCN var1) {
      super(false);
      this.aCo.set(var1.bqZ(), var1.bra(), var1.brb(), var1.getAlpha() * 0.8F);
      this.aCl = 50;
      this.aCp = 15728880;
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      this.aCm = this.Vh = var2.nextFloat() * 2.0F * (float) Math.PI;
      float[] var3 = new float[3];
      Color.RGBtoHSB((int)(this.aCo.x * 255.0F), (int)(this.aCo.y * 255.0F), (int)(this.aCo.z * 255.0F), var3);
      int var4 = Color.HSBtoRGB(var3[0] - 0.13333F, var3[1], var3[2]);
      this.aCY.set(this.aCo.x, this.aCo.y, this.aCo.z, var1.getAlpha() * 0.8F);
      this.aCZ.set((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, 0.0F);
   }

   @Override
   public void a(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.15F;
      float var4 = (var2.nextFloat() * 2.0F - 1.0F) * 0.15F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.15F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.l((var2.nextFloat() * 2.0F - 1.0F) * 0.01F, 0.0F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F);
      this.size = var2.nextFloat() * 0.2F + 0.05F;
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
      this.aCj.y += 0.001F;
      float var1 = (float)this.aCk / this.aCl * 1.3F;
      this.aCY.lerp(this.aCZ, Math.min(1.0F, var1), this.aCo);
   }
}
