package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class axn extends net.badlion.a.axp {
   private final XT clH;

   public axn(axf var1, String var2, XT var3) {
      super(var1, var2, net.badlion.clientcommon.event.a.WORLD_SWITCH);
      this.clH = var3;
   }

   @Override
   protected void f(Event var1) {
      fo var2 = (fo)var1;
      if (var2.kA().ani() == this.clH) {
         this.complete();
      }
   }
}
