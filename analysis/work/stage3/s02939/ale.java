package net.badlion.a;
import mc.*;

public class ale {
   public static void b(double var0, double var2, double var4, double var6, aCN var8) {
      if (var0 < var4) {
         double var9 = var0;
         var0 = var4;
         var4 = var9;
      }

      if (var2 < var6) {
         double var30 = var2;
         var2 = var6;
         var6 = var30;
      }

      int var31 = var8.Z((float)var0, (float)var2);
      int var10 = var8.Z((float)var4, (float)var2);
      int var11 = var8.Z((float)var4, (float)var6);
      int var12 = var8.Z((float)var0, (float)var6);
      float var13 = (var31 >> 24 & 0xFF) / 255.0F;
      float var14 = (var31 >> 16 & 0xFF) / 255.0F;
      float var15 = (var31 >> 8 & 0xFF) / 255.0F;
      float var16 = (var31 & 0xFF) / 255.0F;
      float var17 = (var10 >> 24 & 0xFF) / 255.0F;
      float var18 = (var10 >> 16 & 0xFF) / 255.0F;
      float var19 = (var10 >> 8 & 0xFF) / 255.0F;
      float var20 = (var10 & 0xFF) / 255.0F;
      float var21 = (var11 >> 24 & 0xFF) / 255.0F;
      float var22 = (var11 >> 16 & 0xFF) / 255.0F;
      float var23 = (var11 >> 8 & 0xFF) / 255.0F;
      float var24 = (var11 & 0xFF) / 255.0F;
      float var25 = (var12 >> 24 & 0xFF) / 255.0F;
      float var26 = (var12 >> 16 & 0xFF) / 255.0F;
      float var27 = (var12 >> 8 & 0xFF) / 255.0F;
      float var28 = (var12 & 0xFF) / 255.0F;
      Wf var29 = db.ja;
      var29.A(var4, var2, 0.0).B(var18, var19, var20, var17).endVertex();
      var29.A(var0, var2, 0.0).B(var14, var15, var16, var13).endVertex();
      var29.A(var0, var6, 0.0).B(var26, var27, var28, var25).endVertex();
      var29.A(var4, var6, 0.0).B(var22, var23, var24, var21).endVertex();
   }

   public static void aKu() {
      db.iW.aen();
      db.iW.adZ();
      db.iW.n(770, 771, 1, 0);
      db.iW.dg(7425);
      Wf var0 = db.ja;
      var0.a(7, Wf.a.POSITION_COLOR);
   }

   public static void aKv() {
      Wf var0 = db.ja;
      var0.RH();
      db.iW.dg(7424);
      db.iW.aea();
      db.iW.aem();
   }
}
