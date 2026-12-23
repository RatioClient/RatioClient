package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class RO implements Ui<Float> {
   public void d(@Nullable Float var1) {
      db.minecraft.getGameSettings().dE(var1.intValue());
   }
}
