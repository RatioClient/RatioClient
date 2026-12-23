package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

public interface Xj {
   XX d(Xk var1);

   XX a(XH var1);

   Object a(XY var1, Xk var2, Xe var3, @Nullable Xz var4);

   VC a(WJ var1, int var2);

   VC a(Xj.b var1);

   void a(aLC var1, int var2, int var3, int var4);

   @Nullable
   Xj.a u(WJ var1);

   @Nullable
   Object B(Object var1);

   void a(XY var1, XH var2);

   public static class a {
      public final float ayN;
      public final float aNE;
      public final float ayO;
      public final float aNF;
      public final float width;
      public final float height;

      public a(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.ayN = var1;
         this.aNE = var2;
         this.ayO = var3;
         this.aNF = var4;
         this.width = var5;
         this.height = var6;
      }

      public float u(double var1) {
         float var3 = this.aNE - this.ayN;
         return this.ayN + var3 * (float)var1 / 16.0F;
      }

      public float v(double var1) {
         float var3 = this.aNF - this.ayO;
         return this.ayO + var3 * (float)var1 / 16.0F;
      }

      public float cu(float var1) {
         float var2 = this.aNE - this.ayN;
         return (var1 - this.ayN) / var2 * 16.0F;
      }

      public float cv(float var1) {
         float var2 = this.aNF - this.ayO;
         return (var1 - this.ayO) / var2 * 16.0F;
      }
   }

   public interface b {
      WJ c(@Nullable Xe var1);

      int d(@Nullable Xe var1);
   }
}
