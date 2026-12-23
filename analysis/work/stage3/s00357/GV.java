package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadFactory;
import org.jetbrains.annotations.NotNull;

final class GV implements ThreadFactory {
   @Override
   public Thread newThread(@NotNull Runnable var1) {
      return new Thread(var1, "Mod-Profile-Icon-Browse-Thread");
   }
}
