package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;

final class aER extends aEJ.a<Or> {
   aER(Class var1) {
      super(var1);
   }

   public Or e(aFj var1) {
      aNH var2 = var1.Cf.brv();
      return (Or)(ThreadLocalRandom.current().nextFloat() > 0.5F ? new Ou(var2) : new Ot(var2));
   }
}
