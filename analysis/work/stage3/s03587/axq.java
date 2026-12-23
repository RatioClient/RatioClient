package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class axq extends net.badlion.a.axp {
   private final XH bVL = new XH();

   public axq(axf var1) {
      super(var1, "Find Stronghold", net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   protected void f(Event var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         this.bVL.Q((int)Math.floor(var2.lO()), (int)Math.floor(var2.lP() - 0.5), (int)Math.floor(var2.lQ()));
         XW var3 = var2.kA().k(this.bVL).alW();
         if (var3 != null) {
            String var4 = var3.akY().substring(10);
            if (var4.equals("stonebrick") || var4.equals("stone_brick_stairs") || var4.equals("monster_egg") || var4.equals("end_portal_frame")) {
               this.complete();
            }
         }
      }
   }
}
