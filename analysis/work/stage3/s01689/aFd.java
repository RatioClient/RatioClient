package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;

final class aFd extends aEJ.a<NN> {
   aFd(Class var1) {
      super(var1);
   }

   public NN d(aFj var1) {
      aCX var2 = db.getInstance().eY();
      UP var3 = var1.cyb.ls();
      aCN var4 = var2.X(var1.Cf);
      float var5 = ThreadLocalRandom.current().nextFloat();
      return (NN)(var5 < 0.7 ? (var5 < 0.4F ? new NY(var3, var1.Cf) : new NZ(var3, var1.Cf, var4)) : new NX(var3, var1.Cf, var4));
   }
}
