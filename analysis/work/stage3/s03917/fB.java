package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fB extends Event {
   public static final fB ro = new fB(net.badlion.clientcommon.event.a.RENDER_ENTITY_PRE);
   public static final fB rp = new fB(net.badlion.clientcommon.event.a.RENDER_ENTITY_POST);

   public fB(net.badlion.clientcommon.event.a var1) {
      super(var1);
   }
}
