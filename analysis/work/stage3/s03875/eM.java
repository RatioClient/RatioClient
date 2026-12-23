package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eM extends Event {
   private final Yc qA;
   private final Xk qB;
   private final Ve qC;
   private final int qD;

   public eM(Yc var1, Xk var2, Ve var3, int var4) {
      super(net.badlion.clientcommon.event.a.BLOCK_PLACE);
      this.qA = var1;
      this.qB = var2;
      this.qC = var3;
      this.qD = var4;
   }

   public Yc kA() {
      return this.qA;
   }

   public Xk kB() {
      return this.qB;
   }

   public Ve kC() {
      return this.qC;
   }

   public Xe kD() {
      return Xe.values()[this.qD];
   }
}
