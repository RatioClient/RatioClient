package net.badlion.a;
import mc.*;

public class avA implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      f var4 = var1.mz();
      float var5 = var4.getWidth() * var2 * 1.5F;
      float var6 = var4.getHeight() * var2 * 1.5F;
      float var7 = Math.min(var5, var6) / 2.0F;
      float var8 = (var4.getWidth() - var5) / 2.0F;
      float var9 = (var4.getHeight() - var6) / 2.0F;
      int var10 = Math.round(var4.getX());
      int var11 = Math.round(var4.getY());
      int var12 = Math.round(var4.getX() + var4.getWidth());
      int var13 = Math.round(var4.getY() + var4.getHeight());
      net.badlion.clientcommon.util.cc.V(var10, var11, var12 - var10, var13 - var11);
      gI.b(var8, var9, var5, var6, var7, var3);
      gI.c(var8, var9, var5, var6, var7, 2.0F, var3);
      net.badlion.clientcommon.util.cc.bCY();
   }
}
