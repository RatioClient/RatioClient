package net.badlion.a;
import mc.*;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class NU extends NN {
   private static final PM aCU = NJ.dk("bubble_boots");
   private static final PM aCV = NJ.dk("bubble_boots_pop");
   private final boolean aCW;

   public NU(UP var1, aCU var2, aCN var3) {
      super(var1, var2);
      this.aCl = 30;
      this.aCo.set(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha());
      ThreadLocalRandom var4 = ThreadLocalRandom.current();
      float[] var5 = new float[3];
      Color.RGBtoHSB((int)(this.aCo.x * 255.0F), (int)(this.aCo.y * 255.0F), (int)(this.aCo.z * 255.0F), var5);
      int var6 = Color.HSBtoRGB(
         XG.v(var5[0] + var4.nextFloat() * 0.075F, 0.0F, 1.0F),
         XG.v(var5[1] - var4.nextFloat() * 0.3F, 0.0F, 1.0F),
         XG.v(var5[2] - var4.nextFloat() * 0.1F, 0.0F, 1.0F)
      );
      this.aCo.set((var6 >> 16 & 0xFF) / 255.0F, (var6 >> 8 & 0xFF) / 255.0F, (var6 & 0xFF) / 255.0F, this.aCo.w);
      this.aCW = var4.nextFloat() < 0.8F;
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
   protected void e(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = var2.nextFloat() * (float) Math.PI * 2.0F;
      float var4 = (float)Math.cos(var3) * 0.2F;
      float var5 = (var2.nextFloat() * 2.0F - 0.5F) * 0.3F;
      float var6 = (float)Math.sin(var3) * 0.2F;
      this.k(var1.x() + var4, var1.y() + var5, var1.z() + var6);
      this.l((var2.nextFloat() * 2.0F - 1.0F) * 0.01F, 0.0F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F);
      this.size = var2.nextFloat() * 0.15F + 0.035F;
   }

   @Override
   public void c(Vector3f var1) {
      if (this.aCW) {
         super.c(var1);
      } else if (this.aCM.brv() != aNH.BANDANA) {
         ThreadLocalRandom var2 = ThreadLocalRandom.current();
         float var3 = var2.nextFloat() * (float) Math.PI * 2.0F;
         float var4 = (float)Math.cos(var3) * 0.2F;
         float var5 = (var2.nextFloat() * 2.0F - 0.5F) * 0.3F;
         float var6 = (float)Math.sin(var3) * 0.2F;
         this.k(var1.x + var4, var1.y + var5, var1.z + var6);
      } else {
         this.b((Vector3fc)this.getPosition().add(var1));
      }
   }

   @Override
   public void a(Quaternionf var1) {
      if (this.aCW) {
         super.a(var1);
      }
   }

   @Override
   protected void f(Vector3fc var1) {
      super.f(var1);
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.05F;
      float var4 = (var2.nextFloat() * 2.0F - 0.5F) * 0.05F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.05F;
      this.b((Vector3fc)this.getPosition().add(var3, var4, var5));
      this.size = var2.nextFloat() * 0.1F + 0.05F;
   }
}
