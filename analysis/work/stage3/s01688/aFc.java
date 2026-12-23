package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;

final class aFc extends aEJ.a<NV> {
   aFc(Class var1) {
      super(var1);
   }

   public NV n(aFj var1) {
      aCX var2 = db.getInstance().eY();
      UP var3 = var1.cyb.ls();
      aCN var4 = var2.X(var1.Cf);
      float var5 = ThreadLocalRandom.current().nextFloat();
      return (NV)(var5 < 0.9 ? new NV(var3, var1.Cf, var4) : new NW(var3, var1.Cf, var4));
   }
}
