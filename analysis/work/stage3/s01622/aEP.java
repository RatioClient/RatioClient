package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;

final class aEP extends aEJ.a<NN> {
   aEP(Class var1) {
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
               ? new Of(var2, var1.Cf, net.badlion.clientcommon.util.bi.G(0.10980392F, 0.69803923F, 1.0F, 1.0F))
               : new Oe(var2, var1.Cf, net.badlion.clientcommon.util.bi.G(1.0F, 0.84313726F, 0.011764706F, 1.0F))
         )
         : new Og(var2, var1.Cf, net.badlion.clientcommon.util.bi.G(1.0F, 0.13725491F, 0.5529412F, 1.0F)));
   }
}
