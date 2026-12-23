package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class SC implements Ui<Integer> {
   SC(Sf var1, Runnable var2) {
      this.aJr = var1;
      this.aJt = var2;
   }

   public void j(@Nullable Integer var1) {
      db.minecraft.getGameSettings().dw(var1);
      db.jp.b(this.aJt, 1L);
   }
}
