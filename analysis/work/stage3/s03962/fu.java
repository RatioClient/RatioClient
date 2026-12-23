package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fu extends Event {
   private final UI rh;

   public fu(UI var1) {
      super(net.badlion.clientcommon.event.a.PICK_ITEM);
      this.rh = var1;
   }

   public UI kw() {
      return this.rh;
   }

   public int lr() {
      return this.rh.Wy();
   }
}
