package net.badlion.a;
import mc.*;

public class avr implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      f var4 = var1.mz();
      if (var2 == 1.0F) {
         gI.a(0.0F, 0.0F, var4.getWidth(), var4.getHeight(), var3);
      } else {
         float var5 = var4.getWidth() * var2 / 2.0F;
         float var6 = var4.getHeight() * var2 / 2.0F;
         gI.a(0.0F, 0.0F, var5, var6, var3);
         gI.a(var4.getWidth() - var5, 0.0F, var5, var6, var3);
         gI.a(0.0F, var4.getHeight() - var6, var5, var6, var3);
         gI.a(var4.getWidth() - var5, var4.getHeight() - var6, var5, var6, var3);
      }
   }
}
