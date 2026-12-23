package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fm extends Event {
   private final int slot;

   public fm(int var1) {
      super(net.badlion.clientcommon.event.a.OFFHAND_SWAP);
      this.slot = var1;
   }

   public int kW() {
      return this.slot;
   }
}
