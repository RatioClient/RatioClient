package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class ga extends Event {
   public static final ga rP = new ga();

   private ga() {
      super(net.badlion.clientcommon.event.a.WORLD_RENDER_PRE);
   }
}
