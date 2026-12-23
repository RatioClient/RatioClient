package net.badlion.a;
import mc.*;

public class aLM {
   private final aLD cPe;
   private final float[][] cPf = new float[16][3];
   private final float[][] cPg = new float[16][3];

   public aLM(aLD var1) {
      this.cPe = var1;
   }

   public boolean a(Yc var1, float var2, int[] var3, boolean var4, float var5) {
      if (this.cPe == null) {
         return false;
      } else {
         int var6 = this.cPe.width();
         int var7 = this.cPe.height();
         if ((!var4 || var7 >= 64) && var6 >= 16) {
            int var8 = 0;
            if (var4) {
               var8 = var6 * 16 * 2;
            }

            float var9 = 1.1666666F * (var1.cB(1.0F) - 0.2F);
            if (var1.anl() > 0) {
               var9 = 1.0F;
            }

            var9 = clamp(var9);
            float var10 = var9 * (var6 - 1);
            float var11 = clamp(var2 + 0.5F) * (var6 - 1.0F);
            float var12 = clamp(db.minecraft.getGameSettings().ahn());
            boolean var13 = var12 > 1.0E-4F;
            float[][] var14 = this.cPe.bFH();
            this.a(var14, var10, var8, var6, this.cPf);
            this.a(var14, var11, var8 + 16 * var6, var6, this.cPg);
            float[] var15 = new float[3];

            for (int var16 = 0; var16 < 16; var16++) {
               for (int var17 = 0; var17 < 16; var17++) {
                  for (int var18 = 0; var18 < 3; var18++) {
                     float var19 = clamp(this.cPf[var16][var18] + this.cPg[var17][var18] - var5);
                     if (var13) {
                        float var20 = 1.0F - var19;
                        var20 = 1.0F - var20 * var20 * var20 * var20;
                        var19 = var12 * var20 + (1.0F - var12) * var19;
                     }

                     var15[var18] = var19;
                  }

                  int var22 = (int)(var15[0] * 255.0F);
                  int var23 = (int)(var15[1] * 255.0F);
                  int var25 = (int)(var15[2] * 255.0F);
                  var3[var16 * 16 + var17] = 0xFF000000 | var25 << 16 | var23 << 8 | var22;
               }
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private void a(float[][] var1, float var2, int var3, int var4, float[][] var5) {
      int var6 = (int)Math.floor(var2);
      int var7 = (int)Math.ceil(var2);
      if (var6 == var7) {
         for (int var8 = 0; var8 < 16; var8++) {
            float[] var9 = var1[var3 + var8 * var4 + var6];
            float[] var10 = var5[var8];
            System.arraycopy(var9, 0, var10, 0, 3);
         }
      } else {
         float var15 = 1.0F - (var2 - var6);
         float var16 = 1.0F - (var7 - var2);

         for (int var17 = 0; var17 < 16; var17++) {
            float[] var11 = var1[var3 + var17 * var4 + var6];
            float[] var12 = var1[var3 + var17 * var4 + var7];
            float[] var13 = var5[var17];

            for (int var14 = 0; var14 < 3; var14++) {
               var13[var14] = var11[var14] * var15 + var12[var14] * var16;
            }
         }
      }
   }

   public static float clamp(float var0) {
      return Math.min(1.0F, Math.max(var0, 0.0F));
   }
}
