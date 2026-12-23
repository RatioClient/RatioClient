package net.badlion.a;
import mc.*;

public enum aLZ {
   NONE(false, 0),
   ROT_90(false, 90),
   ROT_180(false, 180),
   FLIP(true, 0),
   ROT_90_FLIP(true, 90),
   ROT_180_FLIP(true, 180);

   private final boolean flip;
   private final int rotate;

   private aLZ(boolean var3, int var4) {
      this.flip = var3;
      this.rotate = var4;
   }

   public static aLZ fromOption(String var0) {
      if (var0 == null) {
         return NONE;
      } else {
         switch (var0) {
            case "4":
               return ROT_90;
            case "2":
               return ROT_180;
            case "F":
               return FLIP;
            case "4F":
               return ROT_90_FLIP;
            case "2F":
               return ROT_180_FLIP;
            default:
               return NONE;
         }
      }
   }

   public void processBakedQuadVertices(int[] var1, int var2) {
      if (this != NONE) {
         boolean var3 = var2 > 3;
         int var4 = var3 ? var2 - 4 : var2;
         if (var3) {
            this.swapU(0, 3, var1);
            this.swapU(1, 2, var1);
         }

         for (int var5 = 0; var5 < var4; var5++) {
            this.swapV(0, 1, var1);
            this.swapV(2, 3, var1);
            this.swapUV(1, 3, var1);
         }
      }
   }

   public int getQuadCacheIndex(Xz var1) {
      int var2 = 0;
      if (this.flip && var1.nextBoolean()) {
         var2 += 4;
      }

      int var3 = this.rotate;
      if (var3 == 180) {
         var2 += var1.nextBoolean() ? 0 : 2;
      } else if (var3 == 90) {
         var2 += var1.nextInt(4);
      }

      return var2;
   }

   private void swapU(int var1, int var2, int[] var3) {
      int var4 = var3[var1 * 8 + 4];
      var3[var1 * 8 + 4] = var3[var2 * 8 + 4];
      var3[var2 * 8 + 4] = var4;
   }

   private void swapV(int var1, int var2, int[] var3) {
      int var4 = var3[var1 * 8 + 5];
      var3[var1 * 8 + 5] = var3[var2 * 8 + 5];
      var3[var2 * 8 + 5] = var4;
   }

   private void swapUV(int var1, int var2, int[] var3) {
      int var4 = var3[var1 * 8 + 4];
      int var5 = var3[var1 * 8 + 5];
      var3[var1 * 8 + 4] = var3[var2 * 8 + 4];
      var3[var1 * 8 + 5] = var3[var2 * 8 + 5];
      var3[var2 * 8 + 4] = var4;
      var3[var2 * 8 + 5] = var5;
   }
}
