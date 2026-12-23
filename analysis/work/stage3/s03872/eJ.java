package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eJ extends Event {
   private final WJ qv;

   public eJ(WJ var1) {
      super(net.badlion.clientcommon.event.a.ADVANCEMENT_COMPLETE);
      this.qv = var1;
   }

   public WJ kv() {
      return this.qv;
   }
}
