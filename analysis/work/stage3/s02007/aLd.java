package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;

public class aLd implements aLa {
   private static final aLd.a[] cNq = new aLd.a[Xe.VALUES.length];

   @Override
   public void d(aKU var1) {
      int var2 = ((aLb)aLz.CTM.strategyInstance).e(var1);
      aKX var3 = var1.cMk;
      Map var4 = var1.bFc();
      List var5 = var1.bFa();
      var3.iT(var2);
      if (!var1.iS(var2)) {
         if (var4 != null) {
            Integer var6 = (Integer)var4.get(var2);
            if (var6 != null && var6 < var5.size()) {
               var3.a(null, (WJ)var5.get(var6));
               return;
            }
         }

         WJ var11 = (WJ)var5.get(0);
         WJ var7 = (WJ)var5.get(1);
         WJ var8 = (WJ)var5.get(2);
         WJ var9 = (WJ)var5.get(3);
         WJ var10 = (WJ)var5.get(4);
         switch (var2) {
            case 0:
            default:
               var3.a(null, var11);
               break;
            case 1:
               this.a(var1, var11, var9);
               break;
            case 2:
               var3.a(null, var9);
               break;
            case 3:
               this.a(var1, var9, var11);
               break;
            case 4:
               this.a(var1, var11, var9, var8, var10);
               break;
            case 5:
               this.a(var1, var9, var11, var10, var8);
               break;
            case 6:
               this.a(var1, var8, var10, var8, var10);
               break;
            case 7:
               this.a(var1, var9, var9, var10, var10);
               break;
            case 8:
               this.a(var1, var10, var7, var10, var10);
               break;
            case 9:
               this.a(var1, var10, var10, var10, var7);
               break;
            case 10:
               this.a(var1, var7, var10, var7, var10);
               break;
            case 11:
               this.a(var1, var7, var7, var10, var10);
               break;
            case 12:
               this.b(var1, var11, var8);
               break;
            case 13:
               this.a(var1, var11, var9, var8, var7);
               break;
            case 14:
               this.b(var1, var9, var7);
               break;
            case 15:
               this.a(var1, var9, var11, var7, var8);
               break;
            case 16:
               this.a(var1, var8, var10, var11, var9);
               break;
            case 17:
               this.a(var1, var10, var8, var9, var11);
               break;
            case 18:
               this.a(var1, var10, var10, var9, var9);
               break;
            case 19:
               this.a(var1, var10, var8, var10, var8);
               break;
            case 20:
               this.a(var1, var7, var10, var10, var10);
               break;
            case 21:
               this.a(var1, var10, var10, var7, var10);
               break;
            case 22:
               this.a(var1, var10, var10, var7, var7);
               break;
            case 23:
               this.a(var1, var10, var7, var10, var7);
               break;
            case 24:
               var3.a(null, var8);
               break;
            case 25:
               this.a(var1, var8, var7);
               break;
            case 26:
               var3.a(null, var7);
               break;
            case 27:
               this.a(var1, var7, var8);
               break;
            case 28:
               this.a(var1, var8, var10, var8, var7);
               break;
            case 29:
               this.a(var1, var9, var9, var7, var10);
               break;
            case 30:
               this.a(var1, var8, var7, var8, var10);
               break;
            case 31:
               this.a(var1, var9, var9, var10, var7);
               break;
            case 32:
               this.a(var1, var7, var7, var7, var10);
               break;
            case 33:
               this.a(var1, var7, var7, var10, var7);
               break;
            case 34:
               this.a(var1, var10, var7, var7, var10);
               break;
            case 35:
               this.a(var1, var7, var10, var10, var7);
               break;
            case 36:
               this.b(var1, var8, var11);
               break;
            case 37:
               this.a(var1, var8, var7, var11, var9);
               break;
            case 38:
               this.b(var1, var7, var9);
               break;
            case 39:
               this.a(var1, var7, var8, var9, var11);
               break;
            case 40:
               this.a(var1, var10, var7, var9, var9);
               break;
            case 41:
               this.a(var1, var7, var8, var10, var8);
               break;
            case 42:
               this.a(var1, var7, var10, var9, var9);
               break;
            case 43:
               this.a(var1, var10, var8, var7, var8);
               break;
            case 44:
               this.a(var1, var7, var10, var7, var7);
               break;
            case 45:
               this.a(var1, var10, var7, var7, var7);
               break;
            case 46:
               var3.a(null, var10);
         }
      }
   }

   @Override
   public boolean isOverlay() {
      return false;
   }

