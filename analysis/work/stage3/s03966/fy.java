package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fy extends Event {
   private final UI qw;

   public fy(UI var1) {
      super(net.badlion.clientcommon.event.a.PLAYER_TELEPORT);
      this.qw = var1;
   }

   public UI kw() {
      return this.qw;
   }
}
