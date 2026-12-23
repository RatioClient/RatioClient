package net.badlion.a;
import mc.*;

public class avp implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      f var4 = var1.mz();
      net.badlion.clientcommon.util.aF.glPushMatrix();
      float var5 = var4.getWidth() / 2.0F;
      float var6 = var4.getHeight() / 2.0F;
      float var7 = XG.v(var4.getWidth() * var2 * 4.0F, 0.0F, var4.getWidth());
      gI.e(var5, var6, var7, 0.0F, 0.0F, 0.0F, var3);
      if (var2 > 0.25F) {
         float var8 = XG.v(var4.getHeight() * (var2 - 0.25F) * 4.0F, 0.0F, var4.getHeight());
         gI.e(var5, var6, var4.getWidth(), var8, var4.getWidth(), 0.0F, var3);
      }

      if (var2 > 0.5F) {
         float var9 = var4.getWidth() - XG.v(var4.getWidth() * (var2 - 0.5F) * 4.0F, 0.0F, var4.getWidth());
         gI.e(var5, var6, var9, var4.getHeight(), var4.getWidth(), var4.getHeight(), var3);
      }

      if (var2 > 0.75F) {
         float var10 = var4.getHeight() - XG.v(var4.getHeight() * (var2 - 0.75F) * 4.0F, 0.0F, var4.getHeight());
         gI.e(var5, var6, 0.0F, var10, 0.0F, var4.getHeight(), var3);
      }

      net.badlion.clientcommon.util.aF.glPopMatrix();
   }
}
