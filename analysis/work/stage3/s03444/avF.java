package net.badlion.a;
import mc.*;

public class avF implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      f var4 = var1.mz();
      float var5 = var4.getHeight() * var2;
      gI.a(0.0F, 0.0F, var4.getWidth(), var5 / 2.0F, var3);
      gI.a(0.0F, var4.getHeight() - var5 / 2.0F, var4.getWidth(), var5 / 2.0F, var3);
   }
}
