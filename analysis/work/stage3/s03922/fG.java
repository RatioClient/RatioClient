package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fG extends Event {
   private final Wy rr;

   public fG(Wy var1) {
      super(net.badlion.clientcommon.event.a.SCORE_BOARD_UPDATE_EVENT);
      this.rr = var1;
   }

   public Wy ly() {
      return this.rr;
   }
}
