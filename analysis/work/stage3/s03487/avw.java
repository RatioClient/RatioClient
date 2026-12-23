package net.badlion.a;
import mc.*;

public class avw implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      f var4 = var1.mz();
      float var5 = var4.getWidth() * var2;
      float var6 = var4.getHeight() * var2;
      float var7 = (var4.getWidth() - var5) / 2.0F;
      float var8 = (var4.getHeight() - var6) / 2.0F;
      WJ var9 = db.getInstance().fo().Q(db.minecraft.lT().getPlayerUUID());
      db.iW.adZ();
      gI.a(var7, var8, var5, var6, 10.0F, 10.0F, 10.0F, 10.0F, WY.WHITE.getModColor(), true, true, var9, null, 0.125F, 0.125F, 0.25F, 0.25F);
      gI.a(var7, var8, var5, var6, 10.0F, 10.0F, 10.0F, 10.0F, WY.WHITE.getModColor(), true, true, var9, null, 0.625F, 0.125F, 0.75F, 0.25F);
   }
}
