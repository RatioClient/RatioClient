package net.badlion.a;
import mc.*;

public class avz implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      f var4 = var1.mz();
      gI.a(0.0F, 0.0F, var4.getWidth() / 2.0F * var2, var4.getHeight() / 2.0F, var3);
      gI.a(var4.getWidth() / 2.0F, 0.0F, var4.getWidth() / 2.0F, var4.getHeight() / 2.0F * var2, var3);
      float var5 = var4.getWidth() / 2.0F * var2;
      gI.a(var4.getWidth() - var5, var4.getHeight() / 2.0F, var5, var4.getHeight() / 2.0F, var3);
      float var6 = var4.getHeight() / 2.0F * var2;
      gI.a(0.0F, var4.getHeight() - var6, var4.getWidth() / 2.0F, var6, var3);
   }
}
