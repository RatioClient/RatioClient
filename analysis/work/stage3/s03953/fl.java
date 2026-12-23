package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fl extends Event {
   private final int slot;

   public fl(int var1) {
      super(net.badlion.clientcommon.event.a.ITEM_DROP);
      this.slot = var1;
   }

   public int kW() {
      return this.slot;
   }
}
