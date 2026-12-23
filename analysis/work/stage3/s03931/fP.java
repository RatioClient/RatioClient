package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fP extends Event {
   private final String rA;
   private final int rx;

   public fP(String var1, int var2) {
      super(net.badlion.clientcommon.event.a.SKYBLOCK_SACK_UPDATE);
      this.rA = var1;
      this.rx = var2;
   }

   public String lK() {
      return this.rA;
   }

   public int lG() {
      return this.rx;
   }

   public boolean lH() {
      return this.rx != 0;
   }
}
