package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fS extends Event {
   private final VL rI;

   public fS(VL var1) {
      super(net.badlion.clientcommon.event.a.SWITCH_ACCOUNT);
      this.rI = var1;
   }

   public VL lT() {
      return this.rI;
   }
}
