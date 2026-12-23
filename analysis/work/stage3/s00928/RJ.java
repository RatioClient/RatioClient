package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class RJ implements Ui<Boolean> {
   public void q(@Nullable Boolean var1) {
      db.getInstance().fK().k("ofCustomItems", var1);
      db.jX.update(var1);
      db.minecraft.Vh();
   }
}
