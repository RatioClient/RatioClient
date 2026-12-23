package net.badlion.a;
import mc.*;

public class avE implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      f var4 = var1.mz();
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.glTranslatef(var4.getWidth() / 2.0F, var4.getHeight() / 2.0F, 0.0F);
      gI.e(0.0F, 0.0F, 0.0F, -var4.getHeight() / 2.0F, -var4.getWidth() / 2.0F, -var4.getHeight() / 2.0F, var3);
      if (var2 > 0.125F) {
         gI.e(0.0F, 0.0F, var4.getWidth() / 2.0F, -var4.getHeight() / 2.0F, 0.0F, -var4.getHeight() / 2.0F, var3);
      }

      if (var2 > 0.25F) {
         gI.e(0.0F, 0.0F, var4.getWidth() / 2.0F, 0.0F, var4.getWidth() / 2.0F, -var4.getHeight() / 2.0F, var3);
      }

      if (var2 > 0.375F) {
         gI.e(0.0F, 0.0F, var4.getWidth() / 2.0F, var4.getHeight() / 2.0F, var4.getWidth() / 2.0F, 0.0F, var3);
      }

      if (var2 > 0.5F) {
         gI.e(0.0F, 0.0F, 0.0F, var4.getHeight() / 2.0F, var4.getWidth() / 2.0F, var4.getHeight() / 2.0F, var3);
      }

      if (var2 > 0.675F) {
         gI.e(0.0F, 0.0F, -var4.getWidth() / 2.0F, var4.getHeight() / 2.0F, 0.0F, var4.getHeight() / 2.0F, var3);
      }

      if (var2 > 0.75F) {
         gI.e(0.0F, 0.0F, -var4.getWidth() / 2.0F, 0.0F, -var4.getWidth() / 2.0F, var4.getHeight() / 2.0F, var3);
      }

      if (var2 > 0.875F) {
         gI.e(0.0F, 0.0F, -var4.getWidth() / 2.0F, -var4.getHeight() / 2.0F, -var4.getWidth() / 2.0F, 0.0F, var3);
      }

      net.badlion.clientcommon.util.aF.glPopMatrix();
   }
}
