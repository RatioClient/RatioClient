package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL20;

public class aDV {
   private static aDV cwy;

   public void a(Runnable var1, aCN var2) {
      a(var2.brc(), net.badlion.clientcommon.util.V.ARGB, -1);
      db.minecraft.UM().q(WN.aMz);
      db.iW.aW(768, 1);
      db.iW.matrixMode(5890);
      db.iW.aes();
      db.iW.r(0.5F, 0.5F, 0.5F);
      float var3 = (float)(db.minecraft.Vd() % 3000L) / 3000.0F / 8.0F * 16.0F;
      db.iW.s(var3, 0.0F, 0.0F);
      db.iW.A(-50.0F, 0.0F, 0.0F, 1.0F);
      var1.run();
      db.iW.aet();
      db.iW.aes();
      db.iW.r(0.5F, 0.5F, 0.5F);
      float var4 = (float)(db.minecraft.Vd() % 4873L) / 4873.0F / 8.0F * 16.0F;
      db.iW.s(-var4, 0.0F, 0.0F);
      db.iW.A(10.0F, 0.0F, 0.0F, 1.0F);
      var1.run();
      db.iW.aet();
      db.iW.matrixMode(5888);
      db.iW.aW(770, 771);
   }

   public void a(Runnable var1, int var2, int var3, aCN var4) {
      a(var4.brc(), net.badlion.clientcommon.util.V.ARGB, var3);
      db.minecraft.UM().q(WN.aMz);
      db.iW.aW(768, 1);
      net.badlion.clientcommon.util.aF.matrixMode(5890);
      net.badlion.clientcommon.util.aF.glPushMatrix(false);
      net.badlion.clientcommon.util.aF.glScalef(0.5F, 0.5F, 0.5F, false);
      float var5 = (float)(db.minecraft.Vd() % 3000L) / 3000.0F / 8.0F * 16.0F;
      net.badlion.clientcommon.util.aF.glTranslatef(var5, 0.0F, 0.0F, false);
      net.badlion.clientcommon.util.aF.glRotatef(-50.0F, 0.0F, 0.0F, 1.0F, false);
      net.badlion.clientcommon.util.aF.matrixToBuffer(5890);
      db.jh.glUniformMatrix4(var2, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5890));
      var1.run();
      net.badlion.clientcommon.util.aF.glPopMatrix(false);
      net.badlion.clientcommon.util.aF.glPushMatrix(false);
      net.badlion.clientcommon.util.aF.glScalef(0.5F, 0.5F, 0.5F, false);
      float var6 = (float)(db.minecraft.Vd() % 4873L) / 4873.0F / 8.0F * 16.0F;
      net.badlion.clientcommon.util.aF.glTranslatef(-var6, 0.0F, 0.0F, false);
      net.badlion.clientcommon.util.aF.glRotatef(10.0F, 0.0F, 0.0F, 1.0F, false);
      net.badlion.clientcommon.util.aF.matrixToBuffer(5890);
      db.jh.glUniformMatrix4(var2, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5890));
      var1.run();
      net.badlion.clientcommon.util.aF.glPopMatrix(false);
      net.badlion.clientcommon.util.aF.matrixMode(5888);
      db.iW.aW(770, 771);
   }

   public static int a(int var0, net.badlion.clientcommon.util.V var1) {
      float var2 = var1.getRedF(var0);
      float var3 = var1.getGreenF(var0);
      float var4 = var1.getBlueF(var0);
      var2 /= 0.5019608F;
      var3 /= 0.2509804F;
      var4 /= 0.8F;
      var2 = XG.v(var2, 0.0F, 1.0F);
      var3 = XG.v(var3, 0.0F, 1.0F);
      var4 = XG.v(var4, 0.0F, 1.0F);
      return var1.asFormat(var1.getAlphaF(var0), var2, var3, var4);
   }

   public static void a(int var0, net.badlion.clientcommon.util.V var1, int var2) {
      if (db.getInstance().fr().is1_16AndUp()) {
         var0 = a(var0, var1);
      }

      float var3 = var1.getRedF(var0);
      float var4 = var1.getGreenF(var0);
      float var5 = var1.getBlueF(var0);
      float var6 = var1.getAlphaF(var0);
      if (var2 == -1) {
         db.iW.color(var3, var4, var5, var6);
      } else {
         GL20.glUniform4f(var2, var3, var4, var5, var6);
      }
   }

   public static aDV bve() {
      if (cwy == null) {
         cwy = new aDV();
      }

      return cwy;
   }
}
