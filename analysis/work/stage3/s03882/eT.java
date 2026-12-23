package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eT extends Event {
   private final Xk blockPos;
   private final Xe facing;

   public eT(Xk var1, Xe var2) {
      super(net.badlion.clientcommon.event.a.DAMAGE_BLOCK);
      this.blockPos = var1;
      this.facing = var2;
   }

   public Xk kx() {
      return this.blockPos;
   }

   public Xe kJ() {
      return this.facing;
   }
}
