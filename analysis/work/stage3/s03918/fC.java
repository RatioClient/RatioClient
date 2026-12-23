package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fC extends Event {
   public fC() {
      super(net.badlion.clientcommon.event.a.RENDER_GAME);
   }

   public boolean lw() {
      return db.getInstance().fD().isOpen();
   }
}
