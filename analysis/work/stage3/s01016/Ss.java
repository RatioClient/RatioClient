package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

final class Ss implements Ui<Boolean> {
   public void q(@Nullable Boolean var1) {
      db.minecraft.getGameSettings().en(var1);
   }
}
