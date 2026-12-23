package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fU extends Event {
   private Xl qE;
   private final fU.a rK;

   public fU(Xl var1, fU.a var2) {
      super(net.badlion.clientcommon.event.a.TITLE_EVENT);
      this.qE = var1;
      this.rK = var2;
   }

   public Xl kE() {
      return this.qE;
   }

   public fU.a lU() {
      return this.rK;
   }

   public void b(Xl var1) {
      this.qE = var1;
   }

   public static enum a {
      TITLE,
      SUBTITLE,
      ACTIONBAR,
      TIMES,
      CLEAR,
      RESET;
   }
}
