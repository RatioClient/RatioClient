package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eY extends Event {
   private final UI qw;

   public eY(UI var1) {
      super(net.badlion.clientcommon.event.a.ENTITY_HURT_EFFECT);
      this.qw = var1;
   }

   public UI kw() {
      return this.qw;
   }
}
