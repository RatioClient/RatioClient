package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3fc;

public class NX extends NZ {
   private static final PM aDa = NJ.dk("lightning_boots_bolt");

   public NX(UP var1, aCU var2, aCN var3) {
      super(var1, var2, var3);
      ThreadLocalRandom var4 = ThreadLocalRandom.current();
      this.aCp = 15728880;
      this.aCl = var4.nextInt(1, 6);
   }

   @Override
   public void bL(float var1) {
      super.bL(var1);
      NH.a(aDa, this.aCn);
   }

   @Override
   public void a(Vector3fc var1) {
      super.a(var1);
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      this.size = var2.nextFloat() * 0.5F;
   }
}
