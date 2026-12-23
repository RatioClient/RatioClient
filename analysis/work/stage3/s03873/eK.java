package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eK extends Event {
   private final UI qw;

   public eK(UI var1) {
      super(net.badlion.clientcommon.event.a.ATTACK_ENTITY);
      this.qw = var1;
   }

   public UI kw() {
      return this.qw;
   }
}
