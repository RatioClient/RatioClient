package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class RR implements Ui<Float> {
   public void d(@Nullable Float var1) {
      db.minecraft.getGameSettings().t(var1 / 100.0F);
   }
}
