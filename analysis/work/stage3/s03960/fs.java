package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fs extends Event {
   private final double ra;
   private final double rb;

   public fs(double var1, double var3) {
      super(net.badlion.clientcommon.event.a.MOUSE_MOVE_POLL);
      this.ra = var1;
      this.rb = var3;
   }

   public double li() {
      return this.ra;
   }

   public double lj() {
      return this.rb;
   }
}
