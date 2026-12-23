package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;

final class aEQ extends aEJ.a<NN> {
   aEQ(Class var1) {
      super(var1);
   }

   public NN d(aFj var1) {
      UP var2 = var1.cyb.ls();
      return (NN)(ThreadLocalRandom.current().nextFloat() > 0.5F ? new Op(var2, var1.Cf) : new Oq(var2, var1.Cf));
   }
}
