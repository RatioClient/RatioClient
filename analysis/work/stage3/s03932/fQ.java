package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fQ extends Event {
   private boolean rB;

   public fQ(boolean var1) {
      super(net.badlion.clientcommon.event.a.SNEAK_EVENT);
      this.rB = var1;
   }

   public boolean lL() {
      return this.rB;
   }

   public void E(boolean var1) {
      this.rB = var1;
   }
}
