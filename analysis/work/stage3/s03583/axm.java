package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class axm extends net.badlion.a.axp {
   private final String clG;

   public axm(axf var1, String var2, String var3) {
      super(var1, var2, net.badlion.clientcommon.event.a.ADVANCEMENT_COMPLETE);
      this.clG = var3;
   }

   @Override
   protected void f(Event var1) {
      eJ var2 = (eJ)var1;
      if (var2.kv().ais().equals(this.clG)) {
         this.complete();
      }
   }
}
