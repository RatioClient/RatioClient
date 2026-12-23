package net.badlion.a;
import mc.*;

import com.mlomb.freetypejni.Library;

class KP extends Thread {
   KP(KN var1) {
      this.aqz = var1;
   }

   @Override
   public void run() {
      synchronized (KN.LA()) {
         for (Library var3 : KN.LA()) {
            var3.delete();
         }

         KN.LA().clear();
      }
   }
}
