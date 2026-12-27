package net.badlion.a;
import mc.*;


import java.util.ArrayList;

class aeY implements Runnable {
   private final aeX baQ;
   private final String[] baP;
   aeY(aeX var1, String[] var2) {
      this.baQ = var1;
      this.baP = var2;
   }

   @Override
   public void run() {
      ArrayList var1 = db.getInstance().fd().fJ(this.baP[0]);
      this.baQ.nameHistory.a(var1, this.baP[0]);
   }
}
