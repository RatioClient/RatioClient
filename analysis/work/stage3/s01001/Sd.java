package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class Sd implements Ui<Boolean> {
   public void q(@Nullable Boolean var1) {
      db.getInstance().fK().k("ofEmissiveTextures", var1);
      db.jW.update(var1);
      if (var1 != null && var1) {
         db.minecraft.Vh();
      } else {
         db.minecraft.Vg();
      }
   }
}
