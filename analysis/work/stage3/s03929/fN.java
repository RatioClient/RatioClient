package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fN extends Event {
   private final asl rv;
   private final int rw;
   private final int rx;

   public fN(asl var1, int var2, int var3) {
      super(net.badlion.clientcommon.event.a.SKYBLOCK_ESSENCE_UPDATE);
      this.rv = var1;
      this.rw = var2;
      this.rx = var3;
   }

   public asl lE() {
      return this.rv;
   }

   public int lF() {
      return this.rw;
   }

   public int lG() {
      return this.rx;
   }

   public boolean lH() {
      return this.lG() == 0;
   }
}
