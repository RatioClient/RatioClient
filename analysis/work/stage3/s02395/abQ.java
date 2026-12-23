package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class abQ implements Function<aHF, Float> {
   abQ(abP var1) {
      this.aVf = var1;
   }

   public Float a(aHF var1) {
      if (var1 == null) {
         return 1.0F;
      } else {
         double var2 = abP.a(this.aVf, (abP.b)var1);
         float var4 = 0.5F * abP.a(this.aVf).floatValue();
         var4 = (float)(var4 + 0.05 * var2);
         return var4;
      }
   }
}
