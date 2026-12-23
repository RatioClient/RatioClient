package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fa extends Event {
   private int qN;

   public fa(int var1) {
      super(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
      this.qN = var1;
   }

   public int kM() {
      return this.qN;
   }
}
