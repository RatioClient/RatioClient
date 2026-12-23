package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class RM implements Ui<Boolean> {
   public void q(@Nullable Boolean var1) {
      Yl var2 = db.getInstance().getWrapper().getActiveModProfile();
      if (var2 != null) {
         abq var3 = var2.getPackTweaks();
         var3.ars().setValue(var1);
      }

      db.getInstance().fK().k("ofCustomSky", var1);
      if (var1) {
         db.minecraft.Vg();
         db.jp.b(db.jz::SC, 1L);
      }
   }
}
