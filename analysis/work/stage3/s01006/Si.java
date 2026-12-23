package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class Si implements Ui<Integer> {
   public void j(@Nullable Integer var1) {
      db.minecraft.getGameSettings().dC(var1);
      db.minecraft.Vg();
   }
}