   private void a(aKU var1, WJ var2, WJ var3) {
      Xj.a var4 = aKB.a(var1.cLY, var1.cLU);
      Xj.a var5 = aKB.a(var2, var1.cLU);
      Xj.a var6 = aKB.a(var3, var1.cLU);
      if (var4 != null && var5 != null && var6 != null) {
         aLd.a var7 = cNq[var1.cLZ.ordinal()];
         int var8 = var7.cNr;
         float var9 = var7.cNt;
         int[] var10 = var1.cMa;
         float var11 = (this.i(var10, 3, var8) - this.i(var10, 0, var8)) * var9 / 2.0F;
         float var12 = (this.i(var10, 2, var8) - this.i(var10, 1, var8)) * var9 / 2.0F;
         int[] var13 = this.f(var1);
         int[] var14 = this.f(var1);
         this.a(var14, 1, var8, var12);
         this.a(var13, 2, var8, var12);
         this.a(var14, 0, var8, var11);
         this.a(var13, 3, var8, var11);

         for (int var15 = 0; var15 < 4; var15++) {
            float var16 = this.i(var13, var15, 4);
            float var17 = this.i(var13, var15, 5);
            float var18 = var4.cu(var16);
            float var19 = var4.cv(var17);
            if (var15 >= 2) {
               var18 -= 8.0F;
            }

            this.a(var13, var15, 4, var5.u(var18));
            this.a(var13, var15, 5, var5.v(var19));
            var16 = this.i(var14, var15, 4);
            var17 = this.i(var14, var15, 5);
            var18 = var4.cu(var16);
            var19 = var4.cv(var17);
            if (var15 < 2) {
               var18 += 8.0F;
            }

            this.a(var14, var15, 4, var6.u(var18));
            this.a(var14, var15, 5, var6.v(var19));
         }

         var1.cMk.a(var13, var2);
         var1.cMk.a(var14, var3);
      }
   }

   private void b(aKU var1, WJ var2, WJ var3) {
      Xj.a var4 = aKB.a(var1.cLY, var1.cLU);
      Xj.a var5 = aKB.a(var2, var1.cLU);
      Xj.a var6 = aKB.a(var3, var1.cLU);
      if (var4 != null && var5 != null && var6 != null) {
         aLd.a var7 = cNq[var1.cLZ.ordinal()];
         int var8 = var7.cNs;
         float var9 = var7.cNu;
         int[] var10 = var1.cMa;
         float var11 = (this.i(var10, 0, var8) - this.i(var10, 1, var8)) * var9 / 2.0F;
         float var12 = (this.i(var10, 3, var8) - this.i(var10, 2, var8)) * var9 / 2.0F;
         int[] var13 = this.f(var1);
         int[] var14 = this.f(var1);
         this.a(var13, 0, var8, var11);
         this.a(var14, 1, var8, var11);
         this.a(var14, 2, var8, var12);
         this.a(var13, 3, var8, var12);

         for (int var15 = 0; var15 < 4; var15++) {
            float var16 = this.i(var13, var15, 4);
            float var17 = this.i(var13, var15, 5);
            float var18 = var4.cu(var16);
            float var19 = var4.cv(var17);
            if (var15 == 0 || var15 == 3) {
               var19 += 8.0F;
            }

            this.a(var13, var15, 4, var6.u(var18));
            this.a(var13, var15, 5, var6.v(var19));
            var16 = this.i(var14, var15, 4);
            var17 = this.i(var14, var15, 5);
            var18 = var4.cu(var16);
            var19 = var4.cv(var17);
            if (var15 == 1 || var15 == 2) {
               var19 -= 8.0F;
            }

            this.a(var14, var15, 4, var5.u(var18));
            this.a(var14, var15, 5, var5.v(var19));
         }

         var1.cMk.a(var13, var3);
         var1.cMk.a(var14, var2);
      }
   }

