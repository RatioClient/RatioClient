package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eZ extends Event {
   private final UI qw;

   public eZ(UI var1) {
      super(net.badlion.clientcommon.event.a.ENTITY_REMOVED);
      this.qw = var1;
   }

   public UI kw() {
      return this.qw;
   }
}
