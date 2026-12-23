package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;

final class aEO extends aEJ.a<NN> {
   aEO(Class var1) {
      super(var1);
   }

   public NN d(aFj var1) {
      UP var2 = var1.cyb.ls();
      float var3 = ThreadLocalRandom.current().nextFloat();
      boolean var4 = var3 > 0.3F;
      boolean var5 = var3 > 0.6F;
      return (NN)(var4
         ? (
            var5
               ? new Of(var2, var1.Cf, net.badlion.clientcommon.util.bi.G(0.007843138F, 0.9843137F, 0.98039216F, 1.0F))
               : new Oe(var2, var1.Cf, net.badlion.clientcommon.util.bi.G(0.003921569F, 0.32941177F, 0.9843137F, 1.0F))
         )
         : new Og(var2, var1.Cf, net.badlion.clientcommon.util.bi.G(0.9843137F, 0.023529412F, 0.45882353F, 1.0F)));
   }
}
