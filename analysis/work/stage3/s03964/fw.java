package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fw extends Event {
   public static final fw rk = new fw();

   public fw() {
      super(net.badlion.clientcommon.event.a.PLAYER_DIED);
   }
}
