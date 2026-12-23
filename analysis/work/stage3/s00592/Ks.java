package net.badlion.a;
import mc.*;

public class Ks implements Kw {
   private final Ks.a acu;
   private final boolean aou;

   public Ks(Ks.a var1, boolean var2) {
      this.acu = var1;
      this.aou = var2;
      if (var2 && (var1 == Ks.a.TOP || var1 == Ks.a.BOTTOM) || !var2 && (var1 == Ks.a.LEFT || var1 == Ks.a.RIGHT)) {
         throw new IllegalArgumentException("Align type can't be " + var1 + " for " + (var2 ? "X" : "Y") + " values");
      }
   }

   @Override
   public float a(gH<?> var1, float var2, Kj.a var3) {
      zu var4 = var1 instanceof zu ? ((zu)var1).Bd() : null;
      float var5 = var4 == null ? var2 : (this.aou ? var4.getWidth() : var4.getHeight());
      float var6 = this.aou ? var1.getWidth() : var1.getHeight();
      JX var7 = var1.nm();
      switch (this.acu) {
         case TOP:
            return var4 == null && var7 != null ? var7.Ke() : 0.0F;
         case LEFT:
            return var4 == null && var7 != null ? var7.Kh() : 0.0F;
         case RIGHT:
            if (var4 == null && var7 != null) {
               return var5 - var6 - var7.Kg();
            }

            return var5 - var6;
         case BOTTOM:
            if (var4 == null && var7 != null) {
               return var5 - var6 - var7.Kf();
            }

            return var5 - var6;
         case CENTER:
            return (var5 - var6) / 2.0F;
         default:
            return 0.0F;
      }
   }

   @Override
   public String KA() {
      return this.acu.name();
   }

   public static enum a {
      CENTER,
      TOP,
      BOTTOM,
      LEFT,
      RIGHT;
   }
}
