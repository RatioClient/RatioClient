package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class NL extends NH {
   private final PM aCH;
   private final aOh aCI;
   private int aCJ;
   private int aCK;
   private Vector3f aCL;
   private aCU aCM;

   public NL(aOh var1) {
      super(var1.bIV());
      this.aCI = var1;
      this.aCl = this.aCI.bIX();
      this.aCH = this.Ra();
      this.aCj
         .set(
            this.aCI.bIW() ? 0.0F : ThreadLocalRandom.current().nextFloat() * 0.02F - 0.01F,
            this.aCI.bIW() ? -0.1F : -0.01F,
            this.aCI.bIW() ? 0.0F : ThreadLocalRandom.current().nextFloat() * 0.02F - 0.01F
         );
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      List var3 = this.aCI.bJa();
      if (var3.size() > 0) {
         int var4 = var2.nextInt(0, var3.size());
         aOi var5 = (aOi)var3.get(var4);
         this.aCo.set(var5.getRed() / 255.0F, var5.getGreen() / 255.0F, var5.getBlue() / 255.0F, 1.0F);
      }

      if (this.aCI.bIS() == aOj.LEAF) {
         this.aCK = var2.nextInt(0, 40);
         Vector3dc var6 = XG.M(0.0F, this.QV() + 90.0F);
         this.aCL = new Vector3f((float)var6.x(), (float)var6.y(), (float)var6.z());
      }
   }

   @Override
   public void bL(float var1) {
      float var2 = this.co(this.aCk);
      float var3 = this.co(this.aCk + 1);
      this.size = XG.e(var1, var2, var3) * 0.2F;
      if (this.aCI.bIZ() && this.aCM != null) {
         aCN var4 = this.aCM.getModColor();
         net.badlion.clientcommon.util.U var5 = var4.Ay();
         net.badlion.clientcommon.util.U var6 = var5;
         if (var4.brj()) {
            var6 = new net.badlion.clientcommon.util.U(
               net.badlion.clientcommon.util.W.getChromaColor(var4.brd(), this.position.x, this.position.y, this.position.z)
            );
            var6.setAlpha(var5.getAlpha());
         }

         this.aCo.set(var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F, var6.getAlpha() / 255.0F);
      }

      super.bL(var1);
      NH.a(this.aCH, this.QR());
   }

   @Override
   public void a(Vector3fc var1) {
      float var2 = var1.y();
      if (aFw.cyn != null) {
         var2 -= 0.1F;
      }

      this.k(var1.x(), var2, var1.z());
   }

   @Override
   public void tick() {
      switch (this.aCI.bIS()) {
         case LEAF:
            if (this.aCJ++ > 40) {
               this.aCJ = 0;
            }

            float var1 = (float)(Math.sin((this.aCJ + this.aCK) / 20.0 * Math.PI) * 0.01);
            this.aCL.mul(var1, this.aCj);
            this.aCj.y = -0.005F;
            break;
         case NORMAL:
            if (this.aCI.bIW()) {
               this.aCj.mul(0.8F, 0.7F, 0.8F);
            } else {
               this.aCj.mul(0.9F, 0.95F, 0.9F);
            }
      }

      super.tick();
   }

   private float co(int var1) {
      var1 = Math.min(var1, this.aCl);
      float var2 = 7.5F;
      return var1 <= var2 ? Math.min(0.8F, var1 / var2) : Math.min(0.8F, this.aCl - var1 / var2);
   }

   @Nullable
   private PM Ra() {
      List var1 = this.aCI.bIU();
      String var2 = (String)var1.get(0);
      if (var1.size() > 1) {
         var2 = (String)var1.get(ThreadLocalRandom.current().nextInt(0, var1.size()));
      }

      return NJ.dk(var2);
   }

   public aOh Rb() {
      return this.aCI;
   }

   public NL K(aCU var1) {
      this.aCM = var1;
      return this;
   }
}
