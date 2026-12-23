package net.badlion.a;
import mc.*;

import java.util.function.Supplier;

public class KD extends Kx<KD> {
   private final KA<aCN> apm = new KA<>(new aCN(Integer.MIN_VALUE), true, true);

   public KD() {
   }

   public KD(Ky var1) {
      super(var1);
   }

   public KD z(aCN var1) {
      this.apm.l(var1);
      return this;
   }

   public KD g(Supplier<aCN> var1) {
      this.apm.a(var1);
      return this;
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      aCN var5 = this.apm.get();
      if (var5 != null && var5.isEnabled()) {
         ale.aKu();
         ale.b(var1, var2, var1 + this.getWidth(), var2 + this.getHeight(), var5);
         ale.aKv();
      }

      super.r(var1, var2, var3, var4);
   }

   @Override
   public void clearCache() {
      this.apm.clearCache();
      super.clearCache();
   }
}
