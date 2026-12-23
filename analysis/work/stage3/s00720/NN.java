package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;

public abstract class NN extends NH {
   protected final UP ri;
   protected final aCU aCM;

   public NN(UP var1, aCU var2) {
      super(false);
      this.ri = var1;
      this.aCM = var2;
   }

   @Override
   public boolean QK() {
      dF var1 = db.getInstance().getActiveModProfile().getBetterframesConfig();
      boolean var2 = !var1.getShowOwnParticlesFP().booleanValue();
      boolean var3 = db.minecraft.getGameSettings().ahf() == 0;
      UP var4 = db.minecraft.UP();
      return var2 && var3 && var4 != null && var4.equals(this.ri);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void a(Vector3fc var1) {
      switch (this.aCM.brv()) {
         case BOOTS:
            this.e(var1);
            return;
         case SHIELD:
            this.c(var1);
            return;
         case HAT:
            this.d(var1);
            return;
         case BANDANA:
            this.f(var1);
            return;
         case WINGS:
            this.g(var1);
            return;
      }
   }

   protected void c(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      this.k(var1.x(), var1.y() + 0.1F, var1.z());
      this.l((var2.nextFloat() - 0.5F) * 0.03F, (var2.nextFloat() - 0.5F) * 0.03F, (var2.nextFloat() - 0.5F) * 0.03F);
      this.size = var2.nextFloat() * 0.15F + 0.1F;
   }

   protected void d(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.3F;
      float var4 = (var2.nextFloat() * 2.0F - 1.0F) * 0.1F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.3F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.l((var2.nextFloat() * 2.0F - 1.0F) * 0.01F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F);
      this.size = var2.nextFloat() * 0.15F + 0.1F;
   }

   protected void e(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.15F;
      float var4 = (var2.nextFloat() * 2.0F - 0.5F) * 0.15F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.15F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.l((var2.nextFloat() * 2.0F - 1.0F) * 0.01F, 0.0F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F);
      this.size = var2.nextFloat() * 0.15F + 0.1F;
   }

   protected void f(Vector3fc var1) {
      float var2 = 0.6F;
      float var3 = 0.6F;
      aNM var4 = db.getInstance().eY().a(this.aCM.brK());
      if (var4 != null && !var4.bHG()) {
         var2 = 0.5F;
         var3 = 0.5F;
      }

      Vi var5 = this.ri.YF();
      if (var5 != null && !var5.cS(3).isEmpty()) {
         var2 = 0.625F;
         var3 = 0.625F;
      }

      float var6 = -var2 / 2.0F;
      float var7 = -var3 / 2.0F;
      ThreadLocalRandom var8 = ThreadLocalRandom.current();
      float var9 = (var8.nextFloat() * 2.0F - 1.0F) * 0.01F;
      float var10;
      float var11;
      if (var8.nextFloat() < var2 / (var2 + var3)) {
         var10 = var8.nextFloat() * var2 + var6;
         var11 = var8.nextFloat() < 0.5 ? var7 : var3 + var7;
      } else {
         var11 = var8.nextFloat() * var3 + var7;
         var10 = var8.nextFloat() < 0.5 ? var6 : var2 + var6;
      }

      var9 += var11 * 0.25F - 0.075F;
      this.k(var1.x() + var10, var1.y() + var9, var1.z() + var11);
      this.l((var8.nextFloat() * 2.0F - 1.0F) * 0.0025F, (var8.nextFloat() * 2.0F - 1.0F) * 0.0025F, (var8.nextFloat() * 2.0F - 1.0F) * 0.0025F);
      this.size = var8.nextFloat() * 0.15F + 0.075F;
   }

   protected void g(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      float var4 = (var2.nextFloat() * 2.0F - 1.0F) * 0.5F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.2F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.l((var2.nextFloat() * 2.0F - 1.0F) * 0.01F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F);
      this.size = var2.nextFloat() * 0.15F + 0.1F;
   }

   public UP ls() {
      return this.ri;
   }
}
