package net.badlion.a;
import mc.*;

import java.util.List;

class agd implements Runnable {
   agd(agc var1, List var2, boolean var3, long var4) {
      this.bdq = var1;
      this.bdn = var2;
      this.bdo = var3;
      this.bdp = var4;
   }

   @Override
   public void run() {
      synchronized (this.bdq.bdm) {
         agW var2 = agc.a(this.bdq).bcp;

         for (ain var4 : this.bdn) {
            var2.aAD().a(var4);
         }

         if (this.bdo) {
            agc.a(this.bdq).compressionThreshold = 0;
            var2.a(this.bdp - agc.a(this.bdq).ayz(), this.bdq.bdk);
            agc.a(this.bdq).bcp = null;
            agc.a(this.bdq).bcq = null;
            agc.a(this.bdq).bcj = false;
            this.bdq.azh();
         }
      }
   }
}
