package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class axo extends net.badlion.a.axp {
   private final String itemName;
   private final int count;

   public axo(axf var1, String var2, String var3, int var4) {
      super(var1, var2, net.badlion.clientcommon.event.a.TICK_EVENT);
      this.itemName = var3;
      this.count = var4;
   }

   @Override
   protected void f(Event var1) {
      for (Vg var3 : db.minecraft.UP().YF().getContents()) {
         if (var3.getStackSize() >= this.count && this.itemName.equals(var3.aaF())) {
            this.complete();
            return;
         }
      }
   }
}
