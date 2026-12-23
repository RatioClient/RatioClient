package net.badlion.a;
import mc.*;

public class avs implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      f var4 = var1.mz();
      float var5 = var4.getWidth() * var2;
      float var6 = var4.getHeight() * var2;
      float var7 = var4.getWidth() - var5;
      float var8 = var4.getHeight() - var6;
      gI.a(var7 / 2.0F, 0.0F, var5, var4.getHeight(), var3);
      if (var2 != 1.0F) {
         gI.a(0.0F, var8 / 2.0F, var7 / 2.0F, var6, var3);
         gI.a(var4.getWidth() - var7 / 2.0F, var8 / 2.0F, var7 / 2.0F, var6, var3);
      }
   }
}