   private void a(aKU var1, WJ var2, WJ var3, WJ var4, WJ var5) {
      Xj.a var6 = aKB.a(var1.cLY, var1.cLU);
      Xj.a var7 = aKB.a(var2, var1.cLU);
      Xj.a var8 = aKB.a(var3, var1.cLU);
      Xj.a var9 = aKB.a(var4, var1.cLU);
      Xj.a var10 = aKB.a(var5, var1.cLU);
      if (var6 != null && var7 != null && var8 != null && var9 != null && var10 != null) {
         aLd.a var11 = cNq[var1.cLZ.ordinal()];
         int var12 = var11.cNr;
         float var13 = var11.cNt;
         int var14 = var11.cNs;
         float var15 = var11.cNu;
         int[] var16 = var1.cMa;
         float var17 = (this.i(var16, 3, var12) - this.i(var16, 0, var12)) * var13 / 2.0F;
         float var18 = (this.i(var16, 2, var12) - this.i(var16, 1, var12)) * var13 / 2.0F;
         float var19 = (this.i(var16, 0, var14) - this.i(var16, 1, var14)) * var15 / 2.0F;
         float var20 = (this.i(var16, 3, var14) - this.i(var16, 2, var14)) * var15 / 2.0F;
         int[] var21 = this.f(var1);
         this.a(var21, 2, var12, var18);
         this.a(var21, 3, var12, var17);
         this.a(var21, 1, var14, var19);
         this.a(var21, 2, var14, var20);

         for (int var22 = 0; var22 < 4; var22++) {
            float var23 = this.i(var21, var22, 4);
            float var24 = this.i(var21, var22, 5);
            float var25 = var6.cu(var23);
            float var26 = var6.cv(var24);
            if (var22 >= 2) {
               var25 -= 8.0F;
            }

            if (var22 == 1 || var22 == 2) {
               var26 -= 8.0F;
            }

            this.a(var21, var22, 4, var7.u(var25));
            this.a(var21, var22, 5, var7.v(var26));
         }

         int[] var30 = this.f(var1);
         this.a(var30, 0, var12, var17);
         this.a(var30, 1, var12, var18);
         this.a(var30, 1, var14, var19);
         this.a(var30, 2, var14, var20);

         for (int var31 = 0; var31 < 4; var31++) {
            float var33 = this.i(var30, var31, 4);
            float var36 = this.i(var30, var31, 5);
            float var39 = var6.cu(var33);
            float var27 = var6.cv(var36);
            if (var31 < 2) {
               var39 += 8.0F;
            }

            if (var31 == 1 || var31 == 2) {
               var27 -= 8.0F;
            }

            this.a(var30, var31, 4, var8.u(var39));
            this.a(var30, var31, 5, var8.v(var27));
         }

         int[] var32 = this.f(var1);
         this.a(var32, 2, var12, var18);
         this.a(var32, 3, var12, var17);
         this.a(var32, 0, var14, var19);
         this.a(var32, 3, var14, var20);

         for (int var34 = 0; var34 < 4; var34++) {
            float var37 = this.i(var32, var34, 4);
            float var40 = this.i(var32, var34, 5);
            float var42 = var6.cu(var37);
            float var28 = var6.cv(var40);
            if (var34 >= 2) {
               var42 -= 8.0F;
            }

            if (var34 == 0 || var34 == 3) {
               var28 += 8.0F;
            }

            this.a(var32, var34, 4, var9.u(var42));
            this.a(var32, var34, 5, var9.v(var28));
         }

         int[] var35 = this.f(var1);
         this.a(var35, 0, var12, var17);
         this.a(var35, 1, var12, var18);
         this.a(var35, 0, var14, var19);
         this.a(var35, 3, var14, var20);

         for (int var38 = 0; var38 < 4; var38++) {
            float var41 = this.i(var35, var38, 4);
            float var43 = this.i(var35, var38, 5);
            float var44 = var6.cu(var41);
            float var29 = var6.cv(var43);
            if (var38 < 2) {
               var44 += 8.0F;
            }

            if (var38 == 0 || var38 == 3) {
               var29 += 8.0F;
            }

            this.a(var35, var38, 4, var10.u(var44));
            this.a(var35, var38, 5, var10.v(var29));
         }

         var1.cMk.a(var21, var2);
         var1.cMk.a(var30, var3);
         var1.cMk.a(var32, var4);
         var1.cMk.a(var35, var5);
      }
   }

   private void a(int[] var1, int var2, int var3, float var4) {
      var1[var2 * 8 + var3] = Float.floatToRawIntBits(var4);
   }

   private float i(int[] var1, int var2, int var3) {
      return Float.intBitsToFloat(var1[var2 * 8 + var3]);
   }

   private int[] f(aKU var1) {
      int[] var2 = var1.cMa;
      int var3 = var2.length;
      int[] var4 = new int[var3];

      for (int var5 = 0; var5 < var3; var5++) {
         var4[var5] = var2[var5];
      }

      return var4;
   }

   static {
      for (Xe var7 : Xe.VALUES) {
         byte var0;
         byte var1;
         float var2;
         float var3;
         switch (var7) {
            case DOWN:
               var0 = 0;
               var1 = 2;
               var2 = 1.0F;
               var3 = 1.0F;
               break;
            case UP:
               var0 = 0;
               var1 = 2;
               var2 = 1.0F;
               var3 = -1.0F;
               break;
            case NORTH:
               var0 = 0;
               var1 = 1;
               var2 = -1.0F;
               var3 = 1.0F;
               break;
            case SOUTH:
               var0 = 0;
               var1 = 1;
               var2 = 1.0F;
               var3 = 1.0F;
               break;
            case WEST:
               var0 = 2;
               var1 = 1;
               var2 = 1.0F;
               var3 = 1.0F;
               break;
            case EAST:
               var0 = 2;
               var1 = 1;
               var2 = -1.0F;
               var3 = 1.0F;
               break;
            default:
               continue;
         }

         cNq[var7.ordinal()] = new aLd.a(var0, var1, var2, var3);
      }
   }

   private static class a {
      public final int cNr;
      public final int cNs;
      public final float cNt;
      public final float cNu;

      public a(int var1, int var2, float var3, float var4) {
         this.cNr = var1;
         this.cNs = var2;
         this.cNt = var3;
         this.cNu = var4;
      }
   }
}
