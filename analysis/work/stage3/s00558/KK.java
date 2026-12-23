package net.badlion.a;
import mc.*;

import java.util.function.Supplier;

public class KK extends Kx<KK> {
   private final KA<Boolean> apV = new KA<>(false, false, true);

   public KK() {
   }

   public KK(Ky var1) {
      super(var1);
   }

   public KK cY(boolean var1) {
      this.apV.l(var1);
      return this;
   }

   public KK v(Supplier<Boolean> var1) {
      this.apV.a(var1);
      return this;
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      if (!this.apV.get()) {
         super.r(var1, var2, var3, var4);
      }
   }

   @Override
   public float getWidth() {
      return this.apV.get() ? 0.0F : super.getWidth();
   }

   @Override
   public float getHeight() {
      return this.apV.get() ? 0.0F : super.getHeight();
   }

   @Override
   public void clearCache() {
      this.apV.clearCache();
      super.clearCache();
   }

   public boolean isHidden() {
      return this.apV.get();
   }
}
