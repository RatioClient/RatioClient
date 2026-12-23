package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class Ro implements Ui<String> {
   Ro(QX var1, String var2) {
      this.aIh = var1;
      this.aIm = var2;
   }

   public void dx(@Nullable String var1) {
      db.minecraft.getGameSettings().eq(this.aIm.equals(var1));
   }
}
