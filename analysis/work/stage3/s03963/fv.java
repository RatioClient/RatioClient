package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fv extends Event {
   private final UP ri;
   private final Xl rj;

   public fv(UP var1, Xl var2) {
      super(net.badlion.clientcommon.event.a.PLAYER_DEATH);
      this.ri = var1;
      this.rj = var2;
   }

   public UP ls() {
      return this.ri;
   }

   public Xl lt() {
      return this.rj;
   }
}
