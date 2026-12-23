package net.badlion.a;
import mc.*;

public class avt implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      f var4 = var1.mz();
      float var5 = var2 * var4.getWidth();
      float var6 = var2 * var4.getHeight();
      gI.e(0.0F, 0.0F, 0.0F, var6, var5, 0.0F, var3);
      gI.e(var4.getWidth(), var4.getHeight() - var6, var4.getWidth() - var5, var4.getHeight(), var4.getWidth(), var4.getHeight(), var3);
   }
}
