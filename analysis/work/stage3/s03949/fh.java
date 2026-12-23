package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fh extends Event {
   private final String gameType;

   public fh(String var1) {
      super(net.badlion.clientcommon.event.a.HYPIXEL_GAME_START);
      this.gameType = var1;
   }

   public String kP() {
      return this.gameType;
   }
}
