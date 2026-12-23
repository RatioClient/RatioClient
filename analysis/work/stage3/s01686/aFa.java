package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector4f;

final class aFa extends aEJ.a<NN> {
   aFa(Class var1) {
      super(var1);
   }

   public NN d(aFj var1) {
      UP var2 = var1.cyb.ls();
      float var3 = ThreadLocalRandom.current().nextFloat();
      return (NN)(var3 < 0.9 ? new Oi(var2, var1.Cf) : new Oj(var2, var1.Cf, new Vector4f(1.0F, 1.0F, 1.0F, 1.0F)));
   }
}
