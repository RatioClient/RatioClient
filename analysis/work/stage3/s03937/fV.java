package net.badlion.a;
import mc.*;

import java.util.List;
import net.badlion.clientcommon.event.Event;

public class fV extends Event {
   private final Vg stack;
   private final List<Xl> rL;

   public fV(Vg var1, List<Xl> var2) {
      super(net.badlion.clientcommon.event.a.TOOLTIP_RENDER);
      this.stack = var1;
      this.rL = var2;
   }

   public Vg la() {
      return this.stack;
   }

   public List<Xl> lV() {
      return this.rL;
   }
}
