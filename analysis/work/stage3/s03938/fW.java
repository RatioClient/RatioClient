package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fW extends Event {
   private final Xk blockPos;
   private final Xw rM;
   private final UG rN;

   public fW(Xk var1, Xw var2, UG var3) {
      super(net.badlion.clientcommon.event.a.USE_ITEM);
      this.blockPos = var1;
      this.rM = var2;
      this.rN = var3;
   }

   public Xk kx() {
      return this.blockPos;
   }

   public Xw lW() {
      return this.rM;
   }

   public UG lX() {
      return this.rN;
   }
}
