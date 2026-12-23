package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eL extends Event {
   private final Xk qx;
   private final XX qy;
   private final XX qz;

   public eL(Xk var1, XX var2, XX var3) {
      super(net.badlion.clientcommon.event.a.BLOCK_CHANGE);
      this.qx = var1;
      this.qy = var2;
      this.qz = var3;
   }

   public Xk kx() {
      return this.qx;
   }

   public XX ky() {
      return this.qy;
   }

   public XX kz() {
      return this.qz;
   }
}
