package net.badlion.a;
import mc.*;

public class avC implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      f var4 = var1.mz();
      float var5 = var4.getWidth() * var2;
      float var6 = var4.getHeight() * var2;
      float var7 = (var4.getWidth() - var5) / 2.0F;
      float var8 = (var4.getHeight() - var6) / 2.0F;
      float var9 = Math.min(var5, var6);
      float var10;
      if (var2 > 0.5) {
         var10 = var9 / 2.0F * (1.0F - var2) / 0.5F;
      } else {
         var10 = var9 / 2.0F;
      }

      gI.b(var7, var8, var5, var6, var10, var3);
   }
}
