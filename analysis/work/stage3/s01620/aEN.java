package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;

final class aEN extends aEJ.a<Oa> {
   aEN(Class var1) {
      super(var1);
   }

   public Oa c(aFj var1) {
      UP var2 = var1.cyb.ls();
      float var3 = ThreadLocalRandom.current().nextFloat();
      boolean var4 = var3 > 0.3F;
      boolean var5 = var3 > 0.6F;
      return (Oa)(var4 ? (var5 ? new Ob(var2, var1.Cf) : new Od(var2, var1.Cf)) : new Oc(var2, var1.Cf));
   }
}
