package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fr extends Event {
   private int hn = yQ.aD(db.minecraft.kY());
   private int ho = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());

   public fr() {
      super(net.badlion.clientcommon.event.a.MOUSE_EVENT);
   }

   public int kY() {
      return this.hn;
   }

   public int kZ() {
      return this.ho;
   }
}
