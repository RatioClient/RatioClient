package net.badlion.a;
import mc.*;

public class avD implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      f var4 = var1.mz();
      net.badlion.clientcommon.util.aF.glPushMatrix();
      float var5 = 5 * Math.round(var4.getWidth() / var4.getHeight());
      float var6 = 5.0F;
      net.badlion.clientcommon.util.aF.glScalef(var4.getWidth() / var5, var4.getHeight() / var6, 1.0F);
      int var7 = (int)var5;
      int var8 = (int)var6;
      int var9 = var7 * var8;
      int var10 = XG.ceil(var9 * var2);
      int var11 = var10;
      int var12 = 0;
      int var13 = 0;

      for (int var14 = 0; var10 > 0; var14++) {
         int var15 = var11 - var10;
         switch (var14 % 4) {
            case 0:
               float var21 = (float)var7 / var9;
               float var24 = (float)var15 / var9;
               float var27 = XG.v((var2 - var24) / var21, 0.0F, 1.0F);
               gI.a((float)var13, (float)var12, var7 * var27, 1.0F, var3);
               var12++;
               var8--;
               var10 -= var7;
               break;
            case 1:
               float var20 = (float)var8 / var9;
               float var23 = (float)var15 / var9;
               float var26 = XG.v((var2 - var23) / var20, 0.0F, 1.0F);
               gI.a((float)(var13 + var7 - 1), (float)var12, 1.0F, var8 * var26, var3);
               var7--;
               var10 -= var8;
               break;
            case 2:
               float var19 = (float)var7 / var9;
               float var22 = (float)var15 / var9;
               float var25 = XG.v((var2 - var22) / var19, 0.0F, 1.0F);
               gI.a((float)var13, (float)(var12 + var8 - 1), var7 * var25, 1.0F, var3);
               var8--;
               var10 -= var7;
               break;
            case 3:
               float var16 = (float)var8 / var9;
               float var17 = (float)var15 / var9;
               float var18 = XG.v((var2 - var17) / var16, 0.0F, 1.0F);
               gI.a((float)var13, (float)var12, 1.0F, var8 * var18, var3);
               var13++;
               var7--;
               var10 -= var8;
         }
      }

      net.badlion.clientcommon.util.aF.glPopMatrix();
   }
}
