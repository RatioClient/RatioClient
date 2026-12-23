package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eS extends Event {
   private final int qI;

   public eS(int var1) {
      super(net.badlion.clientcommon.event.a.CLICK_MOUSE);
      this.qI = var1;
   }

   public int kI() {
      return this.qI;
   }
}
