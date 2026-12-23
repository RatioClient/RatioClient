package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eI extends Event {
   private Xl qu;

   public eI(Xl var1) {
      super(net.badlion.clientcommon.event.a.ACTIONBAR_RECIEVED);
      this.qu = var1;
   }

   public Xl kt() {
      return this.qu;
   }

   public void a(Xl var1) {
      this.qu = var1;
   }

   public boolean ku() {
      return this.isCancelled() || this.qu == null;
   }
}
