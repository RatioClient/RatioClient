package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class SN implements Ui<Float> {
   public void d(@Nullable Float var1) {
      db.minecraft.getGameSettings().dt(var1.intValue());
   }
}
