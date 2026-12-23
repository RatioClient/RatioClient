package net.badlion.a;
import mc.*;

public class amw {
   private final int bxz;
   private final int bxA;
   private final amv bxB;
   private final amx bxC;

   public amw() {
      this.bxz = 0;
      this.bxA = 0;
      this.bxB = null;
      this.bxC = null;
   }

   public amw(int var1, int var2, amv var3, amx var4) {
      this.bxz = var1;
      this.bxA = var2;
      this.bxB = var3;
      this.bxC = var4;
   }

   public boolean i(XX var1, Yc var2, Xk var3) {
      float var4 = var1.b(var2, var3);
      if (var4 < 0.0F) {
         return false;
      } else if (var4 == 0.0F) {
         return true;
      } else {
         boolean var5 = this.g(var1);
         float var6 = this.fz(var5);
         if (var5) {
            var4 = (float)(var4 * 1.5);
         } else {
            var4 *= 5.0F;
            var6 = 1.0F;
         }

         float var7 = var4 / var6;
         return var7 < 2.0F;
      }
   }

   public boolean h(XX var1, Yc var2, Xk var3) {
      float var4 = var1.b(var2, var3);
      if (var4 < 0.0F) {
         return false;
      } else if (var4 == 0.0F) {
         return true;
      } else {
         boolean var5 = this.g(var1);
         boolean var6 = this.fz(var5) >= var4 * 30.0F;
         return var6 && var5;
      }
   }

   private boolean g(XX var1) {
      if (this.bxC == null) {
         return false;
      } else {
         boolean var2 = this.bxC.isCorrectFor(var1);
         UX var3 = var1.alW().alU().orElse(null);
         if (var2 && this.bxC == amx.PICKAXE && var3 != null) {
            var2 = this.bxB.getMiningLevel() >= amt.f(var3);
         }

         return var2;
      }
   }

   private float fz(boolean var1) {
      float var2 = this.bxB == null ? 1.0F : this.bxB.getMiningSpeedMulti();
      if (this.bxA > 0) {
         var2 += this.bxA * this.bxA + 1;
      }

      if (!var1) {
         var2 = 1.0F;
      }

      if (this.bxz > 0) {
         var2 += this.bxz * 20;
      }

      return var2;
   }

   @Override
   public String toString() {
      return "ToolSpecs{haste=" + this.bxz + ", efficiency=" + this.bxA + ", material=" + this.bxB + ", tool=" + this.bxC + '}';
   }
}
