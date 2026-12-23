package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;

public abstract class Or extends NH {
   protected final aNH type;

   public Or(aNH var1) {
      super(false);
      this.type = var1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void a(Vector3fc var1) {
      switch (this.type) {
         case SHIELD:
            this.c(var1);
            return;
         case BANDANA:
            this.f(var1);
      }
   }

   private void c(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.1F;
      float var4 = (var2.nextFloat() * 2.0F - 1.0F) * 0.15F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.1F;
      this.k(var1.x() + var3, var1.y() + var4 + 0.1F, var1.z() + var5);
      this.l((var2.nextFloat() - 0.5F) * 0.01F, 0.0F, (var2.nextFloat() - 0.5F) * 0.01F);
      this.size = var2.nextFloat() * 0.1F + 0.05F;
   }

   private void f(Vector3fc var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      float var3 = (var2.nextFloat() * 2.0F - 1.0F) * 0.3F;
      float var4 = (var2.nextFloat() * 2.0F - 1.0F) * 0.1F;
      float var5 = (var2.nextFloat() * 2.0F - 1.0F) * 0.3F;
      this.k(var1.x() + var3, var1.y() + var4, var1.z() + var5);
      this.l((var2.nextFloat() * 2.0F - 1.0F) * 0.01F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F, (var2.nextFloat() * 2.0F - 1.0F) * 0.01F);
      this.size = var2.nextFloat() * 0.15F + 0.1F;
   }
}
